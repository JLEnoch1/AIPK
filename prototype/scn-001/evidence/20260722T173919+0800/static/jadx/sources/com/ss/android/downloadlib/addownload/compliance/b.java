package com.ss.android.downloadlib.addownload.compliance;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.baidu.mapapi.http.HttpClient;
import com.bytedance.gromore.R;
import com.ss.android.downloadlib.addownload.compliance.r;
import com.ss.android.downloadlib.guide.install.ClipImageView;
import defpackage.ij5;
import defpackage.pl5;
import defpackage.wa5;
import defpackage.wy4;

/* JADX INFO: loaded from: classes5.dex */
public class b extends Dialog {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f17753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f17754b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f17755c;
    private TextView d;
    private TextView e;
    private TextView f;
    private ClipImageView g;
    private LinearLayout h;
    private Activity i;
    private final long j;
    private long k;
    private final pl5 l;

    class a implements DialogInterface.OnCancelListener {
        a() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            com.ss.android.downloadlib.addownload.compliance.a.c("lp_app_dialog_cancel", b.this.k);
        }
    }

    /* JADX INFO: renamed from: com.ss.android.downloadlib.addownload.compliance.b$b, reason: collision with other inner class name */
    class C0601b implements r.c {
        C0601b() {
        }

        @Override // com.ss.android.downloadlib.addownload.compliance.r.c
        public void j(Bitmap bitmap) {
            if (bitmap != null) {
                b.this.g.setImageBitmap(bitmap);
            } else {
                com.ss.android.downloadlib.addownload.compliance.a.a(8, b.this.k);
            }
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            com.ss.android.downloadlib.addownload.compliance.c.a().c(b.this.i);
            AppDetailInfoActivity.b(b.this.i, b.this.j);
            com.ss.android.downloadlib.addownload.compliance.a.c("lp_app_dialog_click_detail", b.this.k);
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            com.ss.android.downloadlib.addownload.compliance.c.a().c(b.this.i);
            AppPrivacyPolicyActivity.b(b.this.i, b.this.j);
            com.ss.android.downloadlib.addownload.compliance.a.c("lp_app_dialog_click_privacy", b.this.k);
        }
    }

    class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            b.this.dismiss();
            com.ss.android.downloadlib.addownload.compliance.a.c("lp_app_dialog_click_giveup", b.this.k);
        }
    }

    class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            com.ss.android.downloadlib.addownload.compliance.a.c("lp_app_dialog_click_download", b.this.k);
            com.ss.android.downloadlib.addownload.compliance.c.a().i(b.this.k);
            b.this.dismiss();
        }
    }

    public b(@NonNull Activity activity, long j) {
        super(activity);
        this.i = activity;
        this.j = j;
        this.l = cw.j().get(Long.valueOf(j));
    }

    private void c() {
        this.f17753a = (TextView) findViewById(R.id.tv_app_name);
        this.f17754b = (TextView) findViewById(R.id.tv_app_version);
        this.f17755c = (TextView) findViewById(R.id.tv_app_developer);
        this.d = (TextView) findViewById(R.id.tv_app_detail);
        this.e = (TextView) findViewById(R.id.tv_app_privacy);
        this.f = (TextView) findViewById(R.id.tv_give_up);
        this.g = (ClipImageView) findViewById(R.id.iv_app_icon);
        this.h = (LinearLayout) findViewById(R.id.ll_download);
        this.f17753a.setText(wa5.q(this.l.e, HttpClient.ENDFLAG));
        this.f17754b.setText("版本号：" + wa5.q(this.l.f, HttpClient.ENDFLAG));
        this.f17755c.setText("开发者：" + wa5.q(this.l.g, "应用信息正在完善中"));
        this.g.setRoundRadius(wa5.f(ij5.getContext(), 8.0f));
        this.g.setBackgroundColor(Color.parseColor("#EBEBEB"));
        r.j().j(this.j, new C0601b());
        this.d.setOnClickListener(new c());
        this.e.setOnClickListener(new d());
        this.f.setOnClickListener(new e());
        this.h.setOnClickListener(new f());
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        wy4.u(this.i);
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (this.l == null) {
            dismiss();
            return;
        }
        requestWindowFeature(1);
        setContentView(R.layout.ttdownloader_dialog_appinfo);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(R.drawable.ttdownloader_bg_transparent);
        }
        setCancelable(true);
        setCanceledOnTouchOutside(true);
        this.k = this.l.f25278b;
        c();
        com.ss.android.downloadlib.addownload.compliance.a.f("lp_app_dialog_show", this.k);
        setOnCancelListener(new a());
    }
}
