package com.secret.prettyhezi.Registration;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.Device.a;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.Payment.HRIkwzDBN;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Registration.O1VMGyaW;
import com.secret.prettyhezi.Server.a0;
import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.Server.z;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.ZIgnJ;
import com.secret.prettyhezi.controls.x;
import com.secret.prettyhezi.t;

/* JADX INFO: loaded from: classes.dex */
public class QbndCR extends QxCkV {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static O1VMGyaW.g.a f7149y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    static long f7150z;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f7151r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    LinearLayout f7152s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    TextView f7153t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    TextView f7154u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    TextView f7155v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    TextView f7156w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    TextView f7157x;

    class a extends g4.e {
        a() {
        }

        @Override // g4.e
        public void a(View view) {
            QbndCR.this.V0(0);
        }
    }

    class b extends g4.e {
        b() {
        }

        @Override // g4.e
        public void a(View view) {
            QbndCR.this.V0(1);
        }
    }

    class c extends t.g {

        class a extends Yclh4J3zF.s {
            a() {
            }

            @Override // com.secret.prettyhezi.Yclh4J3zF.s
            public void b() {
                QbndCR.this.finish();
            }
        }

        c(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void f(String str) {
            super.f(str);
            QbndCR.this.E("请稍后再试", new a(), false);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            O1VMGyaW.g gVar = (O1VMGyaW.g) com.secret.prettyhezi.f.d(str, O1VMGyaW.g.class);
            if (gVar.code != 200) {
                f(gVar.err);
                return;
            }
            O1VMGyaW.g.a aVar = gVar.data;
            QbndCR.f7149y = aVar;
            O1VMGyaW.A = aVar;
            AmpQEoT.A = aVar;
            QbndCR.this.X0();
        }
    }

    class d extends t.g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f7162b;

        class a extends Yclh4J3zF.s {
            a() {
            }

            @Override // com.secret.prettyhezi.Yclh4J3zF.s
            public void b() {
                QbndCR.this.finish();
            }
        }

        class b extends Yclh4J3zF.s {
            b() {
            }

            @Override // com.secret.prettyhezi.Yclh4J3zF.s
            public void b() {
                QbndCR.this.N0(HRIkwzDBN.class);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Yclh4J3zF yclh4J3zF, int i6) {
            super(yclh4J3zF);
            this.f7162b = i6;
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            z zVar = (z) com.secret.prettyhezi.f.d(str, z.class);
            if (zVar.code != 200) {
                String str2 = zVar.err;
                if (str2 == null || !str2.equals("EmptyPayCode")) {
                    f(zVar.err);
                    return;
                } else {
                    QbndCR qbndCR = QbndCR.this;
                    qbndCR.D("请先设置收款方式", new String[]{qbndCR.t0(R.string.cancel), QbndCR.this.t0(R.string.ok)}, new b(), false);
                    return;
                }
            }
            a0 a0VarR = MainApplication.f6868r.r();
            int i6 = this.f7162b;
            a0.e eVar = a0VarR.integral;
            if (i6 == 1) {
                eVar.all -= (double) QbndCR.f7149y.amount;
            } else {
                eVar.sign_count -= QbndCR.f7149y.num;
            }
            MainApplication.f6868r.x();
            ZIgnJ.N.f8280r.j();
            com.secret.prettyhezi.i.f8614j.g(3);
            QbndCR.this.E("出售成功", new a(), false);
        }
    }

    class e implements x.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ x f7166a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f7167b;

        class a implements a.g {
            a() {
            }

            @Override // com.secret.prettyhezi.Device.a.g
            public void a(String str) {
                e eVar = e.this;
                QbndCR.this.U0(eVar.f7167b);
            }
        }

        e(x xVar, int i6) {
            this.f7166a = xVar;
            this.f7167b = i6;
        }

        @Override // com.secret.prettyhezi.controls.x.c
        public void a(int i6) {
            QbndCR.this.j(this.f7166a);
            if (i6 == 1) {
                com.secret.prettyhezi.Device.a.h();
                com.secret.prettyhezi.Device.a.b(QbndCR.this, new a());
            }
        }
    }

    static class f extends m {
        public int xa;

        public f(int i6) {
            super("b");
            this.xa = i6;
        }
    }

    TextView T0(String str) {
        TextView textViewC = g4.d.c(this, 14, -1, str, 17);
        textViewC.setBackground(g4.h.e(g4.h.b(Color.parseColor("#333333"), 5.0f), g4.h.b(Color.parseColor("#111111"), 5.0f), g4.h.b(Color.parseColor("#888888"), 5.0f)));
        return textViewC;
    }

    void U0(int i6) {
        f7150z = System.currentTimeMillis();
        com.secret.prettyhezi.j.r(v.f7323a + "registration/seller/json", new f(i6), true, new d(this, i6));
    }

    void V0(int i6) {
        if (System.currentTimeMillis() - f7150z < 60000) {
            z("请一分钟后再试");
            return;
        }
        x xVar = new x(this);
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        xVar.e(linearLayout);
        StringBuilder sb = new StringBuilder();
        sb.append((i6 == 0 ? this.f7156w : this.f7157x).getText().toString());
        sb.append("？");
        TextView textViewB = g4.d.b(this, 16.0f, -16777216, sb.toString());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.bottomMargin = g4.h.r(10.0f);
        linearLayout.addView(textViewB, layoutParams);
        linearLayout.addView(g4.d.b(this, 14.0f, -65536, "买家支付后，卖家须在60分钟内确认，超时注册码自动给对方。 超时，不诚信等行为会有惩罚措施，永久封禁交易权限"), new LinearLayout.LayoutParams(-1, -2));
        xVar.d(new String[]{"暂不挂单", "确认挂单"}, new e(xVar, i6));
        xVar.c(1, 1);
        y(xVar, null, true);
    }

    void W0() {
        com.secret.prettyhezi.j.o(v.f7323a + "user/registration/code/info/json", true, new c(this));
    }

    void X0() {
        this.f7153t.setText(f7149y.amount + "积分兑换一个注册码，系统会根据当前买卖方情况智能计算出合适价格挂单。");
        this.f7156w.setText(f7149y.amount + "积分兑换注册码出售");
        this.f7157x.setText(f7149y.num + "登录值兑换注册码出售");
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LinearLayout linearLayoutD0 = D0();
        this.f7151r = linearLayoutD0;
        N(linearLayoutD0, "出售注册码");
        TextView textViewA = g4.d.a(this, 12.0f, -1);
        this.f7153t = textViewA;
        textViewA.setBackgroundColor(-16777216);
        this.f7153t.setPadding(g4.h.r(12.0f), g4.h.r(6.0f), g4.h.r(12.0f), g4.h.r(6.0f));
        this.f7151r.addView(this.f7153t, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout linearLayoutE = e(this.f7151r);
        this.f7152s = linearLayoutE;
        linearLayoutE.setGravity(1);
        int iR = (o().x - g4.h.r(300.0f)) / 2;
        if (iR < g4.h.r(12.0f)) {
            iR = g4.h.r(12.0f);
        }
        this.f7152s.setPadding(iR, g4.h.r(10.0f), iR, g4.h.r(20.0f));
        a0 a0VarR = MainApplication.f6868r.r();
        this.f7154u = g4.d.c(this, 14, -16777216, "当前可用积分: " + g4.h.F(a0VarR.integral.all), 17);
        this.f7155v = g4.d.b(this, 14.0f, -16777216, "当前可用登录值: " + a0VarR.integral.sign_count);
        this.f7152s.addView(this.f7154u, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        int iR2 = g4.h.r(12.0f);
        layoutParams.bottomMargin = iR2;
        layoutParams.topMargin = iR2;
        this.f7156w = T0("积分兑换注册码出售");
        this.f7157x = T0("登录值兑换注册码出售");
        this.f7156w.setOnClickListener(new a());
        this.f7157x.setOnClickListener(new b());
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(g4.h.r(200.0f), g4.h.r(40.0f));
        layoutParams2.topMargin = g4.h.r(20.0f);
        this.f7152s.addView(this.f7156w, layoutParams2);
        new LinearLayout.LayoutParams(g4.h.r(200.0f), g4.h.r(40.0f)).topMargin = g4.h.r(16.0f);
        if (f7149y != null) {
            X0();
        } else {
            J0();
            W0();
        }
    }
}
