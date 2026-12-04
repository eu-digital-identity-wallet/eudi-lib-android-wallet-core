//[wallet-core](../../../../index.md)/[eu.europa.ec.eudi.wallet.issue.openid4vci](../../index.md)/[OpenId4VciManager](../index.md)/[Companion](index.md)/[invoke](invoke.md)

# invoke

[release]\
operator fun [invoke](invoke.md)(context: [Context](https://developer.android.com/reference/kotlin/android/content/Context.html), block: [OpenId4VciManager.Builder](../-builder/index.md).() -&gt; [Unit](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-unit/index.html)): [OpenId4VciManager](../index.md)

Create an instance of [OpenId4VciManager](../index.md)

The manager does not use signed issuer metadata, does not verify the issuer against trusted lists, and does not validate the issuer's registration certificate (see [Builder](../-builder/index.md)).