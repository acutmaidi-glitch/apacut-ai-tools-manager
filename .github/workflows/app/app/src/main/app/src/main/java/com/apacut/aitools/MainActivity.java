
package com.apacut.aitools;

import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebChromeClient;
import android.widget.Button;
import android.widget.LinearLayout;

public class MainActivity extends Activity {

    WebView webView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);

        webView = new WebView(this);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setDomStorageEnabled(true);
        webView.setWebViewClient(new WebViewClient());
        webView.setWebChromeClient(new WebChromeClient());

        Button muse = new Button(this);
        muse.setText("MUSE AI");
        muse.setOnClickListener(v ->
            webView.loadUrl("https://www.meta.ai/")
        );

        Button flow = new Button(this);
        flow.setText("GOOGLE FLOW");
        flow.setOnClickListener(v ->
            webView.loadUrl("https://labs.google/fx/tools/flow")
        );

        Button claude = new Button(this);
        claude.setText("CLAUDE AI");
        claude.setOnClickListener(v ->
            webView.loadUrl("https://claude.ai/")
        );

        Button dola = new Button(this);
        dola.setText("DOLA AI");
        dola.setOnClickListener(v ->
            webView.loadUrl("https://www.dola.com/")
        );

        layout.addView(muse);
        layout.addView(flow);
        layout.addView(claude);
        layout.addView(dola);
        layout.addView(webView);

        setContentView(layout);
    }

    @Override
    public void onBackPressed() {
        if (webView.canGoBack()) {
            webView.goBack();
        } else {
            super.onBackPressed();
        }
    }
}
