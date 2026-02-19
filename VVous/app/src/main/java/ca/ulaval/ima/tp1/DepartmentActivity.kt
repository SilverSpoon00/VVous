package ca.ulaval.ima.tp1

import android.os.Bundle
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.compose.ui.viewinterop.AndroidView

class DepartmentActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val urlToLoad = intent.getStringExtra("url")!!

        if(urlToLoad.isNotBlank()) {
            setContent {
                DepartmentWebView(urlToLoad)
            }
        }
    }
}
@Composable
fun DepartmentWebView(urlToLoad: String) {
    AndroidView(
        factory = { context ->
            WebView(context).apply {
                webViewClient = WebViewClient()
                loadUrl(urlToLoad)
            }
        }
    )
}