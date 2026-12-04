//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.dcapi.registration](../index.md)/[DCAPIRegistration](index.md)

# DCAPIRegistration

interface [DCAPIRegistration](index.md)

Registers and unregisters the wallet's documents with the Digital Credential API (DCAPI).

Provide a custom implementation to control how the wallet's documents are exposed to verifiers; otherwise [DefaultDCAPIRegistration](../-default-d-c-a-p-i-registration/index.md) is used.

#### Inheritors

| |
|---|
| [DefaultDCAPIRegistration](../-default-d-c-a-p-i-registration/index.md) |

## Functions

| Name | Summary |
|---|---|
| [registerCredentials](register-credentials.md) | [release]<br>abstract suspend fun [registerCredentials](register-credentials.md)()<br>Registers the wallet's currently issued documents with the system registry. |
| [unregisterCredentials](unregister-credentials.md) | [release]<br>abstract suspend fun [unregisterCredentials](unregister-credentials.md)()<br>Removes all of the wallet's documents from the system registry. |