package com.fluper.curve_user_android.util

import com.fluper.curve_user_android.request.AddToCartRequest
import com.fluper.curve_user_android.request.AdminPackageAddToCartRequest
import com.fluper.curve_user_android.request.AdminPackageOrderRequest
import com.fluper.curve_user_android.request.CancelOrderRequest
import com.fluper.curve_user_android.request.CreateAddressRequest
import com.fluper.curve_user_android.request.CreateOrderRequest
import com.fluper.curve_user_android.request.CreateOrderSupplementsRequest
import com.fluper.curve_user_android.request.DeleteAddressRequest
import com.fluper.curve_user_android.request.DeliveryFareRequest
import com.fluper.curve_user_android.request.DeliveryFareSupplementsRequest
import com.fluper.curve_user_android.request.FoodPackageRequest
import com.fluper.curve_user_android.request.GetAdminDeliveryFareRequest
import com.fluper.curve_user_android.request.GetDeliveryDarePackageRequest
import com.fluper.curve_user_android.request.GymAddToCartRequest
import com.fluper.curve_user_android.request.GymCheckoutRequest
import com.fluper.curve_user_android.request.GymPromocodeRequest
import com.fluper.curve_user_android.request.GymRateOrderRequest
import com.fluper.curve_user_android.request.MigrateRequest
import com.fluper.curve_user_android.request.MigrateResponse
import com.fluper.curve_user_android.request.OtpRequest
import com.fluper.curve_user_android.request.PackageOrderPlacedRequest
import com.fluper.curve_user_android.request.PackageRateOrdersRequest
import com.fluper.curve_user_android.request.PlayPauseRequest
import com.fluper.curve_user_android.request.RaiseComplaintRequest
import com.fluper.curve_user_android.request.RateOrderRequest
import com.fluper.curve_user_android.request.RenewOrderRequest
import com.fluper.curve_user_android.request.RequestNearBy
import com.fluper.curve_user_android.request.SelectedSubstituteRequest
import com.fluper.curve_user_android.request.SiggestionIteRequest
import com.fluper.curve_user_android.request.SocialSignUpRequest
import com.fluper.curve_user_android.request.SupplementAddToCartRequest
import com.fluper.curve_user_android.request.SupplementRateOrderRequest
import com.fluper.curve_user_android.request.UpdateAddressRequest
import com.fluper.curve_user_android.request.UpdateCartItemsRequest
import com.fluper.curve_user_android.request.UserProfileRequest
import com.fluper.curve_user_android.request.UserProfileResponse
import com.fluper.curve_user_android.response.ActiveOrderResponse
import com.fluper.curve_user_android.response.AddRemoveWishlistResponse
import com.fluper.curve_user_android.response.AddToCartResponse
import com.fluper.curve_user_android.response.AdminAllRestaurantsResponse
import com.fluper.curve_user_android.response.AdminOrderPlacedResponse
import com.fluper.curve_user_android.response.AdminPackMenuResponse
import com.fluper.curve_user_android.response.AdminPackageAddToCartResponse
import com.fluper.curve_user_android.response.AdminPackageGetCartResponse
import com.fluper.curve_user_android.response.AdminPackagesListResponse
import com.fluper.curve_user_android.response.AdminPackagesRestListResponse
import com.fluper.curve_user_android.response.AdminServiceBannerResponse
import com.fluper.curve_user_android.response.AllRestaurantResponse
import com.fluper.curve_user_android.response.AppliedPromocodeAppliedResponse
import com.fluper.curve_user_android.response.AppliedPromocodeRequest
import com.fluper.curve_user_android.response.AppliedPromocodeSupplementsRequest
import com.fluper.curve_user_android.response.AutocompleteResponse
import com.fluper.curve_user_android.response.CMSResponse
import com.fluper.curve_user_android.response.CancelOrderResponse
import com.fluper.curve_user_android.response.CreateAddressResponse
import com.fluper.curve_user_android.response.CreateOrderResponse
import com.fluper.curve_user_android.response.CustomerSupportResponse
import com.fluper.curve_user_android.response.CustomizationResponse
import com.fluper.curve_user_android.response.DashboardBannerResp1
import com.fluper.curve_user_android.response.DeleteAddressRespon
import com.fluper.curve_user_android.response.DeleteReponse
import com.fluper.curve_user_android.response.DeliveryFareResponse
import com.fluper.curve_user_android.response.DirectionsResponse
import com.fluper.curve_user_android.response.FaqListResponse
import com.fluper.curve_user_android.response.FoodPackageAddtoCartResponse
import com.fluper.curve_user_android.response.GeocodeResponse
import com.fluper.curve_user_android.response.GetAdminItemsResponse
import com.fluper.curve_user_android.response.GetAdminPackageCartResponse
import com.fluper.curve_user_android.response.GetAllCuisineResponse
import com.fluper.curve_user_android.response.GetAllOrdersResponse
import com.fluper.curve_user_android.response.GetAllSellersListResponse
import com.fluper.curve_user_android.response.GetBannerOfferResponse
import com.fluper.curve_user_android.response.GetCalenderViewResponse
import com.fluper.curve_user_android.response.GetCartScreenResponse
import com.fluper.curve_user_android.response.GetDeliveryFarePackageResponse
import com.fluper.curve_user_android.response.GetOrdersByIdResponse
import com.fluper.curve_user_android.response.GetRestaurantDetailsResponse
import com.fluper.curve_user_android.response.GetRestaurantItemResponse
import com.fluper.curve_user_android.response.GetRestuarntMenusResponse
import com.fluper.curve_user_android.response.GetSelectedCartResponse
import com.fluper.curve_user_android.response.GetSingleRestCartResponse
import com.fluper.curve_user_android.response.GetSupplemeneRateOrderResponse
import com.fluper.curve_user_android.response.GetSupplementBndleResponse
import com.fluper.curve_user_android.response.GetSupplementBundleDetailsResponse
import com.fluper.curve_user_android.response.GetSupplementDetailResponse
import com.fluper.curve_user_android.response.GetSupplementProductDetailResponse
import com.fluper.curve_user_android.response.GetSupplementProductResponse
import com.fluper.curve_user_android.response.GetSupplementRemoveDataResponse
import com.fluper.curve_user_android.response.GetUsersAddressResponse
import com.fluper.curve_user_android.response.GetWishlistResponse
import com.fluper.curve_user_android.response.LogoutResponse
import com.fluper.curve_user_android.response.NavigateResponse
import com.fluper.curve_user_android.response.OrderFilterResponse
import com.fluper.curve_user_android.response.OtpResponse
import com.fluper.curve_user_android.response.PackageGetRatingResponse
import com.fluper.curve_user_android.response.PackageMenuResponse
import com.fluper.curve_user_android.response.PackageOrderDetailsResponse
import com.fluper.curve_user_android.response.PackageOrderPlacedResponse
import com.fluper.curve_user_android.response.PackagePromocodeListResponse
import com.fluper.curve_user_android.response.PackageRateOrdersResponse
import com.fluper.curve_user_android.response.PastOrdersResponse
import com.fluper.curve_user_android.response.PlaceDetailsResponse
import com.fluper.curve_user_android.response.PlayPauseResponse
import com.fluper.curve_user_android.response.PromocodeListResponse
import com.fluper.curve_user_android.response.RateOrderResponse
import com.fluper.curve_user_android.response.RecommendedListResponse
import com.fluper.curve_user_android.response.RenewOrderResponse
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
import com.fluper.curve_user_android.response.RestaurantDetailPackagesListResponse
import com.fluper.curve_user_android.response.RestaurantMultiplePackagessCartResponse
import com.fluper.curve_user_android.response.RestaurantPackageDetailResponse
import com.fluper.curve_user_android.response.RestaurantPackageListResponse
import com.fluper.curve_user_android.response.SearchResponse
import com.fluper.curve_user_android.response.SelectSubstituteResponse
import com.fluper.curve_user_android.response.SuveyResponse
import com.fluper.curve_user_android.response.UpdateAddressResponse
import com.fluper.curve_user_android.response.UpdateItemResponse
import com.fluper.curve_user_android.response.YouMustTryResponse
import com.fluper.curve_user_android.response.GetSupplementSellerListResponse
import com.fluper.curve_user_android.response.GetSupplementWishListResponse
import com.fluper.curve_user_android.response.GetSupplementsAllOrdersResponse
import com.fluper.curve_user_android.response.GymAddToCartResponse
import com.fluper.curve_user_android.response.GymAppliedPromocodeResponse
import com.fluper.curve_user_android.response.GymBannerOfferResponse
import com.fluper.curve_user_android.response.GymCategoryWiseResponse
import com.fluper.curve_user_android.response.GymHomePageResponse
import com.fluper.curve_user_android.response.GymMultipleItemsResponse
import com.fluper.curve_user_android.response.GymPackagePlacedResponse
import com.fluper.curve_user_android.response.GymPackagesDetailResponse
import com.fluper.curve_user_android.response.GymPromocodelistResponse
import com.fluper.curve_user_android.response.GymWishlistResponse
import com.fluper.curve_user_android.response.LoyaltyPointResponse
import com.fluper.curve_user_android.response.MultiCartListResponse
import com.fluper.curve_user_android.response.RaiseCompalaintResponse
import com.fluper.curve_user_android.response.SelectedGymItemResponse
import com.fluper.curve_user_android.response.SocialSinupResponse
import com.fluper.curve_user_android.response.SupplementAddToCartResponse
import com.fluper.curve_user_android.response.SupplementBannerOfferResponse
import com.fluper.curve_user_android.response.SupplementCartScreenResponse
import com.fluper.curve_user_android.response.SupplementCategoryWiseResponse
import com.fluper.curve_user_android.response.SupplementOrderByIdResponse
import com.fluper.curve_user_android.response.SupplementSelectedCartResponse
import com.fluper.curve_user_android.response.SupplementSuggestionListResponse
import com.fluper.curve_user_android.ui.home.response.loginModel.UserRequest
import com.fluper.curve_user_android.ui.home.response.restaurant.HomePageRestaurantResponse
import com.fluper.curve_user_android.ui.m5.RestaurantPackageByCategoryResponse
import com.fluper.curve_user_android.ui.m6.GetRestaurantCartResponse
import io.reactivex.Observable
import okhttp3.MultipartBody
import retrofit2.Call
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.HTTP
import retrofit2.http.Header
import retrofit2.http.Multipart
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Part
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiInterface {
    @POST("user/auth/users")
    suspend fun sendUserDetails(@Body userRequest: UserRequest): Response<ResponseSignup>

    @POST("user/auth/users/otp")
    suspend fun verifyOtp(
        @Header("accessToken") accessToken: String,
        @Body otpRequest: OtpRequest
    ): Response<OtpResponse>

    @GET("user/auth/users/otp")
    suspend fun resendOtp(@Header("accessToken") accessToken: String): Response<ResendResponse>

    @PATCH("user/auth/profileComplete")
    suspend fun completeUserProfile(
        @Header("accessToken") accessToken: String,
        @Body userProfileRequest: UserProfileRequest
    ): Response<UserProfileResponse>

    @POST("user/auth/updateUser")
    suspend fun updateProfile(
        @Header("accessToken") accessToken: String,
        @Body userProfileRequest: UserProfileRequest
    ): Response<UserProfileResponse>

    @POST("user/auth/deleteUser")
    suspend fun deleteAccount(
        @Header("accessToken") accessToken: String,
        @Body otp: OtpRequest
    ): Response<DeleteReponse>

    @Multipart
    @POST("user/auth/uploadFile")
    suspend fun uploadFile(
        @Part() upload_user_file: MultipartBody.Part? = null
    ): Response<ResponseUploadImage>

    @GET("user/dashboard/banner")
    suspend fun hitBannerAPI(@Header("accessToken") accessToken: String): Response<ResponseBannerApi>

    @POST("user/dashboard/nearByRestaurant")
    suspend fun getRestaurantNearBy(
        @Header("accessToken") accessToken: String,
        @Body request: RequestNearBy
    ): Response<ResponseRestaurantByNear>


    @GET("user/dashboard/restaurantListByDeliveryType")
    suspend fun getResByDelivery(
        @Header("accessToken") accessToken: String,
        @Query("search") search: String?,
        @Query("lat") lat: String?,
        @Query("long") lon: String?,
        @Query("deliveryType") deliveryType: String?,
    ): Response<ResponseRestaurantByType>

    @GET("/maps/api/place/autocomplete/json")
    suspend fun autocompletePlaces(
        @Query("input") input: String,
        @Query("key") apiKey: String,
        @Query("types") types: String = "establishment"
    ): AutocompleteResponse

    //geocode

    //placesId
    @GET("geocode/json")
    fun getPlaceId(
        @Query("latlng") latlng: String,
        @Query("key") apiKey: String
    ): Call<GeocodeResponse>

    //direction api key
    @GET("maps/api/directions/json")
    suspend fun getDirections(
        @Query("origin") origin: String,
        @Query("destination") destination: String,
        @Query("key") apiKey: String
    ): Response<DirectionsResponse>

    @GET("/maps/api/place/details/json")
    suspend fun getPlaceDetails(
        @Query("place_id") placeId: String,
        @Query("key") apiKey: String
    ): PlaceDetailsResponse

    @GET("user/restaurants/{id}/highlights")
    suspend fun getResHighlight(
        @Header("accessToken") accessToken: String,
        @Path("id") id: String
    ): Response<ResponseResHighlight>


    @FormUrlEncoded
    @POST("user/dashboard/banner")
    suspend fun getBanners(
        @Header("accessToken") accessToken: String,
        @Field("serviceType") serviceType: String
    ): Response<DashboardBannerResp1>

    /**********homepage restaurant************/
    @GET("user/restaurants/getHomePageRestaurant")
    suspend fun getHomePageRestaurant(
        @Header("accessToken") accessToken: String,
        @Query("lat") latitude: String,
        @Query("long") longitude: String,
        @Query("cuisine") cuisine: String,
        @Query("search") search: String,
    ): Response<HomePageRestaurantResponse>

    @GET("user/restaurants/getHomePageRestaurant")
    suspend fun getHomePageRestaurantSearch(
        @Header("accessToken") accessToken: String,
        @Query("lat") latitude: String,
        @Query("long") longitude: String,
        @Query("cuisine") cuisine: String,
        @Query("search") search: String,
    ): Response<HomePageRestaurantResponse>

    /*************All restaurants api*************/
    @GET("user/restaurants/getAllRestaurants")
    suspend fun getAllRestaurants(
        @Query("lat") latitude: String, @Query("long") longitude: String
    ): Response<AllRestaurantResponse>

    @GET("user/restaurant/restaurantSearch")
    suspend fun searchAllRestaurant(
        @Header("accessToken") accessToken: String,
        @Query("search") search: String
    ): Response<SearchResponse>

    @GET("user/auth/logout")
    suspend fun logout(@Header("accessToken") accessToken: String): Response<LogoutResponse>

    @GET("user/restaurants/getRes-cuisine-category")
    suspend fun getAllCusinesFilter(): Response<GetAllCuisineResponse>

    /**********detail page************/
    @GET("user/restaurants/{id}")
    suspend fun getRestaurantDetailsApi(
        @Header("accessToken") accessToken: String,
        @Path("id") id: String,
        @Query("long") long: String,
        @Query("lat") lat: String
    ): Response<GetRestaurantDetailsResponse>

    @GET("user/restaurants/{id}/menus")
    suspend fun getRestuarantsMenus(@Path("id") id: String): Response<GetRestuarntMenusResponse>

    @GET("user/restaurants/{id}/items")
    suspend fun getRestuarntItems(
        @Header("accessToken") accessToken: String,
        @Path("id") id: String,
        @Query("itemType") itemType: String,
        @Query("search") search: String,
        @Query("itemId") itemId: String
    ): Response<GetRestaurantItemResponse>

    //customizations
    @GET("user/restaurants/items/{id}")
    suspend fun customizationResItem(@Path("id") id: String): Response<CustomizationResponse>

    //add to cart
    @POST("user/carts")
    suspend fun addToCart(
        @Header("accessToken") accessToken: String, @Body model: AddToCartRequest
    ): Response<AddToCartResponse>

    @POST("user/carts/customize")
    suspend fun addToCartCustomize(
        @Header("accessToken") accessToken: String,
        @Body model: AddToCartRequest
    ): Response<AddToCartResponse>

    @POST("user/wishlists/{id}")
    suspend fun addRemoveWishListApi(
        @Path("id") id: String,
        @Header("accessToken") accessToken: String
    ): Response<AddRemoveWishlistResponse>

    @GET("user/wishlists")
    suspend fun getWishlists(@Header("accessToken") accessToken: String): Response<GetWishlistResponse>

    @GET("user/carts/{id}/view")
    suspend fun getSelectedCart(
        @Path("id") id: String,
        @Header("accessToken") accessToken: String
    ): Response<ResponseGetCarts>


    //this one
    @DELETE("user/carts/items/{id}/{restId}")
    suspend fun removeCart(
        @Path("id") id: String,
        @Path("restId") restId: String,
        @Header("accessToken") accessToken: String
    ): Response<DeleteReponse>

    @DELETE("user/carts/{id}/restaurant/{cartId}")
    suspend fun removeRestaurant(
        @Path("id") id: String, @Path("cartId") cartId: String,
        @Header("accessToken") accessToken: String
    ): Response<DeleteReponse>

    @GET("user/carts")
    suspend fun getCartData(@Header("accessToken") accessToken: String): Response<ResponseGetCart>

    @GET("user/carts/{id}/list")
    suspend fun getCartByRestaurant(
        @Header("accessToken") accessToken: String,
        @Path("id") id: String
    ): Response<ResponseGetCartByRes>


    //this one
    @GET("user/carts/items/{id}/{restId}")
    suspend fun getItemByCart(
        @Header("accessToken") accessToken: String,
        @Path("id") id: String,
        @Path("restId") restId: String,
    ): Response<ResponseGetItemByCart>

    @GET("user/restaurants/{id}/category")
    suspend fun getResByCat(
        @Path("id") id: String,
        @Query("long") long: String,
        @Query("lat") lat: String,
        @Query("search") search: String?,
    ): Response<ResponseGetResByCat>


    @GET("user/restaurants/{id}/offers")
    suspend fun bannerOrderNow(
        @Path("id") id: String,
        @Query("long") long: String,
        @Query("lat") lat: String,
        @Query("search") search: String
    ): Response<GetBannerOfferResponse>

    //address api's
    @GET("user/address/")
    suspend fun getUsersAddress(@Header("accessToken") accessToken: String): Response<GetUsersAddressResponse>

    @POST("user/address/")
    suspend fun createAddress(
        @Header("accessToken") accessToken: String,
        @Body model: CreateAddressRequest
    ): Response<CreateAddressResponse>

    @PUT("user/address/updateAddress")
    suspend fun updateAddress(
        @Header("accessToken") accessToken: String,
        @Body model: UpdateAddressRequest
    ): Response<UpdateAddressResponse>

    @HTTP(method = "DELETE", path = "user/address/deleteAddress", hasBody = true)
    suspend fun deleteAddress(
        @Header("accessToken") accessToken: String,
        @Body model: DeleteAddressRequest
    ): Response<DeleteAddressRespon>

    //orders api
    @GET("user/order/myAllOrders/{userId}/{filterBy}")
    suspend fun getAllOrdersApi(
        @Path("userId") id: String,
        @Path("filterBy") filterBy: String,
        @Header("accessToken") accessToken: String
    ): Response<GetAllOrdersResponse>

    @GET("user/order/{id}")
    suspend fun getOrdersByIdApi(
        @Path("id") id: String,
        @Header("accessToken") accessToken: String
    ): Response<GetOrdersByIdResponse>

    @POST("user/order/cancel/{id}")
    suspend fun cancelOrder(
        @Path("id") id: String,
        @Header("accessToken") accessToken: String,
        @Body model: CancelOrderRequest
    ): Response<CancelOrderResponse>

    @GET("user/order/filteredOrders/{userId}/{filterBy}")
    suspend fun getFilteredOrders(
        @Path("userId") userId: String,
        @Path("filterBy") filterBy: String,
        @Header("accessToken") accessToken: String
    ): Response<OrderFilterResponse>

    @POST("user/restaurants/restaurantRating")
    suspend fun rateOrders(
        @Header("accessToken") accessToken: String,
        @Body model: RateOrderRequest
    ): Response<RateOrderResponse>

    @GET("user/offer/offerListInDetail")
    suspend fun promocodeListing(
        @Query("restId") restId: String,
        @Header("accessToken") accessToken: String
    ): Response<PromocodeListResponse>

    @POST("user/carts/getDiscountAmount")
    suspend fun appliedPromocode(
        @Header("accessToken") accessToken: String,
        @Body model: AppliedPromocodeRequest
    ): Response<AppliedPromocodeAppliedResponse>

    //discount fee in address selection
    @POST("user/carts/getDeliveryFare")
    suspend fun deliveryFare(
        @Header("accessToken") accessToken: String,
        @Body model: DeliveryFareRequest
    ): Response<DeliveryFareResponse>

    //create order
    @POST("user/order")
    suspend fun createuOrder(
        @Header("accessToken") accessToken: String,
        @Body model: CreateOrderRequest
    ): Response<CreateOrderResponse>

    @POST("user/dashboard/suggestedItems/{restId}")
    suspend fun recommendedList(
        @Path("restId") restId: String,
        @Header("accessToken") accessToken: String, @Body model: SiggestionIteRequest
    ): Response<RecommendedListResponse>

    @GET("user/dashboard/mustTryItems/{restId}/{userId}")
    suspend fun youMustTryList(
        @Path("restId") restId: String,
        @Path("userId") userId: String, @Header("accessToken") accessToken: String
    ): Response<YouMustTryResponse>

    @PATCH("user/carts/customizeCartItems")
    suspend fun updateCartItem(
        @Header("accessToken") accessToken: String,
        @Body model: UpdateCartItemsRequest
    ): Response<UpdateItemResponse>

    @GET("user/order/deliveryDataByOrderId/{orderId}")
    suspend fun orderNavigation(
        @Path("orderId") orderId: String,
        @Header("accessToken") accessToken: String
    ): Response<NavigateResponse>


    //food package
    @GET("user/restaurants/foodPackage/getRestPackageList")
    suspend fun getRestuarntPackageList(
        @Query("long") long: String,
        @Query("lat") lat: String,
        @Query("search") search: String,
        @Query("caloricIntake") caloricIntake: String,
        @Query("goal") goal: String,
        @Header("accessToken") accessToken: String
    ): Response<RestaurantPackageListResponse>

    @GET("user/restaurants/foodPackage/{id}/getRestByCategory")
    suspend fun getRestaurantPackageByCategory(
        @Path("id") id: String,
        @Query("lat") lat: String,
        @Query("long") long: String,
        @Query("search") search: String,
        @Header("accessToken") accessToken: String
    ): Response<RestaurantPackageByCategoryResponse>

    @GET("user/restaurants/{id}")
    suspend fun getRestaurantPackageDetail(
        @Path("id") id: String, @Query("lat") lat: String,
        @Query("long") long: String, @Header("accessToken") accessToken: String
    ): Response<RestaurantPackageDetailResponse>

    @GET("user/restaurants/foodPackage/getRestPackages")
    suspend fun getRestaurantPackageDetailPackagess(
        @Query("restId") restId: String,
        @Query("caloricIntake") caloricIntake: String,
        @Query("goal") goal: String,
        @Header("accessToken") accessToken: String
    ): Response<RestaurantDetailPackagesListResponse>

    @POST("user/carts/foodPackage")
    suspend fun foodPackageAddtocart(
        @Header("accessToken") accessToken: String,
        @Body model: FoodPackageRequest
    ): Response<FoodPackageAddtoCartResponse>

    @GET("user/carts/getSingleRestCart")
    suspend fun foodPackageSingleSelectedCart(
        @Query("restId") restId: String,
        @Header("accessToken") accessToken: String
    ): Response<GetSingleRestCartResponse>

    @GET("user/carts/foodPackage")
    suspend fun getMultipleRestaurantPackagesList(@Header("accessToken") accessToken: String): Response<RestaurantMultiplePackagessCartResponse>

    @DELETE("user/carts/foodPackage/{restId}/restaurant/{cartId}")
    suspend fun deleteRestaurantPackage(
        @Path("restId") restId: String,
        @Path("cartId") cartId: String,
        @Header("accessToken") accessToken: String
    ): Response<DeleteReponse>

    @GET("user/restaurants/adminPackage/getAdminPackageList")
    suspend fun getAdminPackages(
        @Query("long") long: String,
        @Query("lat") lat: String,
        @Query("search") search: String,
        @Query("duration") duration: String,
        @Query("offerId") bannerId: String,
        @Header("accessToken") accessToken: String
    ): Response<AdminPackagesListResponse>

    @GET("user/restaurants/adminPackage/getAdminPackageRestList")
    suspend fun getAdminPackagesRestList(
        @Query("long") long: String,
        @Query("lat") lat: String,
        @Query("packageId") packageId: String,
        @Query("offerId") offerId: String,
        @Header("accessToken") accessToken: String
    ): Response<AdminPackagesRestListResponse>

    @GET("user/restaurants/adminPackage/getServiceBannerList")
    suspend fun getAdminServiceBanner(@Header("accessToken") accessToken: String): Response<AdminServiceBannerResponse>

    @POST("user/carts/adminPackage")
    suspend fun adminPackageAddToCart(
        @Header("accessToken") accessToken: String,
        @Body model: AdminPackageAddToCartRequest
    ): Response<AdminPackageAddToCartResponse>

    @GET("user/carts/getSingleAdminPackCart")
    suspend fun adminPackageGetSelectedCart(
        @Header("accessToken") accessToken: String,
        @Query("packageId") packageId: String
    ): Response<AdminPackageGetCartResponse>

    @GET("user/carts/adminPackage")
    suspend fun itemsAdminGetList(@Header("accessToken") accessToken: String): Response<GetAdminItemsResponse>

    @DELETE("user/carts/adminPackage/{packageId}/{cartId}")
    suspend fun deleteAdminItems(
        @Header("accessToken") accessToken: String, @Path("packageId") packageId: String,
        @Path("cartId") cartId: String
    ): Response<DeleteReponse>

    @GET("user/restaurants/adminPackage/restCategoriesList")
    suspend fun adminPackMenu(
        @Query("restId") restId: String,
        @Query("packageId") packageId: String,
        @Header("accessToken") accessToken: String
    ): Response<AdminPackMenuResponse>

    //survey api
    @GET("user/restaurants/package/userSurveyCalculation")
    suspend fun surveyCalculation(
        @Query("gender") gender: String,
        @Query("age") age: String,
        @Query("height") height: String,
        @Query("presentWeight") presentWeight: String,
        @Query("activityLevel") activityLevel: String,
        @Query("goal") goal: String,
        @Query("long") long: String,
        @Query("lat") lat: String,
        @Header("accessToken") accessToken: String
    ): Response<SuveyResponse>


    //m6

    @GET("user/carts/foodPackage/{restId}/view")
    suspend fun getRestaurantCart(
        @Path("restId") restId: String,
        @Header("accessToken") accessToken: String
    ): Response<GetRestaurantCartResponse>

    @POST("user/carts/getFoodPackageDeliveryFare")
    suspend fun getDeliveryFarePackage(
        @Header("accessToken") accessToken: String,
        @Body model: GetDeliveryDarePackageRequest
    ): Response<GetDeliveryFarePackageResponse>

    @GET("user/offer/offerListInDetail")
    suspend fun getPackagePromocodeList(
        @Query("restId") restId: String,
        @Header("accessToken") accessToken: String
    ): Response<PackagePromocodeListResponse>

    @POST("user/order/packageOrder")
    suspend fun packageOrderPlaced(
        @Header("accessToken") accessToken: String,
        @Body model: PackageOrderPlacedRequest
    ): Response<PackageOrderPlacedResponse>

    @GET("user/carts/getSingleAdminPackCart")
    suspend fun getAdminPackageRastaurant(
        @Query("packageId") packageId: String,
        @Header("accessToken") accessToken: String,
    ): Response<GetAdminPackageCartResponse>

    @POST("user/carts/getAdminPackageDeliveryFare")
    suspend fun getAdminDeliveryFare(
        @Header("accessToken") accessToken: String,
        @Body model: GetAdminDeliveryFareRequest
    ): Response<GetDeliveryFarePackageResponse>

    @POST("user/order/adminPackageOrder")
    suspend fun adminPackageOrderPlaced(
        @Header("accessToken") accessToken: String,
        @Body model: AdminPackageOrderRequest
    ): Response<AdminOrderPlacedResponse>

    @GET("user/order/myAllActivePackageOrders/{userId}")
    suspend fun getActiveOrder(
        @Header("accessToken") accessToken: String,
        @Path("userId") userId: String
    ): Response<ActiveOrderResponse>

    @GET("user/order/myAllPastPackageOrders/{userId}")
    suspend fun getPastOrders(
        @Header("accessToken") accessToken: String,
        @Path("userId") userId: String
    ): Response<PastOrdersResponse>

    @GET("user/order/adminPackageOrderRestaurants/{id}")
    suspend fun getAdminAllRestautants(
        @Header("accessToken") accessToken: String,
        @Path("id") id: String
    ): Response<AdminAllRestaurantsResponse>

    @GET("user/order/calenderView/{packageOrderId}/{restId}")
    suspend fun calenderView(
        @Path("packageOrderId") packageOrderId: String,
        @Path("restId") restId: String,
        @Header("accessToken") accessToken: String
    ): Response<GetCalenderViewResponse>

    @POST("user/order/rateOrder")
    suspend fun packageRateOrders(
        @Header("accessToken") accessToken: String,
        @Body model: PackageRateOrdersRequest
    ): Response<PackageRateOrdersResponse>

    @GET("user/order/getOrderRating/{orderId}")
    suspend fun packageGetRatingOrders(
        @Header("accessToken") accessToken: String,
        @Path("orderId") orderId: String
    ): Response<PackageGetRatingResponse>

    @POST("user/order/renewOrder")
    suspend fun renewOrder(
        @Header("accessToken") accessToken: String,
        @Body model: RenewOrderRequest
    ): Response<RenewOrderResponse>

    @GET("user/order/orderDetail/{orderId}/{restId}")
    suspend fun packageOrderDetails(
        @Header("accessToken") accessToken: String,
        @Path("orderId") orderId: String,
        @Path("restId") restId: String
    ): Response<PackageOrderDetailsResponse>

    @GET("user/order/menuDetails/{orderId}/{restId}")
    suspend fun packageMenu(
        @Header("accessToken") accessToken: String,
        @Path("orderId") orderId: String,
        @Path("restId") restId: String
    ): Response<PackageMenuResponse>

    @PATCH("user/order/shuffleMenu/{orderId}/{restId}/{categoryId}")
    suspend fun shuffleMenu(
        @Header("accessToken") accessToken: String,
        @Path("orderId") orderId: String,
        @Path("restId") restId: String,
        @Path("categoryId") categoryId: String
    ): Response<PackageMenuResponse>

    @PATCH("user/order/selectSubstituteItem")
    suspend fun selectSubstituteItem(
        @Header("accessToken") accessToken: String,
        @Body model: SelectedSubstituteRequest
    ): Response<SelectSubstituteResponse>

    @PATCH("user/order/playPausePackage")
    suspend fun getPlayPausePackage(
        @Header("accessToken") accessToken: String,
        @Body model: PlayPauseRequest
    ): Response<PlayPauseResponse>

    @POST("user/order/migratePackage")
    fun migratePackage(
        @Header("accessToken") accessToken: String, @Body model: MigrateRequest
    ): Observable<MigrateResponse>

    //supplements
    @GET("user/supplement/getSupplementSellerList")
    suspend fun getSupplementSellerList(
        @Header("accessToken") accessToken: String,
        @Query("lat") latitude: String,
        @Query("long") longitude: String,
        @Query("search") search: String,
    ): Response<GetSupplementSellerListResponse>

    @GET("user/supplement/getAllSupplementSellers")
    suspend fun getSupplementAllSellerList(
        @Header("accessToken") accessToken: String,
        @Query("lat") latitude: String,
        @Query("long") longitude: String,
        @Query("search") search: String,
    ): Response<GetAllSellersListResponse>

    @GET("user/supplement/{categoryId}/getSupplementSellerList")
    suspend fun getSupplementCatrgorywise(
        @Header("accessToken") accessToken: String,
        @Path("categoryId") categoryId: String,
        @Query("lat") latitude: String,
        @Query("long") longitude: String,
        @Query("search") search: String,
    ): Response<SupplementCategoryWiseResponse>

    @GET("user/supplement/getSupSellerDetail/{sellerId}")
    suspend fun getSupplementDetail(
        @Header("accessToken") accessToken: String,
        @Path("sellerId") sellerId: String,
        @Query("lat") latitude: String,
        @Query("long") longitude: String
    ): Response<GetSupplementDetailResponse>

    @GET("user/supplement/{Id}/supOfferHighlight")
    suspend fun getSupplementBannerApi(
        @Header("accessToken") accessToken: String,
        @Path("Id") Id: String
    ): Response<ResponseResHighlight>

    @GET("user/supplement/getSupplementBundles/{sellerId}")
    suspend fun getSupplementBundle(
        @Header("accessToken") accessToken: String,
        @Path("sellerId") sellerId: String,
        @Query("type") type: String,
        @Query("search") search: String
    ): Response<GetSupplementBndleResponse>

    @GET("user/supplement/getSupplements/{sellerId}")
    suspend fun getSupplementProduct(
        @Header("accessToken") accessToken: String,
        @Path("sellerId") sellerId: String,
        @Query("type") type: String,
        @Query("search") search: String
    ): Response<GetSupplementProductResponse>

    @GET("user/supplement/supplementBundleDetails/{supBundleId}")
    suspend fun getSupplementBundleDetail(
        @Header("accessToken") accessToken: String,
        @Path("supBundleId") supBundleId: String
    ): Response<GetSupplementBundleDetailsResponse>

    @GET("user/supplement/supplementDetail/{supId}")
    suspend fun getSupplementProductDetail(
        @Header("accessToken") accessToken: String,
        @Path("supId") supId: String
    ): Response<GetSupplementProductDetailResponse>

    @POST("user/supplement/addToCart")
    suspend fun supplementAddToCart(
        @Header("accessToken") accessToken: String,
        @Body model: SupplementAddToCartRequest
    ): Response<SupplementAddToCartResponse>

    @GET("user/supplement/{supSellerId}/summarySellerCartView")
    suspend fun supplementSelectedCart(
        @Header("accessToken") accessToken: String,
        @Path("supSellerId") supSellerId: String
    ): Response<SupplementSelectedCartResponse>

    @GET("user/supplement/multiCartList")
    suspend fun supplementMultiCartList(@Header("accessToken") accessToken: String): Response<MultiCartListResponse>

    @DELETE("user/supplement/removeCart/{supSellerId}/{cartId}")
    suspend fun supplementRemoveCart(
        @Header("accessToken") accessToken: String, @Path("supSellerId") supSellerId: String,
        @Path("cartId") cartId: String
    ): Response<DeleteReponse>

    @GET("user/supplement/mustTryItems/{supSellerId}/{userId}")
    suspend fun supplementSuggestionList(
        @Header("accessToken") accessToken: String, @Path("supSellerId") supSellerId: String,
        @Path("userId") userId: String
    ): Response<SupplementSuggestionListResponse>

    @GET("user/supplement/singleCartView/{cartId}")
    suspend fun supplementCartScreen(
        @Header("accessToken") accessToken: String,
        @Path("cartId") cartId: String
    ): Response<SupplementCartScreenResponse>

    @GET("user/supplement/getSingleSupplementCartAdded/{supId}")
    suspend fun getSupplementRemovedta(
        @Header("accessToken") accessToken: String,
        @Path("supId") supId: String
    ): Response<GetSupplementRemoveDataResponse>

    @DELETE("user/supplement/removeFromcart/{id}")
    suspend fun removeSingleQuantity(
        @Header("accessToken") accessToken: String,
        @Path("id") id: String
    ): Response<DeleteReponse>

    @DELETE("user/supplement/removeFromcart/{id}/{type}")
    suspend fun removeBundleSingleQuantity(
        @Header("accessToken") accessToken: String,
        @Path("id") id: String,
        @Path("type") type: String
    ): Response<DeleteReponse>


    @POST("user/supplement/addAndRemoveWishlist/{supSellerId}/{userId}")
    suspend fun addWishListSupplement(
        @Header("accessToken") accessToken: String,
        @Path("supSellerId") supSellerId: String,
        @Path("userId") userId: String
    ): Response<DeleteReponse>

    @GET("user/supplement/listWishlist")
    suspend fun getSupplementWishList(
        @Header("accessToken") accessToken: String,
        @Query("long") long: String,
        @Query("lat") lat: String
    ): Response<GetSupplementWishListResponse>

    @GET("user/supplement/getSupSellersByOffers/{offerId}/offers")
    suspend fun supplementOffer(
        @Path("offerId") id: String,
        @Query("long") long: String,
        @Query("lat") lat: String,
        @Query("search") search: String
    ): Response<SupplementBannerOfferResponse>

    @POST("user/supplement/getDeliveryFare")
    suspend fun deliveryFareSupplements(
        @Header("accessToken") accessToken: String,
        @Body model: DeliveryFareSupplementsRequest
    ): Response<DeliveryFareResponse>

    @GET("user/supplement/promoCodeList")
    suspend fun promocodeListingSupplements(
        @Query("supSellerId") restId: String,
        @Header("accessToken") accessToken: String
    ): Response<PromocodeListResponse>

    @POST("user/supplement/getDiscountAmount")
    suspend fun appliedPromocodeSupplements(
        @Header("accessToken") accessToken: String,
        @Body model: AppliedPromocodeSupplementsRequest
    ): Response<AppliedPromocodeAppliedResponse>


    @POST("user/supplement/createOrder")
    suspend fun createOrderSupplements(
        @Header("accessToken") accessToken: String,
        @Body model: CreateOrderSupplementsRequest
    ): Response<CreateOrderResponse>

    @GET("user/supplement/myAllOrders/{filterBy}")
    suspend fun getSupplementsAllOrders(
        @Header("accessToken") accessToken: String,
        @Path("filterBy") filterBy: String
    ): Response<GetSupplementsAllOrdersResponse>

    @GET("user/supplement/getOrderDetails/{orderId}")
    suspend fun supplementsOrdersById(
        @Header("accessToken") accessToken: String,
        @Path("orderId") orderId: String
    ): Response<SupplementOrderByIdResponse>

    @GET("user/supplement/getOrderProducts/{orderId}")
    suspend fun getSupplementRateOrder(
        @Header("accessToken") accessToken: String,
        @Path("orderId") orderId: String
    ): Response<GetSupplemeneRateOrderResponse>

    @POST("user/supplement/rateOrder")
    suspend fun supplementRateOrder(
        @Header("accessToken") accessToken: String,
        @Body model: SupplementRateOrderRequest
    ): Response<RateOrderResponse>

    @POST("user/supplement/cancel/{id}")
    suspend fun supplementCancelOrder(
        @Path("id") id: String,
        @Header("accessToken") accessToken: String,
        @Body model: CancelOrderRequest
    ): Response<CancelOrderResponse>

    //gym section
    @GET("user/gym/getHomePageGym/")
    suspend fun gymHomePage(
        @Header("accessToken") accessToken: String,
        @Query("lat") latitude: String,
        @Query("long") longitude: String,
        @Query("search") search: String
    ): Response<GymHomePageResponse>


    //service banner offers gym
    @GET("user/gym/{offerId}/offers")
    suspend fun gymOffer(
        @Path("offerId") id: String,
        @Query("long") long: String,
        @Query("lat") lat: String,
        @Query("search") search: String
    ): Response<GymBannerOfferResponse>

    @GET("user/gym/getByCategory/{categoryId}")
    suspend fun getGymCategorywise(
        @Header("accessToken") accessToken: String,
        @Path("categoryId") categoryId: String,
        @Query("lat") latitude: String,
        @Query("long") longitude: String,
        @Query("search") search: String,
    ): Response<GymCategoryWiseResponse>

    @GET("user/gym/toggleWishlist/{id}")
    suspend fun addRemoveWishListApiGym(
        @Path("id") id: String,
        @Header("accessToken") accessToken: String
    ): Response<AddRemoveWishlistResponse>

    @GET("user/gym/listWishlistedGyms")
    suspend fun getWishlistsGym(
        @Header("accessToken") accessToken: String,
        @Query("long") longitude: String,
        @Query("lat") latitude: String,
    ): Response<GymWishlistResponse>

    @GET("user/gym/getById/{id}")
    suspend fun getGymPackageDetail(
        @Path("id") id: String, @Query("lat") lat: String,
        @Query("long") long: String
    ): Response<GymPackagesDetailResponse>

    @POST("user/gym/addToCart")
    suspend fun gymAddToCart(
        @Header("accessToken") accessToken: String,
        @Body model: GymAddToCartRequest
    ): Response<GymAddToCartResponse>

    @GET("user/gym/getCartItemByGymId/{id}")
    suspend fun gymSelectedItem(
        @Header("accessToken") accessToken: String,
        @Path("id") id: String
    ): Response<SelectedGymItemResponse>

    @GET("user/gym/getCartItem/{id}")
    suspend fun getGymCartItem(
        @Header("accessToken") accessToken: String, @Path("id") id: String,
        @Query("lat") lat: String?,
        @Query("long") lon: String?,
    ): Response<GetCartScreenResponse>

    @GET("user/gym/getGymOffers/{id}")
    suspend fun gymPromocdeList(
        @Path("id") id: String,
        @Query("search") search: String,
        @Header("accessToken") accessToken: String
    ): Response<GymPromocodelistResponse>

    @POST("user/gym/applyPromoCode")
    suspend fun appliedPromocodeGym(
        @Header("accessToken") accessToken: String,
        @Body model: GymPromocodeRequest
    ): Response<GymAppliedPromocodeResponse>

    @POST("user/gym/checkout")
    suspend fun checkoutGym(
        @Header("accessToken") accessToken: String,
        @Body model: GymCheckoutRequest
    ): Response<PackageOrderPlacedResponse>

    @GET("user/gym/getCartData")
    suspend fun gymMultipleItem(@Header("accessToken") accessToken: String): Response<GymMultipleItemsResponse>

    @DELETE("user/gym/{id}")
    suspend fun deleteGymPackage(
        @Path("id") id: String,
        @Header("accessToken") accessToken: String
    ): Response<DeleteReponse>

    @GET("user/gym/getSubscriptions")
    suspend fun gymPackagePlaced(@Header("accessToken") accessToken: String): Response<GymPackagePlacedResponse>

    @POST("user/gym/rateGym")
    suspend fun rateOrdersGym(
        @Header("accessToken") accessToken: String,
        @Body model: GymRateOrderRequest
    ): Response<RateOrderResponse>

    @GET("user/gym/renewSubscription/{id}")
    suspend fun upgradeeGYm(
        @Header("accessToken") accessToken: String,
        @Path("id") id: String
    ): Response<RenewOrderResponse>


    @GET("user/cms/getCms")
    suspend fun cmsManagement(
        @Header("accessToken") accessToken: String,
        @Query("type") type: String,
        @Query("service") service: String
    ): Response<CMSResponse>


    @GET("user/cms/faqList")
    suspend fun faqList(@Header("accessToken")accessToken:String,@Query("service")service:String):Response<FaqListResponse>






    @GET("user/support/getSupport")
    suspend fun customerSupport(
        @Header("accessToken") accessToken: String,
        @Query("service") service:String
    ): Response<CustomerSupportResponse>


    @POST("user/support")
    suspend fun raiseComplaint(
        @Header("accessToken") accessToken: String,
        @Body model: RaiseComplaintRequest
    ): Response<RaiseCompalaintResponse>



    @GET("user/loyaltypoints/{userId}")
    suspend fun loyaltyPoints(
        @Header("accessToken") accessToken: String,
        @Path("userId") userId: String
    ): Response<LoyaltyPointResponse>


    @POST("user/auth/socialSignup")
    suspend fun socialSignup(
        @Body model: SocialSignUpRequest
    ): Response<SocialSinupResponse>




}