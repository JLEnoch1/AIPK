package com.ss.android.socialbase.downloader.downloader;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.ss.android.socialbase.downloader.downloader.f;
import com.ss.android.socialbase.downloader.impls.DownloadHandleService;
import com.ss.android.socialbase.downloader.r.la;
import com.ss.android.socialbase.downloader.r.n;
import com.ss.android.socialbase.downloader.r.wq;
import io.flutter.plugins.connectivity.ConnectivityBroadcastReceiver;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import okhttp3.Dispatcher;
import okhttp3.Dns;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import org.android.agoo.common.AgooConstants;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class cw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile w f17854a;
    private static volatile i ae;
    private static volatile ExecutorService av;
    private static volatile ExecutorService az;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List<Object> f17855b;
    private static volatile DownloadReceiver ch;
    private static volatile jy cw;
    private static int e;
    private static volatile ExecutorService f;
    private static volatile j g;
    private static int gx;
    private static int hh;
    private static final List<com.ss.android.socialbase.downloader.r.vl> hl;
    private static volatile ExecutorService i;
    private static volatile Context j;
    private static volatile com.ss.android.socialbase.downloader.g.tl jy;
    private static volatile ExecutorService kt;
    private static volatile com.ss.android.socialbase.downloader.tl.xt l;
    private static volatile com.ss.android.socialbase.downloader.impls.j m;
    private static volatile ExecutorService mi;
    private static final int n;
    private static final int nd;
    private static final int ol;
    private static volatile com.ss.android.socialbase.downloader.g.oq oq;
    private static volatile la p;
    private static boolean q;
    private static boolean qb;
    private static volatile com.ss.android.socialbase.downloader.g.tl qv;
    private static volatile oq r;
    private static final int rh;
    private static volatile com.ss.android.socialbase.downloader.g.m rn;
    private static volatile kt s;
    private static com.ss.android.socialbase.downloader.tl.cw sm;
    private static volatile ExecutorService tj;
    private static volatile i tl;
    private static volatile f uf;
    private static volatile wq up;
    private static volatile ScheduledExecutorService v;
    private static volatile com.ss.android.socialbase.downloader.g.oq vl;
    private static volatile ExecutorService w;
    private static volatile com.ss.android.socialbase.downloader.g.m wq;
    private static volatile ws ws;
    private static volatile g x;
    private static volatile boolean xq;
    private static volatile vl xt;
    private static mi ya;
    private static boolean z;
    private static volatile List<n> h = new ArrayList();
    private static volatile boolean la = false;
    private static volatile OkHttpClient gq = null;
    private static final List<com.ss.android.socialbase.downloader.r.ws> ed = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f17856c = false;

    public interface j {

        /* JADX INFO: renamed from: com.ss.android.socialbase.downloader.downloader.cw$j$j, reason: collision with other inner class name */
        public interface InterfaceC0612j {
            void j();
        }

        i j();

        tj j(InterfaceC0612j interfaceC0612j);

        az xt();
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors() + 1;
        n = iAvailableProcessors;
        nd = (Runtime.getRuntime().availableProcessors() * 2) + 1;
        rh = iAvailableProcessors;
        ol = iAvailableProcessors;
        hh = 8192;
        hl = new ArrayList();
        f17855b = new ArrayList();
        q = true;
        qb = false;
        xq = false;
    }

    private cw() {
    }

    public static List<com.ss.android.socialbase.downloader.r.ws> a() {
        return ed;
    }

    public static com.ss.android.socialbase.downloader.g.oq ae() {
        if (vl == null) {
            synchronized (cw.class) {
                if (vl == null) {
                    vl = new com.ss.android.socialbase.downloader.impls.ae();
                }
            }
        }
        return vl;
    }

    public static ExecutorService av() {
        if (tj == null) {
            synchronized (cw.class) {
                if (tj == null) {
                    int i2 = nd;
                    com.bytedance.sdk.component.oq.r.r rVar = new com.bytedance.sdk.component.oq.r.r(i2, i2, 15L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new com.ss.android.socialbase.downloader.ws.j("DownloadThreadPool-chunk-fixed", true));
                    try {
                        rVar.allowCoreThreadTimeOut(true);
                    } catch (Throwable th) {
                        com.bytedance.sdk.component.utils.vl.j(th);
                    }
                    tj = rVar;
                }
            }
        }
        return tj;
    }

    public static ExecutorService az() {
        if (i == null) {
            synchronized (cw.class) {
                if (i == null) {
                    int i2 = rh;
                    com.bytedance.sdk.component.oq.r.r rVar = new com.bytedance.sdk.component.oq.r.r(i2, i2, 15L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new com.ss.android.socialbase.downloader.ws.j("DownloadThreadPool-mix-fixed", true));
                    try {
                        rVar.allowCoreThreadTimeOut(true);
                    } catch (Throwable th) {
                        com.bytedance.sdk.component.utils.vl.j(th);
                    }
                    i = rVar;
                }
            }
        }
        return i;
    }

    public static j b() {
        return g;
    }

    public static g c() {
        if (x == null) {
            synchronized (cw.class) {
                if (x == null) {
                    x = new com.ss.android.socialbase.downloader.impls.xt();
                }
            }
        }
        return x;
    }

    public static i ch() {
        if (ae == null) {
            synchronized (cw.class) {
                if (ae == null) {
                    ae = new com.ss.android.socialbase.downloader.impls.tl();
                }
            }
        }
        return ae;
    }

    private static void cw(tl tlVar) {
        if (tlVar != null) {
            if (tlVar.getContext() != null) {
                j(tlVar.getContext());
            }
            if (tlVar.j() != null) {
                j(tlVar.j());
            }
            if (tlVar.xt() != null) {
                j(tlVar.xt());
            }
            if (tlVar.av() != null) {
                j(tlVar.av());
            }
            if (tlVar.x() != null) {
                j(tlVar.x());
            }
            if (tlVar.az() != 0) {
                xt(tlVar.az());
            }
            if (tlVar.cw() != null) {
                j(tlVar.cw());
            }
            if (tlVar.r() != null) {
                j(tlVar.r());
            }
            if (tlVar.up() != null) {
                j(tlVar.up());
            }
            if (tlVar.m() != null) {
                cw(tlVar.m());
            }
            if (tlVar.ae() != null) {
                r(tlVar.ae());
            }
            if (tlVar.tl() != null) {
                up(tlVar.tl());
            }
            if (tlVar.g() != null) {
                m(tlVar.g());
            }
            if (tlVar.oq() != null) {
                ae(tlVar.oq());
            }
            if (tlVar.qv() != null) {
                tl(tlVar.qv());
            }
            if (tlVar.vl() != null) {
                j(tlVar.vl());
            }
            if (tlVar.jy() != null) {
                xt(tlVar.jy());
            }
            if (!tlVar.ws().isEmpty()) {
                j(tlVar.ws());
            }
            if (tlVar.kt() != null) {
                f17854a = tlVar.kt();
            }
            if (tlVar.w() > 1024) {
                hh = tlVar.w();
            }
            if (tlVar.i() != null) {
                j(tlVar.i());
            }
            if (tlVar.mi()) {
                la = true;
            }
            if (tlVar.tj() != 0) {
                e = tlVar.tj();
            }
            if (tlVar.ch() != null) {
                j(tlVar.ch());
            }
            if (tlVar.a() != null) {
                rn = tlVar.a();
            }
            if (tlVar.f() != null) {
                f fVarF = tlVar.f();
                uf = fVarF;
                if (fVarF.j()) {
                    j(uf.xt());
                    j(uf.cw());
                } else {
                    j(ae());
                    j(tl());
                }
            }
            xt(tlVar.v());
            if (tlVar.s() != null) {
                j(tlVar.s());
            }
        }
    }

    private static void e() {
        if (ch == null) {
            ch = new DownloadReceiver();
        }
        if (f17856c) {
            return;
        }
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(ConnectivityBroadcastReceiver.CONNECTIVITY_ACTION);
            j.registerReceiver(ch, intentFilter);
            f17856c = true;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.j(th);
        }
    }

    public static wq ed() {
        return up;
    }

    public static com.ss.android.socialbase.downloader.g.m f() {
        if (wq == null) {
            synchronized (cw.class) {
                if (wq == null) {
                    wq = new com.ss.android.socialbase.downloader.g.m() { // from class: com.ss.android.socialbase.downloader.downloader.cw.2
                        @Override // com.ss.android.socialbase.downloader.g.m
                        public List<InetAddress> j(String str) throws UnknownHostException {
                            return Dns.SYSTEM.lookup(str);
                        }
                    };
                }
            }
        }
        return wq;
    }

    public static boolean g() {
        return com.ss.android.socialbase.downloader.jy.j.cw().j("switch_not_auto_boot_service", qb ? 1 : 0) > 0;
    }

    public static void gq() {
        if (TextUtils.isEmpty(com.ss.android.socialbase.downloader.xt.up.cw)) {
            com.ss.android.socialbase.downloader.xt.up.cw = AgooConstants.MESSAGE_SYSTEM_SOURCE_OPPO;
            com.ss.android.socialbase.downloader.xt.up.xt = AgooConstants.MESSAGE_SYSTEM_SOURCE_OPPO.toUpperCase();
        }
    }

    public static kt gx() {
        if (s == null) {
            synchronized (cw.class) {
                if (s == null) {
                    s = new com.ss.android.socialbase.downloader.impls.oq();
                }
            }
        }
        return s;
    }

    public static int h() {
        return e;
    }

    public static mi hh() {
        return ya;
    }

    public static boolean hl() {
        StringBuilder sb = new StringBuilder("supportMultiProc::=");
        sb.append(g != null);
        com.ss.android.socialbase.downloader.m.j.j("wjd", sb.toString());
        return g != null;
    }

    public static ExecutorService i() {
        if (kt == null) {
            synchronized (cw.class) {
                if (kt == null) {
                    int i2 = ol;
                    com.bytedance.sdk.component.oq.r.r rVar = new com.bytedance.sdk.component.oq.r.r(i2, i2, 15L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new com.ss.android.socialbase.downloader.ws.j("DownloadThreadPool-db-fixed", true));
                    try {
                        rVar.allowCoreThreadTimeOut(true);
                    } catch (Throwable th) {
                        com.bytedance.sdk.component.utils.vl.j(th);
                    }
                    kt = rVar;
                }
            }
        }
        return kt;
    }

    public static void j(mi miVar) {
    }

    static synchronized void j(tl tlVar) {
        if (xq) {
            com.ss.android.socialbase.downloader.m.j.up("DownloadComponentManager", "component has init");
            return;
        }
        boolean z2 = la;
        cw(tlVar);
        if (xt == null) {
            xt = new com.ss.android.socialbase.downloader.impls.r();
        }
        if (ae == null) {
            ae = new com.ss.android.socialbase.downloader.impls.tl();
        }
        if (tl == null && g != null) {
            tl = g.j();
        }
        if (cw == null) {
            cw = new com.ss.android.socialbase.downloader.impls.g();
        }
        if (m == null) {
            m = new com.ss.android.socialbase.downloader.impls.up();
        }
        if (r == null) {
            r = new com.ss.android.socialbase.downloader.impls.cw();
        }
        if (x == null) {
            x = new com.ss.android.socialbase.downloader.impls.xt();
        }
        if (s == null) {
            s = new com.ss.android.socialbase.downloader.impls.oq();
        }
        int i2 = gx;
        if (i2 <= 0 || i2 > n) {
            gx = n;
        }
        e();
        if (la && !z2 && !com.ss.android.socialbase.downloader.az.m.cw()) {
            com.ss.android.socialbase.downloader.impls.vl.j(true).startService();
        } else if (com.ss.android.socialbase.downloader.az.m.r()) {
            ExecutorService executorServiceVl = vl();
            if (executorServiceVl != null) {
                executorServiceVl.execute(new Runnable() { // from class: com.ss.android.socialbase.downloader.downloader.cw.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Context contextNd = cw.nd();
                        if (contextNd != null) {
                            com.ss.android.socialbase.downloader.az.m.r(contextNd);
                        }
                    }
                });
            }
        } else {
            Context contextNd = nd();
            if (contextNd != null) {
                com.ss.android.socialbase.downloader.az.m.r(contextNd);
            }
        }
        gq();
        xq = true;
    }

    public static ExecutorService jy() {
        return w != null ? w : az();
    }

    public static OkHttpClient.Builder kt() {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        builder.connectTimeout(30000L, timeUnit).readTimeout(30000L, timeUnit).writeTimeout(30000L, timeUnit).retryOnConnectionFailure(true).followRedirects(true).protocols(Collections.singletonList(Protocol.HTTP_1_1));
        if (f != null) {
            builder.dispatcher(new Dispatcher(f));
        }
        return builder;
    }

    public static jy l() {
        if (cw == null) {
            synchronized (cw.class) {
                if (cw == null) {
                    cw = new com.ss.android.socialbase.downloader.impls.g();
                }
            }
        }
        return cw;
    }

    @NonNull
    public static JSONObject la() {
        return (p == null || p.j() == null) ? com.ss.android.socialbase.downloader.xt.up.g : p.j();
    }

    public static com.ss.android.socialbase.downloader.tl.xt m() {
        return l;
    }

    public static ScheduledExecutorService mi() {
        if (v == null) {
            synchronized (cw.class) {
                if (v == null) {
                    v = new com.bytedance.sdk.component.oq.r.up(1, new com.ss.android.socialbase.downloader.ws.j("DownloadThreadPool-Schedule", true));
                }
            }
        }
        return v;
    }

    public static f n() {
        if (uf == null) {
            synchronized (cw.class) {
                if (uf == null) {
                    uf = new f.j();
                }
            }
        }
        return uf;
    }

    public static synchronized Context nd() {
        return j;
    }

    @NonNull
    public static com.ss.android.socialbase.downloader.tl.cw ol() {
        if (sm == null) {
            sm = new com.ss.android.socialbase.downloader.tl.cw() { // from class: com.ss.android.socialbase.downloader.downloader.cw.3
                @Override // com.ss.android.socialbase.downloader.tl.cw
                public void j(int i2, String str, JSONObject jSONObject) {
                }

                @Override // com.ss.android.socialbase.downloader.tl.cw
                public void xt(int i2, String str, JSONObject jSONObject) {
                }
            };
        }
        return sm;
    }

    public static synchronized w oq() {
        return f17854a;
    }

    public static com.ss.android.socialbase.downloader.impls.j p() {
        if (m == null) {
            synchronized (cw.class) {
                if (m == null) {
                    m = new com.ss.android.socialbase.downloader.impls.up();
                }
            }
        }
        return m;
    }

    public static ExecutorService qv() {
        if (az == null) {
            synchronized (cw.class) {
                if (az == null) {
                    int i2 = n;
                    com.bytedance.sdk.component.oq.r.r rVar = new com.bytedance.sdk.component.oq.r.r(i2, i2, 15L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new com.ss.android.socialbase.downloader.ws.j("DownloadThreadPool-cpu-fixed", true));
                    try {
                        rVar.allowCoreThreadTimeOut(true);
                    } catch (Throwable th) {
                        com.bytedance.sdk.component.utils.vl.j(th);
                    }
                    az = rVar;
                }
            }
        }
        return az;
    }

    public static List<n> r() {
        List<n> list;
        synchronized (h) {
            list = h;
        }
        return list;
    }

    public static synchronized boolean rh() {
        return z;
    }

    public static boolean rn() {
        return q;
    }

    public static i s() {
        if (tl == null) {
            synchronized (cw.class) {
                if (tl == null) {
                    tl = g.j();
                }
            }
        }
        return tl;
    }

    public static com.ss.android.socialbase.downloader.g.m tj() {
        return rn;
    }

    public static com.ss.android.socialbase.downloader.g.tl tl() {
        if (jy == null) {
            synchronized (cw.class) {
                if (jy == null) {
                    jy = new com.ss.android.socialbase.downloader.impls.m();
                }
            }
        }
        return jy;
    }

    public static oq uf() {
        if (r == null) {
            synchronized (cw.class) {
                if (r == null) {
                    r = new com.ss.android.socialbase.downloader.impls.cw();
                }
            }
        }
        return r;
    }

    public static com.ss.android.socialbase.downloader.g.tl up() {
        return qv;
    }

    public static synchronized ws v() {
        return ws;
    }

    public static ExecutorService vl() {
        return av != null ? av : qv();
    }

    public static OkHttpClient w() {
        if (gq == null) {
            synchronized (cw.class) {
                if (gq == null) {
                    gq = kt().build();
                }
            }
        }
        return gq;
    }

    public static synchronized int wq() {
        return hh;
    }

    public static ExecutorService ws() {
        return mi != null ? mi : az();
    }

    public static vl x() {
        if (xt == null) {
            synchronized (cw.class) {
                if (xt == null) {
                    xt = new com.ss.android.socialbase.downloader.impls.r();
                }
            }
        }
        return xt;
    }

    static synchronized void xt(tl tlVar) {
        cw(tlVar);
    }

    public static boolean z() {
        return xq;
    }

    private static void m(ExecutorService executorService) {
        if (executorService != null) {
            w = executorService;
        }
    }

    private static void up(ExecutorService executorService) {
        if (executorService != null) {
            i = executorService;
        }
    }

    public static synchronized boolean xt() {
        return la;
    }

    private static void r(ExecutorService executorService) {
        if (executorService != null) {
            av = executorService;
        }
    }

    public static void xt(com.ss.android.socialbase.downloader.ae.r rVar, int i2) {
        List<Object> list = f17855b;
        synchronized (list) {
            Iterator<Object> it = list.iterator();
            while (it.hasNext()) {
                it.next();
            }
        }
    }

    private static void ae(ExecutorService executorService) {
        if (executorService != null) {
            mi = executorService;
        }
    }

    private static void tl(ExecutorService executorService) {
        if (executorService != null) {
            kt = executorService;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.ss.android.socialbase.downloader.g.ae xt(java.lang.String r12, java.util.List<com.ss.android.socialbase.downloader.ae.up> r13, int r14, boolean r15, com.ss.android.socialbase.downloader.ae.cw r16) throws java.lang.Throwable {
        /*
            r7 = r14
            r0 = 1
            if (r7 != r0) goto L9
            com.ss.android.socialbase.downloader.g.tl r0 = up()
            goto Ld
        L9:
            com.ss.android.socialbase.downloader.g.tl r0 = tl()
        Ld:
            if (r0 == 0) goto L5a
            r1 = 0
            r2 = 0
            r3 = 0
            if (r15 == 0) goto L20
            long r3 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L1a java.io.IOException -> L1d
            goto L20
        L1a:
            r0 = move-exception
            r5 = r12
            goto L40
        L1d:
            r0 = move-exception
            r5 = r12
            goto L43
        L20:
            r5 = r12
            r6 = r13
            com.ss.android.socialbase.downloader.g.ae r0 = r0.j(r12, r13)     // Catch: java.lang.Throwable -> L3f java.io.IOException -> L42
            if (r15 == 0) goto L3e
            r6 = 0
            long r1 = java.lang.System.currentTimeMillis()
            long r8 = r1 - r3
            java.lang.String r10 = "head"
            r11 = 0
            r1 = r0
            r2 = r12
            r3 = r6
            r4 = r8
            r6 = r10
            r7 = r14
            r8 = r11
            r9 = r16
            com.ss.android.socialbase.downloader.tl.j.j(r1, r2, r3, r4, r6, r7, r8, r9)
        L3e:
            return r0
        L3f:
            r0 = move-exception
        L40:
            r8 = r2
            goto L45
        L42:
            r0 = move-exception
        L43:
            r2 = r0
            throw r2     // Catch: java.lang.Throwable -> L3f
        L45:
            if (r15 == 0) goto L59
            r6 = 0
            long r9 = java.lang.System.currentTimeMillis()
            long r9 = r9 - r3
            java.lang.String r11 = "head"
            r2 = r12
            r3 = r6
            r4 = r9
            r6 = r11
            r7 = r14
            r9 = r16
            com.ss.android.socialbase.downloader.tl.j.j(r1, r2, r3, r4, r6, r7, r8, r9)
        L59:
            throw r0
        L5a:
            com.ss.android.socialbase.downloader.up.j r0 = new com.ss.android.socialbase.downloader.up.j
            java.io.IOException r1 = new java.io.IOException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "httpService not exist, netLib = "
            r2.<init>(r3)
            r2.append(r14)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            r2 = 1022(0x3fe, float:1.432E-42)
            r0.<init>(r2, r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.downloader.cw.xt(java.lang.String, java.util.List, int, boolean, com.ss.android.socialbase.downloader.ae.cw):com.ss.android.socialbase.downloader.g.ae");
    }

    public static void xt(ExecutorService executorService) {
        if (executorService != null) {
            f = executorService;
        }
    }

    public static void xt(Runnable runnable) {
        xt(runnable, false);
    }

    public static void xt(Runnable runnable, boolean z2) {
        if (runnable == null) {
            return;
        }
        if (z2 && !com.ss.android.socialbase.downloader.az.m.r()) {
            runnable.run();
        } else {
            vl().execute(runnable);
        }
    }

    private static void xt(int i2) {
        if (i2 > 0) {
            gx = i2;
        }
    }

    private static void xt(boolean z2) {
        q = z2;
    }

    public static synchronized void j() {
        if (la) {
            return;
        }
        la = true;
        try {
            Intent intent = new Intent(nd(), (Class<?>) DownloadHandleService.class);
            intent.setAction("com.ss.android.downloader.action.MULTI_PROCESS_NOTIFY");
            nd().startService(intent);
            if (!com.ss.android.socialbase.downloader.az.m.cw()) {
                com.ss.android.socialbase.downloader.impls.vl.j(true).startService();
            }
        } catch (Throwable th) {
            la = false;
            com.bytedance.sdk.component.utils.vl.j(th);
        }
    }

    public static void j(n nVar) {
        if (nVar == null) {
            return;
        }
        synchronized (h) {
            h.add(nVar);
        }
    }

    public static void j(com.ss.android.socialbase.downloader.r.vl vlVar) {
        List<com.ss.android.socialbase.downloader.r.vl> list = hl;
        synchronized (list) {
            if (vlVar != null) {
                if (!list.contains(vlVar)) {
                    list.add(vlVar);
                }
            }
        }
    }

    public static void j(com.ss.android.socialbase.downloader.xt.r rVar) {
        List<com.ss.android.socialbase.downloader.r.vl> list = hl;
        synchronized (list) {
            for (com.ss.android.socialbase.downloader.r.vl vlVar : list) {
                if (vlVar != null && rVar != com.ss.android.socialbase.downloader.xt.r.SYNC_START && rVar == com.ss.android.socialbase.downloader.xt.r.SYNC_SUCCESS) {
                    vlVar.j();
                }
            }
            if (rVar == com.ss.android.socialbase.downloader.xt.r.SYNC_SUCCESS) {
                hl.clear();
            }
        }
    }

    public static com.ss.android.socialbase.downloader.g.oq cw() {
        return oq;
    }

    private static void cw(ExecutorService executorService) {
        if (executorService != null) {
            az = executorService;
        }
    }

    public static void cw(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (!com.ss.android.socialbase.downloader.az.m.r()) {
            runnable.run();
        } else {
            i().execute(runnable);
        }
    }

    public static void j(com.ss.android.socialbase.downloader.ae.r rVar, int i2) {
        List<Object> list = f17855b;
        synchronized (list) {
            Iterator<Object> it = list.iterator();
            while (it.hasNext()) {
                it.next();
            }
        }
    }

    public static com.ss.android.socialbase.downloader.g.g j(boolean z2, int i2, String str, List<com.ss.android.socialbase.downloader.ae.up> list) throws Exception {
        return j(z2, i2, str, null, list, 0, false, null);
    }

    public static com.ss.android.socialbase.downloader.g.g j(boolean z2, int i2, String str, String str2, List<com.ss.android.socialbase.downloader.ae.up> list, int i3, boolean z3, com.ss.android.socialbase.downloader.ae.cw cwVar) throws Exception {
        List<com.ss.android.socialbase.downloader.ae.up> list2;
        int i4;
        com.ss.android.socialbase.downloader.g.g gVarJ;
        if (!TextUtils.isEmpty(str2)) {
            List<com.ss.android.socialbase.downloader.ae.up> arrayList = list == null ? new ArrayList<>() : list;
            arrayList.add(new com.ss.android.socialbase.downloader.ae.up("ss_d_request_host_ip_114", str2));
            list2 = arrayList;
            i4 = 1;
        } else if (z2) {
            list2 = list;
            i4 = i3;
        } else {
            i4 = 2;
            list2 = list;
        }
        int[] iArrJ = j(i4);
        Exception exc = null;
        for (int i5 : iArrJ) {
            try {
                gVarJ = j(i2, str, str2, list2, i5, z3, cwVar);
            } catch (Exception e2) {
                if (cwVar.ki() && com.ss.android.socialbase.downloader.az.m.ae(e2) && com.ss.android.socialbase.downloader.az.m.cw(list2)) {
                    com.ss.android.socialbase.downloader.m.j.j("dcach::http exception 304, throw excepiton, not retry " + e2);
                    throw e2;
                }
                exc = e2;
            }
            if (gVarJ != null) {
                return gVarJ;
            }
        }
        if (exc == null) {
            return null;
        }
        throw exc;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.ss.android.socialbase.downloader.g.g j(int r11, java.lang.String r12, java.lang.String r13, java.util.List<com.ss.android.socialbase.downloader.ae.up> r14, int r15, boolean r16, com.ss.android.socialbase.downloader.ae.cw r17) throws java.lang.Throwable {
        /*
            r7 = r15
            r0 = 1
            if (r7 != r0) goto L9
            com.ss.android.socialbase.downloader.g.oq r0 = cw()
            goto Ld
        L9:
            com.ss.android.socialbase.downloader.g.oq r0 = ae()
        Ld:
            if (r0 == 0) goto L58
            r1 = 0
            r2 = 0
            r3 = 0
            if (r16 == 0) goto L20
            long r3 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L1a java.io.IOException -> L1d
            goto L20
        L1a:
            r0 = move-exception
            r6 = r12
            goto L3f
        L1d:
            r0 = move-exception
            r6 = r12
            goto L42
        L20:
            r5 = r11
            r6 = r12
            r8 = r14
            com.ss.android.socialbase.downloader.g.g r0 = r0.j(r11, r12, r14)     // Catch: java.lang.Throwable -> L3e java.io.IOException -> L41
            if (r16 == 0) goto L3d
            long r1 = java.lang.System.currentTimeMillis()
            long r4 = r1 - r3
            java.lang.String r8 = "get"
            r9 = 0
            r1 = r0
            r2 = r12
            r3 = r13
            r6 = r8
            r7 = r15
            r8 = r9
            r9 = r17
            com.ss.android.socialbase.downloader.tl.j.j(r1, r2, r3, r4, r6, r7, r8, r9)
        L3d:
            return r0
        L3e:
            r0 = move-exception
        L3f:
            r8 = r2
            goto L44
        L41:
            r0 = move-exception
        L42:
            r2 = r0
            throw r2     // Catch: java.lang.Throwable -> L3e
        L44:
            if (r16 == 0) goto L57
            long r9 = java.lang.System.currentTimeMillis()
            long r4 = r9 - r3
            java.lang.String r9 = "get"
            r2 = r12
            r3 = r13
            r6 = r9
            r7 = r15
            r9 = r17
            com.ss.android.socialbase.downloader.tl.j.j(r1, r2, r3, r4, r6, r7, r8, r9)
        L57:
            throw r0
        L58:
            com.ss.android.socialbase.downloader.up.j r0 = new com.ss.android.socialbase.downloader.up.j
            java.io.IOException r1 = new java.io.IOException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "httpService not exist, netLib = "
            r2.<init>(r3)
            r2.append(r15)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            r2 = 1022(0x3fe, float:1.432E-42)
            r0.<init>(r2, r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.downloader.cw.j(int, java.lang.String, java.lang.String, java.util.List, int, boolean, com.ss.android.socialbase.downloader.ae.cw):com.ss.android.socialbase.downloader.g.g");
    }

    public static com.ss.android.socialbase.downloader.g.ae j(String str, List<com.ss.android.socialbase.downloader.ae.up> list) throws Exception {
        return j(str, list, 0, false, null);
    }

    public static com.ss.android.socialbase.downloader.g.ae j(String str, List<com.ss.android.socialbase.downloader.ae.up> list, int i2, boolean z2, com.ss.android.socialbase.downloader.ae.cw cwVar) throws Exception {
        com.ss.android.socialbase.downloader.g.ae aeVarXt;
        Exception e2 = null;
        for (int i3 : j(i2)) {
            try {
                aeVarXt = xt(str, list, i3, z2, cwVar);
            } catch (Exception e3) {
                e2 = e3;
            }
            if (aeVarXt != null) {
                return aeVarXt;
            }
        }
        if (e2 == null) {
            return null;
        }
        throw e2;
    }

    private static int[] j(int i2) {
        return i2 != 1 ? i2 != 2 ? i2 != 3 ? new int[]{1, 0} : new int[]{0, 1} : new int[]{1} : new int[]{0};
    }

    public static synchronized void j(ws wsVar) {
        if (wsVar != null) {
            ws = wsVar;
            if (xt instanceof com.ss.android.socialbase.downloader.impls.r) {
                ((com.ss.android.socialbase.downloader.impls.r) xt).tl();
            }
        }
    }

    public static void j(ExecutorService executorService) {
        if (executorService != null) {
            tj = executorService;
        }
    }

    private static void j(List<com.ss.android.socialbase.downloader.r.ws> list) {
        List<com.ss.android.socialbase.downloader.r.ws> list2 = ed;
        if (list2.isEmpty()) {
            synchronized (list2) {
                list2.addAll(list);
            }
        }
    }

    public static void j(boolean z2) {
        qb = z2;
    }

    public static void j(Runnable runnable) {
        j(runnable, false);
    }

    public static void j(Runnable runnable, boolean z2) {
        if (runnable == null) {
            return;
        }
        if (z2 && !com.ss.android.socialbase.downloader.az.m.r()) {
            runnable.run();
        } else {
            qv().execute(runnable);
        }
    }

    public static Future j(Runnable runnable, long j2, TimeUnit timeUnit) {
        if (runnable == null) {
            return null;
        }
        return mi().schedule(runnable, j2, timeUnit);
    }

    public static void j(com.ss.android.socialbase.downloader.g.oq oqVar) {
        if (oqVar != null) {
            oq = oqVar;
        }
        z = oq != null;
    }

    public static void j(com.ss.android.socialbase.downloader.g.tl tlVar) {
        if (tlVar != null) {
            qv = tlVar;
        }
    }

    private static void j(vl vlVar) {
        if (vlVar != null) {
            xt = vlVar;
        }
    }

    private static void j(jy jyVar) {
        if (jyVar != null) {
            cw = jyVar;
        }
    }

    private static void j(com.ss.android.socialbase.downloader.tl.xt xtVar) {
        if (xtVar != null) {
            l = xtVar;
        }
    }

    public static void j(la laVar) {
        p = laVar;
        com.ss.android.socialbase.downloader.jy.j.j();
    }

    private static void j(oq oqVar) {
        if (oqVar != null) {
            r = oqVar;
        }
    }

    public static void j(wq wqVar) {
        if (wqVar != null) {
            up = wqVar;
        }
    }

    private static void j(g gVar) {
        if (gVar != null) {
            x = gVar;
        }
    }

    public static synchronized void j(Context context) {
        if (context != null) {
            if (j == null) {
                j = context.getApplicationContext();
                com.ss.android.socialbase.downloader.j.j.j().j(j);
            }
        }
    }

    public static int j(com.ss.android.socialbase.downloader.ae.cw cwVar) {
        if (cwVar == null) {
            return 0;
        }
        String strS = cwVar.s();
        if (TextUtils.isEmpty(strS)) {
            strS = cwVar.oq();
        }
        return j(strS, cwVar.qv());
    }

    public static int j(String str, String str2) {
        jy jyVarL = l();
        if (jyVarL == null) {
            return 0;
        }
        return jyVarL.j(str, str2);
    }

    public static void j(com.ss.android.socialbase.downloader.tl.cw cwVar) {
        sm = cwVar;
    }

    public static void j(j jVar) {
        com.ss.android.socialbase.downloader.m.j.j("wjd", "setIndependentServiceCreator::creator=" + jVar);
        g = jVar;
    }
}
