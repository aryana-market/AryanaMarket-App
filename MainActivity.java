package com.aryana.market;

import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public class MainActivity extends Activity {
    @Override public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WebView web = new WebView(this);
        web.getSettings().setJavaScriptEnabled(true);
        web.getSettings().setDomStorageEnabled(true);
        web.setWebViewClient(new WebViewClient());
        setContentView(web);
        web.loadUrl("https://aryana-market.mohmopxxcmnjklo12345.workers.dev/");
    }
    @Override public void onBackPressed() {
        WebView web = (WebView)findViewById(android.R.id.content).getRootView();
        super.onBackPressed();
    }
}
