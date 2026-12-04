//[document-manager](../../../../index.md)/[eu.europa.ec.eudi.wallet.document](../../index.md)/[CreateDocumentSettings](../index.md)/[Companion](index.md)/[invoke](invoke.md)

# invoke

[release]\
operator fun [invoke](invoke.md)(secureAreaIdentifier: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), createKeySettings: CreateKeySettings, credentialPolicy: [CreateDocumentSettings.CredentialPolicy](../-credential-policy/index.md) = CredentialPolicy.RotatingBatch()): [CreateDocumentSettings](../index.md)

Create a new instance of [CreateDocumentSettings](../index.md) for [DocumentManagerImpl.createDocument](../../-document-manager-impl/create-document.md) that uses the org.multipaz.securearea.SecureArea.

#### Return

A new instance of [CreateDocumentSettings](../index.md)

#### Parameters

release

| | |
|---|---|
| secureAreaIdentifier | The identifier from org.multipaz.securearea.SecureArea where the document's keys should be stored |
| createKeySettings | The CreateKeySettings implementation that accompanies the provided org.multipaz.securearea.SecureArea |
| credentialPolicy | The policy determining how credentials are managed after use. Defaults to [CredentialPolicy.RotatingBatch](../-credential-policy/-rotating-batch/index.md) if not specified. The number of credentials to create is determined by the policy's [CredentialPolicy.numberOfCredentials](../-credential-policy/number-of-credentials.md). |