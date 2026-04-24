package com.fluper.curve_user_android.response
import com.google.gson.annotations.SerializedName


data class ResponseRestaurantByNear(
    @SerializedName("data")
    var `data`: ArrayList<Data>,
    @SerializedName("message")
    var message: String,
    @SerializedName("success")
    var success: Boolean
) {
    data class Data(
        @SerializedName("accessToken")
        var accessToken: String,
        @SerializedName("addressDetails")
        var addressDetails: AddressDetails,
        @SerializedName("bankDetails")
        var bankDetails: BankDetails,
        @SerializedName("colorCode")
        var colorCode: String,
        @SerializedName("countryCode")
        var countryCode: String,
        @SerializedName("createdAt")
        var createdAt: Long,
        @SerializedName("deviceToken")
        var deviceToken: String,
        @SerializedName("deviceType")
        var deviceType: Int,
        @SerializedName("distance")
        var distance: Double,
        @SerializedName("documents")
        var documents: Documents,
        @SerializedName("email")
        var email: String,
        @SerializedName("_id")
        var id: String,
        @SerializedName("isBankDetailsUpdated")
        var isBankDetailsUpdated: Boolean,
        @SerializedName("isBlocked")
        var isBlocked: Boolean,
        @SerializedName("isDelivery")
        var isDelivery: Boolean,
        @SerializedName("isDocumentsUploaded")
        var isDocumentsUploaded: Boolean,
        @SerializedName("isLocationDetails")
        var isLocationDetails: Boolean,
        @SerializedName("isOtpVerified")
        var isOtpVerified: Boolean,
        @SerializedName("isPickUp")
        var isPickUp: Boolean,
        @SerializedName("location")
        var location: Location,
        @SerializedName("mobileNumber")
        var mobileNumber: String,
        @SerializedName("otp")
        var otp: Int,
        @SerializedName("ownerName")
        var ownerName: String,
        @SerializedName("profileCompletion")
        var profileCompletion: Int,
        @SerializedName("profileImage")
        var profileImage: String,
        @SerializedName("profileType")
        var profileType: Int,
        @SerializedName("rejected_reason")
        var rejectedReason: String,
        @SerializedName("resCatName")
        var resCatName: String,
        @SerializedName("resCategory")
        var resCategory: List<String>,
        @SerializedName("resName")
        var resName: String,
        @SerializedName("restaurantStatus")
        var restaurantStatus: Int,
        @SerializedName("updatedAt")
        var updatedAt: Long
    ) {
        data class AddressDetails(
            @SerializedName("address")
            var address: String,
            @SerializedName("building")
            var building: String,
            @SerializedName("postalCode")
            var postalCode: String,
            @SerializedName("resLogo")
            var resLogo: String,
            @SerializedName("street")
            var street: String
        )

        data class BankDetails(
            @SerializedName("accHolderName")
            var accHolderName: String,
            @SerializedName("bankAccountNo")
            var bankAccountNo: String,
            @SerializedName("bankCode")
            var bankCode: String,
            @SerializedName("bankName")
            var bankName: String
        )

        data class Documents(
            @SerializedName("closingTime")
            var closingTime: String,
            @SerializedName("idProof")
            var idProof: String,
            @SerializedName("license")
            var license: String,
            @SerializedName("openingTime")
            var openingTime: String,
            @SerializedName("workingDays")
            var workingDays: List<String>
        )

        data class Location(
            @SerializedName("coordinates")
            var coordinates: List<Double>,
            @SerializedName("type")
            var type: String
        )
    }
}