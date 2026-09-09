# ReferralsApi

All URIs are relative to *https://api.mydex.org*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**addReferral**](ReferralsApi.md#addReferral) | **POST** /referrals/add | Initiates a referral to a remote DSSA. |
| [**getAllReferrals**](ReferralsApi.md#getAllReferrals) | **GET** /referrals/read-all | Retrieve rall referrals for a given member. |
| [**getSingleReferral**](ReferralsApi.md#getSingleReferral) | **GET** /referrals/read-single | Retrieve a single referral by id for a given member. |
| [**postSelfReferral**](ReferralsApi.md#postSelfReferral) | **POST** /referrals/self-refer | Supports self-referral. |
| [**updateReferralStatus**](ReferralsApi.md#updateReferralStatus) | **PUT** /referrals/update-status | Supports updating the status of a referral. |


<a id="addReferral"></a>
# **addReferral**
> AddReferralResponse addReferral(connectionToken, uid, conId, addReferralRequestBody)

Initiates a referral to a remote DSSA.

Creates a new referral in the member&#39;s PDS targeting a remote service identified by a DSSA UUID. If the member is already connected to the remote DSSA the referral is created with status &#39;complete&#39; and the remote service is notified. If the member is not connected the referral is created with status &#39;pending&#39; and either an FTC URL is returned (member_present&#x3D;true) or a notification is sent to the member (member_present&#x3D;false).

### Example
```kotlin
// Import classes:
//import org.mydex.api.pdx.sdk.infrastructure.*
//import org.mydex.api.pdx.sdk.models.*

val apiInstance = ReferralsApi()
val connectionToken : kotlin.String = abc123xyz456 // kotlin.String | Member's Connection Key
val uid : kotlin.String = 1234 // kotlin.String | The unique ID of a mydex member
val conId : kotlin.String = 1234-67890 // kotlin.String | The connection_id is a shared id between a connection and a member. It is a hyphenated combination of the member UID and the Dedicated Connection NID.
val addReferralRequestBody : AddReferralRequestBody =  // AddReferralRequestBody | 
try {
    val result : AddReferralResponse = apiInstance.addReferral(connectionToken, uid, conId, addReferralRequestBody)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ReferralsApi#addReferral")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ReferralsApi#addReferral")
    e.printStackTrace()
}
```

### Parameters
| **connectionToken** | **kotlin.String**| Member&#39;s Connection Key | |
| **uid** | **kotlin.String**| The unique ID of a mydex member | |
| **conId** | **kotlin.String**| The connection_id is a shared id between a connection and a member. It is a hyphenated combination of the member UID and the Dedicated Connection NID. | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **addReferralRequestBody** | [**AddReferralRequestBody**](AddReferralRequestBody.md)|  | [optional] |

### Return type

[**AddReferralResponse**](AddReferralResponse.md)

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

<a id="getAllReferrals"></a>
# **getAllReferrals**
> ReferralListResponse getAllReferrals(connectionToken, uid, conId)

Retrieve rall referrals for a given member.

Returns a list of referrals.

### Example
```kotlin
// Import classes:
//import org.mydex.api.pdx.sdk.infrastructure.*
//import org.mydex.api.pdx.sdk.models.*

val apiInstance = ReferralsApi()
val connectionToken : kotlin.String = abc123xyz456 // kotlin.String | Member's Connection Key
val uid : kotlin.String = 1234 // kotlin.String | The unique ID of a mydex member
val conId : kotlin.String = 1234-67890 // kotlin.String | The connection_id is a shared id between a connection and a member. It is a hyphenated combination of the member UID and the Dedicated Connection NID.
try {
    val result : ReferralListResponse = apiInstance.getAllReferrals(connectionToken, uid, conId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ReferralsApi#getAllReferrals")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ReferralsApi#getAllReferrals")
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

[**ReferralListResponse**](ReferralListResponse.md)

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

<a id="getSingleReferral"></a>
# **getSingleReferral**
> ReferralSingleResponse getSingleReferral(connectionToken, uid, conId, id)

Retrieve a single referral by id for a given member.

Returns the requested referral.

### Example
```kotlin
// Import classes:
//import org.mydex.api.pdx.sdk.infrastructure.*
//import org.mydex.api.pdx.sdk.models.*

val apiInstance = ReferralsApi()
val connectionToken : kotlin.String = abc123xyz456 // kotlin.String | Member's Connection Key
val uid : kotlin.String = 1234 // kotlin.String | The unique ID of a mydex member
val conId : kotlin.String = 1234-67890 // kotlin.String | The connection_id is a shared id between a connection and a member. It is a hyphenated combination of the member UID and the Dedicated Connection NID.
val id : kotlin.String = 1234 // kotlin.String | The record id requested.
try {
    val result : ReferralSingleResponse = apiInstance.getSingleReferral(connectionToken, uid, conId, id)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ReferralsApi#getSingleReferral")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ReferralsApi#getSingleReferral")
    e.printStackTrace()
}
```

### Parameters
| **connectionToken** | **kotlin.String**| Member&#39;s Connection Key | |
| **uid** | **kotlin.String**| The unique ID of a mydex member | |
| **conId** | **kotlin.String**| The connection_id is a shared id between a connection and a member. It is a hyphenated combination of the member UID and the Dedicated Connection NID. | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.String**| The record id requested. | |

### Return type

[**ReferralSingleResponse**](ReferralSingleResponse.md)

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

<a id="postSelfReferral"></a>
# **postSelfReferral**
> CreateResponse postSelfReferral(connectionToken, uid, conId, selfReferralRequestBody)

Supports self-referral.

Creates a new referral of type &#39;Self Referred&#39; in the member&#39;s PDS.

### Example
```kotlin
// Import classes:
//import org.mydex.api.pdx.sdk.infrastructure.*
//import org.mydex.api.pdx.sdk.models.*

val apiInstance = ReferralsApi()
val connectionToken : kotlin.String = abc123xyz456 // kotlin.String | Member's Connection Key
val uid : kotlin.String = 1234 // kotlin.String | The unique ID of a mydex member
val conId : kotlin.String = 1234-67890 // kotlin.String | The connection_id is a shared id between a connection and a member. It is a hyphenated combination of the member UID and the Dedicated Connection NID.
val selfReferralRequestBody : SelfReferralRequestBody =  // SelfReferralRequestBody | 
try {
    val result : CreateResponse = apiInstance.postSelfReferral(connectionToken, uid, conId, selfReferralRequestBody)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ReferralsApi#postSelfReferral")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ReferralsApi#postSelfReferral")
    e.printStackTrace()
}
```

### Parameters
| **connectionToken** | **kotlin.String**| Member&#39;s Connection Key | |
| **uid** | **kotlin.String**| The unique ID of a mydex member | |
| **conId** | **kotlin.String**| The connection_id is a shared id between a connection and a member. It is a hyphenated combination of the member UID and the Dedicated Connection NID. | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **selfReferralRequestBody** | [**SelfReferralRequestBody**](SelfReferralRequestBody.md)|  | [optional] |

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

<a id="updateReferralStatus"></a>
# **updateReferralStatus**
> UpdateResponse updateReferralStatus(connectionToken, uid, conId, referralStatusUpdateRequestBody)

Supports updating the status of a referral.

Updates the status of a member&#39;s referral specified by id. For example, having been referred to a service, the status is set by default to &#39;Referred&#39; and this route enables it to be updated to &#39;Accepted&#39; or &#39;Rejected&#39;

### Example
```kotlin
// Import classes:
//import org.mydex.api.pdx.sdk.infrastructure.*
//import org.mydex.api.pdx.sdk.models.*

val apiInstance = ReferralsApi()
val connectionToken : kotlin.String = abc123xyz456 // kotlin.String | Member's Connection Key
val uid : kotlin.String = 1234 // kotlin.String | The unique ID of a mydex member
val conId : kotlin.String = 1234-67890 // kotlin.String | The connection_id is a shared id between a connection and a member. It is a hyphenated combination of the member UID and the Dedicated Connection NID.
val referralStatusUpdateRequestBody : ReferralStatusUpdateRequestBody =  // ReferralStatusUpdateRequestBody | 
try {
    val result : UpdateResponse = apiInstance.updateReferralStatus(connectionToken, uid, conId, referralStatusUpdateRequestBody)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ReferralsApi#updateReferralStatus")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ReferralsApi#updateReferralStatus")
    e.printStackTrace()
}
```

### Parameters
| **connectionToken** | **kotlin.String**| Member&#39;s Connection Key | |
| **uid** | **kotlin.String**| The unique ID of a mydex member | |
| **conId** | **kotlin.String**| The connection_id is a shared id between a connection and a member. It is a hyphenated combination of the member UID and the Dedicated Connection NID. | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **referralStatusUpdateRequestBody** | [**ReferralStatusUpdateRequestBody**](ReferralStatusUpdateRequestBody.md)|  | [optional] |

### Return type

[**UpdateResponse**](UpdateResponse.md)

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

