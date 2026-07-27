package com.secret.prettyhezi.Device;

import android.os.Bundle;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.IfiGsMFRT;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Registration.q;
import com.secret.prettyhezi.Server.a0;
import com.secret.prettyhezi.Server.p;
import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.ZIgnJ;
import com.secret.prettyhezi.controls.e;
import com.secret.prettyhezi.j;
import com.secret.prettyhezi.t;
import me.imid.swipebacklayout.lib.SwipeBackLayout;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class BrmpD extends QxCkV {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static boolean f6166y = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f6167r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    LinearLayout f6168s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    TextView f6169t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    com.secret.prettyhezi.controls.e f6170u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    TextView f6171v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    String f6172w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    boolean f6173x = false;

    class a extends Yclh4J3zF.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Yclh4J3zF f6174a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f6175b;

        a(Yclh4J3zF yclh4J3zF, boolean z5) {
            this.f6174a = yclh4J3zF;
            this.f6175b = z5;
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void a() {
            if (this.f6175b) {
                this.f6174a.a0();
                this.f6174a.N0(ZIgnJ.class);
            }
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void b() {
            if (this.f6174a.Y()) {
                return;
            }
            this.f6174a.N0(BrmpD.class);
        }
    }

    class b implements e.a {
        b() {
        }

        @Override // com.secret.prettyhezi.controls.e.a
        public void a(CharSequence charSequence, int i6) {
            BrmpD brmpD = BrmpD.this;
            if (brmpD.f6172w == null) {
                brmpD.f6172w = brmpD.f6170u.getText().toString();
                BrmpD.this.V0();
                return;
            }
            if (BrmpD.this.f6172w.equals(brmpD.f6170u.getText().toString())) {
                BrmpD.this.W0();
            } else {
                BrmpD.this.X0();
            }
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BrmpD.this.f6170u.requestFocus();
            BrmpD.this.f6170u.d();
        }
    }

    class d implements SwipeBackLayout.c {
        d() {
        }

        @Override // me.imid.swipebacklayout.lib.SwipeBackLayout.c
        public void a() {
            BrmpD.this.f6170u.c();
        }

        @Override // me.imid.swipebacklayout.lib.SwipeBackLayout.b
        public void b() {
            BrmpD.this.f6170u.c();
        }

        @Override // me.imid.swipebacklayout.lib.SwipeBackLayout.b
        public void c(int i6) {
        }

        @Override // me.imid.swipebacklayout.lib.SwipeBackLayout.b
        public void d(int i6, float f6) {
        }
    }

    class e implements Animation.AnimationListener {
        e() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.2f, 1.0f);
            alphaAnimation.setDuration(400L);
            alphaAnimation.setInterpolator(new LinearInterpolator());
            BrmpD.this.f6170u.startAnimation(alphaAnimation);
            BrmpD.this.f6170u.d();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    class f extends t.g {
        f(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            p pVar = (p) com.secret.prettyhezi.f.d(str, p.class);
            if (pVar.code != 200) {
                f(pVar.err);
                return;
            }
            MainApplication.f6868r.A(pVar.data);
            BrmpD.this.a0();
            BrmpD.this.N0(ZIgnJ.class);
            ZIgnJ.N.f8280r.e();
        }
    }

    class g extends t.g {
        g(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            com.secret.prettyhezi.Device.a.h();
            p pVar = (p) com.secret.prettyhezi.f.d(str, p.class);
            if (pVar.code != 200) {
                f(pVar.err);
            } else {
                MainApplication.f6868r.A(pVar.data);
                BrmpD.this.finish();
            }
        }
    }

    class h extends t.g {

        class a extends Yclh4J3zF.s {
            a() {
            }

            @Override // com.secret.prettyhezi.Yclh4J3zF.s
            public void b() {
                BrmpD.this.a0();
                BrmpD.this.N0(ZIgnJ.class);
            }
        }

        h(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            p pVar = (p) com.secret.prettyhezi.f.d(str, p.class);
            if (pVar.code == 200) {
                MainApplication.f6868r.A(pVar.data);
                BrmpD.this.a0();
                BrmpD.this.N0(ZIgnJ.class);
            } else {
                String str2 = pVar.err;
                if (str2 == null || !str2.equals("DeviceIsAlready")) {
                    f(pVar.err);
                } else {
                    BrmpD.this.F("绑定失败", "本设备数字证书已绑定其他账号", new a(), false);
                }
            }
        }
    }

    public static void T0(Yclh4J3zF yclh4J3zF) {
        yclh4J3zF.D("随着账号价值的提高，为了保护你的劳动成果，请为账户设置支付密码，很多功能都要用到支付密码，请慎重设置。", new String[]{"暂不设置", yclh4J3zF.t0(R.string.ok)}, new a(yclh4J3zF, !(yclh4J3zF instanceof IfiGsMFRT)), false);
    }

    void U0() {
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.2f);
        alphaAnimation.setDuration(400L);
        alphaAnimation.setInterpolator(new LinearInterpolator());
        this.f6170u.startAnimation(alphaAnimation);
        alphaAnimation.setAnimationListener(new e());
    }

    void V0() {
        this.f6170u.setText(HttpUrl.FRAGMENT_ENCODE_SET);
        this.f6169t.setText("请再次输入支付密码");
        U0();
    }

    void W0() {
        String str;
        q qVar;
        j.e hVar;
        J0();
        if (this.f6173x) {
            str = v.f7323a + "user/edit/json?query=forget";
            qVar = new q(this.f6172w);
            hVar = new f(this);
        } else {
            if (MainApplication.f6868r.r().payment_password) {
                v.q(this.f6172w, new g(this));
                return;
            }
            str = v.f7323a + "user/payment/password/json";
            qVar = new q(this.f6172w);
            hVar = new h(this);
        }
        j.r(str, qVar, true, hVar);
    }

    void X0() {
        this.f6172w = null;
        this.f6170u.setText(HttpUrl.FRAGMENT_ENCODE_SET);
        z("两次密码不一样，请重新设置");
        this.f6169t.setText("设置支付密码");
        U0();
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f6167r = D0();
        a0 a0VarR = MainApplication.f6868r.r();
        a0.d dVar = a0VarR.fp;
        if (dVar != null && dVar.created_at > 0 && dVar.verify) {
            this.f6173x = true;
        }
        N(this.f6167r, this.f6173x ? "重置支付密码" : a0VarR.payment_password ? "修改支付密码" : "设置支付密码");
        LinearLayout linearLayoutE = e(this.f6167r);
        this.f6168s = linearLayoutE;
        linearLayoutE.setGravity(1);
        this.f6168s.setPadding(g4.h.r(12.0f), 0, g4.h.r(12.0f), g4.h.r(20.0f));
        this.f6169t = g4.d.c(this, 14, -16777216, "设置支付密码", 17);
        this.f6168s.addView(this.f6169t, new LinearLayout.LayoutParams(-1, g4.h.r(80.0f)));
        this.f6170u = new com.secret.prettyhezi.controls.e(this, 6);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, g4.h.r(50.0f));
        layoutParams.bottomMargin = g4.h.r(60.0f);
        int iR = g4.h.r(10.0f);
        layoutParams.rightMargin = iR;
        layoutParams.leftMargin = iR;
        this.f6168s.addView(this.f6170u, layoutParams);
        this.f6170u.setOnTextFinishListener(new b());
        TextView textViewC = g4.d.c(this, 12, -65536, "支付密码非常重要，请一定不要忘记\n\n在进行积分相关操作的时候都需要支付密码", 1);
        this.f6171v = textViewC;
        this.f6168s.addView(textViewC, new LinearLayout.LayoutParams(-1, -2));
        this.f6168s.postDelayed(new c(), 100L);
        S0().o(new d());
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF
    protected void w0() {
        this.f6170u.c();
        if (MainApplication.f6868r.r().payment_password) {
            finish();
        } else {
            a0();
            N0(ZIgnJ.class);
        }
    }
}
