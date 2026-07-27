package com.icinfo.hxcertcore.activity;

import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.icinfo.hxcertcore.R;

/* JADX INFO: loaded from: classes4.dex */
public class AgreementActivity extends AppCompatActivity {
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_agreement);
        WebView webView = (WebView) findViewById(R.id.face_agree_web);
        webView.setWebViewClient(new WebViewClient());
        webView.loadUrl("https://zsfwpt.icinfo.cn/app/sdk/faceAgreement.html");
        findViewById(R.id.agreement_quit).setOnClickListener(new View.OnClickListener() { // from class: com.icinfo.hxcertcore.activity.AgreementActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AgreementActivity.this.finish();
            }
        });
    }
}
