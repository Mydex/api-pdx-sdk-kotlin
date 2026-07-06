
# CalendarEventUpdateRequestBody

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int** | ID of the calendar-event to be updated |  |
| **title** | **kotlin.String** | Title of the event |  [optional] |
| **description** | **kotlin.String** | Detailed description of the event |  [optional] |
| **startTimestamp** | **kotlin.Long** | Start date and time as Unix timestamp |  [optional] |
| **endTimestamp** | **kotlin.Long** | End date and time as Unix timestamp |  [optional] |
| **status** | [**inline**](#Status) | Status of the event |  [optional] |
| **organiser** | **kotlin.String** | Creator of the event |  [optional] |
| **attendee** | **kotlin.String** | Person attending the event |  [optional] |
| **location** | **kotlin.String** | Event location |  [optional] |


<a id="Status"></a>
## Enum: status
| Name | Value |
| ---- | ----- |
| status | INVITED, TENTATIVE, CONFIRMED, REJECTED, CANCELLED |



