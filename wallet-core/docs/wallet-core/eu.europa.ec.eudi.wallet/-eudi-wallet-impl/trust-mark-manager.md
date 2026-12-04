//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet](../index.md)/[EudiWalletImpl](index.md)/[trustMarkManager](trust-mark-manager.md)

# trustMarkManager

[release]\
open override val [trustMarkManager](trust-mark-manager.md): [TrustMarkManager](../../eu.europa.ec.eudi.wallet.trustmark/-trust-mark-manager/index.md)?

The Trust Mark manager, if trust mark data was configured at wallet creation.

Provides access to the EUDI Wallet Trust Mark information and resources as defined in EC TS01 v1.2 (2026-06). Supports both [TrustMarkSource.Static](../../eu.europa.ec.eudi.wallet.trustmark/-trust-mark-source/-static/index.md) and [TrustMarkSource.Dynamic](../../eu.europa.ec.eudi.wallet.trustmark/-trust-mark-source/-dynamic/index.md) configuration. Returns `null` when no [TrustMarkSource](../../eu.europa.ec.eudi.wallet.trustmark/-trust-mark-source/index.md) was supplied (e.g. for pre-certification wallets).