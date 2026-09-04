
# TimelineItemReferral

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **featureBlock** | **kotlin.String** | Type of feature block this timeline item belongs to |  [optional] |
| **featureBlockId** | **kotlin.Int** | ID of the feature block record i.e. the referral id |  [optional] |
| **serviceIdentifier** | [**java.util.UUID**](java.util.UUID.md) | A UUIDv4 that uniquely identifies the service this referral relates to |  [optional] |
| **instance** | **kotlin.String** |  |  [optional] |
| **source** | **kotlin.String** | The context within which this record was created i.e. the specific connection |  [optional] |
| **createdTimestamp** | **kotlin.Long** |  |  [optional] |
| **updatedTimestamp** | **kotlin.Long** |  |  [optional] |
| **serviceId** | **kotlin.Int** | The id of the service that the referral relates to |  [optional] |
| **serviceName** | **kotlin.String** |  |  [optional] |
| **serviceDescription** | **kotlin.String** |  |  [optional] |
| **serviceUrl** | **kotlin.String** |  |  [optional] |
| **serviceEmail** | **kotlin.String** |  |  [optional] |
| **contactName** | **kotlin.String** |  |  [optional] |
| **contactTitle** | **kotlin.String** |  |  [optional] |
| **contactNumber** | **kotlin.String** |  |  [optional] |
| **referrerName** | **kotlin.String** |  |  [optional] |
| **status** | [**inline**](#Status) |  |  [optional] |
| **externalId** | **kotlin.String** |  |  [optional] |
| **startTime** | **kotlin.Long** |  |  [optional] |
| **endTime** | **kotlin.Long** |  |  [optional] |
| **isProcessed** | **kotlin.Boolean** |  |  [optional] |
| **completeTime** | **kotlin.Int** |  |  [optional] |
| **memo** | **kotlin.String** |  |  [optional] |
| **duration** | **kotlin.String** |  |  [optional] |
| **referreeBackground** | **kotlin.String** |  |  [optional] |
| **referreeRequirements** | **kotlin.String** |  |  [optional] |
| **referreeAvailability** | [**kotlin.Any**](.md) | Availability of the referree in AM/PM slots |  [optional] |
| **type** | **kotlin.String** |  |  [optional] |
| **startTimestamp** | **kotlin.String** |  |  [optional] |


<a id="Status"></a>
## Enum: status
| Name | Value |
| ---- | ----- |
| status | Referred, In Progress, Accepted, Rejected |



