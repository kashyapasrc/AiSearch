package com.kashyap.buildwithai

import android.content.Context
import android.util.Log
import org.tensorflow.lite.Interpreter
import java.nio.MappedByteBuffer
import java.nio.channels.FileChannel
import java.nio.charset.StandardCharsets



class ModelRunner(
    private val context: Context
) {
    private val options = Interpreter.Options()
    private val interpreter: Interpreter by lazy {
        Interpreter(loadModelFile("intent_model.tflite"),
            options)

    }

    private fun loadModelFile(
        modelName: String
    ): MappedByteBuffer {

        val fileDescriptor =
            context.assets.openFd(modelName)

        val inputStream =
            fileDescriptor.createInputStream()

        val fileChannel =
            inputStream.channel

        return fileChannel.map(
            FileChannel.MapMode.READ_ONLY,
            fileDescriptor.startOffset,
            fileDescriptor.declaredLength
        )
    }

    fun runInference(
        input: Array<IntArray>

    ): Array<FloatArray> {

        val output = Array(1) { FloatArray(3) }

        interpreter.run(input, output)

        return output
    }
}