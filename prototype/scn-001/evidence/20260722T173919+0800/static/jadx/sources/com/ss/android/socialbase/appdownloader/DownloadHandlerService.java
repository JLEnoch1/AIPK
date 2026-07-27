package com.ss.android.socialbase.appdownloader;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.os.IBinder;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.vl;
import com.ss.android.socialbase.appdownloader.view.DownloadTaskDeleteActivity;
import com.ss.android.socialbase.downloader.az.m;
import com.ss.android.socialbase.downloader.downloader.ae;
import com.ss.android.socialbase.downloader.downloader.cw;
import com.ss.android.socialbase.downloader.downloader.r;
import com.ss.android.socialbase.downloader.notification.j;
import com.ss.android.socialbase.downloader.notification.xt;
import com.ss.android.socialbase.downloader.r.h;
import com.ss.android.socialbase.downloader.r.wq;
import defpackage.mi5;
import defpackage.wy4;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class DownloadHandlerService extends Service {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f17785a = "DownloadHandlerService";

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ArrayList arrayList = new ArrayList();
                arrayList.add("application/vnd.android.package-archive");
                arrayList.add("mime_type_plg");
                ae.xt(cw.nd()).j(arrayList);
            } catch (Exception e) {
                vl.j(e);
            }
        }
    }

    static class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.ss.android.socialbase.downloader.ae.cw f17787a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ mi5 f17788b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ h f17789c;

        b(com.ss.android.socialbase.downloader.ae.cw cwVar, mi5 mi5Var, h hVar) {
            this.f17787a = cwVar;
            this.f17788b = mi5Var;
            this.f17789c = hVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            File file;
            PackageInfo packageInfoM;
            try {
                file = new File(this.f17787a.qv(), this.f17787a.tl());
            } catch (Exception e) {
                vl.j(e);
            }
            if (file.exists()) {
                try {
                    String str = (cw.nd() == null || (packageInfoM = wy4.m(this.f17787a, file)) == null) ? "" : packageInfoM.packageName;
                    mi5 mi5Var = this.f17788b;
                    if (mi5Var != null) {
                        mi5Var.a(this.f17787a.ae(), 3, str, -3, this.f17787a.hu());
                    }
                    h hVar = this.f17789c;
                    if (hVar != null) {
                        hVar.j(3, this.f17787a, str, "");
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    vl.j(e2);
                    return;
                }
                vl.j(e);
            }
        }
    }

    private void a(Context context, com.ss.android.socialbase.downloader.ae.cw cwVar, mi5 mi5Var, h hVar) {
        int iAe = cwVar.ae();
        Intent intent = new Intent(context, (Class<?>) DownloadTaskDeleteActivity.class);
        intent.putExtra("extra_click_download_ids", iAe);
        intent.addFlags(268435456);
        context.startActivity(intent);
        xt.j().j(iAe);
        cwVar.pz();
        if (mi5Var != null) {
            mi5Var.a(iAe, 7, "", cwVar.i(), cwVar.hu());
        }
        if (hVar != null) {
            hVar.j(7, cwVar, "", "");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void b(android.content.Context r2, int r3, boolean r4) {
        /*
            r0 = 0
            if (r4 == 0) goto L20
            com.ss.android.socialbase.downloader.downloader.r r4 = com.ss.android.socialbase.downloader.downloader.r.j()
            com.ss.android.socialbase.downloader.r.wq r4 = r4.vl(r3)
            if (r4 == 0) goto L20
            com.ss.android.socialbase.downloader.downloader.ae r1 = com.ss.android.socialbase.downloader.downloader.ae.xt(r2)     // Catch: java.lang.Throwable -> L1c
            com.ss.android.socialbase.downloader.ae.cw r1 = r1.tl(r3)     // Catch: java.lang.Throwable -> L1c
            if (r1 == 0) goto L20
            boolean r4 = r4.xt(r1)     // Catch: java.lang.Throwable -> L1c
            goto L21
        L1c:
            r4 = move-exception
            com.bytedance.sdk.component.utils.vl.j(r4)
        L20:
            r4 = 0
        L21:
            if (r4 == 0) goto L24
            return
        L24:
            r4 = 1
            int r3 = defpackage.wy4.h(r2, r3, r4)
            if (r3 != 0) goto L34
            java.lang.String r3 = "Open Fail!"
            android.widget.Toast r2 = android.widget.Toast.makeText(r2, r3, r0)
            r2.show()
        L34:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.appdownloader.DownloadHandlerService.b(android.content.Context, int, boolean):void");
    }

    private static void c(Context context, com.ss.android.socialbase.downloader.ae.cw cwVar) {
        if (m.xt(context.getApplicationContext()) && cwVar.qb()) {
            cwVar.k();
        }
    }

    public static void d(Context context, com.ss.android.socialbase.downloader.ae.cw cwVar, mi5 mi5Var, h hVar) {
        j jVarUp;
        int iAe = cwVar.ae();
        wq wqVarVl = r.j().vl(iAe);
        if ("application/vnd.android.package-archive".equals(cwVar.xw()) && wqVarVl != null && wy4.z(context, cwVar) && wqVarVl.cw(cwVar)) {
        }
        boolean z = false;
        switch (cwVar.i()) {
            case -4:
            case -1:
                if (com.ss.android.socialbase.downloader.jy.j.j(iAe).xt("enable_notification_ui") >= 2 && cwVar.x()) {
                    cwVar.r(false);
                }
                ae.xt(context).up(iAe);
                break;
            case -3:
                b(cw.nd(), iAe, true);
                e(context, mi5Var, cwVar);
                if (com.ss.android.socialbase.downloader.jy.j.j(iAe).j("notification_click_install_auto_cancel", 1) != 0 || (jVarUp = xt.j().up(iAe)) == null) {
                    z = true;
                } else {
                    jVarUp.ae();
                    jVarUp.j(-3, null, false, true);
                }
                if (z) {
                    xt.j().j(iAe);
                }
                break;
            case -2:
                if (r.j().up(iAe)) {
                    ae.xt(context).cw(iAe);
                } else {
                    wy4.w(cwVar, true, false);
                }
                if (mi5Var != null) {
                    mi5Var.a(iAe, 6, "", cwVar.i(), cwVar.hu());
                }
                if (hVar != null) {
                    hVar.j(6, cwVar, "", "");
                }
                break;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                ae.xt(context).j(iAe);
                c(context, cwVar);
                if (mi5Var != null) {
                    mi5Var.a(iAe, 5, "", cwVar.i(), cwVar.hu());
                }
                if (hVar != null) {
                    hVar.j(5, cwVar, "", "");
                }
                break;
        }
    }

    private static void e(Context context, mi5 mi5Var, com.ss.android.socialbase.downloader.ae.cw cwVar) {
        if (cwVar == null) {
            return;
        }
        h hVarG = ae.xt(context).g(cwVar.ae());
        if (mi5Var == null && hVarG == null) {
            return;
        }
        cw.qv().execute(new b(cwVar, mi5Var, hVarG));
    }

    private boolean f(Context context, Intent intent) {
        if (intent == null) {
            return false;
        }
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            return false;
        }
        int intExtra = intent.getIntExtra("extra_click_download_ids", 0);
        intent.getIntExtra("extra_click_download_type", 0);
        mi5 mi5VarD = com.ss.android.socialbase.appdownloader.a.L().d();
        h hVarG = ae.xt(this).g(intExtra);
        if (intent.getBooleanExtra("extra_from_notification", false) && com.ss.android.socialbase.downloader.jy.j.j(intExtra).xt("notification_opt_2") == 1) {
            xt.j().m(intExtra);
        }
        com.ss.android.socialbase.downloader.ae.cw cwVarTl = ae.xt(context).tl(intExtra);
        if (cwVarTl == null) {
            return false;
        }
        if (action.equals("android.ss.intent.action.DOWNLOAD_CLICK_CONTENT")) {
            g(context, cwVarTl, mi5VarD, hVarG);
        } else if (action.equals("android.ss.intent.action.DOWNLOAD_OPEN")) {
            d(context, cwVarTl, mi5VarD, hVarG);
        } else if (action.equals("android.ss.intent.action.DOWNLOAD_CLICK_BTN")) {
            if (cwVarTl.i() == 0) {
                return false;
            }
            d(context, cwVarTl, mi5VarD, hVarG);
            if (cwVarTl.hw() && com.ss.android.socialbase.downloader.jy.j.j(intExtra).j("no_hide_notification", 0) == 0) {
                if (!(com.ss.android.socialbase.downloader.jy.j.j(intExtra).xt("enable_notification_ui") >= 2 && cwVarTl.i() == -1)) {
                    xt.j().j(intExtra);
                    xt.j().m(intExtra);
                }
            }
        } else if (action.equals("android.ss.intent.action.DOWNLOAD_DELETE")) {
            a(context, cwVarTl, mi5VarD, hVarG);
        } else if (action.equals("android.ss.intent.action.DOWNLOAD_HIDE")) {
            xt.j().j(intExtra);
        } else if (action.equals("android.intent.action.MEDIA_MOUNTED")) {
            cw.qv().execute(new a());
            return true;
        }
        return false;
    }

    private void g(Context context, com.ss.android.socialbase.downloader.ae.cw cwVar, mi5 mi5Var, h hVar) {
        boolean zJ;
        int iAe = cwVar.ae();
        wq wqVarVl = r.j().vl(iAe);
        if (wqVarVl != null) {
            try {
                zJ = wqVarVl.j(cwVar);
            } catch (Throwable th) {
                vl.j(th);
                zJ = false;
            }
        } else {
            zJ = false;
        }
        if (zJ) {
            return;
        }
        Intent intent = new Intent(context, (Class<?>) DownloadTaskDeleteActivity.class);
        intent.putExtra("extra_click_download_ids", iAe);
        intent.addFlags(268435456);
        context.startActivity(intent);
        xt.j().j(iAe);
        cwVar.pz();
        if (mi5Var != null) {
            mi5Var.a(iAe, 7, "", cwVar.i(), cwVar.hu());
        }
        if (hVar != null) {
            hVar.j(7, cwVar, "", "");
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        cw.j(this);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        if (com.ss.android.socialbase.downloader.m.j.j()) {
            com.ss.android.socialbase.downloader.m.j.xt(f17785a, "onStartCommand");
        }
        f(cw.nd(), intent);
        stopSelf();
        return 2;
    }
}
