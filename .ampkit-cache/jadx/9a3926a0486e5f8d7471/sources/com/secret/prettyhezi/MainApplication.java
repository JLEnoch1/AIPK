package com.secret.prettyhezi;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Handler;
import android.provider.Settings;
import android.util.Log;
import androidx.multidex.MultiDexApplication;
import com.secret.prettyhezi.Server.a0;
import com.secret.prettyhezi.Server.g;
import com.secret.prettyhezi.User.NbNhY;
import com.secret.prettyhezi.j;
import com.secret.prettyhezi.message.d;
import java.io.IOException;
import java.io.Serializable;
import java.lang.Thread;
import java.util.Iterator;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class MainApplication extends MultiDexApplication {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static MainApplication f6868r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static long f6869s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static String f6870t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static String f6871u = "keyCurConfigure";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static d.a f6872v;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ZIgnJ f6877f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    long f6878g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    ConnectionChangeReceiver f6881j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.secret.prettyhezi.Cache.c f6873b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private i f6874c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.secret.prettyhezi.View.s f6875d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.secret.prettyhezi.Upload.r f6876e = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f6879h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f6880i = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    long f6882k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    com.secret.prettyhezi.Server.x[] f6883l = new com.secret.prettyhezi.Server.x[20];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    int f6884m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public com.secret.prettyhezi.User.a f6885n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f6886o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public a0 f6887p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private com.secret.prettyhezi.Server.g f6888q = null;

    public class ConnectionChangeReceiver extends BroadcastReceiver {
        public ConnectionChangeReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            NetworkInfo networkInfo = connectivityManager.getNetworkInfo(0);
            NetworkInfo networkInfo2 = connectivityManager.getNetworkInfo(1);
            if ((networkInfo == null || !networkInfo.isConnected()) && !networkInfo2.isConnected()) {
                if (g4.h.j() != null) {
                    g4.h.j().z(g4.h.j().t0(R.string.NetworkNotAvailable));
                }
            } else {
                long jCurrentTimeMillis = System.currentTimeMillis();
                MainApplication mainApplication = MainApplication.this;
                if (jCurrentTimeMillis - mainApplication.f6878g > 10000) {
                    mainApplication.g(true);
                }
            }
        }
    }

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (MainApplication.this.f6873b == null) {
                MainApplication.this.f6873b = new com.secret.prettyhezi.Cache.c();
            }
            MainApplication.this.f6873b.t();
            if (MainApplication.this.f6876e == null) {
                MainApplication.this.f6876e = new com.secret.prettyhezi.Upload.r();
                com.secret.prettyhezi.Upload.r unused = MainApplication.this.f6876e;
                com.secret.prettyhezi.Upload.r.t();
            }
            if (MainApplication.this.f6874c == null) {
                MainApplication.this.f6874c = new i();
                MainApplication.this.f6874c.a();
                MainApplication.this.f6874c.u(MainApplication.this.f6877f);
            }
            XqHnBW.T0();
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f6891a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f6892b;

        b(int i6, boolean z5) {
            this.f6891a = i6;
            this.f6892b = z5;
        }

        @Override // java.lang.Runnable
        public void run() {
            MainApplication.this.f6883l[this.f6891a].e(this.f6892b);
        }
    }

    static class c implements Serializable {
        public String content;
        public String device = Settings.Secure.getString(g4.h.j().getContentResolver(), "android_id");
        public String os_version = g4.h.m();
        public String company = Build.MANUFACTURER + "(" + Build.MODEL + ")";
        public String appVersion = MainApplication.i();

        public c(String str) {
            this.content = str;
        }
    }

    private class d implements Thread.UncaughtExceptionHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Thread.UncaughtExceptionHandler f6894a;

        class a extends j.e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Thread f6896a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Throwable f6897b;

            a(Thread thread, Throwable th) {
                this.f6896a = thread;
                this.f6897b = th;
            }

            @Override // com.secret.prettyhezi.j.e
            public void a(IOException iOException) {
                d.this.f6894a.uncaughtException(this.f6896a, iOException);
            }

            @Override // com.secret.prettyhezi.j.e
            public void b(int i6) {
                d.this.f6894a.uncaughtException(this.f6896a, this.f6897b);
            }

            @Override // com.secret.prettyhezi.j.e
            public void c(String str) {
                d.this.f6894a.uncaughtException(this.f6896a, this.f6897b);
            }
        }

        public d(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
            this.f6894a = uncaughtExceptionHandler;
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread thread, Throwable th) {
            String str = "Version: " + MainApplication.i() + "  OS: " + g4.h.l() + "  Device: " + g4.h.k() + "\n";
            try {
                Yclh4J3zF yclh4J3zFJ = g4.h.j();
                if (yclh4J3zFJ != null) {
                    str = str + yclh4J3zFJ.n();
                }
            } catch (Exception unused) {
            }
            j.t(com.secret.prettyhezi.Server.v.f7324b + "oslog/new", f.e(new c(str + Log.getStackTraceString(th))), null, 4, new a(thread, th));
        }
    }

    static {
        System.loadLibrary("ali");
    }

    public MainApplication() {
        f6868r = this;
    }

    private void I() {
        IntentFilter intentFilter = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
        ConnectionChangeReceiver connectionChangeReceiver = new ConnectionChangeReceiver();
        this.f6881j = connectionChangeReceiver;
        registerReceiver(connectionChangeReceiver, intentFilter);
    }

    private void L() {
        ConnectionChangeReceiver connectionChangeReceiver = this.f6881j;
        if (connectionChangeReceiver != null) {
            unregisterReceiver(connectionChangeReceiver);
            this.f6881j = null;
        }
    }

    public static String e() {
        String str = f6870t;
        if (str == null || str.length() == 0) {
            f6870t = g4.f.a().i("keyCurToken", HttpUrl.FRAGMENT_ENCODE_SET);
        }
        return f6870t;
    }

    public static long f() {
        if (f6869s <= 0) {
            f6869s = g4.f.a().e("keyCurUID", 0L);
        }
        return f6869s;
    }

    public static String i() {
        return g4.a.c();
    }

    public static String q(String str) {
        int iIndexOf = str.indexOf(47, 8);
        return iIndexOf > 8 ? str.substring(0, iIndexOf) : str;
    }

    public static void z(long j6, String str) {
        if (str == null) {
            str = HttpUrl.FRAGMENT_ENCODE_SET;
        }
        f6869s = j6;
        f6870t = str;
        g4.f.a().p("keyCurUID", f6869s);
        g4.f.a().q("keyCurToken", f6870t);
    }

    public void A(a0 a0Var) {
        this.f6887p = a0Var;
        x();
        if (a0Var == null) {
            z(0L, HttpUrl.FRAGMENT_ENCODE_SET);
            this.f6885n = null;
            this.f6884m = -1;
            return;
        }
        z(a0Var.UserId(), a0Var.token.token);
        com.secret.prettyhezi.share.m.a();
        ZIgnJ zIgnJ = ZIgnJ.N;
        if (zIgnJ != null) {
            zIgnJ.f8280r.j();
        }
        m().e();
        m().d();
        com.secret.prettyhezi.Upload.r.s(a0Var);
    }

    public boolean B() {
        if (this.f6884m == -1) {
            this.f6884m = g4.f.a().d("keyCurDisabled" + f(), 0);
        }
        return this.f6884m > 0;
    }

    public void J(boolean z5) {
        this.f6884m = z5 ? 1 : 0;
        g4.f.a().o("keyCurDisabled" + f(), this.f6884m);
    }

    public void K(ZIgnJ zIgnJ) {
        this.f6877f = zIgnJ;
        new Handler().postDelayed(new a(), 3000L);
    }

    public boolean a() {
        if (k() != null) {
            return k().sys.share;
        }
        return false;
    }

    public boolean b() {
        if (k() != null) {
            return k().sys.sign_in;
        }
        return false;
    }

    public boolean c() {
        if (k() != null) {
            return k().sys.sign_up;
        }
        return false;
    }

    public boolean d() {
        if (k() != null) {
            return k().sys.trade;
        }
        return false;
    }

    public void g(boolean z5) {
        if (this.f6888q == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f6882k < 3000) {
            return;
        }
        if (this.f6883l == null) {
            this.f6883l = new com.secret.prettyhezi.Server.x[20];
        }
        this.f6882k = jCurrentTimeMillis;
        int[] iArr = {1, 15, 16, 4, 5, 12, 13, 8, 3, 9, 10, 11, 14, 18, 19, 17};
        for (int i6 = 0; i6 < 16; i6++) {
            int i7 = iArr[i6];
            com.secret.prettyhezi.Server.x[] xVarArr = this.f6883l;
            if (xVarArr[i7] == null) {
                xVarArr[i7] = new com.secret.prettyhezi.Server.x(i7);
            }
            new Handler().postDelayed(new b(i7, z5), i6 * 300);
        }
    }

    public void h(int i6, String str) {
        boolean z5;
        com.secret.prettyhezi.Server.x xVar = this.f6883l[i6];
        if (xVar == null || xVar.f7330b.size() <= 1) {
            return;
        }
        Iterator it = this.f6883l[i6].f7330b.iterator();
        while (true) {
            if (!it.hasNext()) {
                z5 = false;
                break;
            }
            g.b bVar = (g.b) it.next();
            if (str.contains(bVar.api_url)) {
                bVar.disableTime = System.currentTimeMillis() + 14400000;
                z5 = true;
                break;
            }
        }
        if (z5) {
            this.f6883l[i6].e(true);
        }
    }

    public int j() {
        if (k() != null) {
            return k().sys.box_follow;
        }
        return 2;
    }

    public com.secret.prettyhezi.Server.g k() {
        if (this.f6888q == null) {
            String strI = g4.f.a().i(f6871u, HttpUrl.FRAGMENT_ENCODE_SET);
            if (strI.length() > 0) {
                try {
                    this.f6888q = (com.secret.prettyhezi.Server.g) f.d(com.secret.prettyhezi.Server.e.b(strI), com.secret.prettyhezi.Server.g.class);
                } catch (Exception unused) {
                }
            }
        }
        return this.f6888q;
    }

    public com.secret.prettyhezi.Cache.c l() {
        if (this.f6873b == null) {
            com.secret.prettyhezi.Cache.c cVarP = com.secret.prettyhezi.Cache.c.p();
            this.f6873b = cVarP;
            if (cVarP == null) {
                com.secret.prettyhezi.Cache.c cVar = new com.secret.prettyhezi.Cache.c();
                this.f6873b = cVar;
                cVar.t();
            }
        }
        return this.f6873b;
    }

    public com.secret.prettyhezi.View.s m() {
        if (this.f6875d == null) {
            this.f6875d = new com.secret.prettyhezi.View.s();
            com.secret.prettyhezi.Server.g gVarK = k();
            if (gVarK != null) {
                com.secret.prettyhezi.View.s sVar = this.f6875d;
                g.d dVar = gVarK.sys;
                sVar.a(dVar.cache, dVar.systime);
            }
        }
        return this.f6875d;
    }

    public com.secret.prettyhezi.Server.x n(int i6) {
        com.secret.prettyhezi.Server.x[] xVarArr = this.f6883l;
        if (xVarArr[i6] == null) {
            xVarArr[i6] = new com.secret.prettyhezi.Server.x(i6);
        }
        return this.f6883l[i6];
    }

    public int o(String str) {
        for (g.b bVar : k().apiserves) {
            if (str.contains(bVar.api_url)) {
                return bVar.type;
            }
        }
        return 0;
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        this.f6878g = System.currentTimeMillis();
        Thread.setDefaultUncaughtExceptionHandler(new d(Thread.getDefaultUncaughtExceptionHandler()));
        I();
    }

    @Override // android.app.Application
    public void onTerminate() {
        super.onTerminate();
        com.secret.prettyhezi.Cache.c cVar = this.f6873b;
        if (cVar != null) {
            cVar.u();
            this.f6873b = null;
        }
        L();
    }

    public String p(int i6) {
        String strA = n(i6).a();
        if (strA == null || strA.endsWith("/")) {
            return strA;
        }
        return strA + "/";
    }

    public a0 r() {
        if (this.f6887p == null && f() > 0) {
            String strI = g4.f.a().i("keyCurUser" + f(), HttpUrl.FRAGMENT_ENCODE_SET);
            if (strI.length() > 0) {
                this.f6887p = (a0) f.d(strI, a0.class);
            }
        }
        return this.f6887p;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String s(String str) {
        StringBuilder sb;
        String str2;
        int i6;
        int i7;
        if (str.startsWith(g4.h.j().getFilesDir().getAbsolutePath())) {
            return str;
        }
        if (str.startsWith("type")) {
            int iIndexOf = str.indexOf(47);
            int i8 = Integer.parseInt(str.substring(4, iIndexOf));
            int i9 = iIndexOf + 1;
            String strSubstring = str.substring(i9);
            if (strSubstring.startsWith("cdn")) {
                int iIndexOf2 = strSubstring.indexOf(47);
                String strSubstring2 = strSubstring.substring(3, iIndexOf2);
                if (g4.h.R(strSubstring2)) {
                    i7 = Integer.parseInt(strSubstring2);
                    i6 = i9 + iIndexOf2;
                } else {
                    i6 = iIndexOf;
                    i7 = -1;
                }
                com.secret.prettyhezi.User.a aVar = this.f6885n;
                if (aVar != null && aVar.isExpired() && (i8 == 3 || i8 == 8)) {
                    NbNhY.T0(null);
                }
                com.secret.prettyhezi.User.a aVar2 = this.f6885n;
                if (aVar2 != null && !aVar2.isExpired() && ((i8 == 3 || i8 == 4 || i8 == 5 || i8 == 8 || i8 == 11 || i8 == 12 || i8 == 13 || i8 == 14) && !B())) {
                    str = str.replace(str.substring(0, iIndexOf), this.f6885n.url.trim());
                } else if ((i8 >= 3 && i8 <= 5) || ((i8 >= 8 && i8 <= 15) || i8 == 18)) {
                    com.secret.prettyhezi.Server.x[] xVarArr = this.f6883l;
                    if (xVarArr[i8] == null) {
                        xVarArr[i8] = new com.secret.prettyhezi.Server.x(i8);
                    }
                    com.secret.prettyhezi.Server.x[] xVarArr2 = this.f6883l;
                    String strB = i7 != -1 ? xVarArr2[i8].b(i7) : xVarArr2[i8].a();
                    if (strB != null) {
                        str = str.replace(str.substring(0, i6), strB.trim());
                    }
                }
            }
        }
        if (str.startsWith("http")) {
            return str;
        }
        if (str.startsWith("//")) {
            sb = new StringBuilder();
            str2 = "http:";
        } else {
            sb = new StringBuilder();
            str2 = "http://";
        }
        sb.append(str2);
        sb.append(str);
        return sb.toString();
    }

    public int t() {
        if (k() != null) {
            return this.f6888q.sys.notice;
        }
        return 0;
    }

    public void u() {
        if (f() > 0) {
            this.f6880i++;
        }
    }

    public void v(int i6, String str) {
        if (h.a()) {
            int i7 = str.contains(com.secret.prettyhezi.Server.v.f7323a) ? 1 : str.startsWith("type") ? Integer.parseInt(str.substring(4, str.indexOf(47))) : -1;
            if (i7 < 1 || i7 > 20) {
                return;
            }
            this.f6883l[i7].d();
        }
    }

    public void w(com.secret.prettyhezi.Server.g gVar) {
        this.f6888q = gVar;
        if (gVar != null) {
            g4.f.a().q(f6871u, com.secret.prettyhezi.Server.e.d(f.e(gVar)));
            m();
        }
    }

    public void x() {
        a0 a0Var = this.f6887p;
        if (a0Var == null) {
            g4.f.a().q("keyCurUser" + f(), HttpUrl.FRAGMENT_ENCODE_SET);
            return;
        }
        String strE = f.e(a0Var);
        g4.f.a().q("keyCurUser" + this.f6887p.UserId(), strE);
    }

    public String y() {
        return (k() == null || k().sys == null) ? HttpUrl.FRAGMENT_ENCODE_SET : this.f6888q.sys.app_version;
    }
}
