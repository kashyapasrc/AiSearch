package com.kashyap.buildwithai

import android.util.Log

class IntentPredictor(
    private val modelRunner : ModelRunner
) {

    private val tokenizer = Tokenizer()

    fun predict(
        prompt: String
    ): AppIntent {

        val tokens =
            tokenizer.tokenize(prompt)

        val modelInput = arrayOf(tokens)
        val output =
            modelRunner.runInference(modelInput)

        val scores = output[0]

        val bestIndex =
            scores.indices.maxBy {
                scores[it]
            }
        Log.e("AiSearch","Ai result ${bestIndex}")
        return LabelMapper.map(bestIndex)
    }
}