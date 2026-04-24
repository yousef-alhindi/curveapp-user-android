package com.fluper.curve_user_android.response

data class PackageGetRatingResponse(
    val `data`: List<Data>?=null,
    val message: String,
    val success: Boolean
) {
    data class Data(
        val _id: String,
        val restId: RestId,
        val review: String,
        val star: Int
    ) {
        data class RestId(
            val _id: String,
            val resName: String)
    }
}