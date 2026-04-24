package com.fluper.curve_user_android.base

import androidx.lifecycle.ViewModel
import com.fluper.curve_user_android.util.ApiInterface
import com.fluper.curve_user_android.util.RetrofitUtil


abstract class BaseViewModel : ViewModel()
{ val api : ApiInterface by lazy { RetrofitUtil.createBaseApiService() } }