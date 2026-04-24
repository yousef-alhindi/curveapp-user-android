package com.fluper.curve_user_android.ui.home.singleton

import com.fluper.curve_user_android.ui.registration.bottom.Screen
import java.util.logging.Filter

object HomeFilters {
    private val filters:Array<HomeFilter>
   init {
       val chinese = HomeFilter(FilterType.CHINESE,false)
       val italian = HomeFilter(FilterType.ITALIAN, false)

       filters = arrayOf(chinese, italian)

   }

    fun selectFilter(name:String, status:Boolean){
        for (i in filters.indices){
            if (filters[i].type.filterName == name){
                filters[i].isSelected = status
            }
        }
    }

    fun getSelectedFilters():String{
        val selectedFilters:ArrayList<String>  = ArrayList<String>()
        for (filter in filters){
            if (filter.isSelected)
                selectedFilters.add(filter.type.name)
        }

       return selectedFilters.toString()
    }
}


enum class  FilterType( val filterName:String, ){

    CHINESE("Chinese"),
    ITALIAN("Italian"),
//    INDIAN("Indian"),
//    PRICE_HIGH_TO_LOW("High to Low"),
//    PRICE_LOW_TO_HIGH("Low to High"),
//    RATING_HIGH_TO_LOW("High to Low"),
//    RATING_LOW_TO_HIGH("Low to High")



}

data class HomeFilter(val type:FilterType, var isSelected:Boolean)