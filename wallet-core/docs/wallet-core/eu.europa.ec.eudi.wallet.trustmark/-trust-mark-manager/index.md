//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.trustmark](../index.md)/[TrustMarkManager](index.md)

# TrustMarkManager

[release]\
fun interface [TrustMarkManager](index.md)

Manager for EUDI Wallet Trust Mark operations.

Provides access to Trust Mark information and resources as defined in EC TS01 v1.2 (2026-06) — Specification of EUDI Wallet Trust Mark.

The manager supports two configuration modes matching the specification's delivery mechanisms:

- 
   **Static (pre-distribution)**: Trust Mark information compiled into the app at build time via [TrustMarkSource.Static](../-trust-mark-source/-static/index.md).
- 
   **Dynamic (on-demand)**: Trust Mark information fetched at runtime from a Wallet Provider backend via [TrustMarkSource.Dynamic](../-trust-mark-source/-dynamic/index.md).

## Types

| Name | Summary |
|---|---|
| [Companion](-companion/index.md) | [release]<br>object [Companion](-companion/index.md) |

## Functions

| Name | Summary |
|---|---|
| [getTrustMark](get-trust-mark.md) | [release]<br>abstract suspend fun [getTrustMark](get-trust-mark.md)(): [Result](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-result/index.html)&lt;[TrustMark](../-trust-mark/index.md)&gt;<br>Retrieves the complete [TrustMark](../-trust-mark/index.md) for this wallet solution. |