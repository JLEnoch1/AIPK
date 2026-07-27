package com.example.flutter_official_webview.activity;

import android.view.View;
import android.widget.TextView;
import com.example.flutter_official_webview.R;
import com.example.flutter_official_webview.activity.ScanActivity;
import com.journeyapps.barcodescanner.CaptureActivity;
import defpackage.pn1;

/* JADX INFO: loaded from: classes3.dex */
public final class ScanActivity extends CaptureActivity {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(ScanActivity scanActivity, View view) {
        pn1.f(scanActivity, "this$0");
        scanActivity.finish();
    }

    @Override // android.app.Activity
    public void setContentView(int i) {
        super.setContentView(R.layout.activity_scan);
        TextView textView = (TextView) findViewById(R.id.header_title_tv);
        if (textView != null) {
            textView.setText("扫描二维码");
        }
        View viewFindViewById = findViewById(R.id.back_tv);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: wb3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ScanActivity.c(this.f27365a, view);
                }
            });
        }
    }
}
