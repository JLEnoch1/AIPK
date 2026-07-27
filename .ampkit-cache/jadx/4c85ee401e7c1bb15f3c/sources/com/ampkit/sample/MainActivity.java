package com.ampkit.sample;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class MainActivity extends Activity {
    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        TextView textView = new TextView(this);
        textView.setGravity(17);
        textView.setPadding(48, 48, 48, 48);
        textView.setTextSize(18.0f);
        textView.setText("AMPKIT Double Branch Sample\n\nVulnerable:\nampkit://vulnerable/open?url=<encoded-url>\n\nGuarded:\nampkit://guarded/open?url=<encoded-url>\n\nUse ADB to trigger each exported DeepLink activity.");
        setContentView(textView);
    }
}
