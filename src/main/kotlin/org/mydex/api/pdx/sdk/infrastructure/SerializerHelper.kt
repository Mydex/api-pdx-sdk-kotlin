package org.mydex.api.pdx.sdk.infrastructure

import com.squareup.moshi.Moshi
import com.squareup.moshi.adapters.EnumJsonAdapter

object SerializerHelper {
    fun addEnumUnknownDefaultCase(moshiBuilder: Moshi.Builder): Moshi.Builder {
        return moshiBuilder
            .add(org.mydex.api.pdx.sdk.models.AddReferralResponse.Status::class.java, EnumJsonAdapter.create(org.mydex.api.pdx.sdk.models.AddReferralResponse.Status::class.java)
                .withUnknownFallback(org.mydex.api.pdx.sdk.models.AddReferralResponse.Status.unknown_default_open_api))
            .add(org.mydex.api.pdx.sdk.models.CalendarAppointmentCreateRequestBody.Status::class.java, EnumJsonAdapter.create(org.mydex.api.pdx.sdk.models.CalendarAppointmentCreateRequestBody.Status::class.java)
                .withUnknownFallback(org.mydex.api.pdx.sdk.models.CalendarAppointmentCreateRequestBody.Status.unknown_default_open_api))
            .add(org.mydex.api.pdx.sdk.models.CalendarAppointmentCreateRequestBody.Context::class.java, EnumJsonAdapter.create(org.mydex.api.pdx.sdk.models.CalendarAppointmentCreateRequestBody.Context::class.java)
                .withUnknownFallback(org.mydex.api.pdx.sdk.models.CalendarAppointmentCreateRequestBody.Context.unknown_default_open_api))
            .add(org.mydex.api.pdx.sdk.models.CalendarEventCommonRequestBodyFields.Status::class.java, EnumJsonAdapter.create(org.mydex.api.pdx.sdk.models.CalendarEventCommonRequestBodyFields.Status::class.java)
                .withUnknownFallback(org.mydex.api.pdx.sdk.models.CalendarEventCommonRequestBodyFields.Status.unknown_default_open_api))
            .add(org.mydex.api.pdx.sdk.models.CalendarEventCreateRequestBody.Status::class.java, EnumJsonAdapter.create(org.mydex.api.pdx.sdk.models.CalendarEventCreateRequestBody.Status::class.java)
                .withUnknownFallback(org.mydex.api.pdx.sdk.models.CalendarEventCreateRequestBody.Status.unknown_default_open_api))
            .add(org.mydex.api.pdx.sdk.models.CalendarEventCreateRequestBody.Type::class.java, EnumJsonAdapter.create(org.mydex.api.pdx.sdk.models.CalendarEventCreateRequestBody.Type::class.java)
                .withUnknownFallback(org.mydex.api.pdx.sdk.models.CalendarEventCreateRequestBody.Type.unknown_default_open_api))
            .add(org.mydex.api.pdx.sdk.models.CalendarEventUpdateRequestBody.Status::class.java, EnumJsonAdapter.create(org.mydex.api.pdx.sdk.models.CalendarEventUpdateRequestBody.Status::class.java)
                .withUnknownFallback(org.mydex.api.pdx.sdk.models.CalendarEventUpdateRequestBody.Status.unknown_default_open_api))
            .add(org.mydex.api.pdx.sdk.models.ReferralListResponseReferralsInner.Status::class.java, EnumJsonAdapter.create(org.mydex.api.pdx.sdk.models.ReferralListResponseReferralsInner.Status::class.java)
                .withUnknownFallback(org.mydex.api.pdx.sdk.models.ReferralListResponseReferralsInner.Status.unknown_default_open_api))
            .add(org.mydex.api.pdx.sdk.models.ReferralSingleResponseReferral.Status::class.java, EnumJsonAdapter.create(org.mydex.api.pdx.sdk.models.ReferralSingleResponseReferral.Status::class.java)
                .withUnknownFallback(org.mydex.api.pdx.sdk.models.ReferralSingleResponseReferral.Status.unknown_default_open_api))
            .add(org.mydex.api.pdx.sdk.models.ReferralStatusUpdateRequestBody.Status::class.java, EnumJsonAdapter.create(org.mydex.api.pdx.sdk.models.ReferralStatusUpdateRequestBody.Status::class.java)
                .withUnknownFallback(org.mydex.api.pdx.sdk.models.ReferralStatusUpdateRequestBody.Status.unknown_default_open_api))
            .add(org.mydex.api.pdx.sdk.models.SecureMessage.Status::class.java, EnumJsonAdapter.create(org.mydex.api.pdx.sdk.models.SecureMessage.Status::class.java)
                .withUnknownFallback(org.mydex.api.pdx.sdk.models.SecureMessage.Status.unknown_default_open_api))
            .add(org.mydex.api.pdx.sdk.models.TimelineItemReferral.Status::class.java, EnumJsonAdapter.create(org.mydex.api.pdx.sdk.models.TimelineItemReferral.Status::class.java)
                .withUnknownFallback(org.mydex.api.pdx.sdk.models.TimelineItemReferral.Status.unknown_default_open_api))
    }
}
