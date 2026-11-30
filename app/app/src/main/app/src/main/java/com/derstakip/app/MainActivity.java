package com.derstakip.app;

import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        WebView webView = new WebView(this);
        webView.setWebViewClient(new WebViewClient());
        webView.getSettings().setJavaScriptEnabled(true);

        webView.loadData(
            "<html><body style='background:linear-gradient(135deg,#00c6ff,#00e676);"
            + "color:white;text-align:center;font-family:sans-serif;padding-top:100px;'>"
            + "<h1>Ders Takip</h1>"
            + "<p>Uygulamamız hazırlanıyor...</p>"
            + "</body></html>",
            "text/html",
            "UTF-8"
        );

        setContentView(webView);
    }
}
