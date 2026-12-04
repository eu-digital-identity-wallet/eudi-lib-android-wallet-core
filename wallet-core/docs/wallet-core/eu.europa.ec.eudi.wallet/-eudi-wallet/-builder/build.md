//[wallet-core](../../../../index.md)/[eu.europa.ec.eudi.wallet](../../index.md)/[EudiWallet](../index.md)/[Builder](index.md)/[build](build.md)

# build

[release]\
fun [build](build.md)(): [EudiWallet](../index.md)

Build the [EudiWallet](../index.md) instance

The [EudiWallet](../index.md) instance will be created based on the configuration provided in the [Builder](index.md) class.

The [EudiWallet](../index.md) instance will be created with the following default implementations if not set:

- 
   AndroidStorage for storing/retrieving documents
- 
   AndroidKeystoreSecureArea for managing documents' keys
- 
   DocumentManagerImpl for managing documents
- 
   [PresentationManagerImpl](../../../eu.europa.ec.eudi.wallet.presentation/-presentation-manager-impl/index.md) for both proximity and remote presentation
- 
   [OpenId4VpManager](../../../eu.europa.ec.eudi.wallet.transfer.openId4vp/-open-id4-vp-manager/index.md) for remote presentation
- 
   eu.europa.ec.eudi.iso18013.transfer.TransferManagerImpl for proximity presentation
- 
   [eu.europa.ec.eudi.wallet.statium.DocumentStatusResolverImpl](../../../eu.europa.ec.eudi.wallet.statium/-document-status-resolver-impl/index.md) for resolving the status of documents

**Note**: The [EudiWalletConfig.documentsStoragePath](../../-eudi-wallet-config/documents-storage-path.md) is not set, the default storage path will be used which is the application's no backup files directory.

**Note**: With [KeyProtectionPolicy.Required](../../../eu.europa.ec.eudi.wallet.document/-key-protection-policy/-required/index.md) in [EudiWalletConfig.configureDocumentKeyCreation](../../-eudi-wallet-config/configure-document-key-creation.md), building fails with [KeyProtectionUnsupportedException](../../../eu.europa.ec.eudi.wallet.document/-key-protection-unsupported-exception/index.md) if the device is not secured with a PIN, pattern or password (user authentication) or does not support StrongBox. With [KeyProtectionPolicy.IfSupported](../../../eu.europa.ec.eudi.wallet.document/-key-protection-policy/-if-supported/index.md), the keys are created without the protection that the device does not support. The protections that apply are in [EudiWallet.keyProtectionState](../key-protection-state.md); the configuration is not changed.

#### Return

[EudiWallet](../index.md)