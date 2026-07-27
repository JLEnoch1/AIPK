package com.example.flutter_official_webview.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Html;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import com.example.config.APPConfig;
import com.example.flutter_official_webview.R;
import com.example.flutter_official_webview.activity.DocumentActivity;
import com.example.flutter_official_webview.download.b;
import com.example.flutter_official_webview.download.c;
import com.umeng.analytics.pro.f;
import defpackage.ce0;
import defpackage.d4;
import defpackage.fq3;
import defpackage.gn1;
import defpackage.ow0;
import defpackage.pn1;
import defpackage.wr2;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class DocumentActivity extends BaseActivity {
    public static final a h = new a(null);
    private static String i = "LAUNCHER_URL_KEY";
    private static String j = "FILE_DOWNLOAD_PATH";
    private static String k = "PREVIEW_FILE";
    private static String l = "FILE_TYPE";
    private static String m = "FILE_NAME";
    private static String n = "FILE_OPERATION_TYPE";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f8958c;
    private String e;
    private String f;
    private com.example.flutter_official_webview.download.b g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f8957b = Type.BOTH.ordinal();
    private String d = "";

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }

        public final String a() {
            return DocumentActivity.j;
        }

        public final String b() {
            return DocumentActivity.m;
        }

        public final String c() {
            return DocumentActivity.n;
        }

        public final String d() {
            return DocumentActivity.l;
        }

        public final String e() {
            return DocumentActivity.k;
        }

        public final void startActivity(Context context, String str, String str2, String str3, boolean z, Type type) {
            pn1.f(context, f.X);
            pn1.f(type, "type");
            Bundle bundle = new Bundle();
            bundle.putString(b(), str2);
            bundle.putString(d(), str3);
            bundle.putString(a(), str);
            bundle.putBoolean(e(), APPConfig.INSTANCE.getBuildConfig().getBaseInfo().isDebug() || z);
            bundle.putInt(c(), type.ordinal());
            Intent intent = new Intent(context, (Class<?>) DocumentActivity.class);
            intent.putExtras(bundle);
            context.startActivity(intent);
        }
    }

    public static final class b implements b.c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f8960b;

        b(boolean z) {
            this.f8960b = z;
        }

        @Override // com.example.flutter_official_webview.download.b.c
        public void a(float f) {
        }

        @Override // com.example.flutter_official_webview.download.b.c
        public void b(String str) {
            Toast.makeText(DocumentActivity.this, String.valueOf(str), 0).show();
        }

        @Override // com.example.flutter_official_webview.download.b.c
        public void onComplete(String str) {
            if (d4.f20013a.a(DocumentActivity.this)) {
                View viewFindViewById = DocumentActivity.this.findViewById(R.id.spin_kit);
                if (viewFindViewById != null) {
                    viewFindViewById.setVisibility(8);
                }
                if (!this.f8960b) {
                    DocumentActivity.this.finish();
                    return;
                }
                if (!ow0.h(str)) {
                    Toast.makeText(DocumentActivity.this, "文件不存在", 0).show();
                    return;
                }
                DocumentActivity documentActivity = DocumentActivity.this;
                pn1.c(str);
                if (documentActivity.I(str)) {
                    return;
                }
                DocumentActivity.this.J(str);
            }
        }

        @Override // com.example.flutter_official_webview.download.b.c
        public void onStart() {
            View viewFindViewById = DocumentActivity.this.findViewById(R.id.spin_kit);
            if (viewFindViewById == null) {
                return;
            }
            viewFindViewById.setVisibility(0);
        }
    }

    private final void F(String str, String str2, String str3, boolean z) {
        this.g = c.b(this, str, str2, str3, new b(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G(DocumentActivity documentActivity, View view) {
        pn1.f(documentActivity, "this$0");
        documentActivity.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H(DocumentActivity documentActivity, boolean z) {
        pn1.f(documentActivity, "this$0");
        if (!z) {
            Toast.makeText(documentActivity, "没有权限", 0).show();
            documentActivity.finish();
            return;
        }
        if (documentActivity.f8957b != Type.PREVIEW.ordinal()) {
            documentActivity.F(documentActivity.d, documentActivity.e, documentActivity.f, documentActivity.f8958c);
            return;
        }
        if (!c.e(documentActivity.d, documentActivity.f)) {
            Toast.makeText(documentActivity, "文件不存在", 0).show();
            documentActivity.finish();
            return;
        }
        String str = documentActivity.d;
        String str2 = documentActivity.f;
        pn1.c(str2);
        String strD = c.d(str, str2);
        pn1.e(strD, "getFilepath(filepath, fileType!!)");
        documentActivity.d = strD;
        if (documentActivity.I(strD)) {
            return;
        }
        documentActivity.J(documentActivity.d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean I(String str) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void J(final String str) {
        TextView textView = (TextView) findViewById(R.id.disable_tips_tv);
        textView.setVisibility(0);
        fq3 fq3Var = fq3.f20885a;
        Locale locale = Locale.getDefault();
        String string = getResources().getString(R.string.not_support_tips);
        pn1.e(string, "resources.getString(R.string.not_support_tips)");
        String str2 = String.format(locale, string, Arrays.copyOf(new Object[]{"很抱歉，该文件格式不支持预览，是否尝试用", "系统应用程序打开?"}, 2));
        pn1.e(str2, "format(locale, format, *args)");
        textView.setText(Html.fromHtml(str2));
        textView.setOnClickListener(new View.OnClickListener() { // from class: ik0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DocumentActivity.K(this.f22263a, str, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K(DocumentActivity documentActivity, String str, View view) {
        pn1.f(documentActivity, "this$0");
        pn1.f(str, "$filepath");
        Intent intentG = gn1.g(documentActivity, str);
        if ((intentG != null ? intentG.resolveActivity(documentActivity.getPackageManager()) : null) != null) {
            documentActivity.startActivity(intentG);
        }
    }

    @Override // com.example.flutter_official_webview.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_document);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        com.example.flutter_official_webview.download.b bVar = this.g;
        if (bVar != null) {
            bVar.f();
        }
    }

    @Override // com.example.flutter_official_webview.activity.BaseActivity
    public void r(Bundle bundle) {
        pn1.f(bundle, "bundle");
        this.e = bundle.getString(m);
        this.f = bundle.getString(l);
        this.f8957b = bundle.getInt(n);
        this.f8958c = bundle.getBoolean(k);
        this.d = String.valueOf(bundle.getString(j));
    }

    @Override // com.example.flutter_official_webview.activity.BaseActivity
    public void s() {
        TextView textView = (TextView) findViewById(R.id.header_title_tv);
        String str = this.e;
        if (str == null) {
            str = "";
        }
        textView.setText(str);
        findViewById(R.id.back_tv).setOnClickListener(new View.OnClickListener() { // from class: gk0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DocumentActivity.G(this.f21592a, view);
            }
        });
        wr2.c(this, new wr2.a() { // from class: hk0
            @Override // wr2.a
            public final void a(boolean z) {
                DocumentActivity.H(this.f21918a, z);
            }
        }, "android.permission.WRITE_EXTERNAL_STORAGE");
    }
}
