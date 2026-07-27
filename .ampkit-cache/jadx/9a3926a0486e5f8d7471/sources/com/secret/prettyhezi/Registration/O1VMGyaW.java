package com.secret.prettyhezi.Registration;

import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.Device.a;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.Server.a0;
import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.Server.w;
import com.secret.prettyhezi.Server.z;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.ZIgnJ;
import com.secret.prettyhezi.controls.e0;
import com.secret.prettyhezi.t;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class O1VMGyaW extends QxCkV {
    public static g.a A;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f7128r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    LinearLayout f7129s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    TextView f7130t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    TextView f7131u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    TextView f7132v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    com.secret.prettyhezi.controls.d f7133w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    TextView f7134x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    TextView f7135y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    TextWatcher f7136z = new c();

    class a extends g4.e {
        a() {
        }

        @Override // g4.e
        public void a(View view) {
            O1VMGyaW.this.U0(1);
        }
    }

    class b extends g4.e {
        b() {
        }

        @Override // g4.e
        public void a(View view) {
            O1VMGyaW.this.U0(2);
        }
    }

    class c extends e0 {
        c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            String strTrim = O1VMGyaW.this.f7133w.f8426c.getText().toString().trim();
            int i6 = !strTrim.isEmpty() ? Integer.parseInt(strTrim) : 0;
            if (i6 <= 0) {
                O1VMGyaW.this.f7134x.setText("积分兑换");
                O1VMGyaW.this.f7135y.setText("登录值兑换");
                O1VMGyaW.this.f7134x.setEnabled(false);
                O1VMGyaW.this.f7135y.setEnabled(false);
                return;
            }
            O1VMGyaW.this.f7134x.setText((O1VMGyaW.A.score * i6) + "积分兑换");
            O1VMGyaW.this.f7135y.setText((O1VMGyaW.A.num * i6) + "登录值兑换");
            a0 a0VarR = MainApplication.f6868r.r();
            O1VMGyaW.this.f7134x.setEnabled(a0VarR.integral.all >= ((double) (O1VMGyaW.A.score * i6)));
            O1VMGyaW.this.f7135y.setEnabled(a0VarR.integral.sign_count >= O1VMGyaW.A.num * i6);
        }
    }

    class d extends t.g {

        class a extends Yclh4J3zF.s {
            a() {
            }

            @Override // com.secret.prettyhezi.Yclh4J3zF.s
            public void b() {
                O1VMGyaW.this.finish();
            }
        }

        d(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void f(String str) {
            super.f(str);
            O1VMGyaW.this.E("请稍后再试", new a(), false);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            g gVar = (g) com.secret.prettyhezi.f.d(str, g.class);
            if (gVar.code != 200) {
                f(gVar.err);
                return;
            }
            g.a aVar = gVar.data;
            O1VMGyaW.A = aVar;
            QbndCR.f7149y = aVar;
            AmpQEoT.A = aVar;
            O1VMGyaW.this.W0();
        }
    }

    class e extends Yclh4J3zF.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f7142a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f7143b;

        class a implements a.g {

            /* JADX INFO: renamed from: com.secret.prettyhezi.Registration.O1VMGyaW$e$a$a, reason: collision with other inner class name */
            class C0093a extends t.g {

                /* JADX INFO: renamed from: com.secret.prettyhezi.Registration.O1VMGyaW$e$a$a$a, reason: collision with other inner class name */
                class C0094a extends Yclh4J3zF.s {
                    C0094a() {
                    }

                    @Override // com.secret.prettyhezi.Yclh4J3zF.s
                    public void b() {
                        O1VMGyaW.this.finish();
                    }
                }

                C0093a(Yclh4J3zF yclh4J3zF) {
                    super(yclh4J3zF);
                }

                @Override // com.secret.prettyhezi.t.g
                public void g(String str) {
                    z zVar = (z) com.secret.prettyhezi.f.d(str, z.class);
                    if (zVar.code != 200) {
                        f(zVar.err);
                        return;
                    }
                    a0 a0VarR = MainApplication.f6868r.r();
                    e eVar = e.this;
                    int i6 = eVar.f7142a;
                    a0.e eVar2 = a0VarR.integral;
                    if (i6 == 1) {
                        eVar2.all -= (double) (eVar.f7143b * O1VMGyaW.A.score);
                    } else {
                        eVar2.sign_count -= eVar.f7143b * O1VMGyaW.A.num;
                    }
                    MainApplication.f6868r.x();
                    ZIgnJ.N.f8280r.j();
                    O1VMGyaW.this.E("兑换成功", new C0094a(), false);
                }
            }

            a() {
            }

            @Override // com.secret.prettyhezi.Device.a.g
            public void a(String str) {
                String str2 = v.f7323a + "user/registration/code/new/json";
                e eVar = e.this;
                com.secret.prettyhezi.j.r(str2, new f(eVar.f7142a, eVar.f7143b), true, new C0093a(O1VMGyaW.this));
            }
        }

        e(int i6, int i7) {
            this.f7142a = i6;
            this.f7143b = i7;
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void b() {
            com.secret.prettyhezi.Device.a.b(O1VMGyaW.this, new a());
        }
    }

    static class f extends v.f {
        public int num;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f7148t;

        public f(int i6, int i7) {
            this.f7148t = i6;
            this.num = i7;
        }
    }

    static class g extends w {
        public a data;

        public static class a implements Serializable {
            public int amount;
            public int cny;
            public int num;
            public int score;
            public int usd;
        }

        g() {
        }
    }

    TextView T0(String str) {
        TextView textViewC = g4.d.c(this, 14, -1, str, 17);
        textViewC.setBackground(g4.h.e(g4.h.b(Color.parseColor("#333333"), 5.0f), g4.h.b(Color.parseColor("#111111"), 5.0f), g4.h.b(Color.parseColor("#888888"), 5.0f)));
        textViewC.setEnabled(false);
        return textViewC;
    }

    void U0(int i6) {
        int i7 = Integer.parseInt(this.f7133w.f8426c.getText().toString().trim());
        StringBuilder sb = new StringBuilder();
        sb.append((i6 == 1 ? this.f7134x : this.f7135y).getText().toString());
        sb.append(i7);
        sb.append("个注册码？");
        C(sb.toString(), new e(i6, i7), true);
    }

    void V0() {
        com.secret.prettyhezi.j.o(v.f7323a + "user/registration/code/info/json", true, new d(this));
    }

    void W0() {
        this.f7130t.setText("因容量限制，注册本系统需要注册码，使用" + A.score + "积分兑换一个注册码，注册码建议公允价值" + A.cny + "元人民币/港币或" + A.usd + "美金/欧元。");
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LinearLayout linearLayoutD0 = D0();
        this.f7128r = linearLayoutD0;
        N(linearLayoutD0, "兑换注册码");
        TextView textViewA = g4.d.a(this, 12.0f, -1);
        this.f7130t = textViewA;
        textViewA.setBackgroundColor(-16777216);
        this.f7130t.setPadding(g4.h.r(12.0f), g4.h.r(6.0f), g4.h.r(12.0f), g4.h.r(6.0f));
        this.f7128r.addView(this.f7130t, new LinearLayout.LayoutParams(-1, -2));
        if (A == null) {
            J0();
            V0();
        } else {
            W0();
        }
        LinearLayout linearLayoutE = e(this.f7128r);
        this.f7129s = linearLayoutE;
        linearLayoutE.setGravity(1);
        int iR = (o().x - g4.h.r(300.0f)) / 2;
        if (iR < g4.h.r(12.0f)) {
            iR = g4.h.r(12.0f);
        }
        this.f7129s.setPadding(iR, g4.h.r(10.0f), iR, g4.h.r(20.0f));
        a0 a0VarR = MainApplication.f6868r.r();
        this.f7131u = g4.d.b(this, 14.0f, -16777216, "当前可用积分: " + g4.h.F(a0VarR.integral.all));
        this.f7132v = g4.d.b(this, 14.0f, -16777216, "当前可用登录值: " + a0VarR.integral.sign_count);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = g4.h.r(12.0f);
        layoutParams.bottomMargin = g4.h.r(20.0f);
        this.f7129s.addView(this.f7131u, layoutParams);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        int iR2 = g4.h.r(12.0f);
        layoutParams2.bottomMargin = iR2;
        layoutParams2.topMargin = iR2;
        com.secret.prettyhezi.controls.d dVar = new com.secret.prettyhezi.controls.d(this, 0);
        this.f7133w = dVar;
        dVar.f8426c.setHint("兑换数量");
        this.f7129s.addView(this.f7133w, new LinearLayout.LayoutParams(-1, g4.h.r(48.0f)));
        com.secret.prettyhezi.controls.j.a(this.f7133w.f8426c, 3, 2);
        this.f7134x = T0("积分兑换");
        this.f7135y = T0("登录值兑换");
        this.f7134x.setOnClickListener(new a());
        this.f7135y.setOnClickListener(new b());
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(g4.h.r(200.0f), g4.h.r(40.0f));
        layoutParams3.topMargin = g4.h.r(20.0f);
        this.f7129s.addView(this.f7134x, layoutParams3);
        new LinearLayout.LayoutParams(g4.h.r(200.0f), g4.h.r(40.0f)).topMargin = g4.h.r(16.0f);
        this.f7133w.f8426c.addTextChangedListener(this.f7136z);
    }
}
