//[wallet-core](../../../../index.md)/[eu.europa.ec.eudi.wallet.dcapi](../../index.md)/[DCAPIConfig](../index.md)/[Builder](index.md)/[withRegisteredData](with-registered-data.md)

# withRegisteredData

[release]\
fun [withRegisteredData](with-registered-data.md)(registeredData: [DCAPIRegisteredData](../../-d-c-a-p-i-registered-data/index.md)): [DCAPIConfig.Builder](index.md)

Sets the data of each document that is registered with Android Credential Manager. An app that provides its own [DCAPIRegistration](../../../eu.europa.ec.eudi.wallet.dcapi.registration/-d-c-a-p-i-registration/index.md) must also pass this value to each [DefaultDCAPIRegistration](../../../eu.europa.ec.eudi.wallet.dcapi.registration/-default-d-c-a-p-i-registration/index.md) it creates. An existing registration changes when a document is stored or deleted, or when the app calls [registerCredentials](../../../eu.europa.ec.eudi.wallet.dcapi.registration/-d-c-a-p-i-registration/register-credentials.md).

#### Parameters

release

| | |
|---|---|
| registeredData | the data to register, [DCAPIRegisteredData.TYPES_AND_ATTRIBUTES](../../-d-c-a-p-i-registered-data/-t-y-p-e-s_-a-n-d_-a-t-t-r-i-b-u-t-e-s/index.md) by default |