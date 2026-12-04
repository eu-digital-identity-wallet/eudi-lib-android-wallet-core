//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet](../index.md)/[EudiWalletConfig](index.md)/[useStrongBoxForKeys](use-strong-box-for-keys.md)

# useStrongBoxForKeys

[release]\
val [~~useStrongBoxForKeys~~](use-strong-box-for-keys.md): [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html)

---

### Deprecated (with error)

Returns the requested policy, not the value that applies to the keys. Use EudiWallet.keyProtectionState.useStrongBox for the value that applies to the keys, or strongBoxPolicy for the requested policy

---

Whether StrongBox was requested for the document keys. The value that applies to the keys is [EudiWallet.keyProtectionState](../-eudi-wallet/key-protection-state.md).