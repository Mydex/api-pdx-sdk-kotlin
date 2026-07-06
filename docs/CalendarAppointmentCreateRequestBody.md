
# CalendarAppointmentCreateRequestBody

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **title** | **kotlin.String** | Title of the event |  |
| **startTimestamp** | **kotlin.Long** | Start date and time as Unix timestamp |  |
| **endTimestamp** | **kotlin.Long** | End date and time as Unix timestamp |  |
| **status** | [**inline**](#Status) | Status of the event |  |
| **context** | [**inline**](#Context) | The context the appointment belongs to e.g. a referral |  |
| **contextId** | **kotlin.Int** | The id of the specific context record that this appointment relates to e.g. the referral id |  |
| **description** | **kotlin.String** | Detailed description of the event |  [optional] |
| **organiser** | **kotlin.String** | Creator of the event |  [optional] |
| **attendee** | **kotlin.String** | Person attending the event |  [optional] |
| **location** | **kotlin.String** | Event location |  [optional] |


<a id="Status"></a>
## Enum: status
| Name | Value |
| ---- | ----- |
| status | INVITED, TENTATIVE, CONFIRMED, REJECTED, CANCELLED |


<a id="Context"></a>
## Enum: context
| Name | Value |
| ---- | ----- |
| context | referral |



