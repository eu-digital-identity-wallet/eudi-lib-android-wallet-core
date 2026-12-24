//[transfer-manager](../../../index.md)/[eu.europa.ec.eudi.iso18013.transfer.zkp](../index.md)/[ZkResponsePolicy](index.md)

# ZkResponsePolicy

sealed interface [ZkResponsePolicy](index.md)

Policy that determines behavior when ZK proof generation fails during response generation.

#### Inheritors

| |
|---|
| [Strict](-strict/index.md) |
| [FallbackToFullDisclosure](-fallback-to-full-disclosure/index.md) |

## Types

| Name | Summary |
|---|---|
| [FallbackToFullDisclosure](-fallback-to-full-disclosure/index.md) | [release]<br>data object [FallbackToFullDisclosure](-fallback-to-full-disclosure/index.md) : [ZkResponsePolicy](index.md)<br>Fall back to full document disclosure if ZK proof generation fails. Not applied when the DocRequest sets `zkRequired`, because then only a ZKP response satisfies the request. |
| [Strict](-strict/index.md) | [release]<br>data object [Strict](-strict/index.md) : [ZkResponsePolicy](index.md)<br>Fail response generation if ZK proof generation fails (default). No response is generated, so no document is disclosed. |