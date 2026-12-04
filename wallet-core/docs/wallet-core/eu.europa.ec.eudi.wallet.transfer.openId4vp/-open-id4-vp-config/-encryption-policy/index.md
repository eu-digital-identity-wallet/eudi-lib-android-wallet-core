//[wallet-core](../../../../index.md)/[eu.europa.ec.eudi.wallet.transfer.openId4vp](../../index.md)/[OpenId4VpConfig](../index.md)/[EncryptionPolicy](index.md)

# EncryptionPolicy

[release]\
fun interface [EncryptionPolicy](index.md)

Policy enforcing constraints on the `response_mode` of an incoming request.

## Types

| Name | Summary |
|---|---|
| [Companion](-companion/index.md) | [release]<br>object [Companion](-companion/index.md) |

## Functions

| Name | Summary |
|---|---|
| [enforce](enforce.md) | [release]<br>abstract fun [enforce](enforce.md)(responseMode: ResponseMode)<br>Enforces the policy on [responseMode](enforce.md). Throws when the mode is not accepted. |