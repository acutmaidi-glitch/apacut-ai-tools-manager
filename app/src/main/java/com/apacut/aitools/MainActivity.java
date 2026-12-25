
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

        String[] names = {"MUSE AI", "GOOGLE FLOW", "CLAUDE AI", "DOLA AI"};
        String[] urls = {
            "https://www.meta.ai/",
            "https://labs.google/fx/tools/flow",
            "https://claude.ai/",
            "https://www.dola.com/"
        };

        for (int i = 0; i < names.length; i++) {
            final int index = i;
            Button button = new Button(this);
            button.setText(names[i]);
            button.setOnClickListener(v -> webView.loadUrl(urls[index]));
            layout.addView(button);
        }

        layout.addView(webView);
        setContentView(layout);
    }
}
