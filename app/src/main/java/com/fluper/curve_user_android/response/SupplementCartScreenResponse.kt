package com.fluper.curve_user_android.response

import com.fluper.curve_user_android.request.Location

data class SupplementCartScreenResponse(
    val `data`: Data?=null,
    val message: String,
    val success: Boolean
) {
    data class Data(
        val _id: String,
        val bundles: List<Bundle>?=null,
        val supplementSeller: SupplementSeller?=null,
        val supplements: List<Supplement>?=null,
        val totalAmount: Int
    ) {
        data class Bundle(
            val _id: String,
            val amount: Int,
            val bundleId: String,
            val `data`: Data,
            val quantity: Int
        ) {
            data class Data(
                val _id: String,
                val createdAt: Long,
                val description: String,
                val gender: String,
                val image: String,
                val isBlocked: Boolean,
                val isDeleted: Boolean,
                val name: String,
                val price: Int,
                val products: List<Product>,
                val supplementSeller: String,
                val type: String,
                val updatedAt: Long
            ) {
                data class Product(
                    val _id: String,
                    val stockId: String
                )
            }
        }

        data class SupplementSeller(
            val _id: String,
            val location:Location?=null,
            val addressDetails: AddressDetails,
            val name: String,
            val ownerName: String
        ) {
            data class AddressDetails(
                val address: String,
                val building: String,
                val postalCode: String,
                val street: String,
                val supLogo: String
            )
        }

        data class Location(
            val type: String,
            val coordinates: List<Double>
        )

        data class Supplement(
            val _id: String,
            val amount: Int,
            val `data`: Data,
            val itemId: String,
            val quantity: Int,
            val stockId: String
        ) {
            data class Data(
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
    }
}