package com.ss.android.socialbase.appdownloader;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.sdk.component.utils.vl;
import com.ss.android.socialbase.appdownloader.view.DownloadHandleNotificationActivity;
import com.ss.android.socialbase.downloader.ae.cw;
import com.ss.android.socialbase.downloader.ae.r;
import com.ss.android.socialbase.downloader.az.m;
import com.ss.android.socialbase.downloader.downloader.ae;
import com.ss.android.socialbase.downloader.downloader.mi;
import com.ss.android.socialbase.downloader.downloader.xt;
import com.ss.android.socialbase.downloader.impls.w;
import com.ss.android.socialbase.downloader.m.j;
import com.ss.android.socialbase.downloader.r.az;
import com.ss.android.socialbase.downloader.r.gq;
import com.ss.android.socialbase.downloader.r.h;
import com.ss.android.socialbase.downloader.r.uf;
import com.ss.android.socialbase.downloader.r.ws;
import com.ss.android.socialbase.downloader.xt.up;
import defpackage.df5;
import defpackage.g65;
import defpackage.gz4;
import defpackage.if5;
import defpackage.jl5;
import defpackage.jr4;
import defpackage.ka5;
import defpackage.mi5;
import defpackage.qf5;
import defpackage.qh5;
import defpackage.sc5;
import defpackage.sr4;
import defpackage.tc5;
import defpackage.tq4;
import defpackage.wk5;
import defpackage.wy4;
import defpackage.yj5;
import io.flutter.plugins.connectivity.ConnectivityBroadcastReceiver;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    private static final String r = "a";
    private static volatile a s = null;
    private static boolean t = false;
    private static boolean u = false;
    private static boolean v = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f17801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f17802b;
    private Future d;
    private int e;
    private qf5 h;
    private mi5 i;
    private g65 j;
    private qh5 k;
    private tq4 l;
    private df5 m;
    private gq n;
    private uf o;
    private jr4 p;
    private gz4 q;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DownloadReceiver f17803c = new DownloadReceiver();
    private boolean f = false;
    private boolean g = false;

    /* JADX INFO: renamed from: com.ss.android.socialbase.appdownloader.a$a, reason: collision with other inner class name */
    class RunnableC0605a implements Runnable {
        RunnableC0605a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.H();
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            j.xt(a.r, "registerDownloadReceiver tryUnRegisterTempAppInstallDownloadReceiver run inner");
            a.this.G();
            a.this.H();
        }
    }

    class c implements w.xt {
        c() {
        }

        @Override // com.ss.android.socialbase.downloader.impls.w.xt
        public void j(cw cwVar, long j, boolean z, int i) {
            RetryJobSchedulerService.a(cwVar, j, z, i);
        }
    }

    class d implements az {
        d() {
        }

        @Override // com.ss.android.socialbase.downloader.r.az
        public void j(cw cwVar, com.ss.android.socialbase.downloader.up.j jVar, int i) {
            if (a.this.j != null) {
                a.this.j.j(cwVar, jVar, i);
            }
        }
    }

    class e implements sr4 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f17808a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ r f17809b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f17810c;
        final /* synthetic */ boolean d;

        e(String str, r rVar, int i, boolean z) {
            this.f17808a = str;
            this.f17809b = rVar;
            this.f17810c = i;
            this.d = z;
        }

        @Override // defpackage.sr4
        public void j() {
            j.xt(a.r, "notification permission granted, start download :" + this.f17808a);
            a.this.x(this.f17809b, this.f17810c, this.d);
        }

        @Override // defpackage.sr4
        public void xt() {
            j.xt(a.r, "notification permission denied, start download :" + this.f17808a);
            a.this.x(this.f17809b, this.f17810c, this.d);
        }
    }

    private a() {
    }

    public static boolean F(Context context, int i) {
        return wy4.h(context, i, true) == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H() {
        synchronized (this.f17803c) {
            if (u) {
                return;
            }
            try {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction(ConnectivityBroadcastReceiver.CONNECTIVITY_ACTION);
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("android.intent.action.MEDIA_MOUNTED");
                intentFilter2.addDataScheme("file");
                com.ss.android.socialbase.downloader.downloader.cw.nd().registerReceiver(this.f17803c, intentFilter);
                com.ss.android.socialbase.downloader.downloader.cw.nd().registerReceiver(this.f17803c, intentFilter2);
                u = true;
            } catch (Exception e2) {
                vl.j(e2);
            }
            j.xt(r, "registerDownloadReceiver mIsRegistered:" + u);
        }
    }

    public static a L() {
        if (s == null) {
            synchronized (a.class) {
                if (s == null) {
                    s = new a();
                }
            }
        }
        return s;
    }

    private void N() {
        w.j(new c());
    }

    public static Pair<Intent, Boolean> T(Context context, int i) {
        return Build.VERSION.SDK_INT >= 31 && com.ss.android.socialbase.downloader.jy.j.j(i).xt("enable_target_34") > 0 ? new Pair<>(new Intent(context, (Class<?>) DownloadHandleNotificationActivity.class), Boolean.TRUE) : new Pair<>(new Intent(context, (Class<?>) DownloadHandlerService.class), Boolean.FALSE);
    }

    private cw U(Context context, String str) {
        List<cw> listJ = ae.xt(context).j(str);
        if (listJ == null) {
            return null;
        }
        for (cw cwVar : listJ) {
            if (cwVar != null && cwVar.ag()) {
                return cwVar;
            }
        }
        return null;
    }

    private void Y(int i) {
        this.e = com.ss.android.socialbase.downloader.jy.j.cw().j("app_install_keep_receiver_time_s", 60);
        j.xt(r, "tryUnRegisterTempAppInstallDownloadReceiver mAppInstallReceiverKeepTime:" + this.e);
        if (this.e <= 0) {
            return;
        }
        if (i > 0) {
            this.e = i;
        }
        Future future = this.d;
        if (future != null) {
            try {
                future.cancel(true);
            } catch (Throwable th) {
                vl.j(th);
            }
        }
        this.d = com.ss.android.socialbase.downloader.downloader.cw.j(new b(), this.e, TimeUnit.SECONDS);
    }

    private void e(Context context) {
        if (context == null || t) {
            return;
        }
        up.j("application/vnd.android.package-archive");
        com.ss.android.socialbase.downloader.downloader.cw.j(context);
        com.ss.android.socialbase.downloader.downloader.cw.j(new wk5());
        if (this.g) {
            com.ss.android.socialbase.downloader.downloader.cw.j(new RunnableC0605a(), 5L, TimeUnit.SECONDS);
        } else {
            H();
        }
        N();
        t = true;
    }

    public static PendingIntent i(Context context, Pair<Intent, Boolean> pair, int i) {
        return ((Boolean) pair.second).booleanValue() ? PendingIntent.getActivity(context, i, (Intent) pair.first, 201326592) : PendingIntent.getService(context, i, (Intent) pair.first, 201326592);
    }

    private cw k(Context context, String str, File file) {
        if (context == null || TextUtils.isEmpty(str) || file == null) {
            return null;
        }
        return ae.xt(context).xt(str, file.getAbsolutePath());
    }

    private h l(tc5 tc5Var) {
        if (tc5Var == null) {
            return null;
        }
        return new f(tc5Var);
    }

    private List<com.ss.android.socialbase.downloader.ae.up> p(List<com.ss.android.socialbase.downloader.ae.up> list) {
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        if (list != null && list.size() > 0) {
            for (com.ss.android.socialbase.downloader.ae.up upVar : list) {
                if (upVar != null && !TextUtils.isEmpty(upVar.j()) && !TextUtils.isEmpty(upVar.xt())) {
                    if (upVar.j().equals("User-Agent")) {
                        z = true;
                    }
                    arrayList.add(new com.ss.android.socialbase.downloader.ae.up(upVar.j(), upVar.xt()));
                }
            }
        }
        if (!z) {
            arrayList.add(new com.ss.android.socialbase.downloader.ae.up("User-Agent", ka5.f23306a));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x(r rVar, int i, boolean z) {
        if (rVar == null) {
            return;
        }
        rVar.av();
        cw cwVarJ = rVar.j();
        if (cwVarJ != null) {
            cwVarJ.ws(i);
        }
        if (cwVarJ == null || !z) {
            return;
        }
        cwVarJ.az(z);
    }

    public void A(uf ufVar) {
        this.o = ufVar;
    }

    public void B(gz4 gz4Var) {
        this.q = gz4Var;
    }

    public void C(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f17802b = str;
    }

    public void D(df5 df5Var) {
        this.m = df5Var;
    }

    public void E(qh5 qh5Var) {
        this.k = qh5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0022 A[Catch: all -> 0x001c, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x0014, B:10:0x0018, B:16:0x0022, B:17:0x0027, B:15:0x001f), top: B:22:0x0003, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void G() {
        /*
            r3 = this;
            com.ss.android.socialbase.appdownloader.DownloadReceiver r0 = r3.f17803c
            monitor-enter(r0)
            boolean r1 = com.ss.android.socialbase.appdownloader.a.u     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
            if (r1 == 0) goto L22
            android.content.Context r1 = com.ss.android.socialbase.downloader.downloader.cw.nd()     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
            com.ss.android.socialbase.appdownloader.DownloadReceiver r2 = r3.f17803c     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
            r1.unregisterReceiver(r2)     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
            boolean r1 = com.ss.android.socialbase.appdownloader.a.v     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
            if (r1 == 0) goto L22
            jr4 r1 = r3.p     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
            if (r1 == 0) goto L22
            r1.xt()     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
            goto L22
        L1c:
            r1 = move-exception
            goto L30
        L1e:
            r1 = move-exception
            com.bytedance.sdk.component.utils.vl.j(r1)     // Catch: java.lang.Throwable -> L1c
        L22:
            r1 = 0
            com.ss.android.socialbase.appdownloader.a.u = r1     // Catch: java.lang.Throwable -> L1c
            com.ss.android.socialbase.appdownloader.a.v = r1     // Catch: java.lang.Throwable -> L1c
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1c
            java.lang.String r0 = com.ss.android.socialbase.appdownloader.a.r
            java.lang.String r1 = "registerDownloadReceiver unRegisterDownloadReceiver"
            com.ss.android.socialbase.downloader.m.j.xt(r0, r1)
            return
        L30:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1c
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.appdownloader.a.G():void");
    }

    public tq4 I() {
        return this.l;
    }

    public String K() {
        return this.f17801a;
    }

    public g65 M() {
        return this.j;
    }

    public df5 O() {
        return this.m;
    }

    public String P() {
        return this.f17802b;
    }

    public void Q() {
        if (com.ss.android.socialbase.downloader.jy.j.cw().j("enable_app_install_receiver", 1) <= 0) {
            j.xt(r, "disable app install receiver");
            return;
        }
        synchronized (this.f17803c) {
            try {
                if (v) {
                    return;
                }
                try {
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
                    intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
                    intentFilter.addDataScheme("package");
                    com.ss.android.socialbase.downloader.downloader.cw.nd().registerReceiver(this.f17803c, intentFilter);
                    v = true;
                    jr4 jr4Var = this.p;
                    if (jr4Var != null) {
                        jr4Var.j();
                    }
                } catch (Throwable th) {
                    vl.j(th);
                }
                j.xt(r, "tryRegisterTempAppInstallDownloadReceiver mIsAppInstallRegistered:" + u);
            } finally {
                Y(0);
            }
        }
    }

    public uf R() {
        return this.o;
    }

    public yj5 S() {
        return null;
    }

    public List<cw> W(Context context) {
        return ae.xt(context).r("application/vnd.android.package-archive");
    }

    public qf5 X() {
        return this.h;
    }

    public void Z(String str) {
        ae.xt(com.ss.android.socialbase.downloader.downloader.cw.nd()).up(str);
    }

    public boolean a() {
        return com.ss.android.socialbase.downloader.jy.j.xt().optInt("package_flag_config", 1) == 1;
    }

    public mi b() {
        return ae.xt(com.ss.android.socialbase.downloader.downloader.cw.nd()).xt();
    }

    public qh5 c() {
        return this.k;
    }

    public mi5 d() {
        return this.i;
    }

    public File f() {
        return ae.xt(com.ss.android.socialbase.downloader.downloader.cw.nd()).cw();
    }

    public gq g() {
        return this.n;
    }

    public int h(sc5 sc5Var) {
        int i;
        String str;
        int i2;
        cw cwVarTl;
        if (sc5Var == null || sc5Var.getContext() == null) {
            return 0;
        }
        try {
            List<com.ss.android.socialbase.downloader.ae.up> listP = p(sc5Var.m0());
            String strC = sc5Var.C();
            if (TextUtils.isEmpty(strC)) {
                return 0;
            }
            int iZ = sc5Var.Z();
            boolean z = iZ == 0;
            String strX = sc5Var.x();
            String strN0 = sc5Var.N0();
            if (TextUtils.isEmpty(strX)) {
                strX = wy4.t(strC, strN0, sc5Var.F0(), z);
            }
            if (strX.length() > 255) {
                strX = strX.substring(strX.length() - 255);
            }
            if (TextUtils.isEmpty(strN0)) {
                strN0 = strX;
            }
            String strF0 = sc5Var.F0();
            if (strX.endsWith(".apk") && !wy4.d(sc5Var.F0())) {
                strF0 = "application/vnd.android.package-archive";
            }
            String strL = sc5Var.l();
            if (TextUtils.isEmpty(sc5Var.l())) {
                strL = wy4.L();
            }
            String str2 = strL;
            if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(strX)) {
                String strA = sc5Var.A();
                if (TextUtils.isEmpty(strA)) {
                    strA = strC;
                }
                int iJ = com.ss.android.socialbase.downloader.downloader.cw.j(strA, str2);
                if (com.ss.android.socialbase.downloader.jy.j.j(sc5Var.R()).j("resume_task_override_settings") && (cwVarTl = ae.xt(com.ss.android.socialbase.downloader.downloader.cw.nd()).tl(iJ)) != null) {
                    try {
                        sc5Var.L(new JSONObject(cwVarTl.hl()));
                    } catch (Throwable unused) {
                    }
                }
                com.ss.android.socialbase.downloader.jy.j.j(iJ, sc5Var.R());
                boolean zJ = sc5Var.j();
                boolean z2 = (com.ss.android.socialbase.downloader.jy.j.j(iJ).j("modify_force", 1) == 1 && !zJ && m.r(str2, strX) && ae.xt(sc5Var.getContext()).tl(iJ) == null) ? true : zJ;
                com.ss.android.socialbase.downloader.r.a aVarD0 = sc5Var.d0();
                if (aVarD0 != null || (!sc5Var.D0() && !sc5Var.Y())) {
                    i = iJ;
                    str = str2;
                } else if (sc5Var.J0() != null) {
                    aVarD0 = new jl5(sc5Var.J0());
                    i = iJ;
                    str = str2;
                } else {
                    i = iJ;
                    str = str2;
                    aVarD0 = new jl5(sc5Var.getContext(), iJ, strN0, str, strX, sc5Var.j0());
                }
                az azVarB0 = sc5Var.b0();
                if (azVarB0 == null) {
                    azVarB0 = new d();
                }
                List<ws> listA = com.ss.android.socialbase.downloader.downloader.cw.a();
                if (!listA.isEmpty()) {
                    Iterator<ws> it = listA.iterator();
                    while (it.hasNext()) {
                        sc5Var.H(it.next());
                    }
                }
                String strJ0 = sc5Var.j0();
                try {
                    JSONObject jSONObject = !TextUtils.isEmpty(strJ0) ? new JSONObject(strJ0) : new JSONObject();
                    jSONObject.put("auto_install_with_notification", sc5Var.d());
                    jSONObject.put("auto_install_without_notification", sc5Var.Y());
                    strJ0 = jSONObject.toString();
                } catch (Throwable unused2) {
                }
                boolean z3 = sc5Var.D0() || sc5Var.Y();
                if (!z3 || com.ss.android.socialbase.downloader.jy.j.j(i).xt("enable_notification_ui") <= 0) {
                    i2 = i;
                } else {
                    i2 = i;
                    com.ss.android.socialbase.appdownloader.up.cw.d().f(i2, sc5Var.s());
                }
                r rVarXt = xt.j(sc5Var.getContext()).cw(strC).xt(sc5Var.s0()).j(strX).xt(strN0).r(str).xt(sc5Var.y0()).j(listP).j(azVarB0).j(sc5Var.E0()).xt(sc5Var.L0()).r(z3).up(strJ0).m(strF0).r(sc5Var.y()).cw(sc5Var.U()).j(sc5Var.t()).xt(aVarD0);
                sc5Var.q0();
                r rVarI = rVarXt.j(l(null)).cw(z2).m(sc5Var.B()).ae(sc5Var.H0()).j(sc5Var.g()).j(sc5Var.e()).up(sc5Var.P()).ae(sc5Var.S()).tl(sc5Var.v0()).j(sc5Var.r()).tl(sc5Var.k()).g(sc5Var.t0()).g(sc5Var.a()).oq(sc5Var.T()).vl(sc5Var.w()).jy(sc5Var.r0()).j(sc5Var.q()).j(sc5Var.a0()).j(sc5Var.g0()).ws(sc5Var.I0()).j(sc5Var.c0()).j(sc5Var.U0()).qv(sc5Var.z0()).j(sc5Var.z()).j(sc5Var.R()).oq(sc5Var.s()).az(sc5Var.i0()).vl(sc5Var.S0()).j(sc5Var.u0()).up(sc5Var.p()).xt(sc5Var.h0()).av(sc5Var.M0()).qv(sc5Var.A()).i(sc5Var.Q());
                if (rVarI != null && !sc5Var.T0().isEmpty()) {
                    rVarI.cw(sc5Var.T0());
                }
                if (rVarI != null) {
                    if (!z3 || !sc5Var.i() || sc5Var.getActivity() == null || sc5Var.getActivity().isFinishing() || if5.e()) {
                        j.xt(r, "notification permission need not request, start download :".concat(String.valueOf(strN0)));
                        if5.b(i2);
                        x(rVarI, iZ, z);
                        rVarI.j();
                    } else {
                        if5.c(sc5Var.getActivity(), new e(strN0, rVarI, iZ, z));
                    }
                }
                return i2;
            }
            return 0;
        } catch (Throwable th) {
            com.ss.android.socialbase.downloader.tl.j.j(sc5Var.a0(), (cw) null, new com.ss.android.socialbase.downloader.up.j(1003, m.xt(th, "addDownloadTask")), 0);
            j.up(r, String.format("add download task error:%s", th));
            return 0;
        }
    }

    public cw j(Context context, String str) {
        if (!TextUtils.isEmpty(str) && context != null) {
            try {
                cw cwVarK = k(context, str, f());
                if (cwVarK == null) {
                    cwVarK = k(context, str, com.bytedance.sdk.openadsdk.api.plugin.xt.j(context, Environment.DIRECTORY_DOWNLOADS));
                }
                if (cwVarK == null) {
                    cwVarK = k(context, str, Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS));
                }
                if (cwVarK == null) {
                    cwVarK = k(context, str, com.bytedance.sdk.openadsdk.api.plugin.xt.j(context));
                }
                return (cwVarK == null && com.ss.android.socialbase.downloader.jy.j.cw().j("get_download_info_by_list")) ? U(context, str) : cwVarK;
            } catch (Throwable th) {
                j.xt(r, String.format("getAppDownloadInfo error:%s", th.getMessage()));
            }
        }
        return null;
    }

    public gz4 m() {
        return this.q;
    }

    public String n(String str, String str2) {
        return (TextUtils.isEmpty(str) || !str.endsWith(".apk") || wy4.d(str2)) ? str2 : "application/vnd.android.package-archive";
    }

    public List<cw> o(Context context) {
        return ae.xt(context).cw("application/vnd.android.package-archive");
    }

    public void q(int i) {
        if (com.ss.android.socialbase.downloader.jy.j.cw().j("enable_app_install_receiver", 1) <= 0) {
            return;
        }
        Q();
        Y(i);
    }

    public void r(tq4 tq4Var) {
        this.l = tq4Var;
    }

    public void s(Context context, int i, int i2) {
        try {
            switch (i2) {
                case -4:
                case -1:
                    ae.xt(context).up(i);
                    break;
                case -3:
                    wy4.h(context, i, true);
                    break;
                case -2:
                    ae.xt(context).cw(i);
                    break;
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 7:
                case 8:
                    ae.xt(context).j(i);
                    break;
            }
        } catch (Exception e2) {
            vl.j(e2);
        }
    }

    @Deprecated
    public void t(Context context, String str, qf5 qf5Var, mi5 mi5Var, g65 g65Var) {
        if (qf5Var != null) {
            this.h = qf5Var;
        }
        if (mi5Var != null) {
            this.i = mi5Var;
        }
        if (g65Var != null) {
            this.j = g65Var;
        }
        e(context);
    }

    public void u(jr4 jr4Var) {
        this.p = jr4Var;
    }

    public void y(mi miVar) {
        ae.xt(com.ss.android.socialbase.downloader.downloader.cw.nd()).j(miVar);
    }

    public void z(gq gqVar) {
        this.n = gqVar;
    }

    class f implements h {
        f(tc5 tc5Var) {
        }

        @Override // com.ss.android.socialbase.downloader.r.h
        public void j(int i, cw cwVar, String str, String str2) {
            if (i != 1 && i != 3) {
                if (i == 9) {
                    com.ss.android.socialbase.downloader.downloader.cw.nd();
                    return;
                } else if (i != 5 && i != 6 && i != 7) {
                    return;
                }
            }
            cwVar.i();
        }

        @Override // com.ss.android.socialbase.downloader.r.h
        public boolean j(boolean z) {
            throw null;
        }

        @Override // com.ss.android.socialbase.downloader.r.h
        public String j() {
            throw null;
        }
    }
}
