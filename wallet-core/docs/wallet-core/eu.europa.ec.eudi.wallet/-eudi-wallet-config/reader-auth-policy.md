//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet](../index.md)/[EudiWalletConfig](index.md)/[readerAuthPolicy](reader-auth-policy.md)

# readerAuthPolicy

[release]\
var [~~readerAuthPolicy~~](reader-auth-policy.md): ReaderAuthPolicy?

---

### Deprecated

Use configureReaderAuthentication { ... } instead. The policy is now determined by the DSL builder.

---

The reader authentication enforcement policy for proximity and DCAPI presentations. This determines how the wallet handles reader authentication results when generating device responses.

The available policies are:

- 
   ReaderAuthPolicy.DoNotEnforce: Reader trust is evaluated when a trust source is configured, but never blocks document disclosure. This was the default behavior before version 0.27.0.
- 
   ReaderAuthPolicy.EnforceIfPresent: The request is rejected when reader authentication is present but not trusted (default).
- 
   ReaderAuthPolicy.AlwaysRequire: The request is rejected unless reader authentication is present and trusted.

The default is ReaderAuthPolicy.EnforceIfPresent.

#### See also

| |
|---|
| ReaderAuthPolicy |
| [configureReaderAuthentication](configure-reader-authentication.md) |