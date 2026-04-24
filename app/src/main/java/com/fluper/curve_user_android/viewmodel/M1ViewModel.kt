package com.fluper.curve_user_android.viewmodel

import android.content.Intent
import android.provider.Telephony.Mms.Rate
import android.util.Log
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fluper.curve_user_android.base.MyApplication
import com.fluper.curve_user_android.request.AddToCartRequest
import com.fluper.curve_user_android.request.CancelOrderRequest
import com.fluper.curve_user_android.request.CreateAddressRequest
import com.fluper.curve_user_android.request.CreateOrderRequest
import com.fluper.curve_user_android.request.CreateOrderSupplementsRequest
import com.fluper.curve_user_android.request.DeleteAddressRequest
import com.fluper.curve_user_android.request.DeliveryFareRequest
import com.fluper.curve_user_android.request.OtpRequest
import com.fluper.curve_user_android.request.RateOrderRequest
import com.fluper.curve_user_android.request.SiggestionIteRequest
import com.fluper.curve_user_android.request.SocialSignUpRequest
import com.fluper.curve_user_android.request.SupplementRateOrderRequest
import com.fluper.curve_user_android.request.UpdateAddressRequest
import com.fluper.curve_user_android.request.UpdateCartItemsRequest
import com.fluper.curve_user_android.request.UserProfileRequest
import com.fluper.curve_user_android.request.UserProfileResponse
import com.fluper.curve_user_android.response.AddRemoveWishlistResponse
import com.fluper.curve_user_android.response.AddToCartResponse
import com.fluper.curve_user_android.response.AllRestaurantResponse
import com.fluper.curve_user_android.response.AppliedPromocodeAppliedResponse
import com.fluper.curve_user_android.response.AppliedPromocodeRequest
import com.fluper.curve_user_android.response.AppliedPromocodeSupplementsRequest
import com.fluper.curve_user_android.response.CMSResponse
import com.fluper.curve_user_android.response.CancelOrderResponse
import com.fluper.curve_user_android.response.CreateAddressResponse
import com.fluper.curve_user_android.response.CreateOrderResponse
import com.fluper.curve_user_android.response.CustomizationResponse
import com.fluper.curve_user_android.response.DashboardBannerResp1
import com.fluper.curve_user_android.response.DeleteAddressRespon
import com.fluper.curve_user_android.response.DeleteReponse
import com.fluper.curve_user_android.response.DeliveryFareResponse
import com.fluper.curve_user_android.response.DirectionsResponse
import com.fluper.curve_user_android.response.FaqListResponse
import com.fluper.curve_user_android.response.GeocodeResponse
import com.fluper.curve_user_android.response.GetAdminPackageCartResponse
import com.fluper.curve_user_android.response.GetAllCuisineResponse
import com.fluper.curve_user_android.response.GetAllOrdersResponse
import com.fluper.curve_user_android.response.GetBannerOfferResponse
import com.fluper.curve_user_android.response.GetCartScreenResponse
import com.fluper.curve_user_android.response.GetOrdersByIdResponse
import com.fluper.curve_user_android.response.GetRestaurantDetailsResponse
import com.fluper.curve_user_android.response.GetRestaurantItemResponse
import com.fluper.curve_user_android.response.GetRestuarntMenusResponse
import com.fluper.curve_user_android.response.GetSupplemeneRateOrderResponse
import com.fluper.curve_user_android.response.GetSupplementsAllOrdersResponse
import com.fluper.curve_user_android.response.GetUsersAddressResponse
import com.fluper.curve_user_android.response.GetWishlistResponse
import com.fluper.curve_user_android.response.LogoutResponse
import com.fluper.curve_user_android.response.LoyaltyPointResponse
import com.fluper.curve_user_android.response.NavigateResponse
import com.fluper.curve_user_android.response.OrderFilterResponse
import com.fluper.curve_user_android.response.OtpResponse
import com.fluper.curve_user_android.response.PromocodeListResponse
import com.fluper.curve_user_android.response.RateOrderResponse
import com.fluper.curve_user_android.response.RecommendedListResponse
import com.fluper.curve_user_android.response.ResendResponse
import com.fluper.curve_user_android.response.ResponseBannerApi
import com.fluper.curve_user_android.response.ResponseGetCart
import com.fluper.curve_user_android.response.ResponseGetCartByRes
import com.fluper.curve_user_android.response.ResponseGetCarts
import com.fluper.curve_user_android.response.ResponseGetItemByCart
import com.fluper.curve_user_android.response.ResponseGetResByCat
import com.fluper.curve_user_android.response.ResponseResHighlight
import com.fluper.curve_user_android.response.ResponseRestaurantByNear
import com.fluper.curve_user_android.response.ResponseRestaurantByType
import com.fluper.curve_user_android.response.ResponseSignup
import com.fluper.curve_user_android.response.ResponseUploadImage
import com.fluper.curve_user_android.response.RestaurantPackageListResponse
import com.fluper.curve_user_android.response.SearchResponse
import com.fluper.curve_user_android.response.SocialSinupResponse
import com.fluper.curve_user_android.response.SupplementOrderByIdResponse
import com.fluper.curve_user_android.response.UpdateAddressResponse
import com.fluper.curve_user_android.response.UpdateItemResponse
import com.fluper.curve_user_android.response.YouMustTryResponse
import com.fluper.curve_user_android.ui.home.response.loginModel.UserRequest
import com.fluper.curve_user_android.ui.home.response.restaurant.HomePageRestaurantResponse
import com.fluper.curve_user_android.ui.m6.GetRestaurantCartResponse
import com.fluper.curve_user_android.ui.registration.ui.login.NumberLoginActivity
import com.fluper.curve_user_android.util.CustomLoader
import com.fluper.curve_user_android.util.NetworkUtil
import com.fluper.curve_user_android.util.RetrofitClient
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.util.handleApiResponse
import com.fluper.curve_user_android.util.handleApiResponse1
import com.fluper.curve_user_android.util.showErrorMsg
import com.fluper.curve_user_android.util.showToastC
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.ValueEventListener
import com.google.gson.Gson
import com.licotex.driver.adapter.ChatModel
import com.licotex.driver.adapter.Message
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import okhttp3.MultipartBody
import okhttp3.ResponseBody
import org.json.JSONException
import org.json.JSONObject
import retrofit2.Response
import retrofit2.http.Body
import java.io.IOException


class M1ViewModel : ViewModel() {
    val otpResponse = MutableLiveData<OtpResponse>()


    val mResponseSignup = MutableLiveData<ResponseSignup>()
    var lat = MutableLiveData<Double>()
    var lng = MutableLiveData<Double>()
    val bannerResponse = MutableLiveData<ResponseBannerApi>()
    val responseRestaurantByNear = MutableLiveData<ResponseRestaurantByNear>()
    val responseRestaurantByType = MutableLiveData<ResponseRestaurantByType>()
    val resendotpResponse = MutableLiveData<ResendResponse>()
    val userProfileResponse = MutableLiveData<UserProfileResponse>()
    val deleteProfileResponse = MutableLiveData<DeleteReponse>()
    val responseResHighlight = MutableLiveData<ResponseResHighlight>()
    val responseDashboardBannerResp1 = MutableLiveData<DashboardBannerResp1>()
    val uploadFileResponse = MutableLiveData<ResponseUploadImage>()
    val responseGetCartByRes = MutableLiveData<ResponseGetCartByRes>()
    val homePageResponse = MutableLiveData<HomePageRestaurantResponse>()
    val searchPageResponse = MutableLiveData<HomePageRestaurantResponse>()
    val allRestaurantsPageResponse = MutableLiveData<AllRestaurantResponse>()
    val searchAllRestaurantsResponse = MutableLiveData<SearchResponse>()
    val logoutResponse = MutableLiveData<LogoutResponse>()
    val responseGetItemByCart = MutableLiveData<ResponseGetItemByCart>()
    var responseGetResByCat = MutableLiveData<ResponseGetResByCat>()
    var responseGetBannerByOffer = MutableLiveData<GetBannerOfferResponse>()
    val getCusineResponse = MutableLiveData<GetAllCuisineResponse>()
    val getRestuarntDetailsApi = MutableLiveData<GetRestaurantDetailsResponse>()
    val getRestuarntDetailsMenusApi = MutableLiveData<GetRestuarntMenusResponse>()
    val getRestuarntDetailsItemsApi = MutableLiveData<GetRestaurantItemResponse>()
    val getRestuarntCustomsItemsApi = MutableLiveData<CustomizationResponse>()
    val getUsersAddressResponse = MutableLiveData<GetUsersAddressResponse>()
    val createAddressResponse = MutableLiveData<CreateAddressResponse>()
    val updateAddressResponse = MutableLiveData<UpdateAddressResponse>()
    val deleteAddressResponse = MutableLiveData<DeleteAddressRespon>()
    val getAllOrdersResponse = MutableLiveData<GetAllOrdersResponse>()
    val getOrdersByIdResponse = MutableLiveData<GetOrdersByIdResponse>()
    val getOrderIResponse = MutableLiveData<GetOrdersByIdResponse>()
    val cancelOrderResponse = MutableLiveData<CancelOrderResponse>()
    val filterOrderResponse = MutableLiveData<OrderFilterResponse>()
    val rateOrderResponse = MutableLiveData<RateOrderResponse>()
    val promocodeList = MutableLiveData<PromocodeListResponse>()
    val promocodeAppliedResponse = MutableLiveData<AppliedPromocodeAppliedResponse>()
    val deliveryFareResponse = MutableLiveData<DeliveryFareResponse>()
    val createOrderResponse = MutableLiveData<CreateOrderResponse>()
    val recommendedListResponse = MutableLiveData<RecommendedListResponse>()
    val youmustTryListResponse = MutableLiveData<YouMustTryResponse>()
    val getSupplemenstAllOrdersResponse = MutableLiveData<GetSupplementsAllOrdersResponse>()
    val supplementsOrderByIdResponse = MutableLiveData<SupplementOrderByIdResponse>()
    val getSupplementRateOrderResponse = MutableLiveData<GetSupplemeneRateOrderResponse>()
    val updateItemResponse = MutableLiveData<UpdateItemResponse>()
    val navigateResponse = MutableLiveData<NavigateResponse>()
    val directionMapApiResponse = MutableLiveData<DirectionsResponse>()
    val geocodeResponseApiResponse = MutableLiveData<GeocodeResponse>()
    var menuData = MutableLiveData<GetRestaurantItemResponse.Data.Menu>()
    var recommendedData = MutableLiveData<RecommendedListResponse.Data>()
    var recommendData = MutableLiveData<RecommendedListResponse.Data>()
    var youMustTryData = MutableLiveData<YouMustTryResponse.Data>()
    var logout = MutableLiveData<Boolean>()
    val addToCartResponse = MutableLiveData<AddToCartResponse>()
    val addWishlistResponse = MutableLiveData<AddRemoveWishlistResponse>()
    val getWishListResponse = MutableLiveData<GetWishlistResponse>()
    val getSelectedCartResponse = MutableLiveData<ResponseGetCarts>()
    val getCartData = MutableLiveData<ResponseGetCart>()
    val removeCartResponse = MutableLiveData<DeleteReponse>()
    val removeRestaurantCartResponse = MutableLiveData<DeleteReponse>()
    var resList = mutableStateListOf<AllRestaurantResponse.Data>()
    var subString = mutableListOf<HomePageRestaurantResponse.Data>()
    var mError = MutableLiveData<String>()
    var selectedTypeValue = mutableStateOf(1)
    var color = mutableStateOf("#888888")

    var mProfileImgUrl = mutableStateOf("")
    var selectedAddressId = mutableStateOf("")
    var text = mutableStateOf("")
    var scheduleTime = mutableStateOf("")
    var savedAddress = mutableStateOf("")
    var changeLocation = mutableStateOf("")
    var showBottomBar = mutableStateOf(false)
    var showBottom = mutableStateOf("no")
    var isNetworkAvailable = MutableLiveData<Boolean>(true)
    var progress = MutableLiveData<Boolean>()
    var filterList = ArrayList<String>()
    var error = MutableLiveData<Throwable>()

    val deliveryAmount = mutableStateOf("0")
    val deliveryEstimatedTime = mutableStateOf("0")
    val totalCartRastuarntAmount = mutableStateOf("0")
    val deliveryDiscount = mutableStateOf("0")
    val promoName = mutableStateOf("")
    val promoID = mutableStateOf("")
    val cartInstrcution = mutableStateOf("")
    val orderByID = mutableStateOf("")
    val restID = mutableStateOf("")
    val driverID = mutableStateOf("")
    val cartTypeDeliveryTakeaway = mutableStateOf(1)
    val homeAddress = mutableStateOf<List<Double>>(emptyList())
    val deliveryAddress = mutableStateOf<List<Double>>(emptyList())
    val messagesList = mutableStateListOf<Message>()
    val selectedTabPlacedOrder = mutableStateOf(0)
    val fromWherePromoClick = mutableStateOf("other")

    var aaddressClick = mutableStateOf("order")

    private val _selectedAddress = mutableStateOf<GetUsersAddressResponse.Data?>(null)
    val selectedAddress: State<GetUsersAddressResponse.Data?> = _selectedAddress

    fun selectAddress(address: GetUsersAddressResponse.Data) {
        _selectedAddress.value = address
    }

    private val _rastuarantAddress = mutableStateOf<ResponseGetCartByRes.Data?>(null)
    val rastuarantAddress: State<ResponseGetCartByRes.Data?> = _rastuarantAddress

    fun rastuarantAddress(address: ResponseGetCartByRes.Data) {
        _rastuarantAddress.value = address
    }


    private val _rastuarantGymAddress = mutableStateOf<GetCartScreenResponse.Data?>(null)
    val rastuarantGymAddress: State<GetCartScreenResponse.Data?> = _rastuarantGymAddress

    fun rastuarantGymAddress(address: GetCartScreenResponse.Data) {
        _rastuarantGymAddress.value = address
    }


    private val _rastuarantAddressPackage = mutableStateOf<GetRestaurantCartResponse.Data?>(null)
    val rastuarantAddressPackage: State<GetRestaurantCartResponse.Data?> = _rastuarantAddressPackage

    fun rastuarantAddressPackage(address: GetRestaurantCartResponse.Data) {
        _rastuarantAddressPackage.value = address
    }

    private val _rastuarantAddressAdminPackage =
        mutableStateOf<GetAdminPackageCartResponse.Data?>(null)
    val rastuarantAddressAdminPackage: State<GetAdminPackageCartResponse.Data?> =
        _rastuarantAddressAdminPackage

    fun rastuarantAddressAdminPackage(address: GetAdminPackageCartResponse.Data) {
        _rastuarantAddressAdminPackage.value = address
    }

    private val _addressFrom = mutableStateOf("")
    val addressFrom: State<String> get() = _addressFrom

    // Method to update the location
    fun updateAddress(newAdress: String) {
        _addressFrom.value = newAdress
    }


    private val _selectedIdBanner = MutableLiveData<String>()
    val selectedIdBanner: LiveData<String> get() = _selectedIdBanner

    fun setSelectedIdBanner(id: String) {
        _selectedIdBanner.value = id
    }

    private val _selectedId = MutableLiveData<String>()
    val selectedId: LiveData<String> get() = _selectedId

    fun setSelectedId(id: String) {
        _selectedId.value = id
    }

    private val _distanceKm = MutableLiveData<String>()
    val distanceKm: LiveData<String> get() = _distanceKm

    fun setDistance(id: String) {
        _distanceKm.value = id
    }

    private val _type = MutableLiveData<String>()
    val type: LiveData<String> get() = _type

    fun setType(id: String) {
        _type.value = id
    }


    private val _MenuItemId = MutableLiveData<String>()
    val MenuItemId: LiveData<String> get() = _MenuItemId

    fun setMenuSelectedId(id: String) {
        _MenuItemId.value = id
    }

    private val _quantity = mutableStateOf(0)
    val quantity: State<Int> = _quantity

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


    fun sendUserDetails(request: UserRequest) {
        viewModelScope.launch {
            handleApiResponse(
                call = { RetrofitClient.apiService.sendUserDetails(request) },
                onSuccess = {
                    mResponseSignup.value = it
                    progress.value = false
                },
                onError = {
                    mError.value = it
                    progress.value = false
                })
        }
    }


    fun hitBannerAPI(token: String) {
        viewModelScope.launch {
            handleApiResponse1(
                call = { RetrofitClient.apiService.hitBannerAPI(token) },
                onSuccess = {
                    bannerResponse.value = it
                    progress.value = false
                },
                onError = {
                    mError.value = it
                    progress.value = false
                })
        }
    }

    fun verifyOtp(accessToken: String, otp: String) {
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.verifyOtp(accessToken, OtpRequest(otp))
                Log.e("tag", responseotp.toString())
                if (responseotp.isSuccessful) {
                    progress.value = false
                    // Post the API response back to the UI thread
                    otpResponse.postValue(responseotp.body())
                    Log.e("tag", responseotp.body().toString())

                } else {
                    progress.value = false
                    val errorBody = responseotp.errorBody()?.string()

                    // Handle possible HTTP error
                    otpResponse.postValue(
                        OtpResponse(
                            null,
                            "Failed: ${showErrorMsg(errorBody.toString())}",
                            false
                        )
                    )
                    moveToLogin(errorBody.toString())
                    Log.e("tag", responseotp.errorBody().toString())

                }
            } catch (e: Exception) {
                progress.value = false
                // Handle network or conversion error
                otpResponse.postValue(OtpResponse(null, "Exception: ${e.localizedMessage}", false))
                Log.e("tag", Exception().toString())

            }
        }
    }


    fun resendOtp(accessToken: String) {
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.resendOtp(accessToken)
                Log.e("tag", responseotp.toString())
                if (responseotp.isSuccessful) {
                    progress.value = false
                    // Post the API response back to the UI thread
                    resendotpResponse.postValue(responseotp.body())
                    Log.e("tag", responseotp.body().toString())

                } else {
                    // Handle possible HTTP error
                    progress.value = false
                    resendotpResponse.postValue(
                        ResendResponse(
                            null,
                            "Failed: ${responseotp.errorBody()?.string()}",
                            false
                        )
                    )
                    Log.e("tag", responseotp.errorBody().toString())
                    moveToLogin(responseotp.errorBody().toString())
                }
            } catch (e: Exception) {
                progress.value = false
                // Handle network or conversion error
                resendotpResponse.postValue(
                    ResendResponse(
                        null,
                        "Exception: ${e.localizedMessage}",
                        false
                    )
                )
                Log.e("tag", Exception().toString())
            }
        }
    }

    fun httpGetResponseByCat(id: String, lat: String, lng: String, search: String? = null) {
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.getResByCat(
                    id,
                    lat = lat,
                    long = lng,
                    search = search
                )
                Log.e("tag", responseotp.toString())
                if (responseotp.isSuccessful) {
                    progress.value = false
                    // Post the API response back to the UI thread
                    responseGetResByCat.postValue(responseotp.body())
                    Log.e("tag", responseotp.body().toString())

                } else {
                    // Handle possible HTTP error
                    progress.value = false
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    responseGetResByCat.postValue(
                        ResponseGetResByCat(
                            null,
                            "Failed: ${responseotp.errorBody()?.string()}",
                            false
                        )
                    )
                    Log.e("tag", responseotp.errorBody().toString())
                }
            } catch (e: Exception) {
                progress.value = false
                // Handle network or conversion error
                responseGetResByCat.postValue(
                    ResponseGetResByCat(
                        null,
                        "Failed: ${e.localizedMessage.toString()}",
                        false
                    )
                )
                Log.e("tag", Exception().toString())
            }
        }
    }

    fun getBannerOfferRestaurants(id: String, lat: String, lng: String, search: String) {
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.bannerOrderNow(
                    id,
                    lat = lat,
                    long = lng,
                    search = search
                )
                Log.e("tag", responseotp.toString())
                if (responseotp.isSuccessful) {
                    progress.value = false
                    // Post the API response back to the UI thread
                    responseGetBannerByOffer.postValue(responseotp.body())
                    Log.e("tag", responseotp.body().toString())

                } else {
                    // Handle possible HTTP error
                    progress.value = false
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    responseGetBannerByOffer.postValue(
                        GetBannerOfferResponse(
                            null,
                            "Failed: ${responseotp.errorBody()?.string()}",
                            false
                        )
                    )
                    Log.e("tag", responseotp.errorBody().toString())
                }
            } catch (e: Exception) {
                progress.value = false
                // Handle network or conversion error
                responseGetBannerByOffer.postValue(
                    GetBannerOfferResponse(
                        null,
                        "Failed: ${e.localizedMessage.toString()}",
                        false
                    )
                )
                Log.e("tag", Exception().toString())
            }
        }
    }

    fun uploadUserProfile(userProfileRequest: UserProfileRequest, accessToken: String) {
        viewModelScope.launch {
            try {
                val response =
                    RetrofitClient.apiService.completeUserProfile(accessToken, userProfileRequest)
                if (response.isSuccessful && response.body() != null) {
                    progress.value = false
                    userProfileResponse.postValue(response.body())
                    Log.e("tag --", userProfileResponse.postValue(response.body()).toString())
                    //  userProfileResponse.postValue(UserProfileResponse(null, "Failed: ${response.errorBody()?.string()}", false))
                } else {
                    progress.value = false
                    val error = response.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    userProfileResponse.postValue(
                        UserProfileResponse(
                            false,
                            "Exception: $ ${response.errorBody()?.string()}",
                            null
                        )
                    )
                }
            } catch (e: Exception) {
                Log.d("TAG", "uploadUserProfile****************:${e.localizedMessage}")
                showErrorMsg("${e.localizedMessage}")
                userProfileResponse.postValue(
                    UserProfileResponse(
                        false,
                        "Exception: $  ${e.localizedMessage}",
                        null
                    )
                )
            }
        }
    }

    fun getCartByRes(accessToken: String, id: String) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.getCartByRestaurant(accessToken, id)
                if (response.isSuccessful && response.body() != null) {
                    progress.value = false
                    responseGetCartByRes.postValue(response.body())
                    Log.e("tag --", responseGetCartByRes.postValue(response.body()).toString())
                    //  userProfileResponse.postValue(UserProfileResponse(null, "Failed: ${response.errorBody()?.string()}", false))
                } else {
                    progress.value = false
                    val error = response.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    responseGetCartByRes.postValue(
                        ResponseGetCartByRes(
                            null,
                            "Exception: $ ${response.errorBody()?.string()}",
                            false
                        )
                    )
                }
            } catch (e: Exception) {
                Log.d("TAG", "uploadUserProfile****************:${e.localizedMessage}")
                showErrorMsg("${e.localizedMessage}")
                responseGetCartByRes.postValue(
                    ResponseGetCartByRes(
                        null,
                        "Exception: $ ${e.localizedMessage.toString()}",
                        false
                    )
                )
            }
        }
    }

    var progress2 = MutableLiveData<Boolean>()
    fun updateUserProfile(userProfileRequest: UserProfileRequest, accessToken: String) {
        viewModelScope.launch {
            try {
                val response =
                    RetrofitClient.apiService.updateProfile(accessToken, userProfileRequest)
                if (response.isSuccessful && response.body() != null) {
                    progress2.value = false
                    userProfileResponse.postValue(response.body())
                    Log.e("tag --", userProfileResponse.postValue(response.body()).toString())
                    //  userProfileResponse.postValue(UserProfileResponse(null, "Failed: ${response.errorBody()?.string()}", false))
                } else {
                    progress2.value = false
                    userProfileResponse.postValue(
                        UserProfileResponse(
                            false,
                            "Exception: $ ${response.errorBody()?.string()}",
                            null
                        )
                    )
                    moveToLogin(response.errorBody().toString())
                }
            } catch (e: Exception) {
//                progress.value = false
                userProfileResponse.postValue(
                    UserProfileResponse(
                        false,
                        "Exception: $  ${e.localizedMessage}",
                        null
                    )
                )
            }
        }
    }

    fun deleteProfile(accessToken: String, otp: OtpRequest) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.deleteAccount(accessToken, otp)
                if (response.isSuccessful && response.body() != null) {
                    progress.value = false
                    deleteProfileResponse.postValue(response.body())
                    Log.e("tag --", deleteProfileResponse.postValue(response.body()).toString())
                } else {
                    progress.value = false
                    val error = response.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    deleteProfileResponse.postValue(
                        DeleteReponse(
                            "Exception: $ ${
                                response.errorBody()?.string()
                            }", false
                        )
                    )
                }
            } catch (e: Exception) {
                progress.value = false
            }
        }
    }

    fun httpGetItemByCart(accessToken: String, id: String, restId: String) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.getItemByCart(accessToken, id, restId)
                if (response.isSuccessful && response.body() != null) {
                    progress.value = false
                    responseGetItemByCart.postValue(response.body())
                    Log.e("tag --", responseGetItemByCart.postValue(response.body()).toString())
                } else {
                    progress.value = false
                    /* val error = response.errorBody()?.string() ?: "Unknown error"
                     moveToLogin(error)*/
                    responseGetItemByCart.postValue(
                        ResponseGetItemByCart(
                            null,
                            "Exception: $ ${response.errorBody()?.string()}",
                            false
                        )
                    )
                }
            } catch (e: Exception) {
                progress.value = false
                responseGetItemByCart.postValue(
                    ResponseGetItemByCart(
                        null,
                        "Exception: $ ${e.localizedMessage.toString()}",
                        false
                    )
                )

            }
        }
    }

    fun uploadFile(userUpload: MultipartBody.Part?) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.uploadFile(userUpload)
                if (response.isSuccessful && response.body() != null) {
                    uploadFileResponse.postValue(response.body())
                    //    Log.e("tag --",userProfileResponse.postValue(response.body()).toString())
                    //  userProfileResponse.postValue(UserProfileResponse(null, "Failed: ${response.errorBody()?.string()}", false))
                } else {

                    //     uploadFileResponse.postValue(UserProfileResponse(false, "Exception: $ ${response.errorBody()?.string()}", null))
                }
            } catch (e: Exception) {
                //    userProfileResponse.postValue(UserProfileResponse(false, "Exception: $  ${e.localizedMessage}", null))
            }
        }
    }

    fun httpGetResByType(
        token: String,
        search: String? = null,
        lat: String,
        lon: String,
        deliveryType: String
    ) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.getResByDelivery(
                    token,
                    search = search,
                    lat = lat,
                    lon = lon,
                    deliveryType = deliveryType
                )
                if (response.isSuccessful && response.body() != null) {
                    responseRestaurantByType.postValue(response.body())
                    //    Log.e("tag --",userProfileResponse.postValue(response.body()).toString())
                    //   responseRestaurantByNear.postValue(ResponseRestaurantByNear(null, "Failed: ${response.errorBody()?.string()}", false))
                } else {
                    val error = response.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    responseRestaurantByType.postValue(
                        ResponseRestaurantByType(
                            null,
                            "Exception: $ ${showErrorMsg(error)}",
                            null
                        )
                    )
                }
            } catch (e: Exception) {
                responseRestaurantByType.postValue(
                    ResponseRestaurantByType(
                        null,
                        "Exception: $e",
                        null
                    )
                )
            }
        }
    }

    fun httpGetResHighlight(token: String, id: String) {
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
                    responseResHighlight.postValue(
                        ResponseResHighlight(
                            null, "Exception: $ ${
                                showErrorMsg(
                                    error.toString()
                                )
                            }", null
                        )
                    )
                }
            } catch (e: Exception) {
                responseResHighlight.postValue(ResponseResHighlight(null, "Exception: $e", null))
            }
        }
    }

    fun httpFilterBanners(token: String, service: String) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.getBanners(token, service)
                if (response.isSuccessful && response.body() != null) {
                    responseDashboardBannerResp1.postValue(response.body())
                    //    Log.e("tag --",userProfileResponse.postValue(response.body()).toString())
                    //   responseRestaurantByNear.postValue(ResponseRestaurantByNear(null, "Failed: ${response.errorBody()?.string()}", false))
                } else {
                    val error = response.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    responseDashboardBannerResp1.postValue(
                        DashboardBannerResp1(
                            null,
                            "Exception: $ ${showErrorMsg(error)}",
                            false
                        )
                    )
                }
            } catch (e: Exception) {
                responseDashboardBannerResp1.postValue(
                    DashboardBannerResp1(
                        null,
                        "Exception: $e",
                        false
                    )
                )
            }
        }
    }

    /************home page restaurant api************/
    fun homePageRestaurant(
        accessToken: String,
        lat: String,
        long: String,
        filter: String,
        search: String
    ) {
        viewModelScope.launch {
            try {
                // Make the API call
                val response = RetrofitClient.apiService.getHomePageRestaurant(
                    accessToken,
                    lat,
                    long,
                    filter,
                    search
                )
                // Check if the response is successful and has a non-null body
                if (response.isSuccessful && response.body() != null) {
                    progress.value = false
                    // Post the response body to homePageResponse LiveData
                    homePageResponse.postValue(response.body())
                    // Clear subString and add sorted categories
                    subString.clear()
                    subString.addAll(response.body()?.data?.sortedBy { it.categoryName }
                        ?: arrayListOf())
                } else {
                    // Handle the unsuccessful response
                    progress.value = false
                    val error = response.errorBody()?.string() ?: "Unknown error"
                    Log.d("TAG", "ggggggggggggggHHH: ....$error")
                    moveToLogin(error)
                    homePageResponse.postValue(
                        HomePageRestaurantResponse(
                            null,
                            "Something went wrong, please try again later",
                            false
                        )
                    )
                    Log.e("API Error", error) // Log the error for debugging
                }
            } catch (e: Exception) {
                progress.value = false
                // Handle exceptions
                homePageResponse.postValue(
                    HomePageRestaurantResponse(
                        null,
                        "Exception: ${e.message}",
                        false
                    )
                )
                Log.e("Exception", e.message ?: "Unknown exception") // Log the exception message
            }
        }
    }

    /************search page restaurant api************/
    fun searchPageRestaurant(
        accessToken: String,
        lat: String,
        long: String,
        filter: String,
        search: String
    ) {
        viewModelScope.launch {
            try {
                // Make the API call
                val response = RetrofitClient.apiService.getHomePageRestaurantSearch(
                    accessToken,
                    lat,
                    long,
                    filter,
                    search
                )
                // Check if the response is successful and has a non-null body
                if (response.isSuccessful && response.body() != null) {
                    progress.value = false
                    // Post the response body to homePageResponse LiveData
                    searchPageResponse.postValue(response.body())
                    // Clear subString and add sorted categories
                    subString.clear()
                    subString.addAll(response.body()?.data?.sortedBy { it.categoryName }
                        ?: arrayListOf())
                } else {
                    // Handle the unsuccessful response
                    progress.value = false
                    val error = response.errorBody()?.string() ?: "Unknown error"
                    searchPageResponse.postValue(
                        HomePageRestaurantResponse(
                            null,
                            "Something went wrong, please try again later",
                            false
                        )
                    )
                    Log.e("API Error", error) // Log the error for debugging
                }
            } catch (e: Exception) {
                progress.value = false
                // Handle exceptions
                searchPageResponse.postValue(
                    HomePageRestaurantResponse(
                        null,
                        "Exception: ${e.message}",
                        false
                    )
                )
                Log.e("Exception", e.message ?: "Unknown exception") // Log the exception message
            }
        }
    }

    fun allRestaurantsRestaurant(lat: String, long: String) {
        viewModelScope.launch {
            try {
                // Make the API call
                val response = RetrofitClient.apiService.getAllRestaurants(lat, long)

                // Check if the response is successful and has a non-null body
                if (response.isSuccessful && response.body() != null) {
                    progress.value = false
                    // Post the response body to homePageResponse LiveData
                    allRestaurantsPageResponse.postValue(response.body())
                    CustomLoader.hideLoader()
                    resList.clear()
                    resList.addAll(response.body()!!.data ?: arrayListOf())

                } else {
                    // Handle the unsuccessful response
                    progress.value = false
                    CustomLoader.hideLoader()
                    val error = response.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    allRestaurantsPageResponse.postValue(
                        AllRestaurantResponse(
                            null,
                            "Something went wrong, please try again later",
                            false
                        )
                    )
                    Log.e("API Error", error) // Log the error for debugging
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                // Handle exceptions
                allRestaurantsPageResponse.postValue(
                    AllRestaurantResponse(
                        null,
                        "Exception: ${e.message}",
                        false
                    )
                )
                Log.e("Exception", e.message ?: "Unknown exception") // Log the exception message
            }
        }
    }

    fun searchAllRestaurant(accessToken: String, search: String) {
        viewModelScope.launch {
            try {
                // Make the API call
                val response = RetrofitClient.apiService.searchAllRestaurant(accessToken, search)

                // Check if the response is successful and has a non-null body
                if (response.isSuccessful && response.body() != null) {
                    progress.value = false
                    // Post the response body to homePageResponse LiveData
                    searchAllRestaurantsResponse.postValue(response.body())
                    resList.clear()
                    resList.addAll(response.body()!!.data?.list ?: arrayListOf())
                    //  CustomLoader.hideLoader()

                } else {
                    // Handle the unsuccessful response
                    progress.value = false
                    // CustomLoader.hideLoader()
                    val error = response.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    searchAllRestaurantsResponse.postValue(
                        SearchResponse(
                            null,
                            "Error: ${showErrorMsg(error = error)}",
                            false
                        )
                    )
                    Log.e("API Error", error) // Log the error for debugging
                }
            } catch (e: Exception) {
                //   CustomLoader.hideLoader()
                // Handle exceptions
                searchAllRestaurantsResponse.postValue(
                    SearchResponse(
                        null,
                        "Exception: ${e.message}",
                        false
                    )
                )
                Log.e("Exception", e.message ?: "Unknown exception") // Log the exception message
            }
        }
    }

    fun logoutResponse(accessToken: String) {
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.logout(accessToken)
                Log.e("tag", responseotp.toString())
                if (responseotp.isSuccessful) {
                    // Post the API response back to the UI thread
                    logoutResponse.postValue(responseotp.body())
                    Log.e("tag", responseotp.body().toString())

                } else {
                    // Handle possible HTTP error
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    logoutResponse.postValue(
                        LogoutResponse(
                            "Failed: ${
                                responseotp.errorBody()?.string()
                            }", false
                        )
                    )
                    Log.e("tag", responseotp.errorBody().toString())

                }
            } catch (e: Exception) {
                // Handle network or conversion error
                logoutResponse.postValue(LogoutResponse("Exception: ${e.localizedMessage}", false))
                Log.e("tag", Exception().toString())
            }
        }
    }

    fun getCusinesFilterResponse() {
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.getAllCusinesFilter()
                Log.e("tag", responseotp.toString())
                if (responseotp.isSuccessful) {
                    // Post the API response back to the UI thread
                    getCusineResponse.postValue(responseotp.body())
                    Log.e("tag", responseotp.body().toString())
                } else {
                    // Handle possible HTTP error
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    getCusineResponse.postValue(
                        GetAllCuisineResponse(
                            "Failed: ${
                                responseotp.errorBody()?.string()
                            }", false
                        )
                    )
                    Log.e("tag", responseotp.errorBody().toString())
                }
            } catch (e: Exception) {
                // Handle network or conversion error
                getCusineResponse.postValue(
                    GetAllCuisineResponse(
                        "Exception: ${e.localizedMessage}",
                        false
                    )
                )
                Log.e("tag", Exception().toString())
            }
        }
    }

    ///details section of restaurants
    fun getRestaurantsDetailsApi(accessToken: String, id: String, long: String, lat: String) {
        viewModelScope.launch {
            try {
                val response =
                    RetrofitClient.apiService.getRestaurantDetailsApi(accessToken, id, long, lat)
                if (response.isSuccessful) {
                    // Post the API response back to the UI thread
                    CustomLoader.hideLoader()
                    getRestuarntDetailsApi.postValue(response.body())
                    Log.e("tagbhx", response.body().toString())
                } else {
                    CustomLoader.hideLoader()
                    /*  val error = response.errorBody()?.string() ?: "Unknown error"
                      moveToLogin(error)*/
                    getRestuarntDetailsApi.postValue(
                        GetRestaurantDetailsResponse(
                            "Failed: ${
                                response.errorBody()?.string()
                            }", false
                        )
                    )
                    Log.e("tag", response.errorBody().toString())
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                getRestuarntDetailsApi.postValue(
                    GetRestaurantDetailsResponse(
                        "Exception: ${e.localizedMessage}",
                        false
                    )
                )
                Log.e("tag", Exception().toString())
            }
        }
    }

    fun getRestaurantsDetailsMenusApi(id: String) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.getRestuarantsMenus(id)
                if (response.isSuccessful) {
                    // Post the API response back to the UI thread
                    getRestuarntDetailsMenusApi.postValue(response.body())
                    Log.e("tag", response.body().toString())
                } else {
                    /* val error = response.errorBody()?.string() ?: "Unknown error"
                     moveToLogin(error)*/
                    getRestuarntDetailsMenusApi.postValue(
                        GetRestuarntMenusResponse(
                            "Failed: ${
                                response.errorBody()?.string()
                            }", false
                        )
                    )
                    Log.e("tag", response.errorBody().toString())
                }
            } catch (e: Exception) {

                getRestuarntDetailsMenusApi.postValue(
                    GetRestuarntMenusResponse(
                        "Exception: ${e.localizedMessage}",
                        false
                    )
                )
                Log.e("tag", Exception().toString())
            }
        }
    }

    fun getRestaurantsDetailsItemsApi(
        accessToken: String,
        id: String,
        itemType: String,
        search: String,
        itemId: String
    ) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.getRestuarntItems(
                    accessToken,
                    id,
                    itemType,
                    search,
                    itemId
                )
                if (response.isSuccessful) {
                    CustomLoader.hideLoader()
                    // Post the API response back to the UI thread
                    getRestuarntDetailsItemsApi.postValue(response.body())
                    Log.e("tagjhj", response.body().toString())
                } else {
                    CustomLoader.hideLoader()
                    /*val error = response.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)*/
                    getRestuarntDetailsItemsApi.postValue(
                        GetRestaurantItemResponse(
                            "Failed: ${
                                response.errorBody()?.string()
                            }", false
                        )
                    )
                    Log.e("tag", response.errorBody().toString())
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                getRestuarntDetailsItemsApi.postValue(
                    GetRestaurantItemResponse(
                        "Exception: ${e.localizedMessage}",
                        false
                    )
                )
                Log.e("tag", Exception().toString())
            }
        }
    }

    fun getRestaurantsCustomizationsItemsApi(id: String) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.customizationResItem(id)
                if (response.isSuccessful) {
                    CustomLoader.hideLoader()
                    // Post the API response back to the UI thread
                    getRestuarntCustomsItemsApi.postValue(response.body())
                    Log.e("tag", response.body().toString())
                } else {
                    CustomLoader.hideLoader()
                    val error = response.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    getRestuarntCustomsItemsApi.postValue(
                        CustomizationResponse(
                            "Failed: ${
                                response.errorBody()?.string()
                            }", false
                        )
                    )
                    Log.e("tag", response.errorBody().toString())
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                getRestuarntCustomsItemsApi.postValue(
                    CustomizationResponse(
                        "Exception: ${e.localizedMessage}",
                        false
                    )
                )
                Log.e("tag", Exception().toString())
            }
        }
    }

    fun addToCartApi(accessToken: String, model: AddToCartRequest) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.addToCart(accessToken, model)
                if (response.isSuccessful) {
                    CustomLoader.hideLoader()
                    // Post the API response back to the UI thread
                    addToCartResponse.postValue(response.body())

                    Log.e("tag", response.body().toString())
                } else {
                    CustomLoader.hideLoader()
                    val error = response.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    addToCartResponse.postValue(
                        AddToCartResponse(
                            "Failed: ${
                                response.errorBody()?.string()
                            }", false
                        )
                    )
                    Log.e("tag", response.errorBody().toString())
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                addToCartResponse.postValue(
                    AddToCartResponse(
                        "Exception: ${e.localizedMessage}",
                        false
                    )
                )
                Log.e("tag", Exception().toString())
            }
        }
    }

    fun addToCartCustomizeApi(accessToken: String, model: AddToCartRequest) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.addToCartCustomize(accessToken, model)
                if (response.isSuccessful) {
                    CustomLoader.hideLoader()
                    // Post the API response back to the UI thread
                    addToCartResponse.postValue(response.body())
                    Log.e("tag", response.body().toString())
                } else {
                    CustomLoader.hideLoader()
                    val error = response.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    addToCartResponse.postValue(
                        AddToCartResponse(
                            "Failed: ${
                                response.errorBody()?.string()
                            }", false
                        )
                    )
                    Log.e("tag", response.errorBody().toString())
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                addToCartResponse.postValue(
                    AddToCartResponse(
                        "Exception: ${e.localizedMessage}",
                        false
                    )
                )
                Log.e("tag", Exception().toString())
            }
        }
    }

    fun addRemoveWishListApi(id: String, accessToken: String) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.addRemoveWishListApi(id, accessToken)
                if (response.isSuccessful) {
                    CustomLoader.hideLoader()
                    // Post the API response back to the UI thread
                    addWishlistResponse.postValue(response.body())
                    Log.e("tag", response.body().toString())
                } else {
                    CustomLoader.hideLoader()
                    val errorBody = response.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(errorBody)
                    addWishlistResponse.postValue(
                        AddRemoveWishlistResponse(
                            "Failed: ${
                                response.errorBody()?.string()
                            }", false
                        )
                    )
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                addWishlistResponse.postValue(
                    AddRemoveWishlistResponse(
                        "Exception: ${e.localizedMessage}",
                        false
                    )
                )
                Log.e("tag", Exception().toString())
            }
        }
    }

    fun getWishListApi(accessToken: String) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.getWishlists(accessToken)
                if (response.isSuccessful) {
                    CustomLoader.hideLoader()
                    // Post the API response back to the UI thread
                    getWishListResponse.postValue(response.body())
                    Log.e("tag", response.body().toString())
                } else {
                    CustomLoader.hideLoader()
                    val error = response.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    getWishListResponse.postValue(
                        GetWishlistResponse(
                            "Failed: ${
                                response.errorBody()?.string()
                            }", false
                        )
                    )
                    Log.e("tag", response.errorBody().toString())
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                getWishListResponse.postValue(
                    GetWishlistResponse(
                        "Exception: ${e.localizedMessage}",
                        false
                    )
                )
                Log.e("tag", Exception().toString())
            }
        }
    }

    fun getSelectedCart(id: String, accessToken: String) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.getSelectedCart(id, accessToken)
                if (response.isSuccessful) {
                    CustomLoader.hideLoader()
                    // Post the API response back to the UI thread
                    getSelectedCartResponse.postValue(response.body())
                    Log.e("tag", response.body().toString())
                } else {
                    CustomLoader.hideLoader()
                    /*  val error = response.errorBody()?.string() ?: "Unknown error"
                      moveToLogin(error)*/
                    getSelectedCartResponse.postValue(
                        ResponseGetCarts(
                            null,
                            "Failed: ${response.errorBody()?.string()}",
                            false
                        )
                    )
                    Log.e("tag", response.errorBody().toString())
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                getSelectedCartResponse.postValue(
                    ResponseGetCarts(
                        null,
                        "Exception: ${e.localizedMessage}",
                        false
                    )
                )
                Log.e("tag", Exception().toString())
            }
        }
    }

    fun removeCartResponse(id: String, restId: String, accessToken: String) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.removeCart(
                    id = id,
                    restId = restId,
                    accessToken = accessToken
                )
                if (response.isSuccessful) {
                    CustomLoader.hideLoader()
                    // Post the API response back to the UI thread
                    removeCartResponse.postValue(response.body())
                    Log.e("tag", response.body().toString())
                } else {
                    CustomLoader.hideLoader()
                    val error = response.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    removeCartResponse.postValue(
                        DeleteReponse(
                            "Failed: ${
                                response.errorBody()?.string()
                            }", false
                        )
                    )
                    Log.e("tag", response.errorBody().toString())
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                removeCartResponse.postValue(
                    DeleteReponse(
                        "Exception: ${e.localizedMessage}",
                        false
                    )
                )
                Log.e("tag", Exception().toString())
            }
        }
    }

    fun removeRestaurantCartResponse(id: String, cartId: String, accessToken: String) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.removeRestaurant(
                    id = id,
                    cartId,
                    accessToken = accessToken
                )
                if (response.isSuccessful) {
                    CustomLoader.hideLoader()
                    // Post the API response back to the UI thread
                    removeRestaurantCartResponse.postValue(response.body())
                    Log.e("tag", response.body().toString())
                } else {
                    CustomLoader.hideLoader()
                    val error = response.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    removeRestaurantCartResponse.postValue(
                        DeleteReponse(
                            "Failed: ${
                                response.errorBody()?.string()
                            }", false
                        )
                    )
                    Log.e("tag", response.errorBody().toString())
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                removeRestaurantCartResponse.postValue(
                    DeleteReponse(
                        "Exception: ${e.localizedMessage}",
                        false
                    )
                )
                Log.e("tag", Exception().toString())
            }
        }
    }

    fun getCartData(accessToken: String) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.getCartData(accessToken = accessToken)
                if (response.isSuccessful) {
                    CustomLoader.hideLoader()
                    // Post the API response back to the UI thread
                    getCartData.postValue(response.body())
                    Log.e("tag", response.body().toString())
                } else {
                    CustomLoader.hideLoader()
                    val error = response.errorBody()?.string() ?: "Unknown error"
                    // moveToLogin(error)
                    getCartData.postValue(
                        ResponseGetCart(
                            null,
                            "Failed: ${response.errorBody()?.string()}",
                            false
                        )
                    )
                    Log.e("tag", response.errorBody().toString())
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                getCartData.postValue(
                    ResponseGetCart(
                        null,
                        "Exception: ${e.localizedMessage}",
                        false
                    )
                )
                Log.e("tag", Exception().toString())
            }
        }
    }


    //saved adddresss
    fun getUsersAddress(accessToken: String) {
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.getUsersAddress(accessToken)
                Log.e("tag", responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    getUsersAddressResponse.postValue(responseotp.body())
                    Log.e("tag", responseotp.body().toString())

                } else {
                    // Handle possible HTTP error
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    getUsersAddressResponse.postValue(GetUsersAddressResponse(null))
                    Log.e("tag", responseotp.errorBody().toString())
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                // Handle network or conversion error
                getUsersAddressResponse.postValue(GetUsersAddressResponse(null))
                Log.e("tag", Exception().toString())
            }
        }
    }

    fun createUsersAddress(accessToken: String, model: CreateAddressRequest) {
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.createAddress(accessToken, model)
                Log.e("tag", responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    // Post the API response back to the UI thread
                    createAddressResponse.postValue(responseotp.body())
                    Log.e("tag", responseotp.body().toString())

                } else {
                    // Handle possible HTTP error
                    CustomLoader.hideLoader()
                    val errorBody = responseotp.errorBody()?.string()
                    val errorMessage = errorBody?.let {
                        // Assuming the error is in JSON format and you want to extract the "message" field
                        JSONObject(it).optString("message", "Unknown error")
                    } ?: "Unknown error"
                    showToastC(MyApplication.appContext, errorMessage)
                    createAddressResponse.postValue(
                        CreateAddressResponse(
                            null,
                            "Failed: ${errorMessage}}",
                            false
                        )
                    )
                    Log.e("tag", responseotp.errorBody().toString())
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                // Handle network or conversion error
                createAddressResponse.postValue(
                    CreateAddressResponse(
                        null,
                        "Exception: ${e.localizedMessage}",
                        false
                    )
                )
                Log.e("tag", Exception().toString())
            }
        }
    }

    fun updateUsersAddress(accessToken: String, model: UpdateAddressRequest) {
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.updateAddress(accessToken, model)
                Log.e("tag", responseotp.toString())
                if (responseotp.isSuccessful) {
                    progress.value = false
                    // Post the API response back to the UI thread
                    updateAddressResponse.postValue(responseotp.body())
                    Log.e("tag", responseotp.body().toString())

                } else {
                    // Handle possible HTTP error
                    progress.value = false
                    val errorBody = responseotp.errorBody()?.string()
                    val errorMessage = errorBody?.let {
                        // Assuming the error is in JSON format and you want to extract the "message" field
                        JSONObject(it).optString("message", "Unknown error")
                    } ?: "Unknown error"
                    showToastC(MyApplication.appContext, errorMessage)
                    updateAddressResponse.postValue(
                        UpdateAddressResponse(
                            null,
                            "Failed: ${responseotp.errorBody()?.string()}",
                            false
                        )
                    )
                    /* val error = responseotp.errorBody()?.string() ?: "Unknown error"
                     moveToLogin(error)
                     updateAddressResponse.postValue(UpdateAddressResponse(null,"Failed: ${responseotp.errorBody()?.string()}",false))*/
                    Log.e("tag", responseotp.errorBody().toString())
                }
            } catch (e: Exception) {
                progress.value = false
                // Handle network or conversion error
                updateAddressResponse.postValue(
                    UpdateAddressResponse(
                        null,
                        "Exception: ${e.localizedMessage}",
                        false
                    )
                )
                Log.e("tag", Exception().toString())
            }
        }
    }

    fun deleteUsersAddress(accessToken: String, model: DeleteAddressRequest) {
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.deleteAddress(accessToken, model)
                Log.e("tag", responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    // Post the API response back to the UI thread
                    deleteAddressResponse.postValue(responseotp.body())
                    Log.e("tag", responseotp.body().toString())

                } else {
                    // Handle possible HTTP error
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    deleteAddressResponse.postValue(
                        DeleteAddressRespon(
                            null,
                            "Failed: ${responseotp.errorBody()?.string()}"
                        )
                    )
                    Log.e("tag", responseotp.errorBody().toString())
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                // Handle network or conversion error
                deleteAddressResponse.postValue(
                    DeleteAddressRespon(
                        null,
                        "Exception: $ ${e.localizedMessage}"
                    )
                )
                Log.e("tag", Exception().toString())
            }
        }
    }
    //orders api

    fun getAllOrdersAppi(id: String, filterBy: String, accessToken: String) {
        viewModelScope.launch {
            try {
                val responseotp =
                    RetrofitClient.apiService.getAllOrdersApi(id, filterBy, accessToken)
                Log.e("tag", responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    // Post the API response back to the UI thread
                    getAllOrdersResponse.postValue(responseotp.body())
                    Log.e("tag", responseotp.body().toString())

                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    getAllOrdersResponse.postValue(
                        GetAllOrdersResponse(
                            null,
                            "Failed: ${responseotp.errorBody()?.string()}",
                            false
                        )
                    )
                    Log.e("tag", responseotp.errorBody().toString())
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                // Handle network or conversion error
                getAllOrdersResponse.postValue(
                    GetAllOrdersResponse(
                        null,
                        "Exception: $ ${e.localizedMessage}",
                        false
                    )
                )
                Log.e("tag", Exception().toString())
            }
        }
    }

    fun getOrdersByIdAppi(id: String, accessToken: String) {
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.getOrdersByIdApi(id, accessToken)
                Log.e("tag", responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    getOrdersByIdResponse.postValue(responseotp.body())
                    Log.e("tag", responseotp.body().toString())

                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    getOrdersByIdResponse.postValue(
                        GetOrdersByIdResponse(
                            null,
                            "Failed: ${responseotp.errorBody()?.string()}",
                            false
                        )
                    )
                    Log.e("tag", responseotp.errorBody().toString())
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                // Handle network or conversion error
                getOrdersByIdResponse.postValue(
                    GetOrdersByIdResponse(
                        null,
                        "Exception: $ ${e.localizedMessage}",
                        false
                    )
                )
                Log.e("tag", Exception().toString())
            }
        }
    }

    fun getOrdersByIdAppiiiiii(id: String, accessToken: String) {
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.getOrdersByIdApi(id, accessToken)
                Log.e("tag", responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    // Post the API response back to the UI thread
                    getOrderIResponse.postValue(responseotp.body())
                    Log.e("tag", responseotp.body().toString())

                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    getOrderIResponse.postValue(
                        GetOrdersByIdResponse(
                            null,
                            "Failed: ${responseotp.errorBody()?.string()}",
                            false
                        )
                    )
                    Log.e("tag", responseotp.errorBody().toString())
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                // Handle network or conversion error
                getOrderIResponse.postValue(
                    GetOrdersByIdResponse(
                        null,
                        "Exception: $ ${e.localizedMessage}",
                        false
                    )
                )
                Log.e("tag", Exception().toString())
            }
        }
    }

    fun cancelOrderResponse(id: String, accessToken: String, model: CancelOrderRequest) {
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.cancelOrder(id, accessToken, model)
                Log.e("tag", responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    // Post the API response back to the UI thread
                    cancelOrderResponse.postValue(responseotp.body())
                    Log.e("tag", responseotp.body().toString())

                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    cancelOrderResponse.postValue(
                        CancelOrderResponse(
                            "Failed: ${
                                responseotp.errorBody()?.string()
                            }"
                        )
                    )
                    Log.e("tag", responseotp.errorBody().toString())
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                // Handle network or conversion error
                cancelOrderResponse.postValue(CancelOrderResponse("Exception: $ ${e.localizedMessage}"))
                Log.e("tag", Exception().toString())
            }
        }
    }

    fun filterOrderResponse(userId: String, filterId: String, accessToken: String) {
        viewModelScope.launch {
            try {
                val responseotp =
                    RetrofitClient.apiService.getFilteredOrders(userId, filterId, accessToken)
                Log.e("tag", responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    // Post the API response back to the UI thread
                    filterOrderResponse.postValue(responseotp.body())
                    Log.e("tag", responseotp.body().toString())

                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    filterOrderResponse.postValue(OrderFilterResponse(null))
                    Log.e("tag", responseotp.errorBody().toString())
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                // Handle network or conversion error
                filterOrderResponse.postValue(OrderFilterResponse(null))
                Log.e("tag", Exception().toString())
            }
        }
    }

    fun rateOrderResponse(accessToken: String, model: RateOrderRequest) {
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.rateOrders(accessToken, model)
                Log.e("tag", responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    // Post the API response back to the UI thread
                    rateOrderResponse.postValue(responseotp.body())
                    Log.e("tag", responseotp.body().toString())

                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    rateOrderResponse.postValue(
                        RateOrderResponse(
                            null,
                            "Failed: ${showErrorMsg(error.toString())}",
                            false
                        )
                    )
                    moveToLogin(error)
                    Log.e("tag", responseotp.errorBody().toString())
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                rateOrderResponse.postValue(
                    RateOrderResponse(
                        null,
                        "Failed: ${e.localizedMessage}",
                        false
                    )
                )
                Log.e("tag", Exception().toString())
            }
        }
    }

    fun promocodeListApi(restId: String, accessToken: String) {
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.promocodeListing(restId, accessToken)
                Log.e("tag", responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    // Post the API response back to the UI thread
                    promocodeList.postValue(responseotp.body())
                    Log.e("tag", responseotp.body().toString())

                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    promocodeList.postValue(
                        PromocodeListResponse(
                            null,
                            "Failed: ${responseotp.errorBody()?.string()}",
                            false
                        )
                    )
                    Log.e("tag", responseotp.errorBody().toString())
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                // Handle network or conversion error
                promocodeList.postValue(
                    PromocodeListResponse(
                        null,
                        "Failed: ${e.localizedMessage}",
                        false
                    )
                )
                Log.e("tag", Exception().toString())
            }
        }
    }

    fun promocodeSupplementsListApi(supSellerId: String, accessToken: String) {
        viewModelScope.launch {
            try {
                val responseotp =
                    RetrofitClient.apiService.promocodeListingSupplements(supSellerId, accessToken)
                Log.e("tag", responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    // Post the API response back to the UI thread
                    promocodeList.postValue(responseotp.body())
                    Log.e("tag", responseotp.body().toString())

                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    promocodeList.postValue(
                        PromocodeListResponse(
                            null,
                            "Failed: ${responseotp.errorBody()?.string()}",
                            false
                        )
                    )
                    Log.e("tag", responseotp.errorBody().toString())
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                // Handle network or conversion error
                promocodeList.postValue(
                    PromocodeListResponse(
                        null,
                        "Failed: ${e.localizedMessage}",
                        false
                    )
                )
                Log.e("tag", Exception().toString())
            }
        }
    }


    fun promocodeAppliedApi(accessToken: String, model: AppliedPromocodeRequest) {
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.appliedPromocode(accessToken, model)
                Log.e("tag", responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    // Post the API response back to the UI thread
                    promocodeAppliedResponse.postValue(responseotp.body())
                    Log.e("tag", responseotp.body().toString())

                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    promocodeAppliedResponse.postValue(
                        AppliedPromocodeAppliedResponse(
                            null,
                            responseotp.errorBody().toString(),
                            false
                        )
                    )
                    Log.e("tag", responseotp.errorBody().toString())
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                promocodeAppliedResponse.postValue(
                    AppliedPromocodeAppliedResponse(
                        null,
                        e.localizedMessage,
                        false
                    )
                )
                Log.e("tag", Exception().toString())
            }
        }
    }

    fun promocodeAppliedApiSupplemenst(
        accessToken: String,
        model: AppliedPromocodeSupplementsRequest
    ) {
        viewModelScope.launch {
            try {
                val responseotp =
                    RetrofitClient.apiService.appliedPromocodeSupplements(accessToken, model)
                Log.e("tag", responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    // Post the API response back to the UI thread
                    promocodeAppliedResponse.postValue(responseotp.body())
                    Log.e("tag", responseotp.body().toString())

                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    promocodeAppliedResponse.postValue(
                        AppliedPromocodeAppliedResponse(
                            null,
                            responseotp.errorBody().toString(),
                            false
                        )
                    )
                    Log.e("tag", responseotp.errorBody().toString())
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                promocodeAppliedResponse.postValue(
                    AppliedPromocodeAppliedResponse(
                        null,
                        e.localizedMessage,
                        false
                    )
                )
                Log.e("tag", Exception().toString())
            }
        }
    }

    fun deliveryFareApi(accessToken: String, model: DeliveryFareRequest) {
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.deliveryFare(accessToken, model)
                Log.e("tag", responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    deliveryFareResponse.postValue(responseotp.body())
                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    deliveryFareResponse.postValue(
                        DeliveryFareResponse(
                            null,
                            responseotp.errorBody().toString(),
                            false
                        )
                    )
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                deliveryFareResponse.postValue(
                    DeliveryFareResponse(
                        null,
                        "Exception: ${e.localizedMessage}",
                        false
                    )
                )
                Log.e("tag", Exception().toString())
            }
        }
    }

    fun createOrderApi(accessToken: String, model: CreateOrderRequest) {
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.createuOrder(accessToken, model)
                Log.e("tag", responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    createOrderResponse.postValue(responseotp.body())
                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    createOrderResponse.postValue(
                        CreateOrderResponse(
                            null,
                            responseotp.errorBody().toString(),
                            false
                        )
                    )
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                createOrderResponse.postValue(
                    CreateOrderResponse(
                        null,
                        "Exception: ${e.localizedMessage}",
                        false
                    )
                )
                Log.e("tag", Exception().toString())
            }
        }
    }

    fun createOrderSupplementsApi(accessToken: String, model: CreateOrderSupplementsRequest) {
        viewModelScope.launch {
            try {
                val responseotp =
                    RetrofitClient.apiService.createOrderSupplements(accessToken, model)
                Log.e("tag", responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    createOrderResponse.postValue(responseotp.body())
                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    createOrderResponse.postValue(
                        CreateOrderResponse(
                            null,
                            responseotp.errorBody().toString(),
                            false
                        )
                    )
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                createOrderResponse.postValue(
                    CreateOrderResponse(
                        null,
                        "Exception: ${e.localizedMessage}",
                        false
                    )
                )
                Log.e("tag", Exception().toString())
            }
        }
    }

    fun recommendedListApi(restId: String, accessToken: String, model: SiggestionIteRequest) {
        viewModelScope.launch {
            try {
                val responseotp =
                    RetrofitClient.apiService.recommendedList(restId, accessToken, model)
                Log.e("tag", responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    recommendedListResponse.postValue(responseotp.body())
                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    recommendedListResponse.postValue(
                        RecommendedListResponse(
                            null,
                            responseotp.errorBody().toString(),
                            false
                        )
                    )
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                recommendedListResponse.postValue(
                    RecommendedListResponse(
                        null,
                        "Exception: ${e.localizedMessage}",
                        false
                    )
                )
                Log.e("tag", Exception().toString())
            }
        }
    }

    fun youMustListApi(restId: String, userId: String, accessToken: String) {
        viewModelScope.launch {
            try {
                val responseotp =
                    RetrofitClient.apiService.youMustTryList(restId, userId, accessToken)
                Log.e("tag", responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    youmustTryListResponse.postValue(responseotp.body())
                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    youmustTryListResponse.postValue(
                        YouMustTryResponse(
                            null,
                            responseotp.errorBody().toString(),
                            false
                        )
                    )
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                youmustTryListResponse.postValue(
                    YouMustTryResponse(
                        null,
                        "Exception: ${e.localizedMessage}",
                        false
                    )
                )
                Log.e("tag", Exception().toString())
            }
        }
    }

    fun getSupplementsAllOrders(accessToken: String, filterId: String) {
        viewModelScope.launch {
            try {
                val responseotp =
                    RetrofitClient.apiService.getSupplementsAllOrders(accessToken, filterId)
                Log.e("tag", responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    getSupplemenstAllOrdersResponse.postValue(responseotp.body())
                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    getSupplemenstAllOrdersResponse.postValue(
                        GetSupplementsAllOrdersResponse(
                            null,
                            responseotp.errorBody().toString(),
                            false
                        )
                    )
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                getSupplemenstAllOrdersResponse.postValue(
                    GetSupplementsAllOrdersResponse(
                        null,
                        "Exception: ${e.localizedMessage}",
                        false
                    )
                )
                Log.e("tag", Exception().toString())
            }
        }
    }

    fun supplementsOrdersById(accessToken: String, orderId: String) {
        viewModelScope.launch {
            try {
                val responseotp =
                    RetrofitClient.apiService.supplementsOrdersById(accessToken, orderId)
                Log.e("tag", responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    supplementsOrderByIdResponse.postValue(responseotp.body())
                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    supplementsOrderByIdResponse.postValue(
                        SupplementOrderByIdResponse(
                            null,
                            responseotp.errorBody().toString(),
                            false
                        )
                    )
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                supplementsOrderByIdResponse.postValue(
                    SupplementOrderByIdResponse(
                        null,
                        "Exception: ${e.localizedMessage}",
                        false
                    )
                )
                Log.e("tag", Exception().toString())
            }
        }
    }

    fun getSupplementRateOrder(accessToken: String, orderId: String) {
        viewModelScope.launch {
            try {
                val responseotp =
                    RetrofitClient.apiService.getSupplementRateOrder(accessToken, orderId)
                Log.e("tag", responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    getSupplementRateOrderResponse.postValue(responseotp.body())
                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    getSupplementRateOrderResponse.postValue(
                        GetSupplemeneRateOrderResponse(
                            null,
                            responseotp.errorBody().toString(),
                            false
                        )
                    )
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                getSupplementRateOrderResponse.postValue(
                    GetSupplemeneRateOrderResponse(
                        null,
                        "Exception: ${e.localizedMessage}",
                        false
                    )
                )
                Log.e("tag", Exception().toString())
            }
        }
    }

    fun supplementRateOrder(accessToken: String, model: SupplementRateOrderRequest) {
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.supplementRateOrder(accessToken, model)
                Log.e("tag", responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    rateOrderResponse.postValue(responseotp.body())
                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    rateOrderResponse.postValue(
                        RateOrderResponse(
                            null,
                            responseotp.errorBody().toString(),
                            false
                        )
                    )
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                rateOrderResponse.postValue(
                    RateOrderResponse(
                        null,
                        "Exception: ${e.localizedMessage}",
                        false
                    )
                )
                Log.e("tag", Exception().toString())
            }
        }
    }

    fun supplementCancelOrder(id: String, accessToken: String, model: CancelOrderRequest) {
        viewModelScope.launch {
            try {
                val responseotp =
                    RetrofitClient.apiService.supplementCancelOrder(id, accessToken, model)
                Log.e("tag", responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    cancelOrderResponse.postValue(responseotp.body())
                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    cancelOrderResponse.postValue(
                        CancelOrderResponse(
                            responseotp.errorBody().toString()
                        )
                    )
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                cancelOrderResponse.postValue(CancelOrderResponse("Exception: ${e.localizedMessage}"))
                Log.e("tag", Exception().toString())
            }
        }
    }

    fun updateItemApi(accessToken: String, @Body model: UpdateCartItemsRequest) {
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.updateCartItem(accessToken, model)
                Log.e("tag", responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    updateItemResponse.postValue(responseotp.body())
                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    updateItemResponse.postValue(
                        UpdateItemResponse(
                            null,
                            responseotp.errorBody().toString(),
                            false
                        )
                    )
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                updateItemResponse.postValue(
                    UpdateItemResponse(
                        null,
                        "Exception: ${e.localizedMessage}",
                        false
                    )
                )
                Log.e("tag", Exception().toString())
            }
        }
    }

    fun navigateApi(orderId: String, accessToken: String) {
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.orderNavigation(orderId, accessToken)
                Log.e("tag", responseotp.toString())
                if (responseotp.isSuccessful) {
                    CustomLoader.hideLoader()
                    navigateResponse.postValue(responseotp.body())
                } else {
                    CustomLoader.hideLoader()
                    val error = responseotp.errorBody()?.string() ?: "Unknown error"
                    moveToLogin(error)
                    navigateResponse.postValue(
                        NavigateResponse(
                            null,
                            responseotp.errorBody().toString(),
                            false
                        )
                    )
                }
            } catch (e: Exception) {
                CustomLoader.hideLoader()
                navigateResponse.postValue(
                    NavigateResponse(
                        null,
                        "Exception: ${e.localizedMessage}",
                        false
                    )
                )
                Log.e("tag", Exception().toString())
            }
        }
    }


    fun directionMapApi(origin: String, destination: String, key: String) {
        viewModelScope.launch {
            try {
                val directionResponse =
                    RetrofitClient.placesService.getDirections(origin, destination, key)
                directionMapApiResponse.postValue(directionResponse.body())
            } catch (e: Exception) {
                directionMapApiResponse.postValue(DirectionsResponse(null))
            }
        }
    }

    fun placesId(latlng: String, key: String) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val response: Response<GeocodeResponse> =
                    RetrofitClient.placesService.getPlaceId(latlng, key).execute()
                if (response.isSuccessful) {
                    val geocodeResponse = response.body()
                    geocodeResponse?.let {
                        geocodeResponseApiResponse.postValue(it)
                    } ?: run {
                        geocodeResponseApiResponse.postValue(GeocodeResponse(null))
                    }
                } else {
                    geocodeResponseApiResponse.postValue(GeocodeResponse(null))
                    Log.e("TAG", "Error: ${response.errorBody()?.string()}")
                }
            } catch (e: Exception) {
                Log.e("TAG", "Exception: ${e.message}")
                geocodeResponseApiResponse.postValue(GeocodeResponse(null))
            }
        }
    }

    fun moveToLogin(msg: String) {
        if (msg.contains("Session Expired") || msg.contains("Please provide access token")) {
            logout.value = true
        }
    }

    //chat
    fun chatfetch(dbReference: DatabaseReference) {
        dbReference.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {

                /*  val isUserActive = snapshot.child(newUserId ?: "").child("hasUnreadMessages").getValue(Boolean::class.java)
                  // Handle user active status
                  if (isUserActive == true) {
                      binding.userInactive.text =  "Active"
                      binding.OnlineDot.isVisible=true
                  }
                  else{
                      binding.userInactive.text =   "Inactive"
                      binding.OnlineDot.isVisible=false

                  }*/
                // Handle chat messages
                if (snapshot.child("chat").child("messages").exists()) {
                    messagesList.clear()
                    snapshot.child("chat").child("messages").children.forEach { messageSnapshot ->
                        val senderId =
                            messageSnapshot.child("senderId").getValue(String::class.java) ?: ""
                        val receiverId =
                            messageSnapshot.child("receiverId").getValue(String::class.java) ?: ""
                        val messageTypeValue =
                            messageSnapshot.child("messageType").getValue(Int::class.java) ?: 1
                        val message =
                            messageSnapshot.child("message").getValue(String::class.java) ?: ""
                        val timestamp =
                            messageSnapshot.child("timestamp").getValue(Long::class.java) ?: 0
                        var receiverImage =
                            messageSnapshot.child("receiverImage").getValue(String::class.java)
                        var senderImage =
                            messageSnapshot.child("senderImage").getValue(String::class.java)
                        val messageObject = Message(
                            senderId,
                            receiverId,
                            messageTypeValue,
                            message,
                            timestamp,
                            receiverImage,
                            senderImage
                        )
                        messagesList.add(messageObject)
                    }
                }
            }

            override fun onCancelled(error: DatabaseError) {
                // Handle error
            }
        })

    }


    val cmsManagementResponse = MutableLiveData<CMSResponse>()
    fun cmsManagement(accessToken: String, type: String, service: String) {
        viewModelScope.launch {
            handleApiResponse(
                call = { RetrofitClient.apiService.cmsManagement(accessToken, type, service) },
                onSuccess = {
                    cmsManagementResponse.value = it
                    progress.value = false
                },
                onError = {
                    mError.value = it
                    progress.value = false
                })
        }
    }


    val faqListResponse = MutableLiveData<FaqListResponse>()

    fun faqListResponse(accessToken: String, service: String) {
        viewModelScope.launch {
            handleApiResponse(
                call = { RetrofitClient.apiService.faqList(accessToken, service) },
                onSuccess = {
                    faqListResponse.value = it
                    progress.value = false
                },
                onError = {
                    mError.value = it
                    progress.value = false
                })
        }
    }

    val socialSignupResponse = MutableLiveData<SocialSinupResponse>()
    fun socialSignup(request: SocialSignUpRequest) {
        viewModelScope.launch {
            try {
                val responseotp = RetrofitClient.apiService.socialSignup(request)
                Log.e("tag", responseotp.toString())
                if (responseotp.isSuccessful) {
                    progress.value = false
                    // Post the API response back to the UI thread
                    socialSignupResponse.postValue(responseotp.body())
                    Log.e("tag", responseotp.body().toString())

                } else {
                    progress.value = false
                    val errorBody = responseotp.errorBody()?.string()

                    // Handle possible HTTP error
                    socialSignupResponse.postValue(
                        SocialSinupResponse(
                            null,
                            "Failed: ${showErrorMsg(errorBody.toString())}",
                            false
                        )
                    )
                    moveToLogin(errorBody.toString())
                    Log.e("tag", responseotp.errorBody().toString())

                }
            } catch (e: Exception) {
                progress.value = false
                // Handle network or conversion error
                socialSignupResponse.postValue(
                    SocialSinupResponse(
                        null,
                        "Exception: ${e.localizedMessage}",
                        false
                    )
                )
                Log.e("tag", Exception().toString())

            }
        }
    }

    val historyResponse = MutableLiveData<LoyaltyPointResponse>()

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


}
