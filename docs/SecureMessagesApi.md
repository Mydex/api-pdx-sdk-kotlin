# SecureMessagesApi

All URIs are relative to *https://api.mydex.org*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**getSecureMessageConversation**](SecureMessagesApi.md#getSecureMessageConversation) | **GET** /secure-messages/conversation | Retrieve all secure messages for a given conversation. |
| [**postSecureMessageReceive**](SecureMessagesApi.md#postSecureMessageReceive) | **POST** /secure-messages/receive | Supports sending a message to the member&#39;s PDS. |
| [**postSecureMessageSend**](SecureMessagesApi.md#postSecureMessageSend) | **POST** /secure-messages/send | Supports sending a message from the member&#39;s PDS. |


<a id="getSecureMessageConversation"></a>
# **getSecureMessageConversation**
> SecureMessageConversationResponse getSecureMessageConversation(connectionToken, uid, conId, conversationId)

Retrieve all secure messages for a given conversation.

Returns a list of secure messages that form part of a conversation.

### Example
```kotlin
// Import classes:
//import org.mydex.api.pdx.sdk.infrastructure.*
//import org.mydex.api.pdx.sdk.models.*

val apiInstance = SecureMessagesApi()
val connectionToken : kotlin.String = abc123xyz456 // kotlin.String | Member's Connection Key
val uid : kotlin.String = 1234 // kotlin.String | The unique ID of a mydex member
val conId : kotlin.String = 1234-67890 // kotlin.String | The connection_id is a shared id between a connection and a member. It is a hyphenated combination of the member UID and the Dedicated Connection NID.
val conversationId : kotlin.String = referral-123 // kotlin.String | The specific ID of the conversation that groups messages together
try {
    val result : SecureMessageConversationResponse = apiInstance.getSecureMessageConversation(connectionToken, uid, conId, conversationId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SecureMessagesApi#getSecureMessageConversation")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SecureMessagesApi#getSecureMessageConversation")
    e.printStackTrace()
}
```

### Parameters
| **connectionToken** | **kotlin.String**| Member&#39;s Connection Key | |
| **uid** | **kotlin.String**| The unique ID of a mydex member | |
| **conId** | **kotlin.String**| The connection_id is a shared id between a connection and a member. It is a hyphenated combination of the member UID and the Dedicated Connection NID. | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **conversationId** | **kotlin.String**| The specific ID of the conversation that groups messages together | |

### Return type

[**SecureMessageConversationResponse**](SecureMessageConversationResponse.md)

### Authorization


Configure oauth2 statically:
```kotlin
ApiClient.accessToken = ""
```
Configure oauth2 dynamically:
```kotlin
apiInstance.accessTokenProvider = { "" }
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="postSecureMessageReceive"></a>
# **postSecureMessageReceive**
> CreateResponse postSecureMessageReceive(connectionToken, uid, conId, secureMessageReceiveRequest)

Supports sending a message to the member&#39;s PDS.

Creates a new received message in the member&#39;s PDS.

### Example
```kotlin
// Import classes:
//import org.mydex.api.pdx.sdk.infrastructure.*
//import org.mydex.api.pdx.sdk.models.*

val apiInstance = SecureMessagesApi()
val connectionToken : kotlin.String = abc123xyz456 // kotlin.String | Member's Connection Key
val uid : kotlin.String = 1234 // kotlin.String | The unique ID of a mydex member
val conId : kotlin.String = 1234-67890 // kotlin.String | The connection_id is a shared id between a connection and a member. It is a hyphenated combination of the member UID and the Dedicated Connection NID.
val secureMessageReceiveRequest : SecureMessageReceiveRequest =  // SecureMessageReceiveRequest | 
try {
    val result : CreateResponse = apiInstance.postSecureMessageReceive(connectionToken, uid, conId, secureMessageReceiveRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SecureMessagesApi#postSecureMessageReceive")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SecureMessagesApi#postSecureMessageReceive")
    e.printStackTrace()
}
```

### Parameters
| **connectionToken** | **kotlin.String**| Member&#39;s Connection Key | |
| **uid** | **kotlin.String**| The unique ID of a mydex member | |
| **conId** | **kotlin.String**| The connection_id is a shared id between a connection and a member. It is a hyphenated combination of the member UID and the Dedicated Connection NID. | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **secureMessageReceiveRequest** | [**SecureMessageReceiveRequest**](SecureMessageReceiveRequest.md)|  | [optional] |

### Return type

[**CreateResponse**](CreateResponse.md)

### Authorization


Configure oauth2 statically:
```kotlin
ApiClient.accessToken = ""
```
Configure oauth2 dynamically:
```kotlin
apiInstance.accessTokenProvider = { "" }
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a id="postSecureMessageSend"></a>
# **postSecureMessageSend**
> CreateResponse postSecureMessageSend(connectionToken, uid, conId, secureMessageSendRequest)

Supports sending a message from the member&#39;s PDS.

Creates a new sent message in the member&#39;s PDS.

### Example
```kotlin
// Import classes:
//import org.mydex.api.pdx.sdk.infrastructure.*
//import org.mydex.api.pdx.sdk.models.*

val apiInstance = SecureMessagesApi()
val connectionToken : kotlin.String = abc123xyz456 // kotlin.String | Member's Connection Key
val uid : kotlin.String = 1234 // kotlin.String | The unique ID of a mydex member
val conId : kotlin.String = 1234-67890 // kotlin.String | The connection_id is a shared id between a connection and a member. It is a hyphenated combination of the member UID and the Dedicated Connection NID.
val secureMessageSendRequest : SecureMessageSendRequest =  // SecureMessageSendRequest | 
try {
    val result : CreateResponse = apiInstance.postSecureMessageSend(connectionToken, uid, conId, secureMessageSendRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SecureMessagesApi#postSecureMessageSend")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SecureMessagesApi#postSecureMessageSend")
    e.printStackTrace()
}
```

### Parameters
| **connectionToken** | **kotlin.String**| Member&#39;s Connection Key | |
| **uid** | **kotlin.String**| The unique ID of a mydex member | |
| **conId** | **kotlin.String**| The connection_id is a shared id between a connection and a member. It is a hyphenated combination of the member UID and the Dedicated Connection NID. | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **secureMessageSendRequest** | [**SecureMessageSendRequest**](SecureMessageSendRequest.md)|  | [optional] |

### Return type

[**CreateResponse**](CreateResponse.md)

### Authorization


Configure oauth2 statically:
```kotlin
ApiClient.accessToken = ""
```
Configure oauth2 dynamically:
```kotlin
apiInstance.accessTokenProvider = { "" }
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

