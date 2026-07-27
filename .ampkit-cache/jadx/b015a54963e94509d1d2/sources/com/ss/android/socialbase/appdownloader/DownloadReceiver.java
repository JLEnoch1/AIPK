package com.ss.android.socialbase.appdownloader;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.vl;
import com.ss.android.socialbase.downloader.ae.cw;
import com.ss.android.socialbase.downloader.az.m;
import com.ss.android.socialbase.downloader.downloader.ae;
import com.ss.android.socialbase.downloader.notification.j;
import com.ss.android.socialbase.downloader.notification.xt;
import com.ss.android.socialbase.downloader.r.h;
import defpackage.mi5;
import defpackage.wy4;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class DownloadReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f17790b = "DownloadReceiver";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Handler f17791a = new Handler(Looper.getMainLooper());

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Intent f17792a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f17793b;

        /* JADX INFO: renamed from: com.ss.android.socialbase.appdownloader.DownloadReceiver$a$a, reason: collision with other inner class name */
        class RunnableC0603a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ cw f17795a;

            /* JADX INFO: renamed from: com.ss.android.socialbase.appdownloader.DownloadReceiver$a$a$a, reason: collision with other inner class name */
            class RunnableC0604a implements Runnable {
                RunnableC0604a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (RunnableC0603a.this.f17795a.ag()) {
                            m.xt(RunnableC0603a.this.f17795a);
                        }
                    } catch (Throwable th) {
                        vl.j(th);
                    }
                }
            }

            RunnableC0603a(cw cwVar) {
                this.f17795a = cwVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.ss.android.socialbase.downloader.downloader.cw.qv().execute(new RunnableC0604a());
            }
        }

        a(Intent intent, Context context) {
            this.f17792a = intent;
            this.f17793b = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            Uri data = this.f17792a.getData();
            if (data == null) {
                return;
            }
            String schemeSpecificPart = data.getSchemeSpecificPart();
            mi5 mi5VarD = com.ss.android.socialbase.appdownloader.a.L().d();
            if (mi5VarD != null) {
                mi5VarD.j(this.f17793b, schemeSpecificPart);
            }
            List<cw> listXt = ae.xt(this.f17793b).xt("application/vnd.android.package-archive");
            if (listXt != null) {
                for (cw cwVar : listXt) {
                    if (cwVar != null && wy4.E(cwVar, schemeSpecificPart)) {
                        h hVarG = ae.xt(this.f17793b).g(cwVar.ae());
                        if (hVarG != null && m.m(hVarG.j())) {
                            hVarG.j(9, cwVar, schemeSpecificPart, "");
                        }
                        j jVarUp = xt.j().up(cwVar.ae());
                        if (jVarUp != null) {
                            jVarUp.j((com.ss.android.socialbase.downloader.up.j) null, false);
                        }
                        if (com.ss.android.socialbase.downloader.jy.j.j(cwVar.ae()).j("install_queue_enable", 0) == 1) {
                            com.ss.android.socialbase.appdownloader.b.f().i(cwVar, schemeSpecificPart);
                        }
                        DownloadReceiver.this.f17791a.postDelayed(new RunnableC0603a(cwVar), 1000L);
                        return;
                    }
                }
            }
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f17798a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f17799b;

        b(Context context, String str) {
            this.f17798a = context;
            this.f17799b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Intent intent = new Intent(this.f17798a, (Class<?>) DownloadHandlerService.class);
                intent.setAction(this.f17799b);
                this.f17798a.startService(intent);
            } catch (Throwable th) {
                vl.j(th);
            }
        }
    }

    private void b(Context context, String str) {
        if (com.ss.android.socialbase.downloader.downloader.cw.rn()) {
            com.ss.android.socialbase.downloader.downloader.cw.j(new b(context, str), 2000L, TimeUnit.MILLISECONDS);
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (context == null || intent == null) {
            return;
        }
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            return;
        }
        if (action.equals("android.intent.action.MEDIA_MOUNTED")) {
            if (com.ss.android.socialbase.downloader.m.j.j()) {
                com.ss.android.socialbase.downloader.m.j.j(f17790b, "Received broadcast intent for android.intent.action.MEDIA_MOUNTED");
            }
            b(context, action);
        } else if (action.equals("android.intent.action.PACKAGE_ADDED") || action.equals("android.intent.action.PACKAGE_REPLACED")) {
            com.ss.android.socialbase.downloader.downloader.cw.qv().execute(new a(intent, context));
        }
    }
}
