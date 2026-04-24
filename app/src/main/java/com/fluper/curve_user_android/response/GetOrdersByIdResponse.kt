package com.fluper.curve_user_android.response

data class GetOrdersByIdResponse(
    val `data`: Data?=null,
    val message: String,
    val status: Boolean
) {
    data class Data(
        val __v: Int,
        val _id: String,
        val addressId: AddressId?=null,
        val anySuggestion: String,
        val cancellationDate: Any,
        val cancellationReason: String,
        val createdAt: Long,
        val deliveryAmount: Int,
        val deliveryData: DeliveryData?=null,
        val deliveryOption: Int,
        val discountedAmount: Int,
        val isDeleted: Boolean,
        val orderId: String,
        val orderType: Int,
        val paymentId: String,
        val paymentMethod: Int,
        val promoCodeId: String,
        val rating: Rating?=null,
        val restaurentCartId: RestaurentCartId?=null,
        val scheduledDate: Any,
        val status: Int,
        val totalAmount: Int,
        val totalItemAmount: Int,
        val updatedAt: Long,
        val userId: UserId?=null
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

        data class DeliveryData(
            val _id: String,
            val accepted: Boolean,
            val createdAt: Long,
            val deliveredTime: Long,
            val deliveryBoyId: DeliveryBoyId,
            val deliveryBoyRating: String,
            val driverReview: String,
            val isDeleted: Boolean,
            val isDelivered: Boolean,
            val isPickUp: Boolean,
            val orderId: String,
            val pickupTime: Long,
            val rejectedBy: List<Any>,
            val restId: String,
            val updatedAt: Long
        ) {
            data class DeliveryBoyId(
                val _id: String,
                val countryCode: String,
                val location: Location,
                val mobileNumber: String,
                val name: String,
                val profileImage: String,
                val rating: Int
            ) {
                data class Location(
                    val coordinates: List<Double>,
                    val type: String
                )
            }
        }

        data class Rating(
            val _id: String,
            val isDeleted: Boolean,
            val items: List<Item>,
            val orderId: String,
            val restId: String,
            val review: String,
            val star: Int,
            val status: Boolean,
            val userId: String
        ){
            data class Item(
                val _id: String,
                val name: String,
                val rating: String
            )
        }


        data class RestaurentCartId(
            val __v: Int,
            val _id: String,
            val amount: Int,
            val createdAt: Long,
            val deliveryOption: Int,
            val isDeleted: Boolean,
            val items: List<Item>,
            val restId: RestId,
            val status: Int,
            val updatedAt: Long,
            val userId: String
        ) {
            data class Item(
                val _id: String,
                val amount: Int,
                val customize: List<Any>,
                val instructions: String,
                val isCustomize: Boolean,
                val itemId: ItemId,
                val quantity: Int
            ) {
                data class ItemId(
                    val _id: String,
                    val name: String
                )
            }

            data class RestId(
                val SignUpByEmail: Boolean,
                val SignUpByPhone: Boolean,
                val _id: String,
                val accessToken: String,
                val active: Boolean,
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
                val updatedAt: Long,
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
        }

        data class UserId(
            val _id: String,
            val accessToken: String,
            val countryCode: String,
            val createdAt: Long,
            val deviceToken: String,
            val deviceType: Int,
            val dob: String,
            val fullName: String,
            val gender: Int,
            val height: Int,
            val isBlocked: Boolean,
            val isDeleted: Boolean,
            val isMobileVerified: Boolean,
            val isProfileCompleted: Boolean,
            val lastLogin: Long,
            val location: Location,
            val mobileNumber: String,
            val otp: Int,
            val profileImage: String,
            val updatedAt: Long,
            val weight: Int
        ) {
            data class Location(
                val coordinates: List<Double>,
                val type: String
            )
        }
    }
}