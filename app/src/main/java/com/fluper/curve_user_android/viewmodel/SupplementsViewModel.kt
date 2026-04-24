package com.fluper.curve_user_android.viewmodel

import android.util.Log
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fluper.curve_user_android.base.MyApplication
import com.fluper.curve_user_android.request.DeliveryFareRequest
import com.fluper.curve_user_android.request.DeliveryFareSupplementsRequest
import com.fluper.curve_user_android.request.SupplementAddToCartRequest
import com.fluper.curve_user_android.response.DeleteReponse
import com.fluper.curve_user_android.response.DeliveryFareResponse
import com.fluper.curve_user_android.response.GetAllSellersListResponse
import com.fluper.curve_user_android.response.GetBannerOfferResponse
import com.fluper.curve_user_android.response.GetSelectedCartResponse
import com.fluper.curve_user_android.response.GetSupplementBndleResponse
import com.fluper.curve_user_android.response.GetSupplementBundleDetailsResponse
import com.fluper.curve_user_android.response.GetSupplementDetailResponse
import com.fluper.curve_user_android.response.GetSupplementProductDetailResponse
import com.fluper.curve_user_android.response.GetSupplementProductResponse
import com.fluper.curve_user_android.response.GetSupplementRemoveDataResponse
import com.fluper.curve_user_android.response.GetSupplementSellerListResponse
import com.fluper.curve_user_android.response.GetSupplementWishListResponse
import com.fluper.curve_user_android.response.MultiCartListResponse
import com.fluper.curve_user_android.response.PromocodeListResponse
import com.fluper.curve_user_android.response.ResponseGetCartByRes
import com.fluper.curve_user_android.response.ResponseResHighlight
import com.fluper.curve_user_android.response.SupplementAddToCartResponse
import com.fluper.curve_user_android.response.SupplementBannerOfferResponse
import com.fluper.curve_user_android.response.SupplementCartScreenResponse
import com.fluper.curve_user_android.response.SupplementCategoryWiseResponse
import com.fluper.curve_user_android.response.SupplementSelectedCartResponse
import com.fluper.curve_user_android.response.SupplementSuggestionListResponse
import com.fluper.curve_user_android.util.CustomLoader
import com.fluper.curve_user_android.util.NetworkUtil
import com.fluper.curve_user_android.util.RetrofitClient
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class SupplementsViewModel:ViewModel() {
    var selectedSupplementRoute = mutableStateOf("supplementDetail")
    var subStringSupplement= mutableListOf<GetSupplementSellerListResponse.Data>()
    val supplementPageResponse = MutableLiveData<GetSupplementSellerListResponse>()
    val supplementAllPageResponse = MutableLiveData<GetAllSellersListResponse>()
    val supplementCategoryWiseResponse = MutableLiveData<SupplementCategoryWiseResponse>()
    val supplementDetailResponse = MutableLiveData<GetSupplementDetailResponse>()
    val supplementBannerResponse = MutableLiveData<ResponseResHighlight>()
    val supplementBudleResponse = MutableLiveData<GetSupplementBndleResponse>()
    val supplementProductResponse = MutableLiveData<GetSupplementProductResponse>()
    val supplementBundleDetailResponse = MutableLiveData<GetSupplementBundleDetailsResponse>()
    val supplementProductDetailResponse = MutableLiveData<GetSupplementProductDetailResponse>()
    val supplementAddToCartResponse = MutableLiveData<SupplementAddToCartResponse>()
    val supplementSelectedCartResponse = MutableLiveData<SupplementSelectedCartResponse>()
    val supplementMultiCartResponse =MutableLiveData<MultiCartListResponse>()
    val supplementRemoveCartResponse = MutableLiveData<DeleteReponse>()
    val supplementSuggesstionListResponse = MutableLiveData<SupplementSuggestionListResponse>()
    val supplementCartScreenResponse = MutableLiveData<SupplementCartScreenResponse>()
    val supplementRemoveDataResponse = MutableLiveData<GetSupplementRemoveDataResponse>()
    val removeSingleQuantityResponse = MutableLiveData<DeleteReponse>()
    val removeBundleSingleQuantityResponse = MutableLiveData<DeleteReponse>()
    val addWishListSupplementResponse = MutableLiveData<DeleteReponse>()
    val getWishlistResponseSupplement = MutableLiveData<GetSupplementWishListResponse>()
    val responseGetBannerByOffer = MutableLiveData<SupplementBannerOfferResponse>()
    val deliveryFareSupplementsResponse = MutableLiveData<DeliveryFareResponse>()
    var progress =MutableLiveData<Boolean>()
    var logout =MutableLiveData<Boolean>()
    var supplementBundleFilter = mutableStateOf("")
    var supplementProductFilter = mutableStateOf("")
    var isNetworkAvailable = MutableLiveData<Boolean>(true)
    var suppBundleId =""
    var suppProductId =""
    var deliveryOption=1
    var showAddItem = mutableStateOf(false)
    var selectedQuantityThrughBundle=""
    val promocodeList = MutableLiveData<PromocodeListResponse>()

    private val _rastuarantAddress = mutableStateOf<SupplementCartScreenResponse.Data?>(null)
    val rastuarantAddress: State<SupplementCartScreenResponse.Data?> = _rastuarantAddress

    fun rastuarantAddress(address: SupplementCartScreenResponse.Data) {
        _rastuarantAddress.value = address
    }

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

    fun getSupplementSellerRestaurant(accessToken: String,lat:String,long:String,search: String) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.getSupplementSellerList(accessToken,lat,long,search)
                if (response.isSuccessful && response.body() != null) {
                    progress.value = false
                    supplementPageResponse.postValue(response.body())
                    subStringSupplement.clear()
                    subStringSupplement.addAll(response.body()?.data?.sortedBy { it.categoryName } ?: arrayListOf())
                } else {
                    progress.value = false
                    val error = response.errorBody()?.string() ?: "Unknown error"
                    Log.d("TAG", "ggggggggggggggHHH: ....$error")
                    moveToLogin(error)
                    supplementPageResponse.postValue(GetSupplementSellerListResponse(null, "Something went wrong, please try again later", false))
                    Log.e("API Error", error)
                }
            } catch (e: Exception) {
                progress.value= false
                supplementPageResponse.postValue(GetSupplementSellerListResponse(null, "Exception: ${e.message}", false))
                Log.e("Exception", e.message ?: "Unknown exception") // Log the exception message
            }
        }
    }

    fun getSupplementAllSellerRestaurant(accessToken: String,lat:String,long:String,search: String) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.getSupplementAllSellerList(accessToken,lat,long,search)
                if (response.isSuccessful && response.body() != null) {
                    progress.value = false
                    supplementAllPageResponse.postValue(response.body())
                } else {
                    progress.value = false
                    val error = response.errorBody()?.string() ?: "Unknown error"
                    Log.d("TAG", "ggggggggggggggHHH: ....$error")
                    moveToLogin(error)
                    supplementAllPageResponse.postValue(GetAllSellersListResponse(null, "Something went wrong, please try again later", false))
                    Log.e("API Error", error)
                }
            } catch (e: Exception) {
                progress.value= false
                supplementAllPageResponse.postValue(GetAllSellersListResponse(null, "Exception: ${e.message}", false))
                Log.e("Exception", e.message ?: "Unknown exception") // Log the exception message
            }
        }
    }

    fun getSupplementCategoryWiseRestaurant(accessToken: String,categoryId:String,lat:String,long:String,search: String) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.getSupplementCatrgorywise(accessToken,categoryId,lat,long,search)
                if (response.isSuccessful && response.body() != null) {
                    progress.value = false
                    supplementCategoryWiseResponse.postValue(response.body())
                } else {
                    progress.value = false
                    val error = response.errorBody()?.string() ?: "Unknown error"
                    Log.d("TAG", "ggggggggggggggHHH: ....$error")
                    moveToLogin(error)
                    supplementCategoryWiseResponse.postValue(SupplementCategoryWiseResponse(null, "Something went wrong, please try again later", false))
                    Log.e("API Error", error)
                }
            } catch (e: Exception) {
                progress.value= false
                supplementCategoryWiseResponse.postValue(SupplementCategoryWiseResponse(null, "Exception: ${e.message}", false))
                Log.e("Exception", e.message ?: "Unknown exception")
            }
        }
    }

    fun getSupplementDetail(accessToken: String,sellerId:String,lat:String,long:String) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.getSupplementDetail(accessToken,sellerId,lat,long)
                if (response.isSuccessful && response.body() != null) {
                    progress.value = false
                    supplementDetailResponse.postValue(response.body())
                } else {
                    progress.value = false
                    val error = response.errorBody()?.string() ?: "Unknown error"
                    Log.d("TAG", "ggggggggggggggHHH: ....$error")
                   // moveToLogin(error)
                    supplementDetailResponse.postValue(GetSupplementDetailResponse(null, "Something went wrong, please try again later", false))
                    Log.e("API Error", error)
                }
            } catch (e: Exception) {
                progress.value= false
                supplementDetailResponse.postValue(GetSupplementDetailResponse(null, "Exception: ${e.message}", false))
                Log.e("Exception", e.message ?: "Unknown exception")
            }
        }
    }

    fun getSupplementBanner(accessToken: String,sellerId:String) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.getSupplementBannerApi(accessToken,sellerId)
                if (response.isSuccessful && response.body() != null) {
                    progress.value = false
                    supplementBannerResponse.postValue(response.body())
                } else {
                    progress.value = false
                    val error = response.errorBody()?.string() ?: "Unknown error"
                    Log.d("TAG", "ggggggggggggggHHH: ....$error")
                   // moveToLogin(error)
                    supplementBannerResponse.postValue(ResponseResHighlight(null, "Something went wrong, please try again later", false))
                    Log.e("API Error", error)
                }
            } catch (e: Exception) {
                progress.value= false
                supplementBannerResponse.postValue(ResponseResHighlight(null, "Exception: ${e.message}", false))
                Log.e("Exception", e.message ?: "Unknown exception")
            }
        }
    }

    fun getSupplementBundle(accessToken: String,sellerId:String,type:String,search: String) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.getSupplementBundle(accessToken,sellerId,type,search)
                if (response.isSuccessful && response.body() != null) {
                    progress.value = false
                    supplementBudleResponse.postValue(response.body())
                } else {
                    progress.value = false
                    val error = response.errorBody()?.string() ?: "Unknown error"
                    Log.d("TAG", "ggggggggggggggHHH: ....$error")
                   // moveToLogin(error)
                    supplementBudleResponse.postValue(GetSupplementBndleResponse(null, "Something went wrong, please try again later", false))
                    Log.e("API Error", error)
                }
            } catch (e: Exception) {
                progress.value= false
                supplementBudleResponse.postValue(GetSupplementBndleResponse(null, "Exception: ${e.message}", false))
                Log.e("Exception", e.message ?: "Unknown exception")
            }
        }
    }

    fun getSupplementProduct(accessToken: String,sellerId:String,type:String,search: String) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.getSupplementProduct(accessToken,sellerId,type,search)
                if (response.isSuccessful && response.body() != null) {
                    progress.value = false
                    supplementProductResponse.postValue(response.body())
                } else {
                    progress.value = false
                    val error = response.errorBody()?.string() ?: "Unknown error"
                    Log.d("TAG", "ggggggggggggggHHH: ....$error")
                   // moveToLogin(error)
                    supplementProductResponse.postValue(GetSupplementProductResponse(null, "Something went wrong, please try again later", false))
                    Log.e("API Error", error)
                }
            } catch (e: Exception) {
                progress.value= false
                supplementProductResponse.postValue(GetSupplementProductResponse(null, "Exception: ${e.message}", false))
                Log.e("Exception", e.message ?: "Unknown exception")
            }
        }
    }


    fun getSupplementBundleDetail(accessToken: String,supBundleId:String) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.getSupplementBundleDetail(accessToken,supBundleId)
                if (response.isSuccessful && response.body() != null) {
                    progress.value = false
                    supplementBundleDetailResponse.postValue(response.body())
                } else {
                    progress.value = false
                    val error = response.errorBody()?.string() ?: "Unknown error"
                    Log.d("TAG", "ggggggggggggggHHH: ....$error")
                    moveToLogin(error)
                    supplementBundleDetailResponse.postValue(GetSupplementBundleDetailsResponse(null, "Something went wrong, please try again later", false))
                    Log.e("API Error", error)
                }
            } catch (e: Exception) {
                progress.value= false
                supplementBundleDetailResponse.postValue(GetSupplementBundleDetailsResponse(null, "Exception: ${e.message}", false))
                Log.e("Exception", e.message ?: "Unknown exception")
            }
        }
    }

    fun getSupplementProductDetail(accessToken: String,supId:String) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.getSupplementProductDetail(accessToken,supId)
                if (response.isSuccessful && response.body() != null) {
                    progress.value = false
                    supplementProductDetailResponse.postValue(response.body())
                } else {
                    progress.value = false
                    val error = response.errorBody()?.string() ?: "Unknown error"
                    Log.d("TAG", "ggggggggggggggHHH: ....$error")
                    moveToLogin(error)
                    supplementProductDetailResponse.postValue(GetSupplementProductDetailResponse(null, "Something went wrong, please try again later", false))
                    Log.e("API Error", error)
                }
            } catch (e: Exception) {
                progress.value= false
                supplementProductDetailResponse.postValue(GetSupplementProductDetailResponse(null, "Exception: ${e.message}", false))
                Log.e("Exception", e.message ?: "Unknown exception")
            }
        }
    }

    fun supplementAddToCart(accessToken: String,model:SupplementAddToCartRequest) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.
                supplementAddToCart(accessToken,model)
                if (response.isSuccessful && response.body() != null) {
                    progress.value = false
                    CustomLoader.hideLoader()
                    supplementAddToCartResponse.postValue(response.body())
                } else {
                    progress.value = false
                    CustomLoader.hideLoader()
                    val error = response.errorBody()?.string() ?: "Unknown error"
                    Log.d("TAG", "ggggggggggggggHHH: ....$error")
                    moveToLogin(error)
                    supplementAddToCartResponse.postValue(SupplementAddToCartResponse(null, "Something went wrong, please try again later", false))
                    Log.e("API Error", error)
                }
            } catch (e: Exception) {
                progress.value= false
                CustomLoader.hideLoader()
                supplementAddToCartResponse.postValue(SupplementAddToCartResponse(null, "Exception: ${e.message}", false))
                Log.e("Exception", e.message ?: "Unknown exception")
            }
        }
    }

    fun supplementSelectedCart(accessToken: String,supSellerId:String) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.supplementSelectedCart(accessToken,supSellerId)
                if (response.isSuccessful && response.body() != null) {
                    progress.value = false
                    supplementSelectedCartResponse.postValue(response.body())
                } else {
                    progress.value = false
                    val error = response.errorBody()?.string() ?: "Unknown error"
                    Log.d("TAG", "ggggggggggggggHHH: ....$error")
                    //moveToLogin(error)
                    supplementSelectedCartResponse.postValue(SupplementSelectedCartResponse(null, "Something went wrong, please try again later", false))
                    Log.e("API Error", error)
                }
            } catch (e: Exception) {
                progress.value= false
                supplementSelectedCartResponse.postValue(SupplementSelectedCartResponse(null, "Exception: ${e.message}", false))
                Log.e("Exception", e.message ?: "Unknown exception")
            }
        }
    }

    fun supplementMultiCartResponse(accessToken: String) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.supplementMultiCartList(accessToken)
                if (response.isSuccessful && response.body() != null) {
                    progress.value = false
                    supplementMultiCartResponse.postValue(response.body())
                } else {
                    progress.value = false
                    val error = response.errorBody()?.string() ?: "Unknown error"
                    Log.d("TAG", "ggggggggggggggHHH: ....$error")
                    moveToLogin(error)
                    supplementMultiCartResponse.postValue(MultiCartListResponse(null, "Something went wrong, please try again later", false))
                    Log.e("API Error", error)
                }
            } catch (e: Exception) {
                progress.value= false
                supplementMultiCartResponse.postValue(MultiCartListResponse(null, "Exception: ${e.message}", false))
                Log.e("Exception", e.message ?: "Unknown exception")
            }
        }
    }

    fun supplementRemoveCartResponse(accessToken: String,supSelleerId:String,cartId:String) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.supplementRemoveCart(accessToken,supSelleerId,cartId)
                if (response.isSuccessful && response.body() != null) {
                    CustomLoader.hideLoader()
                    progress.value = false
                    supplementRemoveCartResponse.postValue(response.body())
                } else {
                    CustomLoader.hideLoader()
                    progress.value = false
                    val error = response.errorBody()?.string() ?: "Unknown error"
                    Log.d("TAG", "ggggggggggggggHHH: ....$error")
                    moveToLogin(error)
                    supplementRemoveCartResponse.postValue(DeleteReponse( "Something went wrong, please try again later", false))
                    Log.e("API Error", error)
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                progress.value= false
                supplementRemoveCartResponse.postValue(DeleteReponse( "Exception: ${e.message}", false))
                Log.e("Exception", e.message ?: "Unknown exception")
            }
        }
    }

    fun supplementSuggestionList(accessToken: String,supSelleerId:String,userId:String) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.supplementSuggestionList(accessToken,supSelleerId,userId)
                if (response.isSuccessful && response.body() != null) {
                    CustomLoader.hideLoader()
                    progress.value = false
                    supplementSuggesstionListResponse.postValue(response.body())
                } else {
                    CustomLoader.hideLoader()
                    progress.value = false
                    val error = response.errorBody()?.string() ?: "Unknown error"
                    Log.d("TAG", "ggggggggggggggHHH: ....$error")
                    moveToLogin(error)
                    supplementSuggesstionListResponse.postValue(SupplementSuggestionListResponse(null, "Something went wrong, please try again later", false))
                    Log.e("API Error", error)
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                progress.value= false
                supplementSuggesstionListResponse.postValue(SupplementSuggestionListResponse( null,"Exception: ${e.message}", false))
                Log.e("Exception", e.message ?: "Unknown exception")
            }
        }
    }

    fun supplementCartScreen(accessToken: String,cartId:String) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.supplementCartScreen(accessToken,cartId)
                if (response.isSuccessful && response.body() != null) {
                    CustomLoader.hideLoader()
                    progress.value = false
                    supplementCartScreenResponse.postValue(response.body())
                } else {
                    CustomLoader.hideLoader()
                    progress.value = false
                    val error = response.errorBody()?.string() ?: "Unknown error"
                    Log.d("TAG", "ggggggggggggggHHH: ....$error")
                    moveToLogin(error)
                    supplementCartScreenResponse.postValue(SupplementCartScreenResponse(null, "Something went wrong, please try again later", false))
                    Log.e("API Error", error)
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                progress.value= false
                supplementCartScreenResponse.postValue(SupplementCartScreenResponse( null,"Exception: ${e.message}", false))
                Log.e("Exception", e.message ?: "Unknown exception")
            }
        }
    }

    fun getSupplementRemoveData(accessToken: String,supId:String) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.getSupplementRemovedta(accessToken,supId)
                if (response.isSuccessful && response.body() != null) {
                    CustomLoader.hideLoader()
                    progress.value = false
                    supplementRemoveDataResponse.postValue(response.body())
                } else {
                    CustomLoader.hideLoader()
                    progress.value = false
                    val error = response.errorBody()?.string() ?: "Unknown error"
                    Log.d("TAG", "ggggggggggggggHHH: ....$error")
                    moveToLogin(error)
                    supplementRemoveDataResponse.postValue(GetSupplementRemoveDataResponse(null, "Something went wrong, please try again later", false))
                    Log.e("API Error", error)
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                progress.value= false
                supplementRemoveDataResponse.postValue(GetSupplementRemoveDataResponse( null,"Exception: ${e.message}", false))
                Log.e("Exception", e.message ?: "Unknown exception")
            }
        }
    }

    fun removeSingleQuantity(accessToken: String,id:String) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.removeSingleQuantity(accessToken,id)
                if (response.isSuccessful && response.body() != null) {
                    CustomLoader.hideLoader()
                    progress.value = false
                    removeSingleQuantityResponse.postValue(response.body())
                } else {
                    CustomLoader.hideLoader()
                    progress.value = false
                    val error = response.errorBody()?.string() ?: "Unknown error"
                    Log.d("TAG", "ggggggggggggggHHH: ....$error")
                    moveToLogin(error)
                    removeSingleQuantityResponse.postValue(DeleteReponse( "Something went wrong, please try again later", false))
                    Log.e("API Error", error)
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                progress.value= false
                removeSingleQuantityResponse.postValue(DeleteReponse( "Exception: ${e.message}", false))
                Log.e("Exception", e.message ?: "Unknown exception")
            }
        }
    }

    fun removeBundleSingleQuantity(accessToken: String,id:String,type: String) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.removeBundleSingleQuantity(accessToken,id,type)
                if (response.isSuccessful && response.body() != null) {
                    CustomLoader.hideLoader()
                    progress.value = false
                    removeBundleSingleQuantityResponse.postValue(response.body())
                } else {
                    CustomLoader.hideLoader()
                    progress.value = false
                    val error = response.errorBody()?.string() ?: "Unknown error"
                    Log.d("TAG", "ggggggggggggggHHH: ....$error")
                    moveToLogin(error)
                    removeBundleSingleQuantityResponse.postValue(DeleteReponse( "Something went wrong, please try again later", false))
                    Log.e("API Error", error)
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                progress.value= false
                removeBundleSingleQuantityResponse.postValue(DeleteReponse( "Exception: ${e.message}", false))
                Log.e("Exception", e.message ?: "Unknown exception")
            }
        }
    }

    fun addWishlistSupplment(accessToken: String,supSellerId:String,userId:String) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.addWishListSupplement(accessToken,supSellerId,userId)
                if (response.isSuccessful && response.body() != null) {
                    CustomLoader.hideLoader()
                    progress.value = false
                    addWishListSupplementResponse.postValue(response.body())
                } else {
                    CustomLoader.hideLoader()
                    progress.value = false
                    val error = response.errorBody()?.string() ?: "Unknown error"
                    Log.d("TAG", "ggggggggggggggHHH: ....$error")
                    moveToLogin(error)
                    addWishListSupplementResponse.postValue(DeleteReponse( "Something went wrong, please try again later", false))
                    Log.e("API Error", error)
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                progress.value= false
                addWishListSupplementResponse.postValue(DeleteReponse( "Exception: ${e.message}", false))
                Log.e("Exception", e.message ?: "Unknown exception")
            }
        }
    }

    fun getWishlistSupplement(accessToken: String,long:String,lat:String) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.getSupplementWishList(accessToken,long,lat)
                if (response.isSuccessful && response.body() != null) {
                    CustomLoader.hideLoader()
                    progress.value = false
                    getWishlistResponseSupplement.postValue(response.body())
                } else {
                    CustomLoader.hideLoader()
                    progress.value = false
                    val error = response.errorBody()?.string() ?: "Unknown error"
                    Log.d("TAG", "ggggggggggggggHHH: ....$error")
                    moveToLogin(error)
                    getWishlistResponseSupplement.postValue(GetSupplementWishListResponse( null,"Something went wrong, please try again later", false))
                    Log.e("API Error", error)
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                progress.value= false
                getWishlistResponseSupplement.postValue(GetSupplementWishListResponse( null,"Exception: ${e.message}", false))
                Log.e("Exception", e.message ?: "Unknown exception")
            }
        }
    }

    fun getBannerOfferRestaurantsSupplements(id:String,lat:String,lng:String,search: String) {
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.supplementOffer(id, lat = lat, long = lng, search =search)
                Log.e("tag",responseotp.toString())
                if (responseotp.isSuccessful) {
                    progress.value=false
                    // Post the API response back to the UI thread
                    responseGetBannerByOffer.postValue(responseotp.body())
                    Log.e("tag",responseotp.body().toString())

                } else {
                    // Handle possible HTTP error
                    progress.value=false
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    responseGetBannerByOffer.postValue(SupplementBannerOfferResponse(null, "Failed: ${responseotp.errorBody()?.string()}", false))
                    Log.e("tag",responseotp.errorBody().toString())
                }
            } catch (e: Exception) {
                progress.value=false
                // Handle network or conversion error
                responseGetBannerByOffer.postValue(SupplementBannerOfferResponse(null, "Failed: ${e.localizedMessage.toString()}", false))
                Log.e("tag",Exception().toString())
            }
        }
    }

    fun deliveryFareSupplementsApi(accessToken: String,model: DeliveryFareSupplementsRequest) {
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.deliveryFareSupplements(accessToken,model)
                Log.e("tag",responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    deliveryFareSupplementsResponse.postValue(responseotp.body())
                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    deliveryFareSupplementsResponse.postValue(DeliveryFareResponse(null,responseotp.errorBody().toString(),false))
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                deliveryFareSupplementsResponse.postValue(DeliveryFareResponse(null,"Exception: ${e.localizedMessage}",false))
                Log.e("tag",Exception().toString())
            }
        }
    }


    fun moveToLogin(msg:String){
        if (msg.contains("Session Expired")||msg.contains("Please provide access token")){
            logout.value=true
        }
    }
}