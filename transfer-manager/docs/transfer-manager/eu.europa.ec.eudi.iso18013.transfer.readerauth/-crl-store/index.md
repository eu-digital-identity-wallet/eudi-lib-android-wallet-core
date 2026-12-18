//[transfer-manager](../../../index.md)/[eu.europa.ec.eudi.iso18013.transfer.readerauth](../index.md)/[CrlStore](index.md)

# CrlStore

[release]\
interface [CrlStore](index.md)

Keeps the CRLs of a [CrlCache](../-crl-cache/index.md) across restarts.

Which CRLs are kept, and when they were downloaded, tells which certificate issuers the wallet met and when, so an implementation should not keep them readable by other parties.

## Types

| Name | Summary |
|---|---|
| [StoredCrl](-stored-crl/index.md) | [release]<br>class [StoredCrl](-stored-crl/index.md)(val crl: [X509CRL](https://developer.android.com/reference/kotlin/java/security/cert/X509CRL.html), val fetchedAt: [Instant](https://developer.android.com/reference/kotlin/java/time/Instant.html))<br>A CRL and when it was downloaded. |

## Functions

| Name | Summary |
|---|---|
| [load](load.md) | [release]<br>abstract fun [load](load.md)(uri: [URI](https://developer.android.com/reference/kotlin/java/net/URI.html)): [CrlStore.StoredCrl](-stored-crl/index.md)?<br>The CRL kept for [uri](load.md), or `null` if there is none. |
| [save](save.md) | [release]<br>abstract fun [save](save.md)(uri: [URI](https://developer.android.com/reference/kotlin/java/net/URI.html), stored: [CrlStore.StoredCrl](-stored-crl/index.md))<br>Keeps [stored](save.md) for [uri](save.md), replacing the CRL kept before. |