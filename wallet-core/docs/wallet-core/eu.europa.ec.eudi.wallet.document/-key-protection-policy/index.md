//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.document](../index.md)/[KeyProtectionPolicy](index.md)

# KeyProtectionPolicy

[release]\
enum [KeyProtectionPolicy](index.md) : [Enum](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-enum/index.html)&lt;[KeyProtectionPolicy](index.md)&gt; 

Whether a protection (user authentication or StrongBox) is applied to the keys created with [DocumentExtensions.getDefaultCreateKeySettings](../-document-extensions/get-default-create-key-settings.md) and [DocumentExtensions.getDefaultCreateDocumentSettings](../-document-extensions/get-default-create-document-settings.md).

The device support is checked when the wallet is built.

## Entries

| | |
|---|---|
| [Required](-required/index.md) | [release]<br>[Required](-required/index.md)<br>The protection is applied. Building the wallet fails with [KeyProtectionUnsupportedException](../-key-protection-unsupported-exception/index.md) if the device does not support it. |
| [IfSupported](-if-supported/index.md) | [release]<br>[IfSupported](-if-supported/index.md)<br>The protection is applied if the device supports it; otherwise the keys are created without it. The device support is checked when the wallet is built, so a screen lock set up later applies after the wallet is built again. |
| [Disabled](-disabled/index.md) | [release]<br>[Disabled](-disabled/index.md)<br>The protection is not applied. |

## Properties

| Name | Summary |
|---|---|
| [entries](entries.md) | [release]<br>val [entries](entries.md): [EnumEntries](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.enums/-enum-entries/index.html)&lt;[KeyProtectionPolicy](index.md)&gt;<br>Returns a representation of an immutable list of all enum entries, in the order they're declared. |
| [name](../../eu.europa.ec.eudi.wallet.trust/-trust-policy/-action/-i-n-f-o-r-m/index.md#-372974862%2FProperties%2F-946843593) | [release]<br>val [name](../../eu.europa.ec.eudi.wallet.trust/-trust-policy/-action/-i-n-f-o-r-m/index.md#-372974862%2FProperties%2F-946843593): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html) |
| [ordinal](../../eu.europa.ec.eudi.wallet.trust/-trust-policy/-action/-i-n-f-o-r-m/index.md#-739389684%2FProperties%2F-946843593) | [release]<br>val [ordinal](../../eu.europa.ec.eudi.wallet.trust/-trust-policy/-action/-i-n-f-o-r-m/index.md#-739389684%2FProperties%2F-946843593): [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html) |

## Functions

| Name | Summary |
|---|---|
| [valueOf](value-of.md) | [release]<br>fun [valueOf](value-of.md)(value: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)): [KeyProtectionPolicy](index.md)<br>Returns the enum constant of this type with the specified name. The string must match exactly an identifier used to declare an enum constant in this type. (Extraneous whitespace characters are not permitted.) |
| [values](values.md) | [release]<br>fun [values](values.md)(): [Array](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-array/index.html)&lt;[KeyProtectionPolicy](index.md)&gt;<br>Returns an array containing the constants of this enum type, in the order they're declared. |