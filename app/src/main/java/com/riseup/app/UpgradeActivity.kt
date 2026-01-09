package com.riseup.app

import android.annotation.SuppressLint
import android.os.Bundle
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.appcompat.app.AppCompatActivity

class UpgradeActivity : AppCompatActivity() {

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_upgrade)

        val wv: WebView = findViewById(R.id.upgradeWebView)
        wv.settings.javaScriptEnabled = true

        val successDeepLink = "myapp://upgrade/success"
        val successFlag = "upgrade_success=true"

        wv.webViewClient = object : WebViewClient() {
            override fun shouldOverrideUrlLoading(view: WebView?, request: WebResourceRequest?): Boolean {
                val url = request?.url?.toString() ?: return false
                if (url.startsWith(successDeepLink) || url.contains(successFlag)) {
                    finish()
                    return true
                }
                return false
            }
        }

        val checkoutUrl = getString(R.string.stripe_checkout_url)
        wv.loadUrl(checkoutUrl)
    }
}