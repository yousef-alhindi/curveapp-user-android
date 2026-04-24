package com.fluper.curve_user_android.response

data class ActiveOrderResponse(
    val `data`: List<Data>?=null,
    val message: String,
    val status: Boolean
) {
    data class Data(
        val _id: String,
        val cartId: CartId,
        val category: String,
        val orderId: String,
        val packageType: Int,
        val restaurants: List<Restaurant>?=null,
        val restaurentCartId: RestaurentCartId?=null,
        val startDate: Long,
        val time: Long,
        val totalAmount: Int,
        val daysLeft:Int?=null,
        var isMigrate:Boolean?=null,
        var suspended:Boolean?=false,
        var suspendReason:String?=""

    ) {
        data class CartId(
            val _id: String,
            val packageId: PackageId
        ) {
            data class PackageId(
                val _id: String,
                val duration: Int,
                val name: String
            )
        }

        data class Restaurant(
            val _id: String,
            val dates: List<Date>,
            val expired: Boolean,
            val packageDetails: PackageDetails,
            val startDate: Long,
            val time: Long
        ) {
            data class Date(
                val date: Long,
                val status: Int
            )

            data class PackageDetails(
                val categories: List<Category>
            ) {
                data class Category(
                    val _id: String,
                    val category: String,
                    val substituteItems: List<Any>
                )
            }
        }

        data class RestaurentCartId(
            val _id: String,
            val duration: Int,
            val packageId: PackageId,
            val restId: RestId
        ) {
            data class PackageId(
                val _id: String,
                val name: String
            )

            data class RestId(
                val _id: String,
                val addressDetails: AddressDetails,
                val ownerName: String,
                val profileImage: String,
                val resName: String
            ) {
                data class AddressDetails(
                    val address: String,
                    val building: String,
                    val postalCode: String,
                    val resLogo: String,
                    val street: String
                )
            }
        }
    }
}