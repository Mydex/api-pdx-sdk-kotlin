# CalendarApi

All URIs are relative to *https://api.mydex.org*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**deleteCalendarEvent**](CalendarApi.md#deleteCalendarEvent) | **DELETE** /calendar/delete-event | Supports deleting a calendar-event. |
| [**getCalendarAppointments**](CalendarApi.md#getCalendarAppointments) | **GET** /calendar/get-appointments | Retrieve appointments for a given context |
| [**getCalendarEvents**](CalendarApi.md#getCalendarEvents) | **GET** /calendar/get-events | Retrieve calendar events |
| [**postCalendarAppointment**](CalendarApi.md#postCalendarAppointment) | **POST** /calendar/add-appointment | Supports adding a calendar-appointment. |
| [**postCalendarEvent**](CalendarApi.md#postCalendarEvent) | **POST** /calendar/add-event | Supports adding a calendar-event. |
| [**putCalendarEvent**](CalendarApi.md#putCalendarEvent) | **PUT** /calendar/update-event | Supports updating a calendar-event. |


<a id="deleteCalendarEvent"></a>
# **deleteCalendarEvent**
> DeleteResponse deleteCalendarEvent(connectionToken, uid, conId, calendarEventDeleteRequestBody)

Supports deleting a calendar-event.

Deletes an event in the user&#39;s calendar.

### Example
```kotlin
// Import classes:
//import org.mydex.api.pdx.sdk.infrastructure.*
//import org.mydex.api.pdx.sdk.models.*

val apiInstance = CalendarApi()
val connectionToken : kotlin.String = abc123xyz456 // kotlin.String | Member's Connection Key
val uid : kotlin.String = 1234 // kotlin.String | The unique ID of a mydex member
val conId : kotlin.String = 1234-67890 // kotlin.String | The connection_id is a shared id between a connection and a member. It is a hyphenated combination of the member UID and the Dedicated Connection NID.
val calendarEventDeleteRequestBody : CalendarEventDeleteRequestBody =  // CalendarEventDeleteRequestBody | 
try {
    val result : DeleteResponse = apiInstance.deleteCalendarEvent(connectionToken, uid, conId, calendarEventDeleteRequestBody)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling CalendarApi#deleteCalendarEvent")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling CalendarApi#deleteCalendarEvent")
    e.printStackTrace()
}
```

### Parameters
| **connectionToken** | **kotlin.String**| Member&#39;s Connection Key | |
| **uid** | **kotlin.String**| The unique ID of a mydex member | |
| **conId** | **kotlin.String**| The connection_id is a shared id between a connection and a member. It is a hyphenated combination of the member UID and the Dedicated Connection NID. | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **calendarEventDeleteRequestBody** | [**CalendarEventDeleteRequestBody**](CalendarEventDeleteRequestBody.md)|  | [optional] |

### Return type

[**DeleteResponse**](DeleteResponse.md)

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

<a id="getCalendarAppointments"></a>
# **getCalendarAppointments**
> GetAppointmentsResponse getCalendarAppointments(connectionToken, uid, conId, context, contextId)

Retrieve appointments for a given context

Returns a list of appointments filtered by context and context_id.

### Example
```kotlin
// Import classes:
//import org.mydex.api.pdx.sdk.infrastructure.*
//import org.mydex.api.pdx.sdk.models.*

val apiInstance = CalendarApi()
val connectionToken : kotlin.String = abc123xyz456 // kotlin.String | Member's Connection Key
val uid : kotlin.String = 1234 // kotlin.String | The unique ID of a mydex member
val conId : kotlin.String = 1234-67890 // kotlin.String | The connection_id is a shared id between a connection and a member. It is a hyphenated combination of the member UID and the Dedicated Connection NID.
val context : kotlin.String = referral // kotlin.String | The context this belongs to
val contextId : kotlin.Int = 123 // kotlin.Int | The specific ID of the context record
try {
    val result : GetAppointmentsResponse = apiInstance.getCalendarAppointments(connectionToken, uid, conId, context, contextId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling CalendarApi#getCalendarAppointments")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling CalendarApi#getCalendarAppointments")
    e.printStackTrace()
}
```

### Parameters
| **connectionToken** | **kotlin.String**| Member&#39;s Connection Key | |
| **uid** | **kotlin.String**| The unique ID of a mydex member | |
| **conId** | **kotlin.String**| The connection_id is a shared id between a connection and a member. It is a hyphenated combination of the member UID and the Dedicated Connection NID. | |
| **context** | **kotlin.String**| The context this belongs to | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **contextId** | **kotlin.Int**| The specific ID of the context record | |

### Return type

[**GetAppointmentsResponse**](GetAppointmentsResponse.md)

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

<a id="getCalendarEvents"></a>
# **getCalendarEvents**
> GetEventsResponse getCalendarEvents(connectionToken, uid, conId)

Retrieve calendar events

Returns a list of calendar events.

### Example
```kotlin
// Import classes:
//import org.mydex.api.pdx.sdk.infrastructure.*
//import org.mydex.api.pdx.sdk.models.*

val apiInstance = CalendarApi()
val connectionToken : kotlin.String = abc123xyz456 // kotlin.String | Member's Connection Key
val uid : kotlin.String = 1234 // kotlin.String | The unique ID of a mydex member
val conId : kotlin.String = 1234-67890 // kotlin.String | The connection_id is a shared id between a connection and a member. It is a hyphenated combination of the member UID and the Dedicated Connection NID.
try {
    val result : GetEventsResponse = apiInstance.getCalendarEvents(connectionToken, uid, conId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling CalendarApi#getCalendarEvents")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling CalendarApi#getCalendarEvents")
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

[**GetEventsResponse**](GetEventsResponse.md)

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

<a id="postCalendarAppointment"></a>
# **postCalendarAppointment**
> CreateResponse postCalendarAppointment(connectionToken, uid, conId, calendarAppointmentCreateRequestBody)

Supports adding a calendar-appointment.

Creates a new appointment in the user&#39;s calendar. An appointment must be made within a specified context e.g. a &#39;Referral&#39;

### Example
```kotlin
// Import classes:
//import org.mydex.api.pdx.sdk.infrastructure.*
//import org.mydex.api.pdx.sdk.models.*

val apiInstance = CalendarApi()
val connectionToken : kotlin.String = abc123xyz456 // kotlin.String | Member's Connection Key
val uid : kotlin.String = 1234 // kotlin.String | The unique ID of a mydex member
val conId : kotlin.String = 1234-67890 // kotlin.String | The connection_id is a shared id between a connection and a member. It is a hyphenated combination of the member UID and the Dedicated Connection NID.
val calendarAppointmentCreateRequestBody : CalendarAppointmentCreateRequestBody =  // CalendarAppointmentCreateRequestBody | 
try {
    val result : CreateResponse = apiInstance.postCalendarAppointment(connectionToken, uid, conId, calendarAppointmentCreateRequestBody)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling CalendarApi#postCalendarAppointment")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling CalendarApi#postCalendarAppointment")
    e.printStackTrace()
}
```

### Parameters
| **connectionToken** | **kotlin.String**| Member&#39;s Connection Key | |
| **uid** | **kotlin.String**| The unique ID of a mydex member | |
| **conId** | **kotlin.String**| The connection_id is a shared id between a connection and a member. It is a hyphenated combination of the member UID and the Dedicated Connection NID. | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **calendarAppointmentCreateRequestBody** | [**CalendarAppointmentCreateRequestBody**](CalendarAppointmentCreateRequestBody.md)|  | [optional] |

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

<a id="postCalendarEvent"></a>
# **postCalendarEvent**
> CreateResponse postCalendarEvent(connectionToken, uid, conId, calendarEventCreateRequestBody)

Supports adding a calendar-event.

Creates a new event in the user&#39;s calendar.

### Example
```kotlin
// Import classes:
//import org.mydex.api.pdx.sdk.infrastructure.*
//import org.mydex.api.pdx.sdk.models.*

val apiInstance = CalendarApi()
val connectionToken : kotlin.String = abc123xyz456 // kotlin.String | Member's Connection Key
val uid : kotlin.String = 1234 // kotlin.String | The unique ID of a mydex member
val conId : kotlin.String = 1234-67890 // kotlin.String | The connection_id is a shared id between a connection and a member. It is a hyphenated combination of the member UID and the Dedicated Connection NID.
val calendarEventCreateRequestBody : CalendarEventCreateRequestBody =  // CalendarEventCreateRequestBody | 
try {
    val result : CreateResponse = apiInstance.postCalendarEvent(connectionToken, uid, conId, calendarEventCreateRequestBody)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling CalendarApi#postCalendarEvent")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling CalendarApi#postCalendarEvent")
    e.printStackTrace()
}
```

### Parameters
| **connectionToken** | **kotlin.String**| Member&#39;s Connection Key | |
| **uid** | **kotlin.String**| The unique ID of a mydex member | |
| **conId** | **kotlin.String**| The connection_id is a shared id between a connection and a member. It is a hyphenated combination of the member UID and the Dedicated Connection NID. | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **calendarEventCreateRequestBody** | [**CalendarEventCreateRequestBody**](CalendarEventCreateRequestBody.md)|  | [optional] |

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

<a id="putCalendarEvent"></a>
# **putCalendarEvent**
> UpdateResponse putCalendarEvent(connectionToken, uid, conId, calendarEventUpdateRequestBody)

Supports updating a calendar-event.

Updates an event in the user&#39;s calendar. For example, updating the &#39;status&#39; from &#39;INVITED&#39; to &#39;CONFIRMED&#39; when a user accepts the invitation to an appointment.

### Example
```kotlin
// Import classes:
//import org.mydex.api.pdx.sdk.infrastructure.*
//import org.mydex.api.pdx.sdk.models.*

val apiInstance = CalendarApi()
val connectionToken : kotlin.String = abc123xyz456 // kotlin.String | Member's Connection Key
val uid : kotlin.String = 1234 // kotlin.String | The unique ID of a mydex member
val conId : kotlin.String = 1234-67890 // kotlin.String | The connection_id is a shared id between a connection and a member. It is a hyphenated combination of the member UID and the Dedicated Connection NID.
val calendarEventUpdateRequestBody : CalendarEventUpdateRequestBody =  // CalendarEventUpdateRequestBody | 
try {
    val result : UpdateResponse = apiInstance.putCalendarEvent(connectionToken, uid, conId, calendarEventUpdateRequestBody)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling CalendarApi#putCalendarEvent")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling CalendarApi#putCalendarEvent")
    e.printStackTrace()
}
```

### Parameters
| **connectionToken** | **kotlin.String**| Member&#39;s Connection Key | |
| **uid** | **kotlin.String**| The unique ID of a mydex member | |
| **conId** | **kotlin.String**| The connection_id is a shared id between a connection and a member. It is a hyphenated combination of the member UID and the Dedicated Connection NID. | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **calendarEventUpdateRequestBody** | [**CalendarEventUpdateRequestBody**](CalendarEventUpdateRequestBody.md)|  | [optional] |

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

