
# AddReferralResponse

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **success** | **kotlin.Int** | Indicates success |  [optional] |
| **status** | [**inline**](#Status) | &#39;complete&#39; when the member is already connected to the remote DSSA; &#39;pending&#39; when the member needs to complete the FTC flow |  [optional] |
| **message** | **kotlin.String** | Present only when status is &#39;pending&#39;. Describes the pending action taken. |  [optional] |
| **url** | [**java.net.URI**](java.net.URI.md) | FTC URL the member should be redirected to. Present only when status is &#39;pending&#39; and member_present is true. |  [optional] |
| **qr** | **kotlin.String** | QR code data URI for the FTC URL. Present only when status is &#39;pending&#39; and member_present is true. |  [optional] |
| **referralId** | **kotlin.Int** | ID of the newly created referral |  [optional] |


<a id="Status"></a>
## Enum: status
| Name | Value |
| ---- | ----- |
| status | complete, pending |



