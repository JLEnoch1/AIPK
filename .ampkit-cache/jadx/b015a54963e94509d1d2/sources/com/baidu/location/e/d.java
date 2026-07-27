package com.baidu.location.e;

import android.content.Context;
import android.content.pm.ProviderInfo;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import com.baidu.location.BDLocation;
import com.baidu.location.f.k;
import com.baidu.location.h.i;
import java.io.File;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final String f4241a = "http://ofloc.map.baidu.com/offline_loc";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Context f4242b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile d f4243c;
    private static Object d = new Object();
    private final File e;
    private final f f;
    private final com.baidu.location.e.b g;
    private final g h;
    private final com.baidu.location.e.c i;
    private ExecutorService j = null;

    public enum a {
        NEED_TO_LOG,
        NO_NEED_TO_LOG
    }

    public enum b {
        IS_MIX_MODE,
        IS_NOT_MIX_MODE
    }

    private enum c {
        NETWORK_UNKNOWN,
        NETWORK_WIFI,
        NETWORK_2G,
        NETWORK_3G,
        NETWORK_4G
    }

    private d() {
        File file;
        File file2 = null;
        try {
            file = new File(f4242b.getFilesDir(), "ofld");
        } catch (Exception unused) {
        }
        try {
            if (!file.exists()) {
                file.mkdir();
            }
        } catch (Exception unused2) {
            file2 = file;
            file = file2;
        }
        this.e = file;
        com.baidu.location.e.b bVar = new com.baidu.location.e.b(this);
        this.g = bVar;
        this.f = new f(bVar.a());
        com.baidu.location.e.c cVar = new com.baidu.location.e.c(this, bVar.a());
        this.i = cVar;
        this.h = new g(this, bVar.a(), cVar.n());
    }

    private BDLocation a(final String[] strArr) {
        new BDLocation();
        if (this.j == null) {
            this.j = Executors.newSingleThreadExecutor();
        }
        FutureTask futureTask = (FutureTask) this.j.submit(new Callable<BDLocation>() { // from class: com.baidu.location.e.d.1
            /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:48:0x0098
                	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1182)
                	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
                	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
                	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
                */
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public com.baidu.location.BDLocation call() {
                /*
                    r11 = this;
                    com.baidu.location.BDLocation r0 = new com.baidu.location.BDLocation
                    r0.<init>()
                    java.lang.String[] r1 = r2
                    int r1 = r1.length
                    if (r1 <= 0) goto La9
                    com.baidu.location.e.d r0 = com.baidu.location.e.d.this
                    com.baidu.location.e.c r0 = com.baidu.location.e.d.a(r0)
                    java.lang.String[] r0 = r0.o()
                    r1 = 0
                    r2 = 0
                    r4 = r2
                    r3 = 0
                L18:
                    int r5 = r0.length
                    if (r3 >= r5) goto L32
                    android.content.Context r4 = com.baidu.location.e.d.p()     // Catch: java.lang.Exception -> L2a
                    android.content.pm.PackageManager r4 = r4.getPackageManager()     // Catch: java.lang.Exception -> L2a
                    r5 = r0[r3]     // Catch: java.lang.Exception -> L2a
                    android.content.pm.ProviderInfo r4 = r4.resolveContentProvider(r5, r1)     // Catch: java.lang.Exception -> L2a
                    goto L2c
                L2a:
                    r4 = r2
                L2c:
                    if (r4 == 0) goto L2f
                    goto L32
                L2f:
                    int r3 = r3 + 1
                    goto L18
                L32:
                    if (r4 == 0) goto L66
                    android.content.Context r0 = com.baidu.location.e.d.p()     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L61
                    android.content.ContentResolver r5 = r0.getContentResolver()     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L61
                    java.lang.String r0 = r4.authority     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L61
                    android.net.Uri r6 = com.baidu.location.e.d.b(r0)     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L61
                    java.lang.String[] r7 = r2     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L61
                    r8 = 0
                    r9 = 0
                    r10 = 0
                    android.database.Cursor r0 = r5.query(r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L61
                    com.baidu.location.BDLocation r2 = com.baidu.location.e.e.a(r0)     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L58
                    if (r0 == 0) goto L99
                L51:
                    r0.close()     // Catch: java.lang.Exception -> L98
                    goto L99
                L55:
                    r1 = move-exception
                    r2 = r0
                    goto L5b
                L58:
                    goto L63
                L5a:
                    r1 = move-exception
                L5b:
                    if (r2 == 0) goto L60
                    r2.close()     // Catch: java.lang.Exception -> L60
                L60:
                    throw r1
                L61:
                    r0 = r2
                L63:
                    if (r0 == 0) goto L99
                    goto L51
                L66:
                    com.baidu.location.e.e$a r0 = new com.baidu.location.e.e$a
                    java.lang.String[] r1 = r2
                    r0.<init>(r1)
                    com.baidu.location.e.d r1 = com.baidu.location.e.d.this     // Catch: java.lang.Throwable -> L89 java.lang.Exception -> L90
                    com.baidu.location.e.b r1 = com.baidu.location.e.d.b(r1)     // Catch: java.lang.Throwable -> L89 java.lang.Exception -> L90
                    android.database.Cursor r0 = r1.a(r0)     // Catch: java.lang.Throwable -> L89 java.lang.Exception -> L90
                    com.baidu.location.BDLocation r1 = com.baidu.location.e.e.a(r0)     // Catch: java.lang.Throwable -> L84 java.lang.Exception -> L87
                    if (r0 == 0) goto L82
                    r0.close()     // Catch: java.lang.Exception -> L81
                    goto L82
                L81:
                L82:
                    r0 = r1
                    goto L9a
                L84:
                    r1 = move-exception
                    r2 = r0
                    goto L8a
                L87:
                    goto L92
                L89:
                    r1 = move-exception
                L8a:
                    if (r2 == 0) goto L8f
                    r2.close()     // Catch: java.lang.Exception -> L8f
                L8f:
                    throw r1
                L90:
                    r0 = r2
                L92:
                    if (r0 == 0) goto L99
                    r0.close()     // Catch: java.lang.Exception -> L98
                    goto L99
                L98:
                L99:
                    r0 = r2
                L9a:
                    if (r0 == 0) goto La9
                    int r1 = r0.getLocType()
                    r2 = 67
                    if (r1 == r2) goto La9
                    r1 = 66
                    r0.setLocType(r1)
                La9:
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.e.d.AnonymousClass1.call():com.baidu.location.BDLocation");
            }
        });
        try {
            return (BDLocation) futureTask.get(2000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException unused) {
            futureTask.cancel(true);
            return null;
        }
    }

    public static d a() {
        d dVar;
        synchronized (d) {
            if (f4243c == null) {
                if (f4242b == null) {
                    a(com.baidu.location.f.getServiceContext());
                }
                f4243c = new d();
            }
            f4243c.q();
            dVar = f4243c;
        }
        return dVar;
    }

    public static void a(Context context) {
        if (f4242b == null) {
            f4242b = context;
            com.baidu.location.h.b.a().a(f4242b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Uri c(String str) {
        return Uri.parse(String.format("content://%s/", str));
    }

    private void q() {
        this.i.g();
    }

    private boolean r() {
        String packageName = f4242b.getPackageName();
        ProviderInfo providerInfoResolveContentProvider = null;
        for (String str : this.i.o()) {
            try {
                providerInfoResolveContentProvider = f4242b.getPackageManager().resolveContentProvider(str, 0);
            } catch (Exception unused) {
                providerInfoResolveContentProvider = null;
            }
            if (providerInfoResolveContentProvider != null) {
                break;
            }
        }
        return providerInfoResolveContentProvider == null || packageName.equals(providerInfoResolveContentProvider.packageName);
    }

    public long a(String str) {
        return this.i.a(str);
    }

    public BDLocation a(com.baidu.location.f.a aVar, k kVar, BDLocation bDLocation, b bVar, a aVar2) {
        String strE;
        int iA;
        if (bVar == b.IS_MIX_MODE) {
            iA = this.i.a();
            strE = com.baidu.location.h.b.a().e() + "&mixMode=1";
        } else {
            strE = com.baidu.location.h.b.a().e();
            iA = 0;
        }
        String[] strArrA = e.a(aVar, kVar, bDLocation, strE, (aVar2 == a.NEED_TO_LOG ? Boolean.TRUE : Boolean.FALSE).booleanValue(), iA);
        if (strArrA.length <= 0) {
            return null;
        }
        BDLocation bDLocationA = a(strArrA);
        if (bDLocationA == null) {
            return bDLocationA;
        }
        bDLocationA.getLocType();
        return bDLocationA;
    }

    public Context b() {
        return f4242b;
    }

    File c() {
        return this.e;
    }

    public boolean d() {
        return this.i.h();
    }

    public boolean e() {
        return this.i.i();
    }

    public boolean f() {
        return this.i.j();
    }

    public boolean g() {
        return this.i.k();
    }

    public boolean h() {
        return this.i.m();
    }

    public void i() {
        if (i.b()) {
            return;
        }
        this.f.a();
    }

    f j() {
        return this.f;
    }

    g k() {
        return this.h;
    }

    com.baidu.location.e.c l() {
        return this.i;
    }

    public void m() {
        if (!r() || i.b()) {
            return;
        }
        this.g.b();
    }

    public void n() {
    }

    public double o() {
        NetworkInfo activeNetworkInfo;
        c cVar;
        try {
            activeNetworkInfo = ((ConnectivityManager) f4242b.getSystemService("connectivity")).getActiveNetworkInfo();
        } catch (Throwable th) {
            th.printStackTrace();
            activeNetworkInfo = null;
        }
        c cVar2 = c.NETWORK_UNKNOWN;
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            cVar = cVar2;
        } else {
            cVar = activeNetworkInfo.getType() == 1 ? c.NETWORK_WIFI : cVar2;
            if (activeNetworkInfo.getType() == 0) {
                int subtype = activeNetworkInfo.getSubtype();
                if (subtype == 1 || subtype == 2 || subtype == 4 || subtype == 7 || subtype == 11) {
                    cVar = c.NETWORK_2G;
                } else if (subtype == 3 || subtype == 5 || subtype == 6 || subtype == 8 || subtype == 9 || subtype == 10 || subtype == 12 || subtype == 14 || subtype == 15) {
                    cVar = c.NETWORK_3G;
                } else if (subtype == 13) {
                    cVar = c.NETWORK_4G;
                }
            }
        }
        if (cVar == cVar2) {
            return this.i.b();
        }
        if (cVar == c.NETWORK_WIFI) {
            return this.i.c();
        }
        if (cVar == c.NETWORK_2G) {
            return this.i.d();
        }
        if (cVar == c.NETWORK_3G) {
            return this.i.e();
        }
        if (cVar == c.NETWORK_4G) {
            return this.i.f();
        }
        return 0.0d;
    }
}
