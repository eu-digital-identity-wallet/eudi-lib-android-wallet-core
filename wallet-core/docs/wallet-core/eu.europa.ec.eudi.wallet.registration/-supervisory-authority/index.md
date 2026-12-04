//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.registration](../index.md)/[SupervisoryAuthority](index.md)

# SupervisoryAuthority

[release]\
data class [SupervisoryAuthority](index.md)(val name: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null, val email: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null, val phone: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null, val uri: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null)

The competent supervisory authority for data protection registered for the relying party. Corresponds to the WRPRC `supervisory_authority` claim.

## Constructors

| | |
|---|---|
| [SupervisoryAuthority](-supervisory-authority.md) | [release]<br>constructor(name: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null, email: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null, phone: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null, uri: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null) |

## Properties

| Name | Summary |
|---|---|
| [email](email.md) | [release]<br>val [email](email.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)?<br>the contact email address of the supervisory authority |
| [name](name.md) | [release]<br>val [name](name.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)?<br>the name of the supervisory authority |
| [phone](phone.md) | [release]<br>val [phone](phone.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)?<br>the contact phone number of the supervisory authority |
| [uri](uri.md) | [release]<br>val [uri](uri.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)?<br>a contact URI of the supervisory authority |