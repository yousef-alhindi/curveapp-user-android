package com.fluper.curve_user_android.response

data class GetRestaurantItemResponse(
    val message: String?,
    val success: Boolean?,
    var `data`: List<Data>?=null,
    ) {
    data class Data(
        val _id: String?,
        val menu: List<Menu>?=null,
        val resCategory: String?,

    ) {
        data class Menu(
            val _id: String?,
            var customizeItems: ArrayList<CustomizeItem>?=null,
            val description: String?,
            val image: String?,
            val itemType: Int?,
            val name: String?,
            var quantity: Int?=0,
            val itemId:String?,
            val nutrition: Nutrition?,
            val price: Int?,
            val status: Boolean?,
            val active:Boolean?=true
        ) {
            data class CustomizeItem(
                val _id: String?,
                val createdAt: Long?,
                val isDeleted: Boolean?,
                val menuId: String?,
                val name: String?,
                val price: Double?,
                val status: Boolean?,
                val updatedAt: Long?
            )

            data class Nutrition(
                val calories: Int?,
                val carbs: Int?,
                val fat: Int?,
                val protein: Int?
            )
        }
    }
}