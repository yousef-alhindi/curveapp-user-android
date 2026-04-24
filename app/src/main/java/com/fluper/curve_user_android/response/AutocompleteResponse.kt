package com.fluper.curve_user_android.response

data class AutocompleteResponse(val predictions: List<AutocompletePrediction>)
data class AutocompletePrediction(val description: String, val place_id: String) // Add more fields as necessary
