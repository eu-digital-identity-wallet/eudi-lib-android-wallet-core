//[wallet-core](../../index.md)/[eu.europa.ec.eudi.wallet.registration](index.md)/[structuredIdentifier](structured-identifier.md)

# structuredIdentifier

[release]\
fun [RegistrationCertificate](-registration-certificate/index.md).[structuredIdentifier](structured-identifier.md)(): [QualifiedIdentifier](-qualified-identifier/index.md)?

The registration certificate's identifier in structured form: each raw identifier's scheme prefix is decoded to a scheme URI (ETSI TS 119 475 Table 2) and paired with the bare value. Returns the first identifier with a recognized scheme, or null if none is recognized.

[release]\
fun [Intermediary](-intermediary/index.md).[structuredIdentifier](structured-identifier.md)(): [QualifiedIdentifier](-qualified-identifier/index.md)?

The intermediary's identifier in structured form. Its `sub` follows the same scheme-prefix convention as the relying party's own, so it is decoded the same way; null if the scheme is not recognized.