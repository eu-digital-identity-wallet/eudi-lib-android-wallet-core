//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transfer.openId4vp.dcql](../index.md)/[ProcessedDcqlRequest](index.md)/[presentmentSelections](presentment-selections.md)

# presentmentSelections

[release]\
open override val [presentmentSelections](presentment-selections.md): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;CredentialSelection&gt;

The options the user can choose from. For a query with `multiple = false` (the default), each candidate credential becomes its own option; for `multiple = true`, all candidates of the query are grouped into one option. Falls back to the default behaviour when no per-query flags were supplied.