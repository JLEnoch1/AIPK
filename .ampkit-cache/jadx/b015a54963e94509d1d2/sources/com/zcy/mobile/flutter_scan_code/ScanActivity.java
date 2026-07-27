package com.zcy.mobile.flutter_scan_code;

import android.view.View;
import android.widget.TextView;
import com.journeyapps.barcodescanner.CaptureActivity;
import com.zcy.mobile.flutter_scan_code.ScanActivity;
import defpackage.pn1;

/* JADX INFO: loaded from: classes5.dex */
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
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: xb3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ScanActivity.c(this.f27718a, view);
                }
            });
        }
    }
}
