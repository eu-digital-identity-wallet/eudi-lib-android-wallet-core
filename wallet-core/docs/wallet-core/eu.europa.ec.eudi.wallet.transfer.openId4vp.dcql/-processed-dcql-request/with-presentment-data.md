//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transfer.openId4vp.dcql](../index.md)/[ProcessedDcqlRequest](index.md)/[withPresentmentData](with-presentment-data.md)

# withPresentmentData

[release]\
fun [withPresentmentData](with-presentment-data.md)(presentmentData: PresentmentData): [ProcessedDcqlRequest](index.md)

Returns a copy of this request with its presentment data replaced by [presentmentData](with-presentment-data.md), preserving the resolved request, document manager, requester, trust metadata, nonce and the resolved relying party registration. Useful for narrowing the offered credentials to a previously made selection.