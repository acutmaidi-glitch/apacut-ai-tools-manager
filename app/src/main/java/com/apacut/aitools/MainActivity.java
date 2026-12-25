package com.apacut.aitools;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.widget.Button;
import android.widget.LinearLayout;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(20, 40, 20, 20);

        String[] names = {
            "MUSE AI",
            "GOOGLE FLOW",
            "CLAUDE AI",
            "DOLA AI"
        };

        String[] urls = {
            "https://www.meta.ai/",
            "https://labs.google/fx/tools/flow",
            "https://claude.ai/",
            "https://www.dola.com/"
        };

        for (int i = 0; i < names.length; i++) {
            final String url = urls[i];

            Button button = new Button(this);
            button.setText(names[i]);

            button.setOnClickListener(v -> {
                Intent intent = new Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse(url)
                );
                startActivity(intent);
            });

            layout.addView(button);
        }

        setContentView(layout);
    }
}
