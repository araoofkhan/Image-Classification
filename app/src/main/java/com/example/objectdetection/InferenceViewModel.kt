// InferenceViewModel.kt
import android.app.Application
import androidx.lifecycle.AndroidViewModel
import java.io.FileInputStream
import java.nio.ByteBuffer
import java.nio.channels.FileChannel


import android.content.Context
import org.tensorflow.lite.DataType
import org.tensorflow.lite.Interpreter
import org.tensorflow.lite.support.common.FileUtil
import org.tensorflow.lite.support.tensorbuffer.TensorBuffer

class ModelInference(context: Context) {
    private val interpreter: Interpreter

    init {
        // Load the TensorFlow Lite model
        val model = FileUtil.loadMappedFile(context, "flower_classifier.tflite")
        interpreter = Interpreter(model)
    }

    fun predict(input: FloatArray): FloatArray {
        // Prepare input and output buffers
        val inputTensor = TensorBuffer.createFixedSize(intArrayOf(1, input.size), DataType.FLOAT32)
        inputTensor.loadArray(input)

        val outputTensor = TensorBuffer.createFixedSize(intArrayOf(1, 10), DataType.FLOAT32)

        // Run inference
        interpreter.run(inputTensor.buffer, outputTensor.buffer.rewind())

        return outputTensor.floatArray
    }
}
