package cn.gov.zcy.gpcclient.ui.activity;

import android.view.View;
import android.widget.TextView;
import cn.gov.zcy.gpcclient.R;
import cn.gov.zcy.gpcclient.ui.activity.ScanActivity;
import com.journeyapps.barcodescanner.CaptureActivity;
import defpackage.pn1;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ScanActivity extends CaptureActivity {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map<Integer, View> f2572c = new LinkedHashMap();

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
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: yb3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ScanActivity.c(this.f28373a, view);
                }
            });
        }
    }
}
