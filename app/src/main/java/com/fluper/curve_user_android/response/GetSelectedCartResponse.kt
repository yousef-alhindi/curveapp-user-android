package com.fluper.curve_user_android.response

data class GetSelectedCartResponse(
    val message: String,
    val success: Boolean,
    val `data`: Data?=null,

    ) {
    data class Data(
        val _id: String?,
        val amount: Int?,
        val createdAt: String?,
        val items: List<Item>?=null,
        val restaurant: Restaurant?=null,
        val status: Int?,
        val updatedAt: String?,
        val userId: String?
    ) {
        data class Item(
            val customize: ArrayList<String>?=null,
            val customizeDetails: ArrayList<GetRestaurantItemResponse.Data.Menu.CustomizeItem>?=null,
            val itemDetails: ItemDetails?=null,
            val itemId: String?,
            val quantity: Int?
        ) {


            data class ItemDetails(
                val _id: String?,
                val createdAt: Long?,
                val description: String?,
                val image: String?,
                val isDeleted: Boolean?,
                val itemType: Int?,
                val name: String?,
                val nutrition: Nutrition?=null,
                val price: Int?,
                val resCategoryId: String?,
                val restId: String?,
                val status: Boolean?,
                val updatedAt: Long?
            ) {
                data class Nutrition(
                    val calories: Int?,
                    val carbs: Int?,
                    val fat: Int?,
                    val protein: Int?
                )
            }
        }

        data class Restaurant(
            val SignUpByEmail: Boolean?,
            val SignUpByPhone: Boolean?,
            val _id: String?,
            val accessToken: String?,
            val addressDetails: AddressDetails?=null,
            val bankDetails: BankDetails?=null,
            val colorCode: String?,
            val countryCode: String?,
            val createdAt: Long?,
            val deviceToken: String?,
            val deviceType: Int?,
            val documents: Documents?=null,
            val email: String?,
            val isBankDetailsUpdated: Boolean?,
            val isBlocked: Boolean?,
            val isDelivery: Boolean?,
            val isDocumentsUploaded: Boolean?,
            val isLocationDetails: Boolean?,
            val isOtpVerified: Boolean?,
            val isPickUp: Boolean?,
            val location: Location?=null,
            val mobileNumber: String?,
            val otp: Int?,
            val ownerName: String?,
            val profileCompletion: Int?,
            val profileImage: String?,
            val profileType: Int?,
            val rejected_reason: String?,
            val resCategory: List<ResCategory>?=null,
            val resName: String?,
            val restaurantStatus: Int?,
            val updatedAt: Long?
        ) {
            data class AddressDetails(
                val address: String?,
                val building: String?,
                val postalCode: String?,
                val resLogo: String?,
                val street: String?
            )

            data class BankDetails(
                val accHolderName: String?,
                val bankAccountNo: String?,
                val bankCode: String?,
                val bankName: String?
            )

            data class Documents(
                val closingTime: String?,
                val idProof: String?,
                val license: String?,
                val openingTime: String?,
                val workingDays: List<String>?=null
            )

            data class Location(
                val coordinates: List<Double>?=null,
                val type: String?
            )

            data class ResCategory(
                val _id: String?,
                val createdAt: Long?,
                val cuisineName: String?,
                val isDeleted: Boolean?,
                val updatedAt: Long?
            )
        }
    }
}