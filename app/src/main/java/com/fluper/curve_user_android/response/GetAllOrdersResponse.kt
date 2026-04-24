package com.fluper.curve_user_android.response

data class GetAllOrdersResponse(
    val `data`: List<Data>?=null,
    val message: String,
    val status: Boolean) {
    data class Data(
        val __v: Int,
        val _id: String,
        val addressId: AddressId,
        val anySuggestion: String,
        val cancellationDate: String,
        val cancellationReason: String,
        val createdAt: Long,
        val deliveryAmount: Int,
        val deliveryOption: Int,
        val discountedAmount: Int,
        val isDeleted: Boolean,
        val orderId: String,
        val orderType: Int,
        val paymentId: String,
        val paymentMethod: Int,
        val promoCodeId: String,
        val rating: Rating?=null,
        val restaurant: Restaurant,
        val restaurentCartId: RestaurentCartId,
        val scheduledDate: String,
        val status: Int,
        val totalAmount: String,
        val totalItemAmount: String,
        val updatedAt: Long,
        val userId: String,
        val active:Boolean?=true
    ) {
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

        data class Rating(
            val _id: String?,
            val createdAt: Long?,
            val isDeleted: Boolean?,
            val items: List<Item>?=null,
            val orderId: String?,
            val restId: String?,
            val review: String?,
            val star: Int?,
            val status: Boolean?,
            val updatedAt: Long?,
            val userId: String?
        ) {
            data class Item(
                val _id: String,
                val rating: String
            )
        }

        data class Restaurant(
            val SignUpByEmail: Boolean,
            val SignUpByPhone: Boolean,
            val _id: String,
            val accessToken: String,
            val addressDetails: AddressDetails,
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
            val otp: Int,
            val ownerName: String,
            val profileCompletion: Int,
            val profileImage: String,
            val profileType: Int,
            val rejected_reason: String,
            val resCategory: List<ResCategory>,
            val resName: String,
            val restaurantStatus: Int,
            val updatedAt: Long
        ) {
            data class AddressDetails(
                val address: String,
                val building: String,
                val postalCode: String,
                val resLogo: String,
                val street: String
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
                val workingDays: List<String>
            )

            data class Location(
                val coordinates: List<Double>,
                val type: String
            )

            data class ResCategory(
                val _id: String,
                val createdAt: Long,
                val cuisineName: String,
                val isDeleted: Boolean,
                val updatedAt: Long
            )
        }

        data class RestaurentCartId(
            val __v: Int,
            val _id: String,
            val amount: String,
            val createdAt: Long,
            val deliveryOption: Int,
            val isDeleted: Boolean,
            val items: List<Item>,
            val restId: String,
            val status: Int,
            val updatedAt: Long,
            val userId: String
        ) {
            data class Item(
                val _id: String,
                val amount: String,
                val customize: List<String>,
                val instructions: String,
                val isCustomize: Boolean,
                val itemId: String,
                val quantity: Int
            )
        }
    }
}