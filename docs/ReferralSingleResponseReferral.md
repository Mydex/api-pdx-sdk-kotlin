
# ReferralSingleResponseReferral

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int** |  |  [optional] |
| **serviceIdentifier** | [**java.util.UUID**](java.util.UUID.md) | A UUIDv4 that uniquely identifies the service this referral relates to |  [optional] |
| **createdTimestamp** | **kotlin.Long** |  |  [optional] |
| **serviceId** | **kotlin.Int** |  |  [optional] |
| **type** | **kotlin.String** |  |  [optional] |
| **status** | [**inline**](#Status) |  |  [optional] |
| **memo** | **kotlin.String** |  |  [optional] |


<a id="Status"></a>
## Enum: status
| Name | Value |
| ---- | ----- |
| status | Referred, In Progress, Accepted, Rejected |



