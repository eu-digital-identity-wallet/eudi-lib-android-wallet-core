# CRL source and cache

By default, the platform downloads the CRLs for revocation checking from the certificates'
distribution points on every validation. With `configureCrlSource`, the CRLs are supplied by a
`CrlSource` instead: the library's `CrlCache`, which downloads them from the same distribution points
and keeps them, or the app's own. The platform's revocation checker still verifies each supplied CRL
and decides on the revocation. Without a source, nothing changes.

For `revocationCheckTimeout`, see the [README](README.md#reader-authentication-with-trusted-lists).

## Where it applies

The source is given with `configureCrlSource` and applies to both ways of configuring trust:

- **Trusted certificates**, with a `RevocationPolicy` (default `HardFail`):
  - reader authentication with `configureReaderAuthentication { trustedCertificates(...) }`;
  - the certificates that sign the registration certificates and their status lists, with
    `configureWrpRegistrationTrust` and `configureIssuerRegistrationTrust`.
- **Trusted lists**, with `configureEtsiTrust` and its `pkixRevocationPolicy` (default
  `CRLPriority`): every certificate chain that is validated with PKIX against the trust anchors of
  the lists, for reader authentication, issuer trust, the signers of the documents' status lists, and
  the signers of the registration certificates and of their status lists when no certificates are
  configured for them. With the built-in `LoteJwtVerifier`, the signer of a list is validated in the
  same way when it chains to a CA certificate of `loteSignerTrustAnchors`.

It does not apply to a custom `ReaderTrustStore` or to a trust source that the app builds.

## Setting up the cache

```kotlin
// Kept in the app's cache directory, encrypted, so that the CRLs survive a restart
val crlCache = CrlCache.withEncryptedStore(
    context,
    refreshInterval = 1.hours,
    downloadTimeout = 5.seconds,
    httpClientFactory = httpClientFactory, // optional: download with a Ktor client
)

val config = EudiWalletConfig {
    configureCrlSource(crlCache)
}
```

Other ways to create one:

- `CrlCache()` keeps the CRLs in memory only.
- `CrlCache(store = myStore)` keeps them in a `CrlStore` that the app implements.

| Parameter | Default | Meaning |
|---|---|---|
| `refreshInterval` | 1 hour | How long a CRL is used before it is downloaded again. Must be positive; with `Duration.INFINITE`, a CRL is downloaded again only at its `nextUpdate`. |
| `downloadTimeout` | 5 seconds | The upper bound for one download, from connecting to reading the last byte. With the default download, the name resolution of the host is not included. At least 1 millisecond and at most `Int.MAX_VALUE` milliseconds. |
| `errorLogger` | `null` | Called for a failed download and for a failure of the store, with the exception. Without it, these failures are not reported. |
| `httpClientFactory` | `null` | Only for `withEncryptedStore`: creates the Ktor client that downloads the CRLs, for example one with the app's TLS configuration. It is called once, and its client is kept for the life of the cache and never closed. Without it, the CRLs are downloaded with `HttpURLConnection`. |

The default download fetches an `http://` distribution point only if the app's network security
configuration permits cleartext traffic to its host; with `httpClientFactory`, this depends on the
client's engine.

`withEncryptedStore` keeps the CRLs in the app's cache directory. Each CRL is encrypted with a key in
the Android Keystore, in a file whose name does not tell its distribution point; the sizes, the
number and the change times of the files are not hidden. Android may clear the cache directory; the
CRLs are then downloaded again. A failure of the store is passed to `errorLogger`, and the CRL is then
kept in memory only.

## How a validation uses the supplied CRLs

1. The path is first validated without revocation checking. Only a trusted path is given to the
   source.
2. The source supplies CRLs for the certificates of the path: the signer and the CA certificates up
   to, but excluding, the trusted certificate.
3. The library checks whether each certificate has a supplied CRL that the platform would use:
   current (with 15 minutes of clock skew), from the certificate's issuer, signed with its key, and
   covering the certificate.
4. The platform's revocation checker validates the path with the supplied CRLs. What happens to a
   certificate without such a CRL depends on the policy, as below.

### With trusted certificates

The platform does not download a CRL that is missing:

| `RevocationPolicy` | Every certificate has a CRL | Only the signer has none | A CA certificate has none |
|---|---|---|---|
| `HardFail` (default) | validated with the supplied CRLs | rejected | rejected |
| `SoftFail` | validated with the supplied CRLs | accepted, logged at debug level, unless a supplied CRL of its issuer lists it as revoked; the CA certificates are checked | rejected |
| `NoCheck` | not checked; the source is not called | | |

The platform downloads a CRL only when it does not accept a supplied one, for example because of
its signature algorithm; under `SoftFail`, the path is then rejected if that download fails for a CA
certificate.

`revocationCheckTimeout`, set next to the revocation policy, bounds each validation, the source
included; see the README.

### With trusted lists

| `PkixRevocationPolicy` | Without a source | With a source |
|---|---|---|
| `CRLPriority` (default) | The platform downloads the CRLs, and asks OCSP when a CRL cannot be obtained. | The supplied CRLs are added. For a certificate without one, the platform downloads a CRL, or asks OCSP, as without a source. |
| `OCSPPriority` | The platform asks OCSP first, and downloads the CRLs when OCSP cannot answer. | OCSP is asked first. When it cannot answer, the supplied CRLs are used, and the platform downloads a CRL that it does not find in them. |
| `CRLOnly` | The platform downloads the CRLs; a path whose CRL cannot be obtained is rejected. | As `HardFail` above: a path in which a certificate has no supplied CRL is rejected, without a download. |
| `SoftFail` | The platform downloads the CRLs; a CRL that cannot be obtained because of a network error is tolerated. | As `SoftFail` above: only the signer may have no supplied CRL; a CA certificate without one is rejected. |
| `Disabled` | Not checked. | Not checked; the source is not called. |

So with the default `CRLPriority`, the source saves the downloads of the CRLs that it supplies, and
the platform still downloads, or asks OCSP for, the rest. With `CRLOnly` and `SoftFail`, the source
is the only one: the platform downloads a CRL only when it does not use a supplied one, as with
trusted certificates above.

`revocationCheckTimeout` does not apply to `configureEtsiTrust`. The downloads of the cache are still
bounded by `downloadTimeout`.

## How the cache finds a CRL

For each certificate, the cache:

- takes the newest CRL of the certificate's issuer that it keeps for any of the certificate's
  distribution points;
- serves it without a download if it was downloaded less than `refreshInterval` ago and its
  `nextUpdate` is not reached;
- otherwise downloads from the distribution points in turn, until one delivers a CRL that the
  platform would use and that is not older than the kept one, and serves the newer of the two, or a
  newer CRL that another validation kept in the meantime, if the platform would use it;
- when no distribution point delivers one, serves the kept CRL as long as the platform would use it.

A CRL older than a kept one is never served, also when the kept one is past its `nextUpdate`, for
example when a distribution point serves an older CRL again. The certificate then has no CRL from
the cache until a newer one is delivered, and the revocation policy decides as for a certificate
without a supplied CRL: with `CRLPriority` and `OCSPPriority`, the platform can then download a CRL
itself, which may be the older one.

### Example

With `refreshInterval = 1.hours`, a certificate whose distribution point serves a CRL issued at
09:00 with its `nextUpdate` at 09:00 the next day:

| Time | What happens |
|---|---|
| 10:00 | Nothing is kept: the CRL is downloaded, kept and served. |
| 10:40 | The kept CRL was downloaded 40 minutes ago: it is served without a download. |
| 11:05 | More than an hour has passed: the CRL is downloaded again. A CRL issued at 11:00 replaces the kept one and is served. If the server does not answer within `downloadTimeout`, the kept CRL of 09:00 is served, and the next validation tries again. |
| 09:10 next day | The `nextUpdate` has passed and the server does not answer: the kept CRL is still served, within the 15 minutes of clock skew that the platform allows. |
| 09:20 next day | The kept CRL can no longer be used: the certificate has no CRL, and the revocation policy decides. |

A CA can publish a new CRL before the `nextUpdate` of the kept one, for example when it revokes a
certificate. Such a revocation is seen at the next download, so at most `refreshInterval` later.

## An app's own CrlSource

```kotlin
val config = EudiWalletConfig {
    configureCrlSource(CrlSource { certificationPath, trustAnchor, trustedCertificates ->
        // The app's own CRLs for the path, for example from its own cache
        appCrlsFor(certificationPath)
    })
}
```

- The source is called for every validation that checks revocation, possibly concurrently, so it
  must be thread safe and bound its own downloads.
- An exception from the source is logged and handled as if no CRLs were supplied; an
  `InterruptedException` ends the validation.
- A supplied CRL that is used replaces a download, so a certificate revoked after that CRL was
  issued is accepted until a newer CRL is supplied or that CRL is past its `nextUpdate`.
- Kept CRLs show which certificate issuers the wallet met and when, so a source or a `CrlStore`
  should not keep them readable by other parties.
