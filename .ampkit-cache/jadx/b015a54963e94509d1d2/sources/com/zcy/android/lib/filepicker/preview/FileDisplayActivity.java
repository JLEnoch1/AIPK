package com.zcy.android.lib.filepicker.preview;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.zcy.android.lib.filepicker.R;
import defpackage.nv0;
import defpackage.op3;

/* JADX INFO: loaded from: classes5.dex */
public class FileDisplayActivity extends AppCompatActivity {
    public static String j;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RelativeLayout f19863c;
    private String d;
    private String e;
    private CircleProgressView f;
    private LinearLayout g;
    private TextView h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f19861a = "log | flutter_file_preview | ";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected boolean f19862b = true;
    Handler i = new Handler(new b());

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            FileDisplayActivity.this.finish();
        }
    }

    class b implements Handler.Callback {
        b() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            return false;
        }
    }

    public static void s(Context context, String str, String str2, boolean z, String str3) {
        Intent intent = new Intent(context, (Class<?>) FileDisplayActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("url", str);
        bundle.putSerializable("isOpenFile", Boolean.valueOf(z));
        bundle.putSerializable("title", str3);
        bundle.putSerializable("fileName", str2);
        intent.putExtras(bundle);
        intent.addFlags(268435456);
        context.startActivity(intent);
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, R.anim.activity_exit);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (this.f19862b) {
            op3.K(this).F(android.R.color.transparent).H(true).v(android.R.color.black).q();
        }
        setContentView(q());
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        this.f19863c = (RelativeLayout) findViewById(R.id.rl_root);
        r();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        nv0.a();
        this.i.removeMessages(1001);
        this.i = null;
        super.onDestroy();
    }

    protected int q() {
        return R.layout.act_common_webview;
    }

    protected void r() {
        this.e = getIntent().getStringExtra("title");
        j = getIntent().getStringExtra("fileName");
        this.f = (CircleProgressView) findViewById(R.id.progressView);
        this.g = (LinearLayout) findViewById(R.id.progressContainer);
        this.h = (TextView) findViewById(R.id.progressTv);
        ((TextView) findViewById(R.id.titleTv)).setText("文件预览");
        findViewById(R.id.backIv).setOnClickListener(new a());
        getIntent().getBooleanExtra("isOpenFile", false);
        this.d = getIntent().getStringExtra("url");
        this.i.sendEmptyMessageDelayed(1001, 500L);
        TextUtils.isEmpty(this.d);
    }
}
