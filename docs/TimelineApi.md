# TimelineApi

All URIs are relative to *https://api.mydex.org*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**getTimeline**](TimelineApi.md#getTimeline) | **GET** /timeline | Retrieve list of timeline items. |
| [**getTimelineItem**](TimelineApi.md#getTimelineItem) | **GET** /timeline/single-item | Retrieve a single timeline item. |


<a id="getTimeline"></a>
# **getTimeline**
> TimelineResponse getTimeline(connectionToken, uid, conId)

Retrieve list of timeline items.

Returns a list of timeline items which includes: referrals, calendar events and secure messages.

### Example
```kotlin
// Import classes:
//import org.mydex.api.pdx.sdk.infrastructure.*
//import org.mydex.api.pdx.sdk.models.*

val apiInstance = TimelineApi()
val connectionToken : kotlin.String = abc123xyz456 // kotlin.String | Member's Connection Key
val uid : kotlin.String = 1234 // kotlin.String | The unique ID of a mydex member
val conId : kotlin.String = 1234-67890 // kotlin.String | The connection_id is a shared id between a connection and a member. It is a hyphenated combination of the member UID and the Dedicated Connection NID.
try {
    val result : TimelineResponse = apiInstance.getTimeline(connectionToken, uid, conId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling TimelineApi#getTimeline")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling TimelineApi#getTimeline")
    e.printStackTrace()
}
```

### Parameters
| **connectionToken** | **kotlin.String**| Member&#39;s Connection Key | |
| **uid** | **kotlin.String**| The unique ID of a mydex member | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **conId** | **kotlin.String**| The connection_id is a shared id between a connection and a member. It is a hyphenated combination of the member UID and the Dedicated Connection NID. | |

### Return type

[**TimelineResponse**](TimelineResponse.md)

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

<a id="getTimelineItem"></a>
# **getTimelineItem**
> TimelineSingleItemResponse getTimelineItem(connectionToken, uid, conId, featureBlock, featureBlockId)

Retrieve a single timeline item.

Returns a single timeline item based on feature block and feature block id requested e.g. a &#39;referral&#39; with id 123.

### Example
```kotlin
// Import classes:
//import org.mydex.api.pdx.sdk.infrastructure.*
//import org.mydex.api.pdx.sdk.models.*

val apiInstance = TimelineApi()
val connectionToken : kotlin.String = abc123xyz456 // kotlin.String | Member's Connection Key
val uid : kotlin.String = 1234 // kotlin.String | The unique ID of a mydex member
val conId : kotlin.String = 1234-67890 // kotlin.String | The connection_id is a shared id between a connection and a member. It is a hyphenated combination of the member UID and the Dedicated Connection NID.
val featureBlock : kotlin.String = referrals // kotlin.String | The feature block the teimline item belongs to
val featureBlockId : kotlin.Int = 123 // kotlin.Int | The specific ID of the record within the specified feature block e.g. if 'referrals' is the feature block, then this should be a specific referral id
try {
    val result : TimelineSingleItemResponse = apiInstance.getTimelineItem(connectionToken, uid, conId, featureBlock, featureBlockId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling TimelineApi#getTimelineItem")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling TimelineApi#getTimelineItem")
    e.printStackTrace()
}
```

### Parameters
| **connectionToken** | **kotlin.String**| Member&#39;s Connection Key | |
| **uid** | **kotlin.String**| The unique ID of a mydex member | |
| **conId** | **kotlin.String**| The connection_id is a shared id between a connection and a member. It is a hyphenated combination of the member UID and the Dedicated Connection NID. | |
| **featureBlock** | **kotlin.String**| The feature block the teimline item belongs to | [enum: referrals, secure_messages, calendar] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **featureBlockId** | **kotlin.Int**| The specific ID of the record within the specified feature block e.g. if &#39;referrals&#39; is the feature block, then this should be a specific referral id | |

### Return type

[**TimelineSingleItemResponse**](TimelineSingleItemResponse.md)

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

