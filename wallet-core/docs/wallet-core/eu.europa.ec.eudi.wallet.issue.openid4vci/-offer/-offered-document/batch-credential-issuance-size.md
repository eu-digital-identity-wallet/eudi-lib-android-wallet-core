//[wallet-core](../../../../index.md)/[eu.europa.ec.eudi.wallet.issue.openid4vci](../../index.md)/[Offer](../index.md)/[OfferedDocument](index.md)/[batchCredentialIssuanceSize](batch-credential-issuance-size.md)

# batchCredentialIssuanceSize

[release]\
val [batchCredentialIssuanceSize](batch-credential-issuance-size.md): [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html)

Returns the effective batch credential issuance size.

Per ETSI TS 119 472-3: when `credential_reuse_policy` is present, the `batch_credential_issuance` metadata property MUST be ignored and the batch size is determined by the reuse policy instead.

If no reuse policy is present, falls back to the issuer's `batch_credential_issuance` metadata, or 1 if not supported.