//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.trust](../index.md)/[ReaderTrustConfigBuilder](index.md)/[readerAuthPolicy](reader-auth-policy.md)

# readerAuthPolicy

[release]\
fun [readerAuthPolicy](reader-auth-policy.md)(policy: ReaderAuthPolicy)

Sets the reader authentication enforcement policy.

This controls how reader authentication results affect document disclosure during proximity and DCAPI presentations.

- 
   ReaderAuthPolicy.DoNotEnforce: Reader trust is evaluated when a trust source is configured, but never blocks disclosure.
- 
   ReaderAuthPolicy.EnforceIfPresent: The request is rejected when reader auth is present but not trusted (default).
- 
   ReaderAuthPolicy.AlwaysRequire: The request is rejected unless reader auth is present and trusted.

#### Parameters

release

| | |
|---|---|
| policy | the reader authentication enforcement policy |

#### See also

| |
|---|
| ReaderAuthPolicy |