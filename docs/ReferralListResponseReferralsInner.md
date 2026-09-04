
# ReferralListResponseReferralsInner

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int** |  |  [optional] |
| **serviceIdentifier** | [**java.util.UUID**](java.util.UUID.md) | A UUIDv4 that uniquely identifies the service this referral relates to |  [optional] |
| **createdTimestamp** | **kotlin.Long** |  |  [optional] |
| **serviceId** | **kotlin.Int** |  |  [optional] |
| **serviceName** | **kotlin.String** |  |  [optional] |
| **serviceDescription** | **kotlin.String** |  |  [optional] |
| **serviceContactNumber** | **kotlin.String** |  |  [optional] |
| **serviceEmail** | **kotlin.String** |  |  [optional] |
| **serviceUrl** | **kotlin.String** |  |  [optional] |
| **type** | **kotlin.String** |  |  [optional] |
| **status** | [**inline**](#Status) |  |  [optional] |


<a id="Status"></a>
## Enum: status
| Name | Value |
| ---- | ----- |
| status | Referred, In Progress, Accepted, Rejected |



