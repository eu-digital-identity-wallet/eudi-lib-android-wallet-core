//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.document](../index.md)/[KeyProtectionState](index.md)

# KeyProtectionState

[release]\
data class [KeyProtectionState](index.md)(val userAuthenticationRequired: [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html), val useStrongBox: [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html))

The protections applied to the keys created with [DocumentExtensions.getDefaultCreateKeySettings](../-document-extensions/get-default-create-key-settings.md) and [DocumentExtensions.getDefaultCreateDocumentSettings](../-document-extensions/get-default-create-document-settings.md), when no `configure` block is given.

They are determined when the wallet is built, from the [KeyProtectionPolicy](../-key-protection-policy/index.md) values and the device support. With [KeyProtectionPolicy.IfSupported](../-key-protection-policy/-if-supported/index.md), a value is `false` when the device does not support the protection.

## Constructors

| | |
|---|---|
| [KeyProtectionState](-key-protection-state.md) | [release]<br>constructor(userAuthenticationRequired: [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html), useStrongBox: [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html)) |

## Properties

| Name | Summary |
|---|---|
| [userAuthenticationRequired](user-authentication-required.md) | [release]<br>val [userAuthenticationRequired](user-authentication-required.md): [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html)<br>whether the keys require user authentication |
| [useStrongBox](use-strong-box.md) | [release]<br>val [useStrongBox](use-strong-box.md): [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html)<br>whether the keys are created in StrongBox |