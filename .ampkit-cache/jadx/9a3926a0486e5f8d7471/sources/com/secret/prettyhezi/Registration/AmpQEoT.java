package com.secret.prettyhezi.Registration;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Registration.O1VMGyaW;
import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.controls.x;
import com.secret.prettyhezi.t;

/* JADX INFO: loaded from: classes.dex */
public class AmpQEoT extends QxCkV {
    public static O1VMGyaW.g.a A = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static boolean f7057z = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f7058r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    LinearLayout f7059s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    LinearLayout f7060t;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    LinearLayout f7063w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    TextView f7064x;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    LinearLayout f7061u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    long f7062v = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    int f7065y = 0;

    class a extends t.g {
        a(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            int i6;
            int i7;
            com.secret.prettyhezi.ScoreExchange.c cVar = (com.secret.prettyhezi.ScoreExchange.c) com.secret.prettyhezi.f.d(str, com.secret.prettyhezi.ScoreExchange.c.class);
            if (cVar.code != 200) {
                d(cVar.err);
                return;
            }
            com.secret.prettyhezi.ScoreExchange.b[] bVarArr = cVar.data;
            if (bVarArr == null || bVarArr.length <= 0) {
                i6 = 0;
                i7 = 0;
            } else {
                AmpQEoT.this.f7063w = new LinearLayout(AmpQEoT.this);
                AmpQEoT.this.f7063w.setOrientation(1);
                AmpQEoT ampQEoT = AmpQEoT.this;
                ampQEoT.f7059s.addView(ampQEoT.f7063w, new LinearLayout.LayoutParams(-1, -2));
                i6 = 0;
                i7 = 0;
                int i8 = 0;
                for (com.secret.prettyhezi.ScoreExchange.b bVar : cVar.data) {
                    int i9 = bVar.status;
                    if (i9 == 0) {
                        i6++;
                    } else if (i9 == 1 || i9 == 2) {
                        i7++;
                    } else if (i9 == 4) {
                        i8++;
                    }
                    com.secret.prettyhezi.Registration.a aVar = new com.secret.prettyhezi.Registration.a(AmpQEoT.this, bVar);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, aVar.getItemHeight());
                    int iR = g4.h.r(2.0f);
                    layoutParams.bottomMargin = iR;
                    layoutParams.topMargin = iR;
                    AmpQEoT.this.f7063w.addView(aVar, layoutParams);
                }
                if (i6 + i7 + i8 > 0) {
                    com.secret.prettyhezi.i.f8614j.g(3);
                }
            }
            int i10 = i6 + i7;
            if (i10 < MainApplication.f6868r.k().sys.msorct) {
                AmpQEoT.this.V0();
                return;
            }
            AmpQEoT.this.f7059s.addView(g4.d.c(AmpQEoT.this, 16, -65536, "您有" + i10 + "个订单进行中，请先等待它们成交或取消订单", 17), 0, new LinearLayout.LayoutParams(-1, g4.h.r(80.0f)));
        }
    }

    class b extends g4.e {
        b() {
        }

        @Override // g4.e
        public void a(View view) {
            int i6 = MainApplication.f6868r.k().sys.msoarct;
            AmpQEoT ampQEoT = AmpQEoT.this;
            if (ampQEoT.f7065y < i6) {
                ampQEoT.X0();
            } else {
                ampQEoT.E("当前挂单量已达最大值，请稍后再试", null, false);
            }
        }
    }

    class c extends Yclh4J3zF.s {
        c() {
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void b() {
            AmpQEoT.this.N0(QbndCR.class);
        }
    }

    class d extends t.g {
        d(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            com.secret.prettyhezi.Server.o oVarC = com.secret.prettyhezi.f.c(str, com.secret.prettyhezi.ScoreExchange.b.class);
            if (oVarC.code != 200) {
                d(oVarC.err);
                return;
            }
            com.secret.prettyhezi.Server.n[] nVarArr = oVarC.data.items;
            if (nVarArr == null || nVarArr.length <= 0) {
                AmpQEoT ampQEoT = AmpQEoT.this;
                ampQEoT.f7065y = 0;
                TextView textViewC = g4.d.c(ampQEoT, 16, -16777216, "当前无卖单", 1);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                layoutParams.topMargin = g4.h.r(20.0f);
                layoutParams.bottomMargin = g4.h.r(20.0f);
                AmpQEoT.this.f7060t.addView(textViewC, layoutParams);
                return;
            }
            int i6 = MainApplication.f6868r.k().sys.msoarct;
            AmpQEoT.this.f7065y = oVarC.data.total;
            TextView textViewC2 = g4.d.c(AmpQEoT.this, 14, -65536, "*当总挂单量少于" + i6 + "个才能挂单成功*", 1);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams2.topMargin = g4.h.r(10.0f);
            layoutParams2.bottomMargin = g4.h.r(20.0f);
            layoutParams2.leftMargin = g4.h.r(12.0f);
            AmpQEoT.this.f7060t.addView(textViewC2, layoutParams2);
            for (com.secret.prettyhezi.Server.n nVar : oVarC.data.items) {
                LinearLayout linearLayoutP = com.secret.prettyhezi.Registration.a.p(AmpQEoT.this, (com.secret.prettyhezi.ScoreExchange.b) nVar);
                linearLayoutP.setPadding(g4.h.r(6.0f), g4.h.r(2.0f), g4.h.r(6.0f), g4.h.r(2.0f));
                linearLayoutP.setBackground(g4.h.b(-1, 5.0f));
                LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
                int iR = g4.h.r(2.0f);
                layoutParams3.bottomMargin = iR;
                layoutParams3.topMargin = iR;
                int iR2 = g4.h.r(12.0f);
                layoutParams3.rightMargin = iR2;
                layoutParams3.leftMargin = iR2;
                AmpQEoT.this.f7060t.addView(linearLayoutP, layoutParams3);
            }
        }
    }

    class e extends t.g {

        class a extends Yclh4J3zF.s {
            a() {
            }

            @Override // com.secret.prettyhezi.Yclh4J3zF.s
            public void b() {
                AmpQEoT.this.finish();
            }
        }

        e(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void f(String str) {
            super.f(str);
            AmpQEoT.this.E("请稍后再试", new a(), false);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            O1VMGyaW.g gVar = (O1VMGyaW.g) com.secret.prettyhezi.f.d(str, O1VMGyaW.g.class);
            if (gVar.code != 200) {
                f(gVar.err);
                return;
            }
            O1VMGyaW.g.a aVar = gVar.data;
            AmpQEoT.A = aVar;
            O1VMGyaW.A = aVar;
            QbndCR.f7149y = aVar;
        }
    }

    public void T0() {
        if (!M0() && System.currentTimeMillis() - this.f7062v >= 1000) {
            this.f7062v = System.currentTimeMillis();
            U0();
            this.f7059s.removeAllViews();
            this.f7061u = null;
            J0();
            com.secret.prettyhezi.j.r(v.f7323a + "registration/seller/json", new g("a"), true, new a(this));
        }
    }

    void U0() {
        this.f7060t.removeAllViews();
        J0();
        com.secret.prettyhezi.j.o(v.f7323a + "registration/json", true, new d(this));
    }

    void V0() {
        LinearLayout linearLayout = this.f7061u;
        if (linearLayout != null && linearLayout.getParent() != null) {
            this.f7059s.removeView(this.f7061u);
            this.f7061u = null;
        }
        LinearLayout linearLayout2 = new LinearLayout(this);
        this.f7061u = linearLayout2;
        linearLayout2.setOrientation(1);
        this.f7061u.setGravity(1);
        this.f7061u.setPadding(0, g4.h.r(20.0f), 0, g4.h.r(30.0f));
        this.f7059s.addView(this.f7061u, 0, new LinearLayout.LayoutParams(-1, -2));
        TextView textViewC = g4.d.c(this, 18, -1, "新建卖单", 17);
        this.f7064x = textViewC;
        textViewC.setOnClickListener(new b());
        this.f7064x.setBackground(g4.h.d(g4.h.b(Color.parseColor("#333333"), 5.0f), g4.h.b(Color.parseColor("#aaaaaa"), 5.0f)));
        this.f7061u.addView(this.f7064x, new LinearLayout.LayoutParams(g4.h.r(100.0f), g4.h.r(40.0f)));
    }

    void W0() {
        if (A != null) {
            return;
        }
        com.secret.prettyhezi.j.o(v.f7323a + "user/registration/code/info/json", true, new e(this));
    }

    void X0() {
        int i6;
        O1VMGyaW.g.a aVar = A;
        if (aVar != null) {
            i6 = aVar.amount;
            int i7 = aVar.num;
        } else {
            i6 = 1500;
        }
        x xVarH = H("出售注册码须知", "1. 本系统全自动运行，所有行为均为用户或者用户之间的行为。\n2. 所以请一定严格按照规则操作，一旦违规系统的惩罚至少是封权限。\n3. 虽然有仲裁机制，但是尽量不要走到仲裁这一步，因为我是不定期上线仲裁的。\n4. 确保账户有足够的积分(" + i6 + "积分)。\n5. 确保设置正确的收款方式。\n6. 为保证能够及时处理卖单，出售队列有长度限制，请多刷新创建卖单。\n7. 买家付款后，卖家须及时确认，超时不确认直接判定卖家违规，封禁卖家权限并不退回积分等。\n8. 为账户安全，账户只能在已绑定的设备上出售注册码。\n9. 通过本渠道出售的注册码，卖家和买家之间不建立邀请关系。", t0(R.string.IKnow), new c(), true, 3);
        xVarH.f8604f.setTextSize(13.0f);
        xVarH.f8604f.setGravity(3);
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LinearLayout linearLayoutD0 = D0();
        this.f7058r = linearLayoutD0;
        N(linearLayoutD0, "卖注册码");
        LinearLayout linearLayoutE = e(this.f7058r);
        LinearLayout linearLayout = new LinearLayout(this);
        this.f7059s = linearLayout;
        linearLayout.setOrientation(1);
        linearLayoutE.addView(this.f7059s, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout2 = new LinearLayout(this);
        this.f7060t = linearLayout2;
        linearLayout2.setOrientation(1);
        linearLayoutE.addView(this.f7060t, new LinearLayout.LayoutParams(-1, -2));
        W0();
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onResume() {
        super.onResume();
        T0();
    }
}
