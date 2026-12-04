//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.trust](../index.md)/[EtsiTrustConfigBuilder](index.md)/[relaxPkixRevocation](relax-pkix-revocation.md)

# relaxPkixRevocation

[release]\
fun [~~relaxPkixRevocation~~](relax-pkix-revocation.md)()

---

### Deprecated

Use pkixRevocationPolicy(PkixRevocationPolicy.Disabled) instead

#### Replace with

```kotlin
pkixRevocationPolicy(PkixRevocationPolicy.Disabled)
```
---

Disables PKIX revocation checking during certificate chain validation.

Equivalent to `pkixRevocationPolicy(PkixRevocationPolicy.Disabled)`.