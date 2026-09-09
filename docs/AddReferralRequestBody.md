
# AddReferralRequestBody

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **remoteDssaUuid** | [**java.util.UUID**](java.util.UUID.md) | UUIDv4 of the remote DSSA the referral is being made to |  |
| **memberPresent** | **kotlin.Boolean** | Whether the member is present to complete the FTC flow. If true, an FTC URL is returned for immediate redirect. If false, a notification is sent to the member. |  |
| **returnTo** | [**java.net.URI**](java.net.URI.md) | URL the member is redirected to after completing the FTC flow |  |
| **referralData** | [**AddReferralData**](AddReferralData.md) |  |  |



