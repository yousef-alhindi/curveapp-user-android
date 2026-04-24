package com.fluper.curve_user_android.response

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName


@Serializable
data class LoyaltyPointResponse(
    @SerialName("data")
    val `data`: Data?,
    @SerialName("message")
    val message: String?,
    @SerialName("success")
    val success: Boolean?
) {
    @Serializable
    data class Data(
        @SerialName("balanceValue")
        val balanceValue: Double?,
        @SerialName("orders")
        val orders: List<Order?>?,
        @SerialName("totalCreditSum")
        val totalCreditSum: Double?,
        @SerialName("totalDebitSum")
        val totalDebitSum: Double?
    ) {
        @Serializable
        data class Order(
            @SerialName("cashbackAmount")
            val cashbackAmount: Double?,
            @SerialName("cashbackPercentage")
            val cashbackPercentage: Int?,
            @SerialName("createdAt")
            val createdAt: Long?,
            @SerialName("credit")
            val credit: Boolean?,
            @SerialName("creditValue")
            val creditValue: Double?,
            @SerialName("debit")
            val debit: Boolean?,
            @SerialName("debitValue")
            val debitValue: Double?,
            @SerialName("orderId")
            val orderId: String?,
            @SerialName("totalAmount")
            val totalAmount: Double?
        )
    }
}
