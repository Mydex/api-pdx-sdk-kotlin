
# SecureMessage

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **id** | **kotlin.String** | Message ID |  [optional] |
| **conversationId** | **kotlin.String** | Conversation identifier |  [optional] |
| **messageTo** | **kotlin.String** | Recipient of the message (present on sent messages) |  [optional] |
| **messageFrom** | **kotlin.String** | Sender of the message (present on received messages) |  [optional] |
| **timeSent** | **kotlin.String** | Timestamp when message was sent |  [optional] |
| **timeReceived** | **kotlin.String** | Timestamp when message was received |  [optional] |
| **messageContent** | **kotlin.String** | Content of the message |  [optional] |
| **status** | [**inline**](#Status) | Message status |  [optional] |


<a id="Status"></a>
## Enum: status
| Name | Value |
| ---- | ----- |
| status | sent, received |



