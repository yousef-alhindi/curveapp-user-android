package com.fluper.curve_user_android.response

import com.google.gson.annotations.SerializedName

data class GetSupplementsAllOrdersResponse(
    val `data`: List<Data>?=null,
    val message: String,
    val status: Boolean
) {
    data class Data(
        @SerializedName("SupplementSeller")
        val supplementSeller: SupplementSeller,
        val _id: String,
        val addressId: AddressId,
        val anySuggestion: String,
        val cancellationDate: Any,
        val cancellationReason: String,
        val createdAt: Long,
        val deliveryAmount: Int,
        val deliveryOption: Int,
        val discountedAmount: Int,
        val isDeleted: Boolean,
        val orderId: String,
        val orderRating: OrderRating?=null,
        val paymentId: String,
        val paymentMethod: Int,
        val promoCodeId: String,
        val status: Int,
        val supplementCartId: SupplementCartId,
        val totalAmount: Int,
        val totalItemAmount: Int,
        val updatedAt: Long,
        val userId: String
    ) {
        data class SupplementSeller(
            val SignUpByEmail: Boolean,
            val SignUpByPhone: Boolean,
            val _id: String,
            val accessToken: String,
            val active: Boolean,
            val addressDetails: AddressDetails,
//            val averageRating: Int,
            val bankDetails: BankDetails,
            val colorCode: String,
            val countryCode: String,
            val createdAt: Long,
            val deviceToken: String,
            val deviceType: Int,
            val documents: Documents,
            val email: String,
            val isBankDetailsUpdated: Boolean,
            val isBlocked: Boolean,
            val isDeleted: Boolean,
            val isDelivery: Boolean,
            val isDocumentsUploaded: Boolean,
            val isLocationDetails: Boolean,
            val isOtpVerified: Boolean,
            val isPickUp: Boolean,
            val location: Location,
            val mobileNumber: String,
            val name: String,
            val otp: Int,
            val ownerName: String,
            val profileCompletion: Int,
            val profileImage: String,
//            val rejected_reason: RejectedReason,
            val reviews: List<Review>,
            val supplementStatus: Int,
            val updatedAt: Long
        ) {
            data class AddressDetails(
                val address: String,
                val building: String,
                val postalCode: String,
                val street: String,
                val supLogo: String
            )

            data class BankDetails(
                val accHolderName: String,
                val bankAccountNo: String,
                val bankCode: String,
                val bankName: String
            )

            data class Documents(
                val closingTime: String,
                val idProof: String,
                val license: String,
                val openingTime: String,
                val workingDays: List<Any>
            )

            data class Location(
                val coordinates: List<Double>,
                val type: String
            )

            data class RejectedReason(
                val reason: String,
                val rejectedBy: Any
            )

            data class Review(
                val _id: String,
                val createdAt: Long,
                val rating: Int,
                val review: String,
                val userId: String
            )
        }

        data class AddressId(
            val __v: Int,
            val _id: String,
            val address: String,
            val addressLabel: Int,
            val buildingName: String,
            val createdAt: Long,
            val houseNo: String,
            val isDeleted: Boolean,
            val landmarkName: String,
            val location: Location,
            val remark: String,
            val updatedAt: Long,
            val userId: String
        ) {
            data class Location(
                val coordinates: List<Double>,
                val type: String
            )
        }

        data class OrderRating(
            val _id: String,
            val createdAt: Long,
            val deliveryRating: Int,
            val deliveryReview: String,
            val isDeleted: Boolean,
            val itemRatings: List<ItemRating>,
            val orderId: String,
            val sellerRating: Int,
            val sellerReview: String,
            val status: Boolean,
            val supplementSellerId: String,
            val updatedAt: Long,
            val userId: String
        ) {
            data class ItemRating(
                val _id: String,
                val itemId: String,
                val rating: Int,
                val review: String
            )
        }

        data class SupplementCartId(
            val __v: Int,
            val _id: String,
            val amount: Int,
            val bundles: List<Bundle>,
            val createdAt: Long,
            val deliveryOption: Int,
            val isDeleted: Boolean,
            val items: List<Item>,
            val status: Int,
            val supplementSeller: String,
            val updatedAt: Long,
            val userId: String
        ) {
            data class Bundle(
                val _id: String,
                val amount: Int,
                val bundleId: String,
                val quantity: Int
            )

            data class Item(
                val _id: String,
                val amount: Int,
                val itemId: String,
                val quantity: Int,
                val stockId: String
            )
        }
    }
}