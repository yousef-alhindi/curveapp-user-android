package com.fluper.curve_user_android.response

import com.fluper.curve_user_android.response.GetOrdersByIdResponse.Data.DeliveryData
import com.fluper.curve_user_android.response.GetSupplementsAllOrdersResponse.Data.OrderRating

data class SupplementOrderByIdResponse(
    val `data`: Data?=null,
    val message: String,
    val status: Boolean
) {
    data class Data(
        val __v: Int,
        val _id: String,
        val addressId: AddressId,
        val anySuggestion: String,
        val cancellationDate: Any,
        val cancellationReason: String,
        val deliveryData:DeliveryData?=null,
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
        val supplementCartId: SupplementCartId?=null,
        val totalAmount: Int,
        val totalItemAmount: Int,
        val updatedAt: Long,
        val userId: UserId
    ) {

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
                val itemId: ItemId,
                val rating: Int,
                val review: String
            ) {
                data class ItemId(
                    val _id: String,
                    val name: String
                )
            }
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
            val supplementSeller: SupplementSeller,
            val updatedAt: Long,
            val userId: String
        ) {
            data class Bundle(
                val _id: String,
                val amount: Int,
                val bundleId: BundleId,
                val quantity: Int
            ) {
                data class BundleId(
                    val _id: String,
                    val averageRating: String?,
                    val createdAt: Long,
                    val description: String,
                    val gender: String,
                    val image: String,
                    val isBlocked: Boolean,
                    val isDeleted: Boolean,
                    val name: String,
                    val price: Int,
                    val products: List<Product>,
                    val reviews: List<Review>,
                    val supplementSeller: String,
                    val type: String,
                    val updatedAt: Long
                ) {
                    data class Product(
                        val _id: String,
                        val stockId: String
                    )

                    data class Review(
                        val _id: String,
                        val createdAt: Long,
                        val rating: Int,
                        val review: String,
                        val userId: String
                    )
                }
            }

            data class Item(
                val _id: String,
                val amount: Int,
                val itemId: ItemId,
                val quantity: Int,
                val stockId: String
            ) {
                data class ItemId(
                    val _id: String,
                    val images: List<String>,
                    val name: String,
                    val stock: Stock
                ) {
                    data class Stock(
                        val _id: String,
                        val isActive: Boolean,
                        val mrp: Int,
                        val quantity: Int,
                        val sellingPrice: Int,
                        val size: Int
                    )
                }
            }

            data class SupplementSeller(
                val SignUpByEmail: Boolean,
                val SignUpByPhone: Boolean,
                val _id: String,
                val accessToken: String,
                val active: Boolean,
                val addressDetails: AddressDetails,
                val averageRating: String?,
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
                val rejected_reason: RejectedReason,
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
