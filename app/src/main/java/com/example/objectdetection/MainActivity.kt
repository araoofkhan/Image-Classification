package com.example.objectdetection


import android.os.Build
import java.nio.ByteBuffer
import java.nio.ByteOrder

import android.util.Log

import androidx.activity.compose.setContent

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme

import androidx.compose.material3.Text
import androidx.compose.runtime.*

import androidx.compose.ui.graphics.asImageBitmap

import androidx.compose.ui.unit.dp

import org.tensorflow.lite.support.image.TensorImage
import android.graphics.ImageDecoder
import androidx.compose.material3.*

import org.tensorflow.lite.support.common.FileUtil
import java.io.IOException

import android.Manifest
import android.app.Activity
import android.content.Context

import android.graphics.Color as AndroidColor
import androidx.compose.ui.graphics.Color as ComposeColor




import android.content.Intent
import android.content.pm.PackageManager

import android.graphics.Bitmap

import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult

import androidx.activity.result.contract.ActivityResultContracts
import androidx.camera.core.CameraSelector
import androidx.camera.lifecycle.ProcessCameraProvider



import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.lifecycle.LifecycleOwner
import androidx.camera.core.ImageAnalysis
import android.util.Size
import androidx.camera.core.Preview

import androidx.camera.view.PreviewView
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color


import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

import org.tensorflow.lite.Interpreter
import java.io.FileInputStream
import java.nio.MappedByteBuffer
import java.nio.channels.FileChannel

import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.rememberMultiplePermissionsState

import com.google.accompanist.permissions.MultiplePermissionsState
import com.google.accompanist.permissions.PermissionStatus
import org.tensorflow.lite.DataType
import org.tensorflow.lite.gpu.GpuDelegate

/*class MainActivity : ComponentActivity() {

    private lateinit var interpreter: Interpreter
    private lateinit var labels: List<String>
    private var selectedImageUri by mutableStateOf<Uri?>(null)
    private var resultText by mutableStateOf("")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Load model and labels
        try {
            val model = FileUtil.loadMappedFile(this, "flower_classifier.tflite")
            interpreter = Interpreter(model)
            labels = FileUtil.loadLabels(this, "labels.txt")
        } catch (e: IOException) {
            Toast.makeText(this, "Model/labels load failed: ${e.message}", Toast.LENGTH_LONG).show()
            return
        }

        setContent {
            FlowerClassifierScreen()
        }
    }

    // Image picker launcher
    private val pickImageLauncher =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
            uri?.let {
                selectedImageUri = it
                classifyImageFromUri(it)
            }
        }

    private fun classifyImageFromUri(uri: Uri) {
        val bitmap = uriToBitmap(uri)
        bitmap?.let {
            val tensorImage = TensorImage.fromBitmap(it)

            val output = Array(1) { FloatArray(labels.size) }
            interpreter.run(tensorImage.buffer, output)

            val maxIndex = output[0].indices.maxByOrNull { output[0][it] } ?: -1
            resultText = if (maxIndex != -1) {
                "${labels[maxIndex]} (Confidence: ${"%.2f".format(output[0][maxIndex] * 100)}%)"
            } else {
                "Could not classify image."
            }
        }
    }

    private fun uriToBitmap(uri: Uri): Bitmap? {
        return try {
            if (Build.VERSION.SDK_INT < 28) {
                MediaStore.Images.Media.getBitmap(contentResolver, uri)
            } else {
                val source = ImageDecoder.createSource(contentResolver, uri)
                ImageDecoder.decodeBitmap(source)
            }
        } catch (e: Exception) {
            Toast.makeText(this, "Failed to load image", Toast.LENGTH_SHORT).show()
            null
        }
    }

    private fun requestGalleryPermission(onGranted: () -> Unit) {
        val permission = Manifest.permission.READ_EXTERNAL_STORAGE
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
            if (granted) onGranted()
            else Toast.makeText(this, "Permission denied", Toast.LENGTH_SHORT).show()
        }.launch(permission)
    }

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun FlowerClassifierScreen() {
        var showImage by remember { mutableStateOf<Bitmap?>(null) }

        selectedImageUri?.let {
            showImage = uriToBitmap(it)
        }

        Scaffold(
            topBar = {
                TopAppBar(title = { Text("Flower Classifier") })
            }
        ) {
            Column(
                modifier = Modifier
                    .padding(it)
                    .fillMaxSize()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Button(
                    onClick = {
                        requestGalleryPermission { pickImageLauncher.launch("image/*") }
                    }
                ) {
                    Text("Pick Image from Gallery")
                }

                Spacer(modifier = Modifier.height(20.dp))

                showImage?.let { img ->
                    Image(bitmap = img.asImageBitmap(), contentDescription = null)
                    Spacer(modifier = Modifier.height(16.dp))
                }

                Text(text = resultText, style = MaterialTheme.typography.bodyLarge)
            }
        }
    }
}*/








/*
import android.Manifest
import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RawRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.text.BasicTextField


import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment








import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat



import androidx.compose.material3.Typography
import androidx.compose.material3.Text
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier


import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.tensorflow.lite.Interpreter
import java.io.FileInputStream

import java.nio.MappedByteBuffer
import java.nio.channels.FileChannel
*/




 */
// ---------- ErrorHandler.kt ----------
object ErrorHandler {
    fun handle(e: Exception, context: Activity) {
        Toast.makeText(context, "Error: ${e.message}", Toast.LENGTH_LONG).show()
        e.printStackTrace()
    }

    fun checkPermissions(activity: Activity, permissions: Array<String>): Boolean {
        val denied = permissions.any {
            ContextCompat.checkSelfPermission(activity, it) != PackageManager.PERMISSION_GRANTED
        }
        if (denied) {
            ActivityCompat.requestPermissions(activity, permissions, 100)
            return false
        }
        return true
    }
}

// ---------- ModelHelper.kt ----------




class MainActivity : ComponentActivity() {

    private val requiredPermissions = arrayOf(
        Manifest.permission.CAMERA,
        if (Build.VERSION.SDK_INT <= Build.VERSION_CODES.S_V2)
            Manifest.permission.READ_EXTERNAL_STORAGE
        else
            Manifest.permission.READ_MEDIA_IMAGES
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val assetList = assets.list("")
        Log.d("Assets", "Available assets: ${assetList?.joinToString()}")
        setContent {
            ImageClassifierTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    PermissionHandler(requiredPermissions.toList()) {
                        ImageClassifierScreen(activity = this@MainActivity)
                    }
                }
            }
        }
    }
}







@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun PermissionHandler(
    permissions: List<String>,
    onGranted: @Composable () -> Unit
) {
    val permissionState = rememberMultiplePermissionsState(permissions)

    LaunchedEffect(Unit) {
        permissionState.launchMultiplePermissionRequest()
    }

    if (permissionState.allPermissionsGranted) {
        onGranted()
    } else {
        Text("Permissions required.")
    }
}



@Composable
fun ImageClassifierScreen(activity: ComponentActivity) {
    val context = LocalContext.current
    val modelHelper = remember { ModelHelper(context) }

    var selectedBitmap by remember { mutableStateOf<Bitmap?>(null) }
    var resultText by remember { mutableStateOf("No image selected") }

    // Load TFLite model once
    LaunchedEffect(Unit) { modelHelper.loadModel() }

    // Gallery picker launcher
    val galleryLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let {
            val bitmap = MediaStore.Images.Media.getBitmap(context.contentResolver, it)
            selectedBitmap = bitmap
            resultText = "No image selected" // clear old results
        }
    }

    // Camera capture launcher
    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicturePreview()
    ) { bitmap: Bitmap? ->
        bitmap?.let {
            selectedBitmap = it
            resultText = "No image selected" // clear old results
        }
    }

    // Correct permission depending on Android version
    val galleryPermission = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
        Manifest.permission.READ_MEDIA_IMAGES
    } else {
        Manifest.permission.READ_EXTERNAL_STORAGE
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Preview selected image
        selectedBitmap?.let {
            Image(
                bitmap = it.asImageBitmap(),
                contentDescription = "Selected Image",
                modifier = Modifier
                    .size(250.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color.LightGray)
            )
        } ?: Text("No image selected")

        Spacer(modifier = Modifier.height(16.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            // Gallery Button
            Button(onClick = {
                if (ErrorHandler.checkPermissions(activity, arrayOf(galleryPermission))) {
                    galleryLauncher.launch("image/*")
                }
            }) {
                Text("📁 Gallery")
            }

            // Camera Button
            Button(onClick = {
                if (ErrorHandler.checkPermissions(activity, arrayOf(Manifest.permission.CAMERA))) {
                    cameraLauncher.launch(null)
                }
            }) {
                Text("📷 Camera")
            }

            // Classify Button
            Button(onClick = {
                selectedBitmap?.let {
                    try {
                        val results = modelHelper.classify(it)
                        resultText = results.joinToString("\n") { (label, conf) ->
                            "$label (${String.format("%.2f", conf * 100)}%)"
                        }
                    } catch (e: Exception) {
                        ErrorHandler.handle(e, activity)
                    }
                } ?: Toast.makeText(context, "No image selected", Toast.LENGTH_SHORT).show()
            }) {
                Text("🤖 Classify")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = resultText,
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.Black.copy(alpha = 0.7f))
                .padding(8.dp),
            color = Color.White
        )
    }
}







class ModelHelper(private val context: Context) {

    private lateinit var interpreter: Interpreter
    private lateinit var inputShape: IntArray
    private lateinit var labels: List<String>
    var isModelLoaded = false
        private set

    fun loadModel() {
        try {
            // 🔍 Log available assets for debugging
            val assetList = context.assets.list("")
            Log.d("Assets", "Available assets: ${assetList?.joinToString()}")

            // 📦 Load model file
            val model = FileUtil.loadMappedFile(context, "flower_classifier.tflite")

            // ⚡ Configure interpreter with GPU delegate
            val options = Interpreter.Options().apply {
                addDelegate(GpuDelegate())
            }
            interpreter = Interpreter(model, options)

            // 📐 Get input tensor shape
            val inputTensor = interpreter.getInputTensor(0)
            inputShape = inputTensor.shape() // e.g., [1, 224, 224, 3]

            // 🏷️ Load labels
            labels = FileUtil.loadLabels(context, "labels.txt")

            isModelLoaded = true
            Log.d("TFLite", "Model loaded successfully with input shape: ${inputShape.joinToString()}")
        } catch (e: IOException) {
            Log.e("TFLite", "Failed to load model or labels", e)
        } catch (e: Exception) {
            Log.e("TFLite", "Unexpected error during model loading", e)
        }
    }

    fun classify(bitmap: Bitmap): List<Pair<String, Float>> {
        if (!isModelLoaded) throw IllegalStateException("Model not loaded")

        val resized = Bitmap.createScaledBitmap(bitmap, inputShape[1], inputShape[2], true)
        val inputBuffer = convertBitmapToByteBuffer(resized)

        val output = Array(1) { FloatArray(labels.size) }
        interpreter.run(inputBuffer, output)

        return output[0]
            .mapIndexed { index, score -> labels[index] to score }
            .sortedByDescending { it.second }
            .take(3)
    }

    private fun convertBitmapToByteBuffer(bitmap: Bitmap): ByteBuffer {
        val byteBuffer = ByteBuffer.allocateDirect(4 * inputShape[1] * inputShape[2] * inputShape[3])
        byteBuffer.order(ByteOrder.nativeOrder())

        for (y in 0 until inputShape[1]) {
            for (x in 0 until inputShape[2]) {
                val pixel = bitmap.getPixel(x, y)

                byteBuffer.putFloat(AndroidColor.red(pixel) / 255.0f)
                byteBuffer.putFloat(AndroidColor.green(pixel) / 255.0f)
                byteBuffer.putFloat(AndroidColor.blue(pixel) / 255.0f)
            }
        }

        return byteBuffer
    }

}




@Composable
fun ImageClassifierTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = lightColorScheme(),
        typography = Typography(),
        content = content
    )
}





