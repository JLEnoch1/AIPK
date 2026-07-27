package com.secret.prettyhezi;

import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.Server.z;
import com.secret.prettyhezi.User.CfTs9fWO;
import com.secret.prettyhezi.View.o;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.controls.x;
import com.secret.prettyhezi.j;
import java.io.IOException;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public abstract class t {

    class a extends Yclh4J3zF.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Yclh4J3zF f9237a;

        a(Yclh4J3zF yclh4J3zF) {
            this.f9237a = yclh4J3zF;
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void a() {
            this.f9237a.m0();
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void b() {
            this.f9237a.N0(CfTs9fWO.class);
        }
    }

    class b implements x.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Yclh4J3zF f9238a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.secret.prettyhezi.controls.x f9239b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f9240c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ f f9241d;

        b(Yclh4J3zF yclh4J3zF, com.secret.prettyhezi.controls.x xVar, long j6, f fVar) {
            this.f9238a = yclh4J3zF;
            this.f9239b = xVar;
            this.f9240c = j6;
            this.f9241d = fVar;
        }

        @Override // com.secret.prettyhezi.controls.x.c
        public void a(int i6) {
            if (this.f9238a.j(this.f9239b) && i6 == 1) {
                int iJ = MainApplication.f6868r.j();
                if (MainApplication.f6868r.r().integral.all < iJ) {
                    Yclh4J3zF yclh4J3zF = this.f9238a;
                    yclh4J3zF.E(String.format(yclh4J3zF.t0(R.string.ScoreNotEnough), Integer.valueOf(iJ)), null, true);
                } else {
                    this.f9238a.J0();
                    com.secret.prettyhezi.Server.v.u(this.f9240c, new e(this.f9238a, this.f9241d));
                    MainApplication.f6868r.m().e();
                }
            }
        }
    }

    class c implements o.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Yclh4J3zF f9242a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f9243b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ f f9244c;

        c(Yclh4J3zF yclh4J3zF, long j6, f fVar) {
            this.f9242a = yclh4J3zF;
            this.f9243b = j6;
            this.f9244c = fVar;
        }

        @Override // com.secret.prettyhezi.View.o.c
        public void a() {
            double d6 = MainApplication.f6868r.r().integral.all;
            Yclh4J3zF yclh4J3zF = this.f9242a;
            if (d6 < 2.0d) {
                yclh4J3zF.E(String.format(yclh4J3zF.t0(R.string.ScoreNotEnough), 2), null, true);
            } else {
                yclh4J3zF.J0();
                com.secret.prettyhezi.Server.v.v(this.f9243b, new e(this.f9242a, this.f9244c));
            }
        }
    }

    public static class d extends j.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Yclh4J3zF f9245a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        com.secret.prettyhezi.View.t f9246b;

        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f9247a;

            a(String str) {
                this.f9247a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.e(this.f9247a);
            }
        }

        class b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f9249a;

            b(String str) {
                this.f9249a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.f(this.f9249a);
            }
        }

        public d(Yclh4J3zF yclh4J3zF, com.secret.prettyhezi.View.t tVar) {
            this.f9245a = yclh4J3zF;
            this.f9246b = tVar;
        }

        @Override // com.secret.prettyhezi.j.e
        public void a(IOException iOException) {
            Yclh4J3zF yclh4J3zF;
            int i6;
            if (h.a()) {
                yclh4J3zF = this.f9245a;
                i6 = R.string.SeverNotAvailable;
            } else {
                yclh4J3zF = this.f9245a;
                i6 = R.string.NetworkNotAvailable;
            }
            d(yclh4J3zF.t0(i6));
        }

        @Override // com.secret.prettyhezi.j.e
        public void b(int i6) {
            d("Error: " + i6);
        }

        @Override // com.secret.prettyhezi.j.e
        public void c(String str) {
            try {
                this.f9245a.runOnUiThread(new b(str));
            } catch (Exception unused) {
            }
        }

        public void d(String str) {
            try {
                this.f9245a.runOnUiThread(new a(str));
            } catch (Exception unused) {
            }
        }

        public void e(String str) {
            t.d(this.f9245a, str);
            this.f9246b.A();
        }

        public abstract void f(String str);
    }

    public static class e extends g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        f f9251b;

        public e(Yclh4J3zF yclh4J3zF, f fVar) {
            super(yclh4J3zF);
            this.f9251b = fVar;
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            e(str, this.f9251b);
        }
    }

    public interface f {
        void a(String str);
    }

    public static class g extends j.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Yclh4J3zF f9252a;

        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f9253a;

            a(String str) {
                this.f9253a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (g.this.f9252a.M0()) {
                    g.this.f9252a.k0();
                }
                g gVar = g.this;
                String str = this.f9253a;
                if (str == null) {
                    str = "未知错误";
                }
                gVar.f(str);
            }
        }

        class b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f9255a;

            b(String str) {
                this.f9255a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                g.this.f9252a.k0();
                g.this.g(this.f9255a);
            }
        }

        public g(Yclh4J3zF yclh4J3zF) {
            this.f9252a = yclh4J3zF;
        }

        @Override // com.secret.prettyhezi.j.e
        public void a(IOException iOException) {
            d(h.a() ? "Server not available, please try later" : "Network not available, please check your internet connection");
        }

        @Override // com.secret.prettyhezi.j.e
        public void b(int i6) {
            d("Error: " + i6);
        }

        @Override // com.secret.prettyhezi.j.e
        public void c(String str) {
            this.f9252a.runOnUiThread(new b(str));
        }

        public void d(String str) {
            if (str != null && str.equals("WrongPaymentPassword")) {
                com.secret.prettyhezi.Device.a.h();
            }
            Yclh4J3zF yclh4J3zFJ = g4.h.j();
            Yclh4J3zF yclh4J3zF = this.f9252a;
            if (yclh4J3zFJ == yclh4J3zF) {
                yclh4J3zF.runOnUiThread(new a(str));
            }
        }

        public void e(String str, f fVar) {
            Yclh4J3zF yclh4J3zFJ = g4.h.j();
            z zVar = (z) com.secret.prettyhezi.f.d(str, z.class);
            if (zVar.code != 200) {
                d(zVar.err);
                return;
            }
            String str2 = zVar.data;
            if (fVar != null) {
                fVar.a(str2);
            } else {
                t.e(yclh4J3zFJ, str2);
            }
        }

        public void f(String str) {
            t.d(this.f9252a, str);
        }

        public abstract void g(String str);
    }

    public static void a(long j6, Yclh4J3zF yclh4J3zF, f fVar) {
        yclh4J3zF.J0();
        com.secret.prettyhezi.Server.v.s(j6, new e(yclh4J3zF, fVar));
    }

    public static void b(long j6, Yclh4J3zF yclh4J3zF, f fVar) {
        if (MainApplication.f6868r.r() == null) {
            yclh4J3zF.N0(CfTs9fWO.class);
            return;
        }
        com.secret.prettyhezi.controls.x xVar = new com.secret.prettyhezi.controls.x(yclh4J3zF);
        LinearLayout linearLayout = new LinearLayout(yclh4J3zF);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        TextView textViewC = g4.d.c(yclh4J3zF, 16, -16777216, HttpUrl.FRAGMENT_ENCODE_SET, 1);
        textViewC.setText(String.format(yclh4J3zF.t0(R.string.FollowBoxHint), Integer.valueOf(MainApplication.f6868r.j())));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = g4.h.r(10.0f);
        linearLayout.addView(textViewC, layoutParams);
        TextView textViewC2 = g4.d.c(yclh4J3zF, 14, -65536, HttpUrl.FRAGMENT_ENCODE_SET, 1);
        textViewC2.setText("关注盒子绝对不会获赠积分或者权限，谨防被骗");
        linearLayout.addView(textViewC2);
        xVar.e(linearLayout);
        xVar.d(new String[]{yclh4J3zF.t0(R.string.cancel), yclh4J3zF.t0(R.string.ok)}, new b(yclh4J3zF, xVar, j6, fVar));
        yclh4J3zF.y(xVar, null, false);
    }

    public static void c(long j6, Yclh4J3zF yclh4J3zF, f fVar) {
        if (MainApplication.f6868r.r() == null) {
            yclh4J3zF.N0(CfTs9fWO.class);
        } else {
            com.secret.prettyhezi.View.o.a(5, new c(yclh4J3zF, j6, fVar));
        }
    }

    public static void d(Yclh4J3zF yclh4J3zF, String str) {
        if (str == null) {
            str = "未知错误";
        } else if (str.equals("WrongPaymentPassword")) {
            com.secret.prettyhezi.Device.a.h();
        } else if (str.equals("AccountByAnother")) {
            yclh4J3zF.E("账号在别的设备登录，请重新登录", new a(yclh4J3zF), false);
            return;
        } else if (str.equals("IsNewUser")) {
            com.secret.prettyhezi.User.g.j(yclh4J3zF);
            return;
        }
        yclh4J3zF.z(com.secret.prettyhezi.c.b(str));
    }

    public static void e(Yclh4J3zF yclh4J3zF, String str) {
        yclh4J3zF.A(com.secret.prettyhezi.c.b(str));
    }

    public static void f(long j6, Yclh4J3zF yclh4J3zF, f fVar) {
        yclh4J3zF.J0();
        com.secret.prettyhezi.Server.v.B(j6, new e(yclh4J3zF, fVar));
        MainApplication.f6868r.m().e();
    }

    public static void g(long j6, Yclh4J3zF yclh4J3zF, f fVar) {
        yclh4J3zF.J0();
        com.secret.prettyhezi.Server.v.C(j6, new e(yclh4J3zF, fVar));
    }
}
