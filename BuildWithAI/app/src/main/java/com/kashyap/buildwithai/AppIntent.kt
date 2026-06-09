package com.kashyap.buildwithai

import android.util.Log

enum class AppIntent {
//    TRANSFER,
//    BILL_PAYMENT,
//    CHANGE_PASSCODE,
//    PERSONAL_LOAN,
//    INVESTMENT,
//    BUY_EFX,
//    SEL_EFX,
//    DEPOSIT,
    UNKNOWN,

    TRACK,
    ORDER,
    WALLET

}
fun AppIntent.logString():String {
    Log.e("AiSearch", this.name)
    return "AiSearch:"+ this.name
}