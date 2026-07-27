package com.ss.android.socialbase.appdownloader.view;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.vl;
import com.ss.android.socialbase.downloader.ae.cw;
import com.ss.android.socialbase.downloader.az.m;
import com.ss.android.socialbase.downloader.downloader.ae;
import com.ss.android.socialbase.downloader.r.h;
import defpackage.f65;
import defpackage.ia5;
import defpackage.mi5;
import defpackage.mj5;
import defpackage.qf5;
import defpackage.ya5;

/* JADX INFO: loaded from: classes5.dex */
public class DownloadTaskDeleteActivity extends Activity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private mj5 f17832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Intent f17833b;

    class a implements DialogInterface.OnCancelListener {
        a() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            DownloadTaskDeleteActivity.this.finish();
        }
    }

    class b implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f17835a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ cw f17836b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f17837c;

        b(boolean z, cw cwVar, int i) {
            this.f17835a = z;
            this.f17836b = cwVar;
            this.f17837c = i;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            if (this.f17835a) {
                DownloadTaskDeleteActivity.this.c(this.f17836b, this.f17837c);
            }
            DownloadTaskDeleteActivity.this.finish();
        }
    }

    class c implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f17838a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ cw f17839b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f17840c;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ae.xt(DownloadTaskDeleteActivity.this).cw(c.this.f17839b.ae());
            }
        }

        c(boolean z, cw cwVar, int i) {
            this.f17838a = z;
            this.f17839b = cwVar;
            this.f17840c = i;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            if (this.f17838a) {
                this.f17839b.r(true);
                ae.xt(DownloadTaskDeleteActivity.this).j(this.f17839b.ae());
                new Handler(Looper.getMainLooper()).postDelayed(new a(), 100L);
            } else {
                DownloadTaskDeleteActivity.this.c(this.f17839b, this.f17840c);
            }
            DownloadTaskDeleteActivity.this.finish();
        }
    }

    private void a() {
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.alpha = 0.0f;
        window.setAttributes(attributes);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(cw cwVar, int i) {
        mi5 mi5VarD = com.ss.android.socialbase.appdownloader.a.L().d();
        if (mi5VarD != null) {
            mi5VarD.j(cwVar);
        }
        h hVarG = ae.xt(com.ss.android.socialbase.downloader.downloader.cw.nd()).g(i);
        if (hVarG != null) {
            hVarG.j(10, cwVar, "", "");
        }
        if (com.ss.android.socialbase.downloader.downloader.cw.nd() != null) {
            ae.xt(com.ss.android.socialbase.downloader.downloader.cw.nd()).xt(i);
        }
    }

    private void d() {
        Intent intent;
        if (this.f17832a != null || (intent = this.f17833b) == null) {
            return;
        }
        try {
            boolean z = false;
            int intExtra = intent.getIntExtra("extra_click_download_ids", 0);
            cw cwVarTl = ae.xt(getApplicationContext()).tl(intExtra);
            if (cwVarTl == null) {
                return;
            }
            String strG = cwVarTl.g();
            if (TextUtils.isEmpty(strG)) {
                vl.xt("DeleteActivity", "Missing appName; skipping handle");
                return;
            }
            String string = String.format(getString(f65.b(this, "tt_appdownloader_notification_download_delete")), strG);
            qf5 qf5VarX = com.ss.android.socialbase.appdownloader.a.L().X();
            ya5 ya5VarJ = qf5VarX != null ? qf5VarX.j(this) : null;
            if (ya5VarJ == null) {
                ya5VarJ = new ia5(this);
            }
            int iB = f65.b(this, "tt_appdownloader_tip");
            int iB2 = f65.b(this, "tt_appdownloader_label_ok");
            int iB3 = f65.b(this, "tt_appdownloader_label_cancel");
            if (com.ss.android.socialbase.downloader.jy.j.j(cwVarTl.ae()).j("cancel_with_net_opt", 0) == 1 && m.tl() && cwVarTl.uq() != cwVarTl.ka()) {
                z = true;
            }
            if (z) {
                iB2 = f65.b(this, "tt_appdownloader_label_reserve_wifi");
                iB3 = f65.b(this, "tt_appdownloader_label_cancel_directly");
                string = getResources().getString(f65.b(this, "tt_appdownloader_resume_in_wifi"));
            }
            ya5VarJ.j(iB).j(string).a(iB2, new c(z, cwVarTl, intExtra)).b(iB3, new b(z, cwVarTl, intExtra)).c(new a());
            this.f17832a = ya5VarJ.j();
        } catch (Exception e) {
            vl.j(e);
        }
    }

    @Override // android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        a();
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f17833b = getIntent();
        d();
        mj5 mj5Var = this.f17832a;
        if (mj5Var != null && !mj5Var.xt()) {
            this.f17832a.j();
        } else if (this.f17832a == null) {
            finish();
        }
    }
}
