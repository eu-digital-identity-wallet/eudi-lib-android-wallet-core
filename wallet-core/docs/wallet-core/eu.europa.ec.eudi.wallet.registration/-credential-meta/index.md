//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.registration](../index.md)/[CredentialMeta](index.md)

# CredentialMeta

[release]\
data class [CredentialMeta](index.md)(val vctValues: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)&gt;? = null, val doctypeValue: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null)

Properties that identify an attestation type within a [RegisteredCredential](../-registered-credential/index.md) or a [ProvidedAttestation](../-provided-attestation/index.md). Corresponds to the WRPRC `meta` object.

## Constructors

| | |
|---|---|
| [CredentialMeta](-credential-meta.md) | [release]<br>constructor(vctValues: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)&gt;? = null, doctypeValue: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null) |

## Properties

| Name | Summary |
|---|---|
| [doctypeValue](doctype-value.md) | [release]<br>val [doctypeValue](doctype-value.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)?<br>the document type, for the `mso_mdoc` format |
| [vctValues](vct-values.md) | [release]<br>val [vctValues](vct-values.md): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)&gt;?<br>the accepted verifiable credential types, for the `dc+sd-jwt` format |