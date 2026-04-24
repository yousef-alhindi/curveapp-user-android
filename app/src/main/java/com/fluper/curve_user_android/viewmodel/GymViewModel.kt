package com.fluper.curve_user_android.viewmodel

import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fluper.curve_user_android.base.MyApplication
import com.fluper.curve_user_android.request.GymRateOrderRequest
import com.fluper.curve_user_android.request.RaiseComplaintRequest
import com.fluper.curve_user_android.response.AddRemoveWishlistResponse
import com.fluper.curve_user_android.response.CustomerSupportResponse
import com.fluper.curve_user_android.response.GymBannerOfferResponse
import com.fluper.curve_user_android.response.GymCategoryWiseResponse
import com.fluper.curve_user_android.response.GymHomePageResponse
import com.fluper.curve_user_android.response.GymPackagePlacedResponse
import com.fluper.curve_user_android.response.GymWishlistResponse
import com.fluper.curve_user_android.response.LoyaltyPointResponse
import com.fluper.curve_user_android.response.MultiCartListResponse
import com.fluper.curve_user_android.response.RaiseCompalaintResponse
import com.fluper.curve_user_android.response.RateOrderResponse
import com.fluper.curve_user_android.response.RenewOrderResponse
import com.fluper.curve_user_android.response.SupplementBannerOfferResponse
import com.fluper.curve_user_android.response.SupplementSelectedCartResponse
import com.fluper.curve_user_android.util.CustomLoader
import com.fluper.curve_user_android.util.NetworkUtil
import com.fluper.curve_user_android.util.RetrofitClient
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class GymViewModel : ViewModel() {
    var progress = MutableLiveData<Boolean>()
    var logout = MutableLiveData<Boolean>()
    var isNetworkAvailable = MutableLiveData<Boolean>(true)
    val gymHomePageResponse = MutableLiveData<GymHomePageResponse>()
    val gymBannerOfferResponse = MutableLiveData<GymBannerOfferResponse>()
    val gymCategorywiseResponse = MutableLiveData<GymCategoryWiseResponse>()
    val addWishListResponse = MutableLiveData<AddRemoveWishlistResponse>()
    val getWIshlistResponse = MutableLiveData<GymWishlistResponse>()
    val gymPlacedPackagedResponse = MutableLiveData<GymPackagePlacedResponse>()
    val gymRateOrderResponse = MutableLiveData<RateOrderResponse>()
    val upgaredResponse = MutableLiveData<RenewOrderResponse>()
    val historyResponse = MutableLiveData<LoyaltyPointResponse>()
    val raiseComplaintResponse = MutableLiveData<RaiseCompalaintResponse>()
    val customerSupportResponse = MutableLiveData<CustomerSupportResponse>()
    val subscriptionId = mutableStateOf("")

    fun checkInternetConnection(): Boolean {
        return if (NetworkUtil.isConnectionAvailable(MyApplication.appContext)) {
            true
        } else {
            CoroutineScope(Dispatchers.Main).launch {
                isNetworkAvailable.value = false
            }
            false
        }
    }


    fun gymHomePage(accessToken: String, lat: String, long: String, search: String) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.gymHomePage(accessToken, lat, long, search)
                if (response.isSuccessful && response.body() != null) {
                    progress.value = false
                    gymHomePageResponse.postValue(response.body())
                } else {
                    progress.value = false
                    val error = response.errorBody()?.string() ?: "Unknown error"
                    Log.d("TAG", "ggggggggggggggHHH: ....$error")
                    //moveToLogin(error)
                    gymHomePageResponse.postValue(
                        GymHomePageResponse(
                            null,
                            "Something went wrong, please try again later",
                            false
                        )
                    )
                    Log.e("API Error", error)
                }
            } catch (e: Exception) {
                progress.value = false
                gymHomePageResponse.postValue(
                    GymHomePageResponse(
                        null,
                        "Exception: ${e.message}",
                        false
                    )
                )
                Log.e("Exception", e.message ?: "Unknown exception")
            }
        }
    }

    fun gymServiceBanner(accessToken: String, long: String, lat: String, search: String) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.gymOffer(accessToken, long, lat, search)
                if (response.isSuccessful && response.body() != null) {
                    progress.value = false
                    gymBannerOfferResponse.postValue(response.body())
                } else {
                    progress.value = false
                    val error = response.errorBody()?.string() ?: "Unknown error"
                    Log.d("TAG", "ggggggggggggggHHH: ....$error")
                    //moveToLogin(error)
                    gymBannerOfferResponse.postValue(
                        GymBannerOfferResponse(
                            null,
                            "Something went wrong, please try again later",
                            false
                        )
                    )
                    Log.e("API Error", error)
                }
            } catch (e: Exception) {
                progress.value = false
                gymBannerOfferResponse.postValue(
                    GymBannerOfferResponse(
                        null,
                        "Exception: ${e.message}",
                        false
                    )
                )
                Log.e("Exception", e.message ?: "Unknown exception")
            }
        }
    }

    fun gymPlacedPackage(accessToken: String) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.gymPackagePlaced(accessToken)
                if (response.isSuccessful && response.body() != null) {
                    progress.value = false
                    gymPlacedPackagedResponse.postValue(response.body())
                } else {
                    progress.value = false
                    val error = response.errorBody()?.string() ?: "Unknown error"
                    Log.d("TAG", "ggggggggggggggHHH: ....$error")
                    //moveToLogin(error)
                    gymPlacedPackagedResponse.postValue(
                        GymPackagePlacedResponse(
                            null,
                            "Something went wrong, please try again later",
                            false
                        )
                    )
                    Log.e("API Error", error)
                }
            } catch (e: Exception) {
                progress.value = false
                gymPlacedPackagedResponse.postValue(
                    GymPackagePlacedResponse(
                        null,
                        "Exception: ${e.message}",
                        false
                    )
                )
                Log.e("Exception", e.message ?: "Unknown exception")
            }
        }
    }

    fun gymCategoryWise(
        accessToken: String,
        categoryId: String,
        lat: String,
        long: String,
        search: String
    ) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.getGymCategorywise(
                    accessToken,
                    categoryId,
                    lat,
                    long,
                    search
                )
                if (response.isSuccessful && response.body() != null) {
                    progress.value = false
                    gymCategorywiseResponse.postValue(response.body())
                } else {
                    progress.value = false
                    val error = response.errorBody()?.string() ?: "Unknown error"
                    Log.d("TAG", "ggggggggggggggHHH: ....$error")
                    //moveToLogin(error)
                    gymCategorywiseResponse.postValue(
                        GymCategoryWiseResponse(
                            null,
                            "Something went wrong, please try again later",
                            false
                        )
                    )
                    Log.e("API Error", error)
                }
            } catch (e: Exception) {
                progress.value = false
                gymCategorywiseResponse.postValue(
                    GymCategoryWiseResponse(
                        null,
                        "Exception: ${e.message}",
                        false
                    )
                )
                Log.e("Exception", e.message ?: "Unknown exception")
            }
        }
    }

    fun addWishlistGym(id: String, accessToken: String) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.addRemoveWishListApiGym(id, accessToken)
                if (response.isSuccessful && response.body() != null) {
                    progress.value = false
                    CustomLoader.hideLoader()
                    addWishListResponse.postValue(response.body())
                } else {
                    progress.value = false
                    CustomLoader.hideLoader()
                    val error = response.errorBody()?.string() ?: "Unknown error"
                    Log.d("TAG", "ggggggggggggggHHH: ....$error")
                    //moveToLogin(error)
                    addWishListResponse.postValue(
                        AddRemoveWishlistResponse(
                            "Something went wrong, please try again later",
                            false
                        )
                    )
                    Log.e("API Error", error)
                }
            } catch (e: Exception) {
                progress.value = false
                CustomLoader.hideLoader()
                addWishListResponse.postValue(
                    AddRemoveWishlistResponse(
                        "Exception: ${e.message}",
                        false
                    )
                )
                Log.e("Exception", e.message ?: "Unknown exception")
            }
        }
    }

    fun rateOrderGymResponse(accessToken: String, model: GymRateOrderRequest) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.rateOrdersGym(accessToken, model)
                if (response.isSuccessful && response.body() != null) {
                    progress.value = false
                    CustomLoader.hideLoader()
                    gymRateOrderResponse.postValue(response.body())
                } else {
                    progress.value = false
                    CustomLoader.hideLoader()
                    val error = response.errorBody()?.string() ?: "Unknown error"
                    Log.d("TAG", "ggggggggggggggHHH: ....$error")
                    //moveToLogin(error)
                    gymRateOrderResponse.postValue(
                        RateOrderResponse(
                            null,
                            "Something went wrong, please try again later",
                            false
                        )
                    )
                    Log.e("API Error", error)
                }
            } catch (e: Exception) {
                progress.value = false
                CustomLoader.hideLoader()
                gymRateOrderResponse.postValue(
                    RateOrderResponse(
                        null,
                        "Exception: ${e.message}",
                        false
                    )
                )
                Log.e("Exception", e.message ?: "Unknown exception")
            }
        }
    }

    fun upgradeGym(accessToken: String, id: String) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.upgradeeGYm(accessToken, id)
                if (response.isSuccessful && response.body() != null) {
                    progress.value = false
                    CustomLoader.hideLoader()
                    upgaredResponse.postValue(response.body())
                } else {
                    progress.value = false
                    CustomLoader.hideLoader()
                    val error = response.errorBody()?.string() ?: "Unknown error"
                    Log.d("TAG", "ggggggggggggggHHH: ....$error")
                    //moveToLogin(error)
                    upgaredResponse.postValue(
                        RenewOrderResponse(
                            null,
                            "Something went wrong, please try again later",
                            false
                        )
                    )
                    Log.e("API Error", error)
                }
            } catch (e: Exception) {
                progress.value = false
                CustomLoader.hideLoader()
                upgaredResponse.postValue(
                    RenewOrderResponse(
                        null,
                        "Exception: ${e.message}",
                        false
                    )
                )
                Log.e("Exception", e.message ?: "Unknown exception")
            }
        }
    }

    fun loyaltyHistory(accessToken: String, userId: String) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.loyaltyPoints(accessToken, userId)
                if (response.isSuccessful && response.body() != null) {
                    progress.value = false
                    CustomLoader.hideLoader()
                    historyResponse.postValue(response.body())

                } else {
                    progress.value = false
                    CustomLoader.hideLoader()
                    val error = response.errorBody()?.string() ?: "Unknown error"
                    Log.d("TAG", "ggggggggggggggHHH: ....$error")
                    //moveToLogin(error)
                    historyResponse.postValue(
                        LoyaltyPointResponse(
                            null,
                            "Something went wrong, please try again later",
                            false
                        )
                    )
                    Log.e("API Error", error)
                }
            } catch (e: Exception) {
                progress.value = false
                CustomLoader.hideLoader()
                historyResponse.postValue(
                    LoyaltyPointResponse(
                        null,
                        "Exception: ${e.message}",
                        false
                    )
                )
                Log.e("Exception", e.message ?: "Unknown exception")
            }
        }
    }


    fun raiseComplaint(accessToken: String, request: RaiseComplaintRequest) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.raiseComplaint(accessToken, request)
                if (response.isSuccessful && response.body() != null) {
                    progress.value = false
                    CustomLoader.hideLoader()
                    raiseComplaintResponse.postValue(response.body())

                } else {
                    progress.value = false
                    CustomLoader.hideLoader()
                    val error = response.errorBody()?.string() ?: "Unknown error"
                    Log.d("TAG", "ggggggggggggggHHH: ....$error")
                    //moveToLogin(error)
                    raiseComplaintResponse.postValue(
                        RaiseCompalaintResponse(
                            null,
                            "Something went wrong, please try again later",
                            false
                        )
                    )
                    Log.e("API Error", error)
                }
            } catch (e: Exception) {
                progress.value = false
                CustomLoader.hideLoader()
                raiseComplaintResponse.postValue(
                    RaiseCompalaintResponse(
                        null,
                        "Exception: ${e.message}",
                        false
                    )
                )
                Log.e("Exception", e.message ?: "Unknown exception")
            }
        }
    }


    fun CustomerSupport(accessToken: String, service: String) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.customerSupport(accessToken, service)
                if (response.isSuccessful && response.body() != null) {
                    progress.value = false
                    CustomLoader.hideLoader()
                    customerSupportResponse.postValue(response.body())

                } else {
                    progress.value = false
                    CustomLoader.hideLoader()
                    val error = response.errorBody()?.string() ?: "Unknown error"
                    Log.d("TAG", "ggggggggggggggHHH: ....$error")
                    //moveToLogin(error)
                    customerSupportResponse.postValue(
                        CustomerSupportResponse(
                            null,
                            "Something went wrong, please try again later",
                            false
                        )
                    )
                    Log.e("API Error", error)
                }
            } catch (e: Exception) {
                progress.value = false
                CustomLoader.hideLoader()
                customerSupportResponse.postValue(
                    CustomerSupportResponse(
                        null,
                        "Exception: ${e.message}",
                        false
                    )
                )
                Log.e("Exception", e.message ?: "Unknown exception")
            }
        }
    }


    fun getWishListGym(accessToken: String, lng: String, lat: String) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.getWishlistsGym(accessToken, lng, lat)
                if (response.isSuccessful && response.body() != null) {
                    progress.value = false
                    CustomLoader.hideLoader()
                    getWIshlistResponse.postValue(response.body())
                } else {
                    progress.value = false
                    CustomLoader.hideLoader()
                    val error = response.errorBody()?.string() ?: "Unknown error"
                    Log.d("TAG", "ggggggggggggggHHH: ....$error")
                    //moveToLogin(error)
                    getWIshlistResponse.postValue(
                        GymWishlistResponse(
                            null,
                            "Something went wrong, please try again later",
                            false
                        )
                    )
                    Log.e("API Error", error)
                }
            } catch (e: Exception) {
                progress.value = false
                CustomLoader.hideLoader()
                getWIshlistResponse.postValue(
                    GymWishlistResponse(
                        null,
                        "Exception: ${e.message}",
                        false
                    )
                )
                Log.e("Exception", e.message ?: "Unknown exception")
            }
        }
    }

    fun moveToLogin(msg: String) {
        if (msg.contains("Session Expired") || msg.contains("Please provide access token")) {
            logout.value = true
        }
    }
}