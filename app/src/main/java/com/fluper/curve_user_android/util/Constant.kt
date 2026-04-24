package com.fluper.curve_user_android.util


object Constant {
    val items = mutableListOf<MenuItem>()
        .apply {
            add(MenuItem(isChecked = false, title = "Extra Gravy", price = 10))
            add(MenuItem(isChecked = false, title = "Cheese", price = 5))
            add(MenuItem(isChecked = false, title = "Raita", price = 20))
        }

    //    const  val urlBase="https://www.curveapp.co/api/v1/"
    const val urlBase = "http://157.241.64.194:5000/api/v1/"
    const val EMAIL_PATTERN = "^[A-Za-z](.*)([@]{1})(.{1,})(\\.)(.{1,})"
    const val PASSWORD_PATTERN =
        "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[$@$!%*?&#])[A-Za-z\\d$@$!%*?&#]{7,15}"
}