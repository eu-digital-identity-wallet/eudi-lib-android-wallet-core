//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet](../index.md)/[EudiWalletConfig](index.md)/[userAuthenticationRequired](user-authentication-required.md)

# userAuthenticationRequired

[release]\
val [~~userAuthenticationRequired~~](user-authentication-required.md): [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html)

---

### Deprecated (with error)

Returns the requested policy, not the value that applies to the keys. Use EudiWallet.keyProtectionState.userAuthenticationRequired for the value that applies to the keys, or userAuthenticationPolicy for the requested policy

---

Whether user authentication was requested for the document keys. The value that applies to the keys is [EudiWallet.keyProtectionState](../-eudi-wallet/key-protection-state.md).