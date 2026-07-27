package com.secret.prettyhezi;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import c.abc;
import com.secret.prettyhezi.Device.BrmpD;
import com.secret.prettyhezi.Server.a0;
import com.secret.prettyhezi.Server.g;
import com.secret.prettyhezi.Server.z;
import com.secret.prettyhezi.User.CfTs9fWO;
import com.secret.prettyhezi.User.Erz2upqUN;
import com.secret.prettyhezi.User.NbNhY;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.j;
import com.secret.prettyhezi.t;
import java.io.File;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class OuiCrGxF extends Yclh4J3zF {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    RelativeLayout f6965q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    g.e f6969u;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f6966r = true;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    Set f6967s = new HashSet();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    boolean f6968t = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    volatile boolean f6970v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    com.secret.AD.h f6971w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    boolean f6972x = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    boolean f6973y = false;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    j.e f6974z = null;

    class a extends j.e {
        a() {
        }

        @Override // com.secret.prettyhezi.j.e
        public void a(IOException iOException) {
        }

        @Override // com.secret.prettyhezi.j.e
        public void b(int i6) {
        }

        @Override // com.secret.prettyhezi.j.e
        public void c(String str) {
            com.secret.prettyhezi.Server.s.SavePages(MainApplication.f6868r.k().sys.page, str);
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            OuiCrGxF.this.Z0();
        }
    }

    class c extends Yclh4J3zF.s {
        c() {
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void a() {
            OuiCrGxF.this.finish();
            System.exit(0);
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void b() {
            OuiCrGxF.this.n1();
        }
    }

    class d implements com.secret.prettyhezi.e {

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                System.exit(0);
            }
        }

        d() {
        }

        @Override // com.secret.prettyhezi.e
        public void a(int i6) {
            OuiCrGxF.this.finish();
            if (i6 != 1) {
                OuiCrGxF.this.f6965q.postDelayed(new a(), 100L);
            }
        }
    }

    class e implements com.secret.prettyhezi.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.secret.prettyhezi.Server.x f6980a;

        e(com.secret.prettyhezi.Server.x xVar) {
            this.f6980a = xVar;
        }

        @Override // com.secret.prettyhezi.e
        public void a(int i6) {
            this.f6980a.c(null);
            OuiCrGxF.this.Y0();
        }
    }

    class f extends j.e {

        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f6983a;

            a(String str) {
                this.f6983a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.secret.prettyhezi.Server.p pVar = (com.secret.prettyhezi.Server.p) com.secret.prettyhezi.f.d(this.f6983a, com.secret.prettyhezi.Server.p.class);
                if (pVar.code == 200) {
                    MainApplication.f6868r.A(pVar.data);
                    g4.f.a().s(pVar.data.token);
                    NbNhY.T0(null);
                } else {
                    OuiCrGxF ouiCrGxF = OuiCrGxF.this;
                    if (!ouiCrGxF.f6973y) {
                        ouiCrGxF.o1();
                        return;
                    } else {
                        MainApplication.f6868r.A(null);
                        t.d(OuiCrGxF.this, pVar.err);
                    }
                }
                OuiCrGxF ouiCrGxF2 = OuiCrGxF.this;
                ouiCrGxF2.f6972x = true;
                ouiCrGxF2.e1();
            }
        }

        class b implements Runnable {
            b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                OuiCrGxF ouiCrGxF = OuiCrGxF.this;
                ouiCrGxF.f6972x = true;
                ouiCrGxF.e1();
            }
        }

        class c implements Runnable {
            c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                OuiCrGxF ouiCrGxF = OuiCrGxF.this;
                if (!ouiCrGxF.f6973y) {
                    ouiCrGxF.o1();
                } else {
                    ouiCrGxF.f6972x = true;
                    ouiCrGxF.e1();
                }
            }
        }

        f() {
        }

        @Override // com.secret.prettyhezi.j.e
        public void a(IOException iOException) {
            OuiCrGxF.this.f6965q.post(new b());
        }

        @Override // com.secret.prettyhezi.j.e
        public void b(int i6) {
            OuiCrGxF.this.f6965q.post(new c());
        }

        @Override // com.secret.prettyhezi.j.e
        public void c(String str) {
            OuiCrGxF.this.f6965q.post(new a(str));
        }
    }

    class g implements Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            OuiCrGxF ouiCrGxF = OuiCrGxF.this;
            ouiCrGxF.f6972x = true;
            ouiCrGxF.e1();
        }
    }

    class h implements Runnable {

        class a extends Yclh4J3zF.s {
            a() {
            }

            @Override // com.secret.prettyhezi.Yclh4J3zF.s
            public void b() {
                OuiCrGxF.this.finish();
                System.exit(0);
            }
        }

        h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            OuiCrGxF ouiCrGxF = OuiCrGxF.this;
            ouiCrGxF.E(ouiCrGxF.t0(R.string.SeverNotAvailable), new a(), false);
        }
    }

    class i implements Runnable {

        class a extends Yclh4J3zF.s {
            a() {
            }

            @Override // com.secret.prettyhezi.Yclh4J3zF.s
            public void a() {
                OuiCrGxF.this.finish();
                System.exit(0);
            }

            @Override // com.secret.prettyhezi.Yclh4J3zF.s
            public void b() {
                OuiCrGxF.this.N0(XqHnBW.class);
                OuiCrGxF.this.finish();
            }
        }

        i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            OuiCrGxF ouiCrGxF = OuiCrGxF.this;
            ouiCrGxF.D(ouiCrGxF.t0(R.string.SeverNotAvailable), new String[]{OuiCrGxF.this.t0(R.string.ExitApp), OuiCrGxF.this.t0(R.string.LatestSite)}, new a(), false);
        }
    }

    class j extends Yclh4J3zF.s {
        j() {
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void b() {
            OuiCrGxF.this.finish();
        }
    }

    class k implements com.secret.prettyhezi.e {
        k() {
        }

        @Override // com.secret.prettyhezi.e
        public void a(int i6) {
            OuiCrGxF.this.T0(com.secret.prettyhezi.Server.v.f7324b);
        }
    }

    class l extends j.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f6994a;

        l(String str) {
            this.f6994a = str;
        }

        @Override // com.secret.prettyhezi.j.e
        public void a(IOException iOException) {
            OuiCrGxF ouiCrGxF = OuiCrGxF.this;
            if (ouiCrGxF.f6968t) {
                ouiCrGxF.a1();
            } else {
                ouiCrGxF.f6968t = true;
                ouiCrGxF.T0(com.secret.prettyhezi.Server.v.b());
            }
        }

        @Override // com.secret.prettyhezi.j.e
        public void b(int i6) {
            OuiCrGxF ouiCrGxF = OuiCrGxF.this;
            if (ouiCrGxF.f6968t) {
                ouiCrGxF.a1();
            } else {
                ouiCrGxF.f6968t = true;
                ouiCrGxF.T0(com.secret.prettyhezi.Server.v.b());
            }
        }

        @Override // com.secret.prettyhezi.j.e
        public void c(String str) {
            String str2 = this.f6994a;
            if (str2 != com.secret.prettyhezi.Server.v.f7324b) {
                com.secret.prettyhezi.Server.v.m(str2);
            }
            OuiCrGxF.this.k1(str);
        }
    }

    class m extends j.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f6996a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f6997b;

        class a implements Runnable {

            /* JADX INFO: renamed from: com.secret.prettyhezi.OuiCrGxF$m$a$a, reason: collision with other inner class name */
            class RunnableC0090a implements Runnable {
                RunnableC0090a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    MainApplication.f6868r.n(1).d();
                }
            }

            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                new Handler().postDelayed(new RunnableC0090a(), 1500L);
            }
        }

        m(String str, long j6) {
            this.f6996a = str;
            this.f6997b = j6;
        }

        @Override // com.secret.prettyhezi.j.e
        public void a(IOException iOException) {
            d();
        }

        @Override // com.secret.prettyhezi.j.e
        public void b(int i6) {
            d();
        }

        @Override // com.secret.prettyhezi.j.e
        public void c(String str) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            z zVar = (z) com.secret.prettyhezi.f.d(str, z.class);
            String str2 = this.f6996a;
            if (str2 != com.secret.prettyhezi.Server.v.f7323a) {
                com.secret.prettyhezi.Server.v.n(str2);
            }
            if (zVar.code != 200) {
                OuiCrGxF.this.Z0();
                return;
            }
            OuiCrGxF.this.j1();
            if (jCurrentTimeMillis - this.f6997b > 2000) {
                OuiCrGxF.this.runOnUiThread(new a());
            }
        }

        void d() {
            OuiCrGxF.this.f6967s.add(this.f6996a);
            String strC1 = OuiCrGxF.this.c1(1);
            if (strC1 == null) {
                OuiCrGxF.this.Z0();
            } else {
                OuiCrGxF.this.U0(strC1);
            }
        }
    }

    class n implements Runnable {
        n() {
        }

        @Override // java.lang.Runnable
        public void run() {
            OuiCrGxF.this.f6970v = true;
            if (com.secret.prettyhezi.Device.a.i() != null) {
                OuiCrGxF.this.d1();
            } else {
                OuiCrGxF.this.l1();
            }
        }
    }

    class o implements t.f {
        o() {
        }

        @Override // com.secret.prettyhezi.t.f
        public void a(String str) {
            com.secret.prettyhezi.Device.a.q(str);
            OuiCrGxF.this.d1();
        }
    }

    class p extends t.e {

        class a extends Yclh4J3zF.s {
            a() {
            }

            @Override // com.secret.prettyhezi.Yclh4J3zF.s
            public void b() {
                OuiCrGxF.this.m0();
            }
        }

        p(Yclh4J3zF yclh4J3zF, t.f fVar) {
            super(yclh4J3zF, fVar);
        }

        @Override // com.secret.prettyhezi.t.g
        public void f(String str) {
            OuiCrGxF.this.E(com.secret.prettyhezi.c.b(str), new a(), false);
        }
    }

    class q implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f7005a;

        class a extends Yclh4J3zF.s {
            a() {
            }

            @Override // com.secret.prettyhezi.Yclh4J3zF.s
            public void b() {
                OuiCrGxF.this.f1();
            }
        }

        class b extends Yclh4J3zF.s {
            b() {
            }

            @Override // com.secret.prettyhezi.Yclh4J3zF.s
            public void b() {
                Yclh4J3zF.g(com.secret.prettyhezi.Server.g.latestApk());
                OuiCrGxF.this.I("已复制下载地址到剪贴板");
                OuiCrGxF.this.finish();
            }
        }

        class c extends Yclh4J3zF.s {
            c() {
            }

            @Override // com.secret.prettyhezi.Yclh4J3zF.s
            public void b() {
                OuiCrGxF.this.finish();
            }
        }

        class d implements Runnable {
            d() {
            }

            @Override // java.lang.Runnable
            public void run() {
                OuiCrGxF.this.e1();
            }
        }

        q(String str) {
            this.f7005a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            OuiCrGxF ouiCrGxF;
            String strC1;
            OuiCrGxF ouiCrGxF2;
            String strT0;
            Yclh4J3zF.s bVar;
            s sVar = (s) com.secret.prettyhezi.f.d(this.f7005a, s.class);
            if (sVar.code != 200) {
                OuiCrGxF.this.z(sVar.err);
                OuiCrGxF.this.X0();
                return;
            }
            MainApplication.f6868r.w(sVar.data);
            String strC = g4.a.c();
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            long j6 = sVar.data.sys.systime;
            int i6 = (int) (jCurrentTimeMillis - j6);
            g4.f.a().o("keySysDiffTime", i6);
            g4.h.f10718b = i6;
            if (MainApplication.f6868r.y().compareTo(strC) > 0) {
                MainApplication.f6868r.n(6).d();
                ouiCrGxF2 = OuiCrGxF.this;
                strT0 = ouiCrGxF2.t0(R.string.UpdateHint);
                bVar = new a();
            } else {
                if (MainApplication.f6868r.y().compareTo(strC) >= 0) {
                    if (jCurrentTimeMillis > j6 + 90000 || jCurrentTimeMillis < j6 - 90000) {
                        OuiCrGxF.this.E("你的手机时间不正确，请修正后启动", new c(), false);
                        return;
                    }
                    g4.f.a().r();
                    if (com.secret.AD.h.i()) {
                        OuiCrGxF.this.f6971w = new com.secret.AD.h(OuiCrGxF.this, new d());
                        OuiCrGxF ouiCrGxF3 = OuiCrGxF.this;
                        ouiCrGxF3.f6965q.addView(ouiCrGxF3.f6971w, new RelativeLayout.LayoutParams(-1, -1));
                    }
                    if (MainApplication.f6868r.t() > com.secret.prettyhezi.Server.r.savedNoticeVersion) {
                        OuiCrGxF.this.p1();
                    } else {
                        com.secret.prettyhezi.Server.r.LoadPrevious();
                    }
                    if (MainApplication.f6868r.k().sys.page > com.secret.prettyhezi.Server.s.savedPageVersion) {
                        OuiCrGxF.this.q1();
                    } else {
                        com.secret.prettyhezi.Server.s.LoadPrevious();
                    }
                    MainApplication.f6868r.g(true);
                    OuiCrGxF.this.f6967s.clear();
                    if (OuiCrGxF.this.g1(1, com.secret.prettyhezi.Server.v.f7323a)) {
                        ouiCrGxF = OuiCrGxF.this;
                        strC1 = com.secret.prettyhezi.Server.v.f7323a;
                    } else {
                        ouiCrGxF = OuiCrGxF.this;
                        strC1 = ouiCrGxF.c1(1);
                    }
                    ouiCrGxF.U0(strC1);
                    return;
                }
                ouiCrGxF2 = OuiCrGxF.this;
                strT0 = "你所用的版本不是官方版本，请到官网下载并先卸载后安装 \n" + com.secret.prettyhezi.Server.g.latestApk();
                bVar = new b();
            }
            ouiCrGxF2.E(strT0, bVar, false);
        }
    }

    class r extends j.e {
        r() {
        }

        @Override // com.secret.prettyhezi.j.e
        public void a(IOException iOException) {
        }

        @Override // com.secret.prettyhezi.j.e
        public void b(int i6) {
        }

        @Override // com.secret.prettyhezi.j.e
        public void c(String str) {
            com.secret.prettyhezi.Server.r.SaveNotices(MainApplication.f6868r.t(), str);
        }
    }

    static class s extends com.secret.prettyhezi.Server.w {
        com.secret.prettyhezi.Server.g data;

        s() {
        }
    }

    public static String i1(String str) {
        if (!str.startsWith("http")) {
            str = "http://" + str;
        }
        if (str.endsWith("/")) {
            return str;
        }
        return str + "/";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n1() {
        startActivityForResult(new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES"), 101);
    }

    void T0(String str) {
        com.secret.prettyhezi.j.t(str + com.secret.prettyhezi.Server.v.f7325c, com.secret.prettyhezi.f.e(this.f6969u), null, 4, new l(str));
    }

    void U0(String str) {
        com.secret.prettyhezi.j.p(str + "echo/json", new m(str, System.currentTimeMillis()));
    }

    void V0() {
        if (Erz2upqUN.e1(g4.f.a().i("inviteCode", HttpUrl.FRAGMENT_ENCODE_SET))) {
            return;
        }
        String strF = g4.c.f("invite.dat");
        if (Erz2upqUN.e1(strF)) {
            g4.f.a().q("inviteCode", strF);
        }
    }

    void W0() {
        if (g4.f.a().i("newServerAPI", HttpUrl.FRAGMENT_ENCODE_SET).equals("4")) {
            return;
        }
        String absolutePath = getFilesDir().getAbsolutePath();
        String[] strArr = {"itemListCache", "photos"};
        for (int i6 = 0; i6 < 2; i6++) {
            g4.c.a(absolutePath + File.separator + strArr[i6], true);
        }
        new com.secret.prettyhezi.Cache.c().j();
        String[] strArr2 = {"photo.json", "video.json", "uploadHis.json", "film.json", "book.json", "box.json", "lastBookPosition", "VideoDownload/all", "VideoDownload/completed", "VideoDownload/m3u8all", "VideoDownload/m3u8completed"};
        for (int i7 = 0; i7 < 11; i7++) {
            g4.c.c(absolutePath + File.separator + strArr2[i7]);
        }
        g4.f.a().q("newServerAPI", "4");
    }

    void X0() {
        this.f6965q.postDelayed(new b(), 1000L);
    }

    void Y0() {
        com.secret.prettyhezi.Server.x xVarN = MainApplication.f6868r.n(6);
        if (xVarN.f7335g) {
            xVarN.c(new e(xVarN));
        } else {
            g4.a.d(this);
        }
    }

    void Z0() {
        runOnUiThread(new h());
    }

    void a1() {
        runOnUiThread(new i());
    }

    j.e b1() {
        if (this.f6974z == null) {
            this.f6974z = new f();
        }
        return this.f6974z;
    }

    String c1(int i6) {
        String str;
        for (g.b bVar : MainApplication.f6868r.k().apiserves) {
            if (bVar.type == i6 && (str = bVar.api_url) != null) {
                String strI1 = i1(str);
                if (!this.f6967s.contains(strI1)) {
                    return strI1;
                }
            }
        }
        return null;
    }

    void d1() {
        if (MainApplication.f6868r.b()) {
            String strH = g4.f.a().h();
            if (strH == null || strH.length() <= 0) {
                o1();
            } else {
                com.secret.prettyhezi.Server.v.w(strH, b1());
            }
        }
        if (this.f6974z == null) {
            this.f6965q.postDelayed(new g(), 400L);
        }
    }

    public void e1() {
        Class cls;
        if (this.f6966r || !this.f6972x) {
            return;
        }
        com.secret.AD.h hVar = this.f6971w;
        if (hVar == null || hVar.g()) {
            a0 a0VarR = MainApplication.f6868r.r();
            if (a0VarR == null) {
                cls = CfTs9fWO.class;
            } else {
                if (!a0VarR.payment_password && a0VarR.grade != 0) {
                    BrmpD.T0(this);
                    return;
                }
                cls = ZIgnJ.class;
            }
            N0(cls);
            finish();
        }
    }

    void f1() {
        if (q0(m1())) {
            h1();
        } else {
            requestPermissions(m1(), 100);
        }
    }

    boolean g1(int i6, String str) {
        String str2;
        for (g.b bVar : MainApplication.f6868r.k().apiserves) {
            if (bVar.type == i6 && (str2 = bVar.api_url) != null && i1(str2).equals(str)) {
                return true;
            }
        }
        return false;
    }

    void h1() {
        if (Build.VERSION.SDK_INT < 26 || getPackageManager().canRequestPackageInstalls()) {
            Y0();
        } else {
            C(t0(R.string.AllowInstallUnknownSourceApp), new c(), false);
        }
    }

    void j1() {
        com.secret.prettyhezi.Game.c.c();
        runOnUiThread(new n());
    }

    void k1(String str) {
        this.f6965q.post(new q(str));
    }

    void l1() {
        com.secret.prettyhezi.j.r(com.secret.prettyhezi.Server.v.f7323a + "auth/json", new com.secret.prettyhezi.Registration.g("i"), false, new p(this, new o()));
    }

    String[] m1() {
        return new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"};
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF
    public View o0() {
        return this.f6965q;
    }

    void o1() {
        String strF = g4.f.a().f();
        String strG = g4.f.a().g();
        if (strF.isEmpty() || strG.isEmpty()) {
            return;
        }
        this.f6973y = true;
        com.secret.prettyhezi.j.r(com.secret.prettyhezi.Server.v.f7323a + "auth/json", new com.secret.prettyhezi.Registration.p(strF, strG, abc.c(9), "26,37"), false, b1());
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onActivityResult(int i6, int i7, Intent intent) {
        super.onActivityResult(i6, i7, intent);
        if (i6 == 101) {
            h1();
        }
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.secret.prettyhezi.View.s.c();
        W0();
        if (p0.d.b().d(this, null)) {
            m0();
            return;
        }
        z0();
        if ((getIntent().getFlags() & 4194304) != 0) {
            finish();
            return;
        }
        MainApplication.f6868r.A(null);
        abc.abe(this);
        this.f6965q = F0();
        ImageView imageView = new ImageView(this);
        imageView.setImageResource(R.drawable.loading);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(g4.h.r(255.6f), g4.h.r(79.2f));
        layoutParams.addRule(13, -1);
        this.f6965q.addView(imageView, layoutParams);
        s0();
        if (p0.e.b().a(this)) {
            I("破解要小心哦~");
        }
        if (!com.secret.prettyhezi.h.a()) {
            E(t0(R.string.NetworkNotAvailable), new j(), false);
            return;
        }
        if (p0.a.c(this)) {
            m0();
            return;
        }
        if (p0.e.b().d()) {
            m0();
        }
        this.f6969u = new g.e();
        com.secret.prettyhezi.Server.i.b(new k());
        I0();
        com.secret.prettyhezi.Device.a.l();
        V0();
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onPause() {
        super.onPause();
        this.f6966r = true;
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    public void onRequestPermissionsResult(int i6, String[] strArr, int[] iArr) {
        if (i6 != 100) {
            return;
        }
        if (!q0(m1())) {
            com.secret.prettyhezi.User.f.l(this, "更新应用需要存储权限，请在下次打开应用时允许，或在设置中打开该应用的权限", new d());
        } else {
            com.secret.prettyhezi.Device.a.e();
            h1();
        }
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f6966r = false;
        e1();
    }

    void p1() {
        com.secret.prettyhezi.j.q(com.secret.prettyhezi.Server.v.f7324b + "notice/1", null, 4, new r());
    }

    void q1() {
        com.secret.prettyhezi.j.q(com.secret.prettyhezi.Server.v.f7324b + "pages", null, 4, new a());
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF
    protected boolean u0() {
        return true;
    }
}
