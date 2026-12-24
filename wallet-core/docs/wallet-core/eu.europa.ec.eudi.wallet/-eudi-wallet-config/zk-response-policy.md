//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet](../index.md)/[EudiWalletConfig](index.md)/[zkResponsePolicy](zk-response-policy.md)

# zkResponsePolicy

[release]\
var [zkResponsePolicy](zk-response-policy.md): ZkResponsePolicy

The policy that determines behavior when ZK proof generation fails during response generation.

The available policies are:

- 
   ZkResponsePolicy.Strict: Fails response generation when ZK proof generation fails, so no document is disclosed (default).
- 
   ZkResponsePolicy.FallbackToFullDisclosure: Falls back to sending the full document when ZK proof generation fails. Not applied when the DocRequest sets `zkRequired`.

The default is ZkResponsePolicy.Strict.

#### See also

| |
|---|
| ZkResponsePolicy |