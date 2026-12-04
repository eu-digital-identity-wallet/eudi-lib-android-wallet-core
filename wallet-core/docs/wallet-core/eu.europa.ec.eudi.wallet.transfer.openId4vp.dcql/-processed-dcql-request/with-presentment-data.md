//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transfer.openId4vp.dcql](../index.md)/[ProcessedDcqlRequest](index.md)/[withPresentmentData](with-presentment-data.md)

# withPresentmentData

[release]\
fun [withPresentmentData](with-presentment-data.md)(presentmentData: CredentialQueryResult): [ProcessedDcqlRequest](index.md)

Returns a copy of this request with its presentment tree replaced by [presentmentData](with-presentment-data.md), preserving the resolved request, document manager, requester, trust metadata, nonce, per-query `multiple` flags (so the `multiple`-aware [presentmentSelections](presentment-selections.md) logic is kept) and the resolved relying party registration. Useful for narrowing the offered credentials to a previously made selection.