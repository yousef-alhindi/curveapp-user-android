package com.fluper.curve_user_android.response

data class ResponseGetCartByRes(
    val `data`: Data?=null,
    val message: String?,
    val success: Boolean?
) {
    data class Data(
        val _id: String?,
        val amount: Int?,
        val createdAt: String?,
        val items: List<Item?>?,
        val restaurant: Restaurant?,
        val status: Int?,
        val updatedAt: String?,
        val userId: String?
    ) {
        data class Item(
            val _id: String?,
            val customize: List<String?>?,
            val amount:String,
            val customizeDetails: List<CustomizeDetail>?,
            val itemDetails: ItemDetails?,
            val itemId: String?,
            var quantity: Int?,
            var instructions: String?,

            ) {
            data class CustomizeDetail(
                val _id: String?,
                val createdAt: Long?,
                val isDeleted: Boolean?,
                val menuId: String?,
                val name: String?,
                val price: Int?,
                val status: Boolean?,
                val updatedAt: Long?
            )

            data class ItemDetails(
                val _id: String?,
                val createdAt: Long?,
                val description: String?,
                val image: String?,
                val isDeleted: Boolean?,
                val itemType: Int?,
                val name: String?,
                val nutrition: Nutrition?,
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
            val addressDetails: AddressDetails?,
            val bankDetails: BankDetails?,
            val colorCode: String?,
            val countryCode: String?,
            val createdAt: Long?,
            val deviceToken: String?,
            val deviceType: Int?,
            val documents: Documents?,
            val email: String?,
            val isBankDetailsUpdated: Boolean?,
            val isBlocked: Boolean?,
            val isDelivery: Boolean?,
            val isDocumentsUploaded: Boolean?,
            val isLocationDetails: Boolean?,
            val isOtpVerified: Boolean?,
            val isPickUp: Boolean?,
            val location: Location?,
            val mobileNumber: String?,
            val otp: Int?,
            val ownerName: String?,
            val profileCompletion: Int?,
            val profileImage: String?,
            val profileType: Int?,
            val rejected_reason: String?,
            val resCategory: List<ResCategory?>?,
            val resName: String?,
            val restaurantStatus: Int?,
            val updatedAt: Long?,
            val active:Boolean?=true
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
                val workingDays: List<String?>?
            )

            data class Location(
                val coordinates: List<Double?>?,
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