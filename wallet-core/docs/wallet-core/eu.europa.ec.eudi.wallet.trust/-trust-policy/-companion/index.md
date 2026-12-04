//[wallet-core](../../../../index.md)/[eu.europa.ec.eudi.wallet.trust](../../index.md)/[TrustPolicy](../index.md)/[Companion](index.md)

# Companion

[release]\
object [Companion](index.md)

## Functions

| Name | Summary |
|---|---|
| [build](build.md) | [release]<br>fun [build](build.md)(block: [TrustPolicy.Builder](../-builder/index.md).() -&gt; [Unit](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-unit/index.html)): [TrustPolicy](../index.md)<br>Creates a policy using the [Builder](../-builder/index.md) DSL. |
| [uniform](uniform.md) | [release]<br>fun [uniform](uniform.md)(action: [TrustPolicy.Action](../-action/index.md)): [TrustPolicy](../index.md)<br>Creates a policy that returns the same [action](uniform.md) for every input. |