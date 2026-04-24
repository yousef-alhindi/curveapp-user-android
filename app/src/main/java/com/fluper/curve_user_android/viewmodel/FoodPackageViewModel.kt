package com.fluper.curve_user_android.viewmodel

import android.util.Log
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fluper.curve_user_android.request.AdminPackageAddToCartRequest
import com.fluper.curve_user_android.request.AdminPackageOrderRequest
import com.fluper.curve_user_android.request.FoodPackageRequest
import com.fluper.curve_user_android.request.GetAdminDeliveryFareRequest
import com.fluper.curve_user_android.request.GetDeliveryDarePackageRequest
import com.fluper.curve_user_android.request.GymAddToCartRequest
import com.fluper.curve_user_android.request.GymCheckoutRequest
import com.fluper.curve_user_android.request.GymPromocodeRequest
import com.fluper.curve_user_android.request.MigrateRequest
import com.fluper.curve_user_android.request.MigrateResponse
import com.fluper.curve_user_android.request.PackageOrderPlacedRequest
import com.fluper.curve_user_android.request.PackageRateOrdersRequest
import com.fluper.curve_user_android.request.PlayPauseRequest
import com.fluper.curve_user_android.request.RenewOrderRequest
import com.fluper.curve_user_android.request.SelectedSubstituteRequest
import com.fluper.curve_user_android.response.ActiveOrderResponse
import com.fluper.curve_user_android.response.AddRemoveWishlistResponse
import com.fluper.curve_user_android.response.AdminAllRestaurantsResponse
import com.fluper.curve_user_android.response.AdminOrderPlacedResponse
import com.fluper.curve_user_android.response.AdminPackMenuResponse
import com.fluper.curve_user_android.response.AdminPackageAddToCartResponse
import com.fluper.curve_user_android.response.AdminPackageGetCartResponse
import com.fluper.curve_user_android.response.AdminPackagesListResponse
import com.fluper.curve_user_android.response.AdminPackagesRestListResponse
import com.fluper.curve_user_android.response.AdminServiceBannerResponse
import com.fluper.curve_user_android.response.AppliedPromocodeAppliedResponse
import com.fluper.curve_user_android.response.CreateOrderResponse
import com.fluper.curve_user_android.response.DeleteReponse
import com.fluper.curve_user_android.response.FoodPackageAddtoCartResponse
import com.fluper.curve_user_android.response.GetAdminItemsResponse
import com.fluper.curve_user_android.response.GetAdminPackageCartResponse
import com.fluper.curve_user_android.response.GetBannerOfferResponse
import com.fluper.curve_user_android.response.GetCalenderViewResponse
import com.fluper.curve_user_android.response.GetCartScreenResponse
import com.fluper.curve_user_android.response.GetDeliveryFarePackageResponse
import com.fluper.curve_user_android.response.GetSingleRestCartResponse
import com.fluper.curve_user_android.response.GetWishlistResponse
import com.fluper.curve_user_android.response.GymAddToCartResponse
import com.fluper.curve_user_android.response.GymAppliedPromocodeResponse
import com.fluper.curve_user_android.response.GymMultipleItemsResponse
import com.fluper.curve_user_android.response.GymPackagesDetailResponse
import com.fluper.curve_user_android.response.GymPromocodelistResponse
import com.fluper.curve_user_android.response.PackageGetRatingResponse
import com.fluper.curve_user_android.response.PackageMenuResponse
import com.fluper.curve_user_android.response.PackageOrderDetailsResponse
import com.fluper.curve_user_android.response.PackageOrderPlacedResponse
import com.fluper.curve_user_android.response.PackagePromocodeListResponse
import com.fluper.curve_user_android.response.PackageRateOrdersResponse
import com.fluper.curve_user_android.response.PastOrdersResponse
import com.fluper.curve_user_android.response.PlayPauseResponse
import com.fluper.curve_user_android.response.RenewOrderResponse
import com.fluper.curve_user_android.response.ResponseResHighlight
import com.fluper.curve_user_android.response.RestaurantDetailPackagesListResponse
import com.fluper.curve_user_android.response.RestaurantMultiplePackagessCartResponse
import com.fluper.curve_user_android.response.RestaurantPackageDetailResponse
import com.fluper.curve_user_android.response.RestaurantPackageListResponse
import com.fluper.curve_user_android.response.SelectSubstituteResponse
import com.fluper.curve_user_android.response.SelectedGymItemResponse
import com.fluper.curve_user_android.response.SuveyResponse
import com.fluper.curve_user_android.ui.dialog.CommonUtils
import com.fluper.curve_user_android.ui.m5.RestaurantPackageByCategoryResponse
import com.fluper.curve_user_android.ui.m6.GetRestaurantCartResponse
import com.fluper.curve_user_android.util.CustomLoader
import com.fluper.curve_user_android.util.RetrofitClient
import com.fluper.curve_user_android.util.RetrofitClient.apiService
import com.fluper.curve_user_android.util.showErrorMsg
import com.fluper.curve_user_android.util.showToastC
import io.reactivex.android.schedulers.AndroidSchedulers
import io.reactivex.schedulers.Schedulers
import kotlinx.coroutines.launch
import retrofit2.http.Header
import retrofit2.http.Query

class FoodPackageViewModel:ViewModel() {
    val selectedTabIndexValue = mutableStateOf(0)
    val adminFilterIndex = mutableStateOf(CommonUtils.DURATION.BOTH.type)
    val packageAmount = mutableStateOf("")
    val packageSelected = mutableStateOf("")
    val packageId = mutableStateOf("")
    val selectedGymPackagePrice= mutableStateOf(0)
    val viewCartStatus = mutableStateOf(false)
    val adminPackageId = mutableStateOf("")
    val adminRestaurantPackageId = mutableStateOf("")
    val adminPackageUpto= mutableStateOf("")
    val adminPackageOfferId = mutableStateOf("")
    val duration= mutableStateOf(0)
    var logout =MutableLiveData<Boolean>()
    var migrateValue =MutableLiveData<Boolean>()
    val promocodeAppliedResponse = MutableLiveData<AppliedPromocodeAppliedResponse>()
    val gymAppliedResponse = MutableLiveData<GymAppliedPromocodeResponse>()
    val gymCheckoutRespons = MutableLiveData<CreateOrderResponse>()

    var error =MutableLiveData<Throwable>()
    var responseGetBannerByOffer=MutableLiveData<GetBannerOfferResponse>()
    val restaurantPackageListResponse = MutableLiveData<RestaurantPackageListResponse>()
    val restaurantPackageCategoryResponse = MutableLiveData<RestaurantPackageByCategoryResponse>()
    val restaurantPackageDetailResponse = MutableLiveData<RestaurantPackageDetailResponse>()
    val restauranDetailPackagesListResponse = MutableLiveData<RestaurantDetailPackagesListResponse>()
    val foodPackageAddCartResponse = MutableLiveData<FoodPackageAddtoCartResponse>()
    val foodPackageSingleSelectedCartResponse = MutableLiveData<GetSingleRestCartResponse>()
    val restuarantMultipleResponse = MutableLiveData<RestaurantMultiplePackagessCartResponse>()
    val deleteRestPackagesResponse = MutableLiveData<DeleteReponse>()
    val adminPackagesListResponse = MutableLiveData<AdminPackagesListResponse>()
    val adminPackageRestListResponse = MutableLiveData<AdminPackagesRestListResponse>()
    val adminServiceBannerResponse = MutableLiveData<AdminServiceBannerResponse>()
    val adminPackagAddToCartResponse = MutableLiveData<AdminPackageAddToCartResponse>()
    val adminPackagSelectedGetCartResponse = MutableLiveData<AdminPackageGetCartResponse>()
    val adminPackMenuResponse = MutableLiveData<AdminPackMenuResponse>()
    val adminItemsResponse = MutableLiveData<GetAdminItemsResponse>()
    val adminItemsDeleteResponse = MutableLiveData<DeleteReponse>()
    val surveyResponse = MutableLiveData<SuveyResponse>()
    val addWishlistResponse = MutableLiveData<AddRemoveWishlistResponse>()
    val getWishListResponse = MutableLiveData<GetWishlistResponse>()

    val gymPackageDetailResponse = MutableLiveData<GymPackagesDetailResponse>()
    val gymAddToCartResponse = MutableLiveData<GymAddToCartResponse>()
    val gymSelectedItemResponse = MutableLiveData<SelectedGymItemResponse>()
    val gymCartScreenResponse = MutableLiveData<GetCartScreenResponse>()

    val getRestaurantCartResponse = MutableLiveData<GetRestaurantCartResponse>()
    val getDeliveryFarePackageResponse = MutableLiveData<GetDeliveryFarePackageResponse>()
    val getPackagePromocodeListResponse = MutableLiveData<PackagePromocodeListResponse>()
    val getGymPromocodeListResponse = MutableLiveData<GymPromocodelistResponse>()
    val packageOrderPlacedResponse = MutableLiveData<PackageOrderPlacedResponse>()
    val gymMultipleItemsResponse = MutableLiveData<GymMultipleItemsResponse>()
    val getAdminPackageCartResponse = MutableLiveData<GetAdminPackageCartResponse>()
    val getAdminDeliveruFareResponse = MutableLiveData<GetDeliveryFarePackageResponse>()
    val adminPackageOrderPlacedResponse = MutableLiveData<AdminOrderPlacedResponse>()
    val getActiveOrderResponse = MutableLiveData<ActiveOrderResponse>()
    val getPastOrderResponse = MutableLiveData<PastOrdersResponse>()
    val adminAllRestaurantsResponse = MutableLiveData<AdminAllRestaurantsResponse>()
    val calenderViewResponse = MutableLiveData<GetCalenderViewResponse>()
    val packageRateOrdersResponse = MutableLiveData<PackageRateOrdersResponse>()
    val getPackageRateOrdersResponse = MutableLiveData<PackageGetRatingResponse>()
    val getPackageOrderDetailsResponse = MutableLiveData<PackageOrderDetailsResponse>()
    val renewOrderResponse = MutableLiveData<RenewOrderResponse>()
    val packageMenuResponse = MutableLiveData<PackageMenuResponse>()
    val shuffleMenu = MutableLiveData<PackageMenuResponse>()
    val selectSubstituteResponse = MutableLiveData<SelectSubstituteResponse>()
    val playpauseResponse = MutableLiveData<PlayPauseResponse>()
    val migrateResponse = MutableLiveData<MigrateResponse>()
    val surveyFitnessGoal = mutableStateOf("")
    val surveyGender = mutableStateOf("")
    val surveyAge= mutableStateOf("")
    val surveyHeight= mutableStateOf("")
    val surveyWeight = mutableStateOf("")
    var surveyActivitylevel = mutableStateOf("")
    val caloricIntake = mutableStateOf("")
    val mathcingPlans = mutableStateOf("0")
    val goalKey = mutableStateOf("")
    val responseResHighlight = MutableLiveData<ResponseResHighlight>()
    val adminImage = mutableStateOf("")
    val adminName = mutableStateOf("")
    val adminDistance = mutableStateOf("")
    val adminLocation= mutableStateOf("")
    val adminWishlist = mutableStateOf(false)
    val isPopupVisible = mutableStateOf(false)
    var promoName= mutableStateOf("")
    val promoID = mutableStateOf("")
    val deliveryAmountPackage = mutableStateOf("0")
    var adminAllRestaurantsId = mutableStateOf("")

    val deliveryAdminAmountPackage = mutableStateOf("0")
    val totalAmountPackage = mutableStateOf("0")

    val packageCartID = mutableStateOf("")
    val weekMonthDuration = mutableStateOf(1)

    val selectDatePicker = mutableStateOf("DD/MM/YYYY")
    val selectTimePicker = mutableStateOf("HH:MM:SS")

    var selectedDateLong = mutableStateOf("")
    var selectedTimeLong = mutableStateOf("")
    var packageOrderID = mutableStateOf("")
    var isMigrate = mutableStateOf(false)
    var restId = mutableStateOf("")
    var restaurantIds = mutableListOf<String>()
    var ratingObject: PastOrdersResponse.Data?=null
    var packagePaymentScreen = mutableStateOf("restaurant")
    var categoryId = mutableStateOf("")
    var mainItemId = mutableStateOf("")
    var substituteId = mutableStateOf("")
    var pastActive = mutableStateOf("active")
    var restSuggestion = mutableStateOf("")
    var typeFrom= mutableStateOf("package")

    var isActive = mutableStateOf(true)
    var restaurantsAdmin = ArrayList<AdminPackageOrderRequest.RestaurantDetails>()
    var selectedPackageScreen = mutableStateOf(0)

    fun restaurantPackageListApi(long:String,lat:String,search: String,caloricIntake:String,goal:String,accessToken: String) {
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.getRestuarntPackageList(long,lat,search,caloricIntake,goal,accessToken)
                Log.e("tag",responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    restaurantPackageListResponse.postValue(responseotp.body())
                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    restaurantPackageListResponse.postValue(RestaurantPackageListResponse(null,responseotp.errorBody().toString(),false))
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                restaurantPackageListResponse.postValue(RestaurantPackageListResponse(null,"Exception: ${e.localizedMessage}",false))
                Log.e("tag",Exception().toString())
            }
        }
    }

    fun restaurantPackageCategoryApi(id:String,lat:String,long:String,search: String,accessToken: String) {
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.getRestaurantPackageByCategory(id,lat,long,search,accessToken)
                Log.e("tag",responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    restaurantPackageCategoryResponse.postValue(responseotp.body())
                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    restaurantPackageCategoryResponse.postValue(RestaurantPackageByCategoryResponse(null,responseotp.errorBody().toString(),false))
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                restaurantPackageCategoryResponse.postValue(RestaurantPackageByCategoryResponse(null,"Exception: ${e.localizedMessage}",false))
                Log.e("tag",Exception().toString())
            }
        }
    }

    fun restaurantPackageDetailApi(id:String,lat:String,long:String,accessToken: String) {
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.getRestaurantPackageDetail(id,lat,long,accessToken)
                Log.e("tag",responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    restaurantPackageDetailResponse.postValue(responseotp.body())
                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    restaurantPackageDetailResponse.postValue(RestaurantPackageDetailResponse(null,responseotp.errorBody().toString(),false))
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                restaurantPackageDetailResponse.postValue(RestaurantPackageDetailResponse(null,"Exception: ${e.localizedMessage}",false))
                Log.e("tag",Exception().toString())
            }
        }
    }

    fun restaurantDetailPackagesListApi(restId:String,caloricIntake: String,goal: String,accessToken: String) {
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.getRestaurantPackageDetailPackagess(restId,caloricIntake, goal,accessToken)
                Log.e("tag",responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    restauranDetailPackagesListResponse.postValue(responseotp.body())
                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    restauranDetailPackagesListResponse.postValue(RestaurantDetailPackagesListResponse(null,responseotp.errorBody().toString(),false))
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                restauranDetailPackagesListResponse.postValue(RestaurantDetailPackagesListResponse(null,"Exception: ${e.localizedMessage}",false))
                Log.e("tag",Exception().toString())
            }
        }
    }


    fun foodPackageAddToCart(accessToken: String,model:FoodPackageRequest) {
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.foodPackageAddtocart(accessToken,model)
                Log.e("tag",responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    foodPackageAddCartResponse.postValue(responseotp.body())
                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    foodPackageAddCartResponse.postValue(FoodPackageAddtoCartResponse(null,responseotp.errorBody().toString(),false))
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                foodPackageAddCartResponse.postValue(FoodPackageAddtoCartResponse(null,"Exception: ${e.localizedMessage}",false))
                Log.e("tag",Exception().toString())
            }
        }
    }

    fun foodPackageSingleSelectedCart(restId:String,accessToken: String) {
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.foodPackageSingleSelectedCart(restId,accessToken)
                Log.e("tag",responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    foodPackageSingleSelectedCartResponse.postValue(responseotp.body())
                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    foodPackageSingleSelectedCartResponse.postValue(GetSingleRestCartResponse(null,responseotp.errorBody().toString(),false))
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                foodPackageSingleSelectedCartResponse.postValue(GetSingleRestCartResponse(null,"Exception: ${e.localizedMessage}",false))
                Log.e("tag",Exception().toString())
            }
        }
    }

    fun restaurantMultiplePackages(accessToken: String) {
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.getMultipleRestaurantPackagesList(accessToken)
                Log.e("tag",responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    restuarantMultipleResponse.postValue(responseotp.body())
                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    restuarantMultipleResponse.postValue(RestaurantMultiplePackagessCartResponse(null,responseotp.errorBody().toString(),false))
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                restuarantMultipleResponse.postValue(RestaurantMultiplePackagessCartResponse(null,"Exception: ${e.localizedMessage}",false))
                Log.e("tag",Exception().toString())
            }
        }
    }

    fun deleteRestPackages(restId:String,cartId:String,accessToken: String) {
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.deleteRestaurantPackage(restId, cartId, accessToken)
                Log.e("tag",responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    deleteRestPackagesResponse.postValue(responseotp.body())
                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    deleteRestPackagesResponse.postValue(DeleteReponse("Failed: ${responseotp.errorBody()?.string()}", false))
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                deleteRestPackagesResponse.postValue(DeleteReponse("Exception: ${e.localizedMessage}",false))
                Log.e("tag",Exception().toString())
            }
        }
    }

    fun deleteGymPackages(id:String,accessToken: String) {
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.deleteGymPackage(id, accessToken)
                Log.e("tag",responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    deleteRestPackagesResponse.postValue(responseotp.body())
                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    deleteRestPackagesResponse.postValue(DeleteReponse("Failed: ${responseotp.errorBody()?.string()}", false))
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                deleteRestPackagesResponse.postValue(DeleteReponse("Exception: ${e.localizedMessage}",false))
                Log.e("tag",Exception().toString())
            }
        }
    }

    fun adminPackagesListApi(long: String,lat: String,search:String,duration:String,bannerId:String,accessToken: String) {
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.getAdminPackages(long, lat, search, duration,bannerId,accessToken)
                Log.e("tag",responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    adminPackagesListResponse.postValue(responseotp.body())
                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    adminPackagesListResponse.postValue(AdminPackagesListResponse(null,responseotp.errorBody().toString(),false))
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                adminPackagesListResponse.postValue(AdminPackagesListResponse(null,"Exception: ${e.localizedMessage}",false))
                Log.e("tag",Exception().toString())
            }
        }
    }
    fun adminPackagesRestListApi(long:String,lat: String,packageId:String,offerId:String,accessToken: String) {
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.getAdminPackagesRestList(long, lat, packageId,offerId, accessToken)
                Log.e("tag",responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    adminPackageRestListResponse.postValue(responseotp.body())
                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    adminPackageRestListResponse.postValue(AdminPackagesRestListResponse(null,responseotp.errorBody().toString(),false))
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                adminPackageRestListResponse.postValue(AdminPackagesRestListResponse(null,"Exception: ${e.localizedMessage}",false))
                Log.e("tag",Exception().toString())
            }
        }
    }

    fun adminServiceBanner(accessToken: String) {
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.getAdminServiceBanner(accessToken)
                Log.e("tag",responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    adminServiceBannerResponse.postValue(responseotp.body())
                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    adminServiceBannerResponse.postValue(AdminServiceBannerResponse(null,responseotp.errorBody().toString(),false))
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                adminServiceBannerResponse.postValue(AdminServiceBannerResponse(null,"Exception: ${e.localizedMessage}",false))
                Log.e("tag",Exception().toString())
            }
        }
    }

    fun httpGetResHighlight(token: String,id:String) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.getResHighlight(token, id)
                if (response.isSuccessful && response.body() != null) {
                    responseResHighlight.postValue(response.body())
//                        Log.e("tag --",userProfileResponse.postValue(response.body()).toString())
//                     responseRestaurantByNear.postValue(ResponseRestaurantByNear(null, "Failed: ${response.errorBody()?.string()}", false))
                } else {
                    /* val error = response.errorBody()?.string() ?: "Unknown error"
                     moveToLogin(error)*/
                    responseResHighlight.postValue(ResponseResHighlight(null, "Exception: $ ${showErrorMsg(error.toString())}", null))
                }
            } catch (e: Exception) {
                responseResHighlight.postValue(ResponseResHighlight(null, "Exception: $e", null))
            }
        }
    }
    fun adminPackageAddToCart(accessToken: String,model:AdminPackageAddToCartRequest) {
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.adminPackageAddToCart(accessToken,model)
                Log.e("tag",responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    adminPackagAddToCartResponse.postValue(responseotp.body())
                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    adminPackagAddToCartResponse.postValue(AdminPackageAddToCartResponse(null,responseotp.errorBody().toString(),false))
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                adminPackagAddToCartResponse.postValue(AdminPackageAddToCartResponse(null,"Exception: ${e.localizedMessage}",false))
                Log.e("tag",Exception().toString())
            }
        }
    }


    fun adminPackageSelectedCart(accessToken: String,packageId:String) {
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.adminPackageGetSelectedCart(accessToken,packageId)
                Log.e("tag",responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    adminPackagSelectedGetCartResponse.postValue(responseotp.body())
                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    adminPackagSelectedGetCartResponse.postValue(AdminPackageGetCartResponse(null,responseotp.errorBody().toString(),false))
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                adminPackagSelectedGetCartResponse.postValue(AdminPackageGetCartResponse(null,"Exception: ${e.localizedMessage}",false))
                Log.e("tag",Exception().toString())
            }
        }
    }

    fun adminPackageItems(accessToken: String) {
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.itemsAdminGetList(accessToken)
                Log.e("tag",responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    adminItemsResponse.postValue(responseotp.body())
                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    adminItemsResponse.postValue(GetAdminItemsResponse(null,responseotp.errorBody().toString(),false))
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                adminItemsResponse.postValue(GetAdminItemsResponse(null,"Exception: ${e.localizedMessage}",false))
                Log.e("tag",Exception().toString())
            }
        }
    }

    fun adminDeleteItems(accessToken: String,packageId: String,cartId: String) {
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.deleteAdminItems(accessToken,packageId, cartId)
                Log.e("tag",responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    adminItemsDeleteResponse.postValue(responseotp.body())
                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    adminItemsDeleteResponse.postValue(DeleteReponse(responseotp.errorBody().toString(),false))
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                adminItemsDeleteResponse.postValue(DeleteReponse("Exception: ${e.localizedMessage}",false))
                Log.e("tag",Exception().toString())
            }
        }
    }

    fun adminPackMenu(restId: String,packageId: String,accessToken: String) {
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.adminPackMenu(restId, packageId, accessToken)
                Log.e("tag",responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    adminPackMenuResponse.postValue(responseotp.body())
                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    adminPackMenuResponse.postValue(AdminPackMenuResponse(null,responseotp.errorBody().toString(),false))
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                adminPackMenuResponse.postValue(AdminPackMenuResponse(null,"Exception: ${e.localizedMessage}",false))
                Log.e("tag",Exception().toString())
            }
        }
    }

    fun surveyCalculation(gender:String,age:String, height:String,
                          presentWeight:String,activityLevel:String,
                          goal:String,long: String,lat: String,accessToken:String){
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.surveyCalculation(gender,age, height, presentWeight, activityLevel, goal,long, lat, accessToken)
                Log.e("tag",responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    surveyResponse.postValue(responseotp.body())
                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    surveyResponse.postValue(SuveyResponse(null,responseotp.errorBody().toString(),false))
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                surveyResponse.postValue(SuveyResponse(null,"Exception: ${e.localizedMessage}",false))
                Log.e("tag",Exception().toString())
            }
        }
    }

    fun getRestaurantCart(restId:String,accessToken: String){
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.getRestaurantCart(restId, accessToken)
                Log.e("tag", responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    getRestaurantCartResponse.postValue(responseotp.body())
                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    getRestaurantCartResponse.postValue(
                        GetRestaurantCartResponse(
                            null,
                            responseotp.errorBody().toString(),
                            false))
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                getRestaurantCartResponse.postValue(GetRestaurantCartResponse(null, "Exception: ${e.localizedMessage}", false))
                Log.e("tag", Exception().toString())
            }
        }
    }

    fun getDeliveryFarePackage(accessToken: String,model:GetDeliveryDarePackageRequest){
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.getDeliveryFarePackage(accessToken, model)
                Log.e("tag", responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    getDeliveryFarePackageResponse.postValue(responseotp.body())
                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    getDeliveryFarePackageResponse.postValue(
                        GetDeliveryFarePackageResponse(null, responseotp.errorBody().toString(), false))
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                getDeliveryFarePackageResponse.postValue(GetDeliveryFarePackageResponse(null, "Exception: ${e.localizedMessage}", false))
                Log.e("tag", Exception().toString())
            }
        }
    }

    fun getPackagePromocodeList(restId:String,accessToken: String){
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.getPackagePromocodeList(restId, accessToken)
                Log.e("tag", responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    getPackagePromocodeListResponse.postValue(responseotp.body())
                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    getPackagePromocodeListResponse.postValue(
                        PackagePromocodeListResponse(null, responseotp.errorBody().toString(), false))
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                getPackagePromocodeListResponse.postValue(PackagePromocodeListResponse(null, "Exception: ${e.localizedMessage}", false))
                Log.e("tag", Exception().toString())
            }
        }

    }



    fun packageOrderPaced(accessToken: String,model:PackageOrderPlacedRequest){
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.packageOrderPlaced(accessToken,model)
                Log.e("tag", responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    packageOrderPlacedResponse.postValue(responseotp.body())
                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    packageOrderPlacedResponse.postValue(
                        PackageOrderPlacedResponse(null, responseotp.errorBody().toString(), false))
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                packageOrderPlacedResponse.postValue(PackageOrderPlacedResponse(null, "Exception: ${e.localizedMessage}", false))
                Log.e("tag", Exception().toString())
            }
        }
    }

    fun getAdminPackageCart(packageId:String,accessToken: String){
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.getAdminPackageRastaurant(packageId,accessToken)
                Log.e("tag", responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    getAdminPackageCartResponse.postValue(responseotp.body())
                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    getAdminPackageCartResponse.postValue(
                        GetAdminPackageCartResponse(null, responseotp.errorBody().toString(), false))
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                getAdminPackageCartResponse.postValue(GetAdminPackageCartResponse(null, "Exception: ${e.localizedMessage}", false))
                Log.e("tag", Exception().toString())
            }
        }
    }

    fun getAdminDeliveryFare(accessToken: String,model:GetAdminDeliveryFareRequest){
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.getAdminDeliveryFare(accessToken,model)
                Log.e("tag", responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    getAdminDeliveruFareResponse.postValue(responseotp.body())
                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    getAdminDeliveruFareResponse.postValue(
                        GetDeliveryFarePackageResponse(null, responseotp.errorBody().toString(), false))
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                getAdminDeliveruFareResponse.postValue(GetDeliveryFarePackageResponse(null, "Exception: ${e.localizedMessage}", false))
                Log.e("tag", Exception().toString())
            }
        }
    }

    fun adminPackageOrderPlaced(accessToken: String,model:AdminPackageOrderRequest){
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.adminPackageOrderPlaced(accessToken,model)
                Log.e("tag", responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    adminPackageOrderPlacedResponse.postValue(responseotp.body())
                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    adminPackageOrderPlacedResponse.postValue(AdminOrderPlacedResponse(null, responseotp.errorBody().toString(), false))
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                adminPackageOrderPlacedResponse.postValue(AdminOrderPlacedResponse(null, "Exception: ${e.localizedMessage}", false))
                Log.e("tag", Exception().toString())
            }
        }
    }

    fun getActiveOrder(accessToken: String,userId:String){
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.getActiveOrder(accessToken,userId)
                Log.e("tag", responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    getActiveOrderResponse.postValue(responseotp.body())
                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    getActiveOrderResponse.postValue(ActiveOrderResponse(null, responseotp.errorBody().toString(), false))
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                getActiveOrderResponse.postValue(ActiveOrderResponse(null, "Exception: ${e.localizedMessage}", false))
                Log.e("tag", Exception().toString())
            }
        }
    }

    fun getPastOrders(accessToken: String,userId: String){
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.getPastOrders(accessToken,userId)
                Log.e("tag", responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    getPastOrderResponse.postValue(responseotp.body())
                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    getPastOrderResponse.postValue(PastOrdersResponse(null, responseotp.errorBody().toString(), false))
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                getPastOrderResponse.postValue(PastOrdersResponse(null, "Exception: ${e.localizedMessage}", false))
                Log.e("tag", Exception().toString())
            }
        }
    }

    fun getAdminAllRestaurants(accessToken: String,id:String){
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.getAdminAllRestautants(accessToken,id)
                Log.e("tag", responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    adminAllRestaurantsResponse.postValue(responseotp.body())
                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    adminAllRestaurantsResponse.postValue(AdminAllRestaurantsResponse(null, responseotp.errorBody().toString(), false))
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                adminAllRestaurantsResponse.postValue(AdminAllRestaurantsResponse(null, "Exception: ${e.localizedMessage}", false))
                Log.e("tag", Exception().toString())
            }
        }
    }

    fun getCalenderView(packageOrderId:String,restId: String,accessToken: String){
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.calenderView(packageOrderId, restId, accessToken)
                Log.e("tag", responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    calenderViewResponse.postValue(responseotp.body())
                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    calenderViewResponse.postValue(GetCalenderViewResponse(null, responseotp.errorBody().toString(), false))
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                calenderViewResponse.postValue(GetCalenderViewResponse(null, "Exception: ${e.localizedMessage}", false))
                Log.e("tag", Exception().toString())
            }
        }
    }

    fun packageRateOrders(accessToken: String,model:PackageRateOrdersRequest){
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.packageRateOrders(accessToken, model)
                Log.e("tag", responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    packageRateOrdersResponse.postValue(responseotp.body())
                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    packageRateOrdersResponse.postValue(PackageRateOrdersResponse(null, responseotp.errorBody().toString(), false))
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                packageRateOrdersResponse.postValue(PackageRateOrdersResponse(null, "Exception: ${e.localizedMessage}", false))
                Log.e("tag", Exception().toString())
            }
        }
    }

    fun getPackageRateOrders(accessToken: String,orderId:String){
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.packageGetRatingOrders(accessToken, orderId)
                Log.e("tag", responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    getPackageRateOrdersResponse.postValue(responseotp.body())
                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    getPackageRateOrdersResponse.postValue(PackageGetRatingResponse(null, responseotp.errorBody().toString(), false))
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                getPackageRateOrdersResponse.postValue(PackageGetRatingResponse(null, "Exception: ${e.localizedMessage}", false))
                Log.e("tag", Exception().toString())
            }
        }
    }

    fun renewOrder(accessToken: String,model:RenewOrderRequest){
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.renewOrder(accessToken, model)
                Log.e("tag", responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    renewOrderResponse.postValue(responseotp.body())
                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    renewOrderResponse.postValue(RenewOrderResponse(null, responseotp.errorBody().toString(), false))
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                renewOrderResponse.postValue(RenewOrderResponse(null, "Exception: ${e.localizedMessage}", false))
                Log.e("tag", Exception().toString())
            }
        }
    }

    fun getPackageOrderDetails(accessToken: String,orderId: String,restId: String){
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.packageOrderDetails(accessToken, orderId, restId)
                Log.e("tag", responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    getPackageOrderDetailsResponse.postValue(responseotp.body())
                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    getPackageOrderDetailsResponse.postValue(PackageOrderDetailsResponse(null, responseotp.errorBody().toString(), false))
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                getPackageOrderDetailsResponse.postValue(PackageOrderDetailsResponse(null, "Exception: ${e.localizedMessage}", false))
                Log.e("tag", Exception().toString())
            }
        }
    }

    fun packageMenu(accessToken: String,orderId: String,restId: String){
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.packageMenu(accessToken, orderId, restId)
                Log.e("tag", responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    packageMenuResponse.postValue(responseotp.body())
                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    packageMenuResponse.postValue(PackageMenuResponse(null, responseotp.errorBody().toString(), false))
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                packageMenuResponse.postValue(PackageMenuResponse(null, "Exception: ${e.localizedMessage}", false))
                Log.e("tag", Exception().toString())
            }
        }
    }


    fun shuffleMenu(accessToken: String,orderId: String,restId: String,categoryId:String){
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.shuffleMenu(accessToken, orderId, restId,categoryId)
                Log.e("tag", responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    shuffleMenu.postValue(responseotp.body())
                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    shuffleMenu.postValue(PackageMenuResponse(null, responseotp.errorBody().toString(), false))
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                shuffleMenu.postValue(PackageMenuResponse(null, "Exception: ${e.localizedMessage}", false))
                Log.e("tag", Exception().toString())
            }
        }
    }

    fun selectSubstitute(accessToken: String,model:SelectedSubstituteRequest){
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.selectSubstituteItem(accessToken,model)
                Log.e("tag", responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    selectSubstituteResponse.postValue(responseotp.body())
                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    selectSubstituteResponse.postValue(SelectSubstituteResponse(null, responseotp.errorBody().toString(), false))
                }
            } catch (e: Exception) {
            CustomLoader.hideLoader()
                selectSubstituteResponse.postValue(SelectSubstituteResponse(null, "Exception: ${e.localizedMessage}", false))
            Log.e("tag", Exception().toString())
        }
        }
    }

    fun playpause(accessToken: String,model:PlayPauseRequest){
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.getPlayPausePackage(accessToken,model)
                Log.e("tag", responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    playpauseResponse.postValue(responseotp.body())
                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    playpauseResponse.postValue(PlayPauseResponse(null, responseotp.errorBody().toString(), false))
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                playpauseResponse.postValue(PlayPauseResponse(null, "Exception: ${e.localizedMessage}", false))
                Log.e("tag", Exception().toString())
            }
        }
    }
    var conflitError=MutableLiveData<Boolean>()

   /* fun migratePackage(accessToken: String,model:MigrateRequest){
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.migratePackage(accessToken,model)
                Log.e("tag", responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    migrateResponse.postValue(responseotp.body())
                } else {
                    CustomLoader.hideLoader()
                    if (responseotp.message()=="Conflict"){
                        conflitError.value=true
                    }

                        val error = responseotp.errorBody()?.string() ?: "Unknown error"
                        moveToLogin(error)

                    migrateResponse.postValue(MigrateResponse( responseotp.errorBody().toString(), false))
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                migrateResponse.postValue(MigrateResponse( "Exception: ${e.localizedMessage}", false))
                Log.e("tag", Exception().toString())
            }
        }
    }*/
    var progress=MutableLiveData<Boolean>()

    fun migratePackage(accessToken: String,model:MigrateRequest) {
        apiService.migratePackage(accessToken,model)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe {
                progress.value = true
            }.doOnTerminate {
                progress.value = false
            }
            .subscribe({
                migrateResponse.value = it
            },
                {
                    error.value = it
                })
    }


    fun addRemoveWishListApi(id: String,accessToken: String){
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.addRemoveWishListApi(id,accessToken)
                if (response.isSuccessful) {
                    CustomLoader.hideLoader()
                    // Post the API response back to the UI thread
                    addWishlistResponse.postValue(response.body())
                    Log.e("tag",response.body().toString())
                } else {
                    CustomLoader.hideLoader()
                    val errorBody = response.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(errorBody)
                    addWishlistResponse.postValue(AddRemoveWishlistResponse("Failed: ${response.errorBody()?.string()}", false))
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                addWishlistResponse.postValue(AddRemoveWishlistResponse("Exception: ${e.localizedMessage}", false))
                Log.e("tag",Exception().toString())
            }
        }
    }


    fun getWishListApi(accessToken: String){
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.getWishlists(accessToken)
                if (response.isSuccessful) {
                    CustomLoader.hideLoader()
                    // Post the API response back to the UI thread
                    getWishListResponse.postValue(response.body())
                    Log.e("tag",response.body().toString())
                } else {
                    CustomLoader.hideLoader()
                    val error = response.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    getWishListResponse.postValue(GetWishlistResponse("Failed: ${response.errorBody()?.string()}", false))
                    Log.e("tag",response.errorBody().toString())
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                getWishListResponse.postValue(GetWishlistResponse("Exception: ${e.localizedMessage}", false))
                Log.e("tag",Exception().toString())
            }
        }
    }

    fun getBannerOfferRestaurants(id:String,lat:String,lng:String,search: String) {
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.bannerOrderNow(id, lat = lat, long = lng, search =search)
                Log.e("tag",responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    // Post the API response back to the UI thread
                    responseGetBannerByOffer.postValue(responseotp.body())
                    Log.e("tag",responseotp.body().toString())

                } else {
                    // Handle possible HTTP error
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    responseGetBannerByOffer.postValue(GetBannerOfferResponse(null, "Failed: ${responseotp.errorBody()?.string()}", false))
                    Log.e("tag",responseotp.errorBody().toString())
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                // Handle network or conversion error
                responseGetBannerByOffer.postValue(GetBannerOfferResponse(null, "Failed: ${e.localizedMessage.toString()}", false))
                Log.e("tag",Exception().toString())
            }
        }
    }

    fun gymPackageDetailApi(id:String,lat:String,long:String) {
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.getGymPackageDetail(id,lat,long)
                Log.e("tag",responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    gymPackageDetailResponse.postValue(responseotp.body())
                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    gymPackageDetailResponse.postValue(GymPackagesDetailResponse(null,responseotp.errorBody().toString(),false))
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                gymPackageDetailResponse.postValue(GymPackagesDetailResponse(null,"Exception: ${e.localizedMessage}",false))
                Log.e("tag",Exception().toString())
            }
        }
    }

    fun gymPackageAddToCartApi(accessToken: String,model:GymAddToCartRequest) {
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.gymAddToCart(accessToken,model)
                Log.e("tag",responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    gymAddToCartResponse.postValue(responseotp.body())
                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    gymAddToCartResponse.postValue(GymAddToCartResponse(null,responseotp.errorBody().toString(),false))
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                gymAddToCartResponse.postValue(GymAddToCartResponse(null,"Exception: ${e.localizedMessage}",false))
                Log.e("tag",Exception().toString())
            }
        }
    }

    fun gymSelectedItem(accessToken: String,id: String) {
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.gymSelectedItem(accessToken,id)
                Log.e("tag",responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    gymSelectedItemResponse.postValue(responseotp.body())
                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    gymSelectedItemResponse.postValue(SelectedGymItemResponse(null,responseotp.errorBody().toString(),false))
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                gymSelectedItemResponse.postValue(SelectedGymItemResponse(null,"Exception: ${e.localizedMessage}",false))
                Log.e("tag",Exception().toString())
            }
        }
    }

    fun gymCartScreenData(accessToken: String,id: String,lat: String,long: String) {
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.getGymCartItem(accessToken,id,lat,long)
                Log.e("tag",responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    gymCartScreenResponse.postValue(responseotp.body())
                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    gymCartScreenResponse.postValue(GetCartScreenResponse(null,responseotp.errorBody().toString(),false))
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                gymCartScreenResponse.postValue(GetCartScreenResponse(null,"Exception: ${e.localizedMessage}",false))
                Log.e("tag",Exception().toString())
            }
        }
    }

    fun gymPromocodeList(id: String,search: String,accessToken: String) {
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.gymPromocdeList(id,search,accessToken)
                Log.e("tag",responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    getGymPromocodeListResponse.postValue(responseotp.body())
                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    getGymPromocodeListResponse.postValue(GymPromocodelistResponse(null,responseotp.errorBody().toString(),false))
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                getGymPromocodeListResponse.postValue(GymPromocodelistResponse(null,"Exception: ${e.localizedMessage}",false))
                Log.e("tag",Exception().toString())
            }
        }
    }

    fun appliedPromocodeGym(acessToken: String,model: GymPromocodeRequest) {
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.appliedPromocodeGym(accessToken =acessToken,model)
                Log.e("tag",responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    gymAppliedResponse.postValue(responseotp.body())
                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    gymAppliedResponse.postValue(GymAppliedPromocodeResponse(null,responseotp.errorBody().toString(),false))
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                gymAppliedResponse.postValue(GymAppliedPromocodeResponse(null,"Exception: ${e.localizedMessage}",false))
                Log.e("tag",Exception().toString())
            }
        }
    }

    fun gymCheckout(acessToken: String,model: GymCheckoutRequest) {
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.checkoutGym(accessToken =acessToken,model)
                Log.e("tag",responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    packageOrderPlacedResponse.postValue(responseotp.body())
                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    packageOrderPlacedResponse.postValue(PackageOrderPlacedResponse(null,responseotp.errorBody().toString(),false))
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                packageOrderPlacedResponse.postValue(PackageOrderPlacedResponse(null,"Exception: ${e.localizedMessage}",false))
                Log.e("tag",Exception().toString())
            }
        }
    }

    fun gymMultipleItems(acessToken: String) {
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.gymMultipleItem(accessToken =acessToken)
                Log.e("tag",responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    gymMultipleItemsResponse.postValue(responseotp.body())
                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    gymMultipleItemsResponse.postValue(GymMultipleItemsResponse(null,responseotp.errorBody().toString(),false))
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                gymMultipleItemsResponse.postValue(GymMultipleItemsResponse(null,"Exception: ${e.localizedMessage}",false))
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