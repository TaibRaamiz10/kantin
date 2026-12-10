
package io.github.taibraamiz10.kantinkvks

import android.os.Bundle
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var webView: WebView

    // URL PWA Kantin KVKS
    private val urlApp = "https://taibraamiz10.github.io/kantin/"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Paparkan layout activity_main.xml
        setContentView(R.layout.activity_main)

        // Hubungkan WebView dengan XML
        webView = findViewById(R.id.webview)

        // Elak kandungan tertutup oleh bar status dan bar navigasi
        ViewCompat.setOnApplyWindowInsetsListener(webView) { v, insets ->

            val bars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars()
            )

            v.setPadding(
                bars.left,
                bars.top,
                bars.right,
                bars.bottom
            )

            insets
        }

        // Aktifkan JavaScript dan DOM Storage
        webView.settings.javaScriptEnabled = true
        webView.settings.domStorageEnabled = true

        // Paparkan laman web dalam aplikasi
        webView.webViewClient = WebViewClient()

        // Butang kembali: undur halaman dalam app
        onBackPressedDispatcher.addCallback(
            this,
            object : OnBackPressedCallback(true) {

                override fun handleOnBackPressed() {

                    if (webView.canGoBack()) {
                        webView.goBack()
                    } else {
                        finish()
                    }
                }
            }
        )

        // Buka aplikasi PWA
        webView.loadUrl(urlApp)
    }
}
