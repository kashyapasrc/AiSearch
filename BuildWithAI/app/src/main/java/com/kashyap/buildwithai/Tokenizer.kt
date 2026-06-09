package com.kashyap.buildwithai

import android.util.Log

class Tokenizer {

//    private val vocabulary = mapOf(
//        "track" to 1,
//        "order" to 2,
//        "payment" to 3
//
//
//
//    )
private val vocabulary = mapOf("<OOV>" to  1, "wallet" to 2,
    "show" to 3, "my" to 4, "package" to 5, "open" to 6, "orders" to 7, "track" to 8, "order" to 9, "history" to 10, "where" to 11, "is" to 12, "check" to 13, "shipment" to 14, "balance" to 15, "payment" to 16)

    private val maxLen = 20

    fun tokenize(text: String): IntArray {

        val tokens = text
            .lowercase()
            .trim()
            .split("\\s+".toRegex())

        val result = IntArray(maxLen)

        tokens.take(maxLen).forEachIndexed { index, word ->
            result[index] = vocabulary[word]
                ?: vocabulary["<OOV>"]
                        ?: 1
        }
        Log.e("aiSearch","  ${result.contentToString()}")
        return result
    }
}