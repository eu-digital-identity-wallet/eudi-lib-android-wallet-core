# ZERO KNOWLEDGE PROOF (ZKP)

The **EUDI Wallet Core** library includes support for ZKP (Zero Knowledge Proof), as an optional feature
that can be enabled in your application.

ZKP is used only for ISO/IEC 18013-5 requests: proximity presentation, and the Digital Credentials API
with the `org-iso-mdoc` protocol. ZKP requests and responses are defined in the draft second edition of
ISO/IEC 18013-5.

## Enabling the ZKP

To enable ZKP, configure the `EudiWallet` with a `ZkSystemRepository`, which is responsible for providing the ZK systems 
and circuits needed for proof generation.

### Provide your own `ZkSystemRepository`

If you already have your own repository implementation, you can provide it directly:

```kotlin
val zkpRepository: ZkSystemRepository = MyZkSystemRepository()

val config = EudiWalletConfig()
    .configureZkp(
        zkSystemRepository = zkpRepository
    )
    // ... Rest of your configurations

val eudiWallet = EudiWallet(context, config)
```

### Use the default Longfellow ZKP repository

The library provides a default `ZkSystemRepository` implementation based on the 
**Longfellow ZK** system, preloaded with the required circuits shipped in the library assets.

The Longfellow ZK prover comes with the multipaz library (`org.multipaz:multipaz-longfellow`). It is
based on [longfellow-zk](https://github.com/longfellow-zk/longfellow-zk), and its ZK system name is
`longfellow-libzk-v1`.

The bundled circuits support 1 to 4 data elements.

> **Circuit version note:** The default circuits bundled with this library
> are Longfellow **v7**, which support `IssuerSignedItem` CBOR maps in any
> key ordering. Older v6 circuits assume canonical key ordering
> and will fail proof generation for credentials whose issuer emits keys in
> a different order.

```kotlin

val longfellowZKSystemRepository: ZkSystemRepository =
    LongfellowZkSystemRepository(
        circuits = LongfellowCircuits.get(context)
    ).build()

val config = EudiWalletConfig()
    .configureZkp(
        zkSystemRepository = longfellowZKSystemRepository
    )
    // ... Rest of your configurations

val eudiWallet = EudiWallet(context, config)
```

### Use Longfellow with custom circuits

If you want to provide your own circuits, you can build the Longfellow repository from externally as follows:

```kotlin
val customCircuits: List<Circuit> = listOf(
    Circuit(filename = "<version>_<numAttributes>_<blockEncHash>_<blockEncSig>_<circuitHash>", bytes = ByteString(myCircuitBytes1)),
    Circuit(filename = "<version>_<numAttributes>_<blockEncHash>_<blockEncSig>_<circuitHash>", bytes = ByteString(myCircuitBytes2))
    // ...
)

val zkpRepository: ZkSystemRepository =
    LongfellowZkSystemRepository(customCircuits).build()

val config = EudiWalletConfig()
    .configureZkp(
        zkSystemRepository = zkpRepository
    )
    // ... Rest of your configurations

val eudiWallet = EudiWallet(context, config)
```

> **Important:** If you provide your own circuits, make sure they are `longfellow-libzk-v1` circuits.
> Incompatible circuits may fail to load or generate a proof.
>
> The circuit parameters are read from the filename, which must have the form
> `<version>_<numAttributes>_<blockEncHash>_<blockEncSig>_<circuitHash>`, for example
> `7_1_4151_4096_8d079211715200ff06c5109639245502bfe94aa869908d31176aae4016182121`.
> A circuit whose filename does not have this form is skipped, and only a warning is logged.

## When a proof is generated

For each requested document, the library generates a ZKP only when:

- a `ZkSystemRepository` is configured;
- the `DocRequest` contains a `ZkRequest`;
- a circuit matches one of the requested `ZkSystemSpec` entries and the number of disclosed data
  elements.

### When the verifier requires a proof

When the `ZkRequest` of a `DocRequest` has `zkRequired` set to true, only a ZKP response satisfies
the request. Then:

- A document is offered for that `DocRequest` only when a circuit matches one of the requested
  `ZkSystemSpec` entries and the number of the document's matching data elements. Without a
  `ZkSystemRepository`, no document is offered for it. The other `DocRequest`s of the same request
  are answered as usual.
- The document is never returned as a regular `Document`. When no circuit matches the disclosed data
  elements or when proof generation fails, response generation fails with `ResponseResult.Failure`,
  whatever the response policy.

## Response policy

When proof generation fails, the `ZkResponsePolicy` decides the result, unless the request requires
a proof (see [When the verifier requires a proof](#when-the-verifier-requires-a-proof)):

| Policy | Result |
|---|---|
| `ZkResponsePolicy.Strict` (default) | Response generation fails with `ResponseResult.Failure`. No response is generated, also for the other requested documents. |
| `ZkResponsePolicy.FallbackToFullDisclosure` | The document is returned as a regular `Document` with the disclosed data elements, without a proof. |

```kotlin
val config = EudiWalletConfig()
    .configureZkp(
        zkSystemRepository = zkpRepository,
        zkResponsePolicy = ZkResponsePolicy.FallbackToFullDisclosure
    )
```

## Known limitations

### Longfellow circuit constraints

With the bundled v7 circuits, proof generation fails when any of these does not hold:

- All disclosed data elements are in one namespace.
- Namespace: **max 64 bytes**.
- `elementIdentifier`: **max 30 bytes** (32 bytes including its CBOR header).
- `elementValue` CBOR: **max 64 bytes**.
- Total encoded `IssuerSignedItem`: **max 119 bytes**.
- MSO: **max 2533 bytes**.
- The protected headers of `issuerAuth` and of the `deviceSignature` contain only `alg`, set to ES256.
- The MSO `deviceKey` is a P-256 key, and `deviceKeyInfo` has no `keyAuthorizations` or `keyInfo`.
- The issuer certificate has a P-256 key.

### Transport limitations

- When using proximity transfer over BLE in Central/Client mode, the transfer
  may remain incomplete.
