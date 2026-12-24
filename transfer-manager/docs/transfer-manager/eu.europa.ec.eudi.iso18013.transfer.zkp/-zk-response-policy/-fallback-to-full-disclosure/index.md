//[transfer-manager](../../../../index.md)/[eu.europa.ec.eudi.iso18013.transfer.zkp](../../index.md)/[ZkResponsePolicy](../index.md)/[FallbackToFullDisclosure](index.md)

# FallbackToFullDisclosure

[release]\
data object [FallbackToFullDisclosure](index.md) : [ZkResponsePolicy](../index.md)

Fall back to full document disclosure if ZK proof generation fails. Not applied when the DocRequest sets `zkRequired`, because then only a ZKP response satisfies the request.