//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transfer.openId4vp.dcql](../index.md)/[ProcessedDcqlRequest](index.md)/[presentmentSelections](presentment-selections.md)

# presentmentSelections

[release]\
open override val [presentmentSelections](presentment-selections.md): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;PresentmentSelection&gt;

The choices the user can pick from. For a query with `multiple = false` (the default), each candidate credential becomes its own choice; for `multiple = true`, all candidates of the query are grouped into one choice. The flag of a match's query is `credentialQuery.multiple` of its PresentmentCredentialMatchSourceOpenID4VP.