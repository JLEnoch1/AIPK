package com.secret.prettyhezi.Device;

import android.os.Environment;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import c.abc;
import com.secret.prettyhezi.IfiGsMFRT;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.OuiCrGxF;
import com.secret.prettyhezi.Server.a0;
import com.secret.prettyhezi.Server.p;
import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.Server.y;
import com.secret.prettyhezi.User.I7yJ3zY;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.controls.e;
import com.secret.prettyhezi.controls.w;
import com.secret.prettyhezi.j;
import com.secret.prettyhezi.t;
import g4.h;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static String f6216a = ".b2083da9e08d621f1390a73c78b2ec1b";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f6217b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f6218c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static String f6219d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static long f6220e;

    /* JADX INFO: renamed from: com.secret.prettyhezi.Device.a$a, reason: collision with other inner class name */
    class C0073a extends j.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Yclh4J3zF f6221a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.secret.prettyhezi.e f6222b;

        /* JADX INFO: renamed from: com.secret.prettyhezi.Device.a$a$a, reason: collision with other inner class name */
        class RunnableC0074a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ p f6223a;

            RunnableC0074a(p pVar) {
                this.f6223a = pVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                MainApplication.f6868r.A(this.f6223a.data);
                g4.f.a().s(this.f6223a.data.token);
            }
        }

        /* JADX INFO: renamed from: com.secret.prettyhezi.Device.a$a$b */
        class b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ p f6225a;

            b(p pVar) {
                this.f6225a = pVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                C0073a.this.f6222b.a(this.f6225a.code);
            }
        }

        C0073a(Yclh4J3zF yclh4J3zF, com.secret.prettyhezi.e eVar) {
            this.f6221a = yclh4J3zF;
            this.f6222b = eVar;
        }

        @Override // com.secret.prettyhezi.j.e
        public void c(String str) {
            p pVar = (p) com.secret.prettyhezi.f.d(str, p.class);
            if (pVar.code == 200) {
                this.f6221a.runOnUiThread(new RunnableC0074a(pVar));
            }
            if (this.f6222b != null) {
                this.f6221a.runOnUiThread(new b(pVar));
            }
        }
    }

    class b extends Yclh4J3zF.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Yclh4J3zF f6227a;

        b(Yclh4J3zF yclh4J3zF) {
            this.f6227a = yclh4J3zF;
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void b() {
            this.f6227a.N0(IfiGsMFRT.class);
        }
    }

    class c extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Yclh4J3zF f6228d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ w f6229e;

        c(Yclh4J3zF yclh4J3zF, w wVar) {
            this.f6228d = yclh4J3zF;
            this.f6229e = wVar;
        }

        @Override // g4.e
        protected void a(View view) {
            this.f6228d.j(this.f6229e);
            this.f6228d.N0(Q8ZRX.class);
        }
    }

    class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.secret.prettyhezi.controls.e f6230a;

        d(com.secret.prettyhezi.controls.e eVar) {
            this.f6230a = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f6230a.requestFocus();
            this.f6230a.d();
        }
    }

    class e extends Yclh4J3zF.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.secret.prettyhezi.controls.e f6231a;

        e(com.secret.prettyhezi.controls.e eVar) {
            this.f6231a = eVar;
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void a() {
            this.f6231a.c();
        }
    }

    class f implements e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.secret.prettyhezi.controls.e f6232a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Yclh4J3zF f6233b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ w f6234c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ a0 f6235d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ g f6236e;

        /* JADX INFO: renamed from: com.secret.prettyhezi.Device.a$f$a, reason: collision with other inner class name */
        class C0075a extends t.g {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f6237b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0075a(Yclh4J3zF yclh4J3zF, String str) {
                super(yclh4J3zF);
                this.f6237b = str;
            }

            @Override // com.secret.prettyhezi.t.g
            public void g(String str) {
                y yVar = (y) com.secret.prettyhezi.f.d(str, y.class);
                if (yVar.code != 200) {
                    f(yVar.err);
                } else {
                    if (!yVar.data) {
                        f.this.f6233b.z("支付密码错误");
                        return;
                    }
                    String str2 = this.f6237b;
                    a.f6219d = str2;
                    f.this.f6236e.a(str2);
                }
            }
        }

        f(com.secret.prettyhezi.controls.e eVar, Yclh4J3zF yclh4J3zF, w wVar, a0 a0Var, g gVar) {
            this.f6232a = eVar;
            this.f6233b = yclh4J3zF;
            this.f6234c = wVar;
            this.f6235d = a0Var;
            this.f6236e = gVar;
        }

        @Override // com.secret.prettyhezi.controls.e.a
        public void a(CharSequence charSequence, int i6) {
            String string = this.f6232a.getText().toString();
            this.f6233b.j(this.f6234c);
            a0 a0Var = this.f6235d;
            if (a0Var == null || a0Var.bindstatus == 2) {
                a.f6219d = string;
                this.f6236e.a(string);
            } else {
                j.r(v.f7323a + "user/pverify/json", new v.f(string), true, new C0075a(this.f6233b, string));
            }
        }
    }

    public interface g {
        void a(String str);
    }

    public static String a() {
        return f6219d;
    }

    public static void b(Yclh4J3zF yclh4J3zF, g gVar) {
        c(yclh4J3zF, "请输入支付密码", gVar, false);
    }

    public static void c(Yclh4J3zF yclh4J3zF, String str, g gVar, boolean z5) {
        if (System.currentTimeMillis() - f6220e < 2000) {
            return;
        }
        String str2 = f6219d;
        if (str2 != null && str2.length() == 6) {
            gVar.a(f6219d);
            return;
        }
        a0 a0VarR = MainApplication.f6868r.r();
        if (a0VarR != null) {
            if (!a0VarR.payment_password) {
                yclh4J3zF.D("此操作需先设置支付密码", new String[]{"暂不设置", "去设置"}, new b(yclh4J3zF), true);
                return;
            } else if (!z5 && a0VarR.bindstatus == 2) {
                if (yclh4J3zF.q0(p())) {
                    yclh4J3zF.z("请在绑定的设备上进行本操作");
                    return;
                } else {
                    yclh4J3zF.r();
                    return;
                }
            }
        }
        if (a0VarR != null || (yclh4J3zF instanceof I7yJ3zY)) {
            w wVar = new w(yclh4J3zF);
            wVar.setOrientation(1);
            wVar.addView(g4.d.c(yclh4J3zF, 14, -16777216, str, 17), new LinearLayout.LayoutParams(-1, h.r(80.0f)));
            com.secret.prettyhezi.controls.e eVar = new com.secret.prettyhezi.controls.e(yclh4J3zF, 6);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, h.r(50.0f));
            layoutParams.bottomMargin = h.r(20.0f);
            int iR = h.r(12.0f);
            layoutParams.rightMargin = iR;
            layoutParams.leftMargin = iR;
            wVar.addView(eVar, layoutParams);
            LinearLayout linearLayout = new LinearLayout(yclh4J3zF);
            linearLayout.setGravity(5);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, h.r(30.0f));
            layoutParams2.bottomMargin = h.r(20.0f);
            wVar.addView(linearLayout, layoutParams2);
            TextView textViewC = g4.d.c(yclh4J3zF, 16, -16776961, "忘记支付密码？", 17);
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -1);
            layoutParams3.rightMargin = h.r(12.0f);
            linearLayout.addView(textViewC, layoutParams3);
            textViewC.setOnClickListener(new c(yclh4J3zF, wVar));
            wVar.postDelayed(new d(eVar), 200L);
            yclh4J3zF.y(wVar, new e(eVar), true);
            eVar.setOnTextFinishListener(new f(eVar, yclh4J3zF, wVar, a0VarR, gVar));
        }
    }

    public static void d(Yclh4J3zF yclh4J3zF, g gVar) {
        c(yclh4J3zF, "请输入支付密码", gVar, true);
    }

    public static boolean e() {
        return f(null);
    }

    public static boolean f(com.secret.prettyhezi.e eVar) {
        if (!g()) {
            return false;
        }
        Yclh4J3zF yclh4J3zFJ = h.j();
        if (!(yclh4J3zFJ instanceof OuiCrGxF) && !(yclh4J3zFJ instanceof I7yJ3zY)) {
            String strF = g4.f.a().f();
            String strG = g4.f.a().g();
            if (!strF.isEmpty() && !strG.isEmpty()) {
                j.r(v.f7323a + "auth/json", new com.secret.prettyhezi.Registration.p(strF, strG, abc.c(9), "26,37"), false, new C0073a(yclh4J3zFJ, eVar));
            }
        }
        return true;
    }

    public static boolean g() {
        if (h.j().q0(p())) {
            f6217b = Environment.getExternalStorageState().equals("mounted");
        }
        if (!f6217b) {
            return false;
        }
        File file = new File(Environment.getExternalStorageDirectory().toString() + "/Android");
        if (!file.exists()) {
            file.mkdir();
        }
        String strN = n();
        if (strN == null && f6218c != null) {
            s();
            return false;
        }
        String str = f6218c;
        if (str != null && str.equals(strN)) {
            return false;
        }
        f6218c = strN;
        r();
        return true;
    }

    public static void h() {
        f6219d = null;
    }

    public static String i() {
        String str = f6218c;
        if (str == null || str.isEmpty()) {
            f6218c = m();
        }
        return f6218c;
    }

    private static String j() {
        return h.j().getFilesDir().getAbsolutePath() + File.separator + f6216a;
    }

    private static String k() {
        return Environment.getExternalStorageDirectory().getAbsolutePath() + "/Android" + File.separator + f6216a;
    }

    public static void l() {
        if (h.j().q0(p())) {
            f6217b = Environment.getExternalStorageState().equals("mounted");
        }
        if (f6217b) {
            File file = new File(Environment.getExternalStorageDirectory().toString() + "/Android");
            if (!file.exists()) {
                file.mkdir();
            }
        }
        String strM = m();
        f6218c = strM;
        if (strM == null) {
            String strN = n();
            f6218c = strN;
            if (strN != null) {
                r();
                return;
            }
            return;
        }
        if (f6217b) {
            String strN2 = n();
            if (strN2 == null || !f6218c.equals(strN2)) {
                s();
            }
        }
    }

    private static String m() {
        String strH = g4.c.h(j());
        if (strH == null || strH.length() <= 10) {
            return null;
        }
        return strH;
    }

    private static String n() {
        String strH;
        if (f6217b && (strH = g4.c.h(k())) != null && strH.length() > 10) {
            return strH;
        }
        return null;
    }

    public static void o() {
        if (f6218c == null || f6217b || !h.j().q0(p())) {
            return;
        }
        e();
    }

    public static String[] p() {
        return new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"};
    }

    public static void q(String str) {
        f6218c = str;
        r();
        s();
    }

    static void r() {
        g4.c.k(j(), f6218c);
    }

    static void s() {
        if (f6217b) {
            g4.c.k(k(), f6218c);
        }
    }
}
