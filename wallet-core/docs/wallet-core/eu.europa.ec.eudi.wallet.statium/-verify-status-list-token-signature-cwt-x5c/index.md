//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.statium](../index.md)/[VerifyStatusListTokenSignatureCwtX5c](index.md)

# VerifyStatusListTokenSignatureCwtX5c

[release]\
class [VerifyStatusListTokenSignatureCwtX5c](index.md) : VerifyStatusListTokenCwtSignature

Verifies the signature of a CWT (CBOR Web Token) status list token using the x5chain header.

Parses the COSE_Sign1 structure (unwrapping CBOR tag 18 if present), extracts the x5chain from protected or unprotected headers, and verifies the signature using the leaf certificate's public key.

## Constructors

| | |
|---|---|
| [VerifyStatusListTokenSignatureCwtX5c](-verify-status-list-token-signature-cwt-x5c.md) | [release]<br>constructor() |

## Functions

| Name | Summary |
|---|---|
| [invoke](invoke.md) | [release]<br>open suspend operator override fun [invoke](invoke.md)(statusListToken: [ByteArray](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-byte-array/index.html), at: [Instant](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.time/-instant/index.html)): [Result](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-result/index.html)&lt;[Unit](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-unit/index.html)&gt; |