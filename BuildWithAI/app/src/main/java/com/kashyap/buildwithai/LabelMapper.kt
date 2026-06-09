package com.kashyap.buildwithai

import android.util.Log

object LabelMapper {

    fun map(index: Int): AppIntent {
        Log.e("AiSearch","index:$index")
        return when(index) {
            0 -> AppIntent.ORDER
            1 -> AppIntent.TRACK
            2 -> AppIntent.WALLET


//            0 -> AppIntent.TRANSFER
//
//            1 -> AppIntent.BILL_PAYMENT
//W
//            2 -> AppIntent.CHANGE_PASSCODE
//
//            3 -> AppIntent.PERSONAL_LOAN

            else -> AppIntent.UNKNOWN
        }
    }
}