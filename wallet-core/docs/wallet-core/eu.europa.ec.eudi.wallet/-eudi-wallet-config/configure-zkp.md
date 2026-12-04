//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet](../index.md)/[EudiWalletConfig](index.md)/[configureZkp](configure-zkp.md)

# configureZkp

[release]\

@[JvmOverloads](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.jvm/-jvm-overloads/index.html)

fun [configureZkp](configure-zkp.md)(zkSystemRepository: ZkSystemRepository, zkResponsePolicy: ZkResponsePolicy = ZkResponsePolicy.Strict): [EudiWalletConfig](index.md)

Configure Zero-Knowledge Proofs (ZKP) support. This allows you to enable ZKP support by providing a ZkSystemRepository and optionally set the ZkResponsePolicy that determines behavior when ZK proof generation fails. The default policy is ZkResponsePolicy.Strict.

#### Return

the [EudiWalletConfig](index.md) instance

#### Parameters

release

| | |
|---|---|
| zkSystemRepository | the ZK system repository |
| zkResponsePolicy | the ZK response policy (default ZkResponsePolicy.Strict) |