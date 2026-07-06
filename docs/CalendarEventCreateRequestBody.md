
# CalendarEventCreateRequestBody

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **title** | **kotlin.String** | Title of the event |  |
| **startTimestamp** | **kotlin.Long** | Start date and time as Unix timestamp |  |
| **endTimestamp** | **kotlin.Long** | End date and time as Unix timestamp |  |
| **status** | [**inline**](#Status) | Status of the event |  |
| **description** | **kotlin.String** | Detailed description of the event |  [optional] |
| **organiser** | **kotlin.String** | Creator of the event |  [optional] |
| **attendee** | **kotlin.String** | Person attending the event |  [optional] |
| **location** | **kotlin.String** | Event location |  [optional] |
| **type** | [**inline**](#Type) | Type of event |  [optional] |


<a id="Status"></a>
## Enum: status
| Name | Value |
| ---- | ----- |
| status | INVITED, TENTATIVE, CONFIRMED, REJECTED, CANCELLED |


<a id="Type"></a>
## Enum: type
| Name | Value |
| ---- | ----- |
| type | Appointment |



