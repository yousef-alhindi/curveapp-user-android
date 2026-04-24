package com.fluper.curve_user_android.response

data class PastOrdersResponse(
    val `data`: List<Data>?=null,
    val message: String,
    val status: Boolean
) {
    data class Data(
        val _id: String,
        val cartId: CartId?=null,
        val category: String,
        val orderId: String,
        val packageType: Int,
        val rating: List<Rating>?=null,
        val restaurants: List<Restaurant>?=null,
        val restaurentCartId: RestaurentCartId?=null,
        val startDate: Long,
        val time: Long,
        val totalAmount: Int,
        var isMigrate:Boolean?=null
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

        data class Rating(
            val _id: String,
            val restId: RestId,
            val review: String,
            val star: Int
        ) {
            data class RestId(
                val _id: String,
                val resName: String
            )
        }

        data class Restaurant(
            val _id: String,
            val dates: List<Date>,
            val expired: Boolean,
            val packageDetails: PackageDetails,
            val resName: String,
            val startDate: Long,
            val time: Long,
            var restId: String,
            var star: Int?=0,
            var review: String?=""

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
                val resName: String,
                var restId: String,
                var star: Int?=0,
                var review: String?=""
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