//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.registration.relyingparty](../index.md)/[RequestedAttestation](index.md)

# RequestedAttestation

[release]\
data class [RequestedAttestation](index.md)(val format: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), val meta: [CredentialMeta](../../eu.europa.ec.eudi.wallet.registration/-credential-meta/index.md)? = null, val claimPaths: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[ClaimPathElement](../../eu.europa.ec.eudi.wallet.registration/-claim-path-element/index.md)&gt;&gt; = emptyList())

An attestation together with the claims a relying party requests from it in a presentation request, checked against the registered scope by a [WrpRegistrationEvaluator](../-wrp-registration-evaluator/index.md).

## Constructors

| | |
|---|---|
| [RequestedAttestation](-requested-attestation.md) | [release]<br>constructor(format: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), meta: [CredentialMeta](../../eu.europa.ec.eudi.wallet.registration/-credential-meta/index.md)? = null, claimPaths: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[ClaimPathElement](../../eu.europa.ec.eudi.wallet.registration/-claim-path-element/index.md)&gt;&gt; = emptyList()) |

## Properties

| Name | Summary |
|---|---|
| [claimPaths](claim-paths.md) | [release]<br>val [claimPaths](claim-paths.md): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[ClaimPathElement](../../eu.europa.ec.eudi.wallet.registration/-claim-path-element/index.md)&gt;&gt;<br>the paths of the requested claims, one list of [ClaimPathElement](../../eu.europa.ec.eudi.wallet.registration/-claim-path-element/index.md) per claim |
| [format](format.md) | [release]<br>val [format](format.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)<br>the requested attestation format, for example `dc+sd-jwt` or `mso_mdoc` |
| [meta](meta.md) | [release]<br>val [meta](meta.md): [CredentialMeta](../../eu.europa.ec.eudi.wallet.registration/-credential-meta/index.md)?<br>the properties that identify the requested attestation type |