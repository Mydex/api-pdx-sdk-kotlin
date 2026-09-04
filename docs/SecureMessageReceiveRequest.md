
# SecureMessageReceiveRequest

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **messageContent** | **kotlin.String** | Content of the message |  |
| **conversationId** | **kotlin.String** | ID of the conversation formatted like {context}-{context_id} where context is e.g. &#39;referral&#39; and context_id is the id of the specifc record in that context. |  |
| **messageFrom** | **kotlin.String** | Sender user ID |  |
| **serviceIdentifier** | [**java.util.UUID**](java.util.UUID.md) | A UUIDv4 that uniquely identifies the service this message relates to. Optional, but when present allows the SP to link the message to a specific service. |  [optional] |
| **serviceId** | **kotlin.Int** | ID of the service this message relates to. Optional. |  [optional] |



