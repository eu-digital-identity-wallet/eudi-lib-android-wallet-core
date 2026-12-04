//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet](../index.md)/[EudiWalletConfig](index.md)/[zkResponsePolicy](zk-response-policy.md)

# zkResponsePolicy

[release]\
var [zkResponsePolicy](zk-response-policy.md): ZkResponsePolicy

The policy that determines behavior when ZK proof generation fails during response generation.

The available policies are:

- 
   ZkResponsePolicy.Strict: Aborts disclosure for the document when ZK proof generation fails, preventing unintended full document disclosure (default).
- 
   ZkResponsePolicy.FallbackToFullDisclosure: Falls back to sending the full document when ZK proof generation fails.

The default is ZkResponsePolicy.Strict.

#### See also

| |
|---|
| ZkResponsePolicy |