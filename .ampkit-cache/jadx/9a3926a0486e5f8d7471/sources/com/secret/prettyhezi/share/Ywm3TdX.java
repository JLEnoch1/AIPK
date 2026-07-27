package com.secret.prettyhezi.share;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.Device.a;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Server.a0;
import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.Server.z;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.ZIgnJ;
import com.secret.prettyhezi.t;

/* JADX INFO: loaded from: classes.dex */
public class Ywm3TdX extends QxCkV {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f9017r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    LinearLayout f9018s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    TextView f9019t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    TextView f9020u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    EditText f9021v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    TextView f9022w;

    class a extends g4.e {

        /* JADX INFO: renamed from: com.secret.prettyhezi.share.Ywm3TdX$a$a, reason: collision with other inner class name */
        class C0137a extends Yclh4J3zF.s {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f9024a;

            /* JADX INFO: renamed from: com.secret.prettyhezi.share.Ywm3TdX$a$a$a, reason: collision with other inner class name */
            class C0138a implements a.g {
                C0138a() {
                }

                @Override // com.secret.prettyhezi.Device.a.g
                public void a(String str) {
                    C0137a c0137a = C0137a.this;
                    Ywm3TdX.this.T0(c0137a.f9024a);
                }
            }

            C0137a(int i6) {
                this.f9024a = i6;
            }

            @Override // com.secret.prettyhezi.Yclh4J3zF.s
            public void b() {
                com.secret.prettyhezi.Device.a.b(Ywm3TdX.this, new C0138a());
            }
        }

        a() {
        }

        @Override // g4.e
        public void a(View view) {
            Ywm3TdX ywm3TdX;
            String str;
            String strTrim = Ywm3TdX.this.f9021v.getText().toString().trim();
            if (strTrim.isEmpty()) {
                return;
            }
            int i6 = Integer.parseInt(strTrim);
            if (i6 > Ywm3TdX.this.U0()) {
                ywm3TdX = Ywm3TdX.this;
                str = "最多可以兑换" + Ywm3TdX.this.U0() + "积分";
            } else if (i6 % 100 == 0 && i6 > 0) {
                Ywm3TdX.this.C(String.format("确定花费%d贡献值和%d分享值兑换%d积分？", Integer.valueOf(i6), Integer.valueOf(i6 / 100), Integer.valueOf(i6)), new C0137a(i6), true);
                return;
            } else {
                ywm3TdX = Ywm3TdX.this;
                str = "只能兑换100的整数倍积分";
            }
            ywm3TdX.E(str, null, true);
        }
    }

    class b extends t.g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f9027b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Yclh4J3zF yclh4J3zF, int i6) {
            super(yclh4J3zF);
            this.f9027b = i6;
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            z zVar = (z) com.secret.prettyhezi.f.d(str, z.class);
            if (zVar.code != 200) {
                f(zVar.err);
                return;
            }
            a0.e eVar = MainApplication.f6868r.r().integral;
            double d6 = eVar.all;
            int i6 = this.f9027b;
            eVar.all = d6 + ((double) i6);
            eVar.contribution -= (double) i6;
            eVar.invite -= (double) (i6 / 100);
            MainApplication.f6868r.x();
            ZIgnJ.N.f8280r.j();
            Ywm3TdX.this.G(" 你已成功兑换了" + this.f9027b + "积分。", null, Ywm3TdX.this.t0(R.string.IKnow), null, true);
            Ywm3TdX.this.V0();
        }
    }

    static class c extends v.f {
        public int contribution;
        public int invite;

        c(int i6) {
            this.contribution = i6;
            this.invite = i6 / 100;
        }
    }

    void T0(int i6) {
        com.secret.prettyhezi.j.s(v.f7323a + "user/integral/value/json", com.secret.prettyhezi.f.e(new c(i6)), true, new b(this, i6));
    }

    int U0() {
        a0.e eVar = MainApplication.f6868r.r().integral;
        return Math.min(((int) eVar.contribution) / 100, (int) eVar.invite) * 100;
    }

    void V0() {
        a0.e eVar = MainApplication.f6868r.r().integral;
        this.f9019t.setText("贡献值：" + g4.h.F(eVar.contribution));
        this.f9020u.setText("\t\t分享值：" + g4.h.F(eVar.invite));
        this.f9022w.setText("最多可以兑换" + U0() + "积分");
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LinearLayout linearLayoutC0 = C0(3, 4);
        this.f9017r = linearLayoutC0;
        linearLayoutC0.setGravity(1);
        N(this.f9017r, "兑换积分");
        LinearLayout linearLayoutE = e(this.f9017r);
        this.f9018s = linearLayoutE;
        linearLayoutE.setPadding(g4.h.r(12.0f), g4.h.r(6.0f), g4.h.r(12.0f), g4.h.r(12.0f));
        LinearLayout linearLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = g4.h.r(12.0f);
        this.f9018s.addView(linearLayout, layoutParams);
        this.f9019t = g4.d.c(this, 16, -16777216, "贡献值：", 17);
        this.f9020u = g4.d.c(this, 16, -16777216, "分享值：", 17);
        linearLayout.addView(this.f9019t, new LinearLayout.LayoutParams(-2, -2));
        linearLayout.addView(this.f9020u, new LinearLayout.LayoutParams(-2, -2));
        LinearLayout linearLayout2 = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = g4.h.r(6.0f);
        this.f9018s.addView(linearLayout2, layoutParams2);
        linearLayout2.setGravity(16);
        linearLayout2.addView(g4.d.b(this, 15.0f, -16777216, "兑换积分(100的整数倍): "), new LinearLayout.LayoutParams(-2, -2));
        EditText editText = new EditText(this);
        this.f9021v = editText;
        editText.setBackground(g4.h.c(-1, 5.0f, -16777216, 1.0f));
        this.f9021v.setPadding(g4.h.r(5.0f), 0, g4.h.r(5.0f), 0);
        this.f9021v.setGravity(16);
        this.f9021v.setInputType(2);
        this.f9021v.setTextColor(-16777216);
        this.f9021v.setTextSize(15.0f);
        linearLayout2.addView(this.f9021v, new LinearLayout.LayoutParams(g4.h.r(75.0f), g4.h.r(32.0f)));
        TextView textViewC = g4.d.c(this, 15, -1, "兑换", 17);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(g4.h.r(60.0f), g4.h.r(34.0f));
        layoutParams3.leftMargin = g4.h.r(10.0f);
        textViewC.setBackground(g4.h.e(g4.h.b(Color.parseColor("#333333"), 5.0f), g4.h.b(Color.parseColor("#aaaaaa"), 5.0f), g4.h.b(Color.parseColor("#aaaaaa"), 5.0f)));
        linearLayout2.addView(textViewC, layoutParams3);
        textViewC.setOnClickListener(new a());
        this.f9022w = g4.d.b(this, 14.0f, Color.parseColor("#333333"), "最多可以兑换100积分");
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams4.bottomMargin = g4.h.r(16.0f);
        this.f9018s.addView(this.f9022w, layoutParams4);
        V0();
        this.f9018s.addView(g4.d.b(this, 16.0f, -65536, "100贡献值 + 1分享值 兑换100积分"), new LinearLayout.LayoutParams(-2, g4.h.r(36.0f)));
        this.f9018s.addView(g4.d.b(this, 16.0f, -65536, "举例：用户兑换一月精华权限消耗600积分，你可以获得180积分分成 + 180贡献值 + 1分享值"), new LinearLayout.LayoutParams(-1, g4.h.r(46.0f)));
    }
}
