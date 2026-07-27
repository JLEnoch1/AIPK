package com.secret.prettyhezi.Registration;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.Registration.Digital.MADeAYL;
import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.Server.w;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.t;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class LbOH8SUL extends QxCkV {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f7121r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    LinearLayout f7122s;

    class a extends g4.e {
        a() {
        }

        @Override // g4.e
        public void a(View view) {
            LbOH8SUL.this.V0();
        }
    }

    class b extends g4.e {
        b() {
        }

        @Override // g4.e
        public void a(View view) {
            LbOH8SUL.this.N0(XLP4p1wpM.class);
        }
    }

    class c extends t.g {
        c(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            g gVar = (g) com.secret.prettyhezi.f.d(str, g.class);
            if (gVar.code != 200) {
                d(gVar.err);
            } else if (gVar.data.status > 0) {
                LbOH8SUL.this.finish();
                LbOH8SUL.this.N0(gVar.data.status == 1 ? XLP4p1wpM.class : MADeAYL.class);
            }
        }
    }

    class d extends Yclh4J3zF.s {
        d() {
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void b() {
            LbOH8SUL.this.U0();
        }
    }

    class e extends t.g {
        e(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            f fVar = (f) com.secret.prettyhezi.f.d(str, f.class);
            if (fVar.code != 200) {
                com.secret.prettyhezi.Registration.f.a();
                d(fVar.err);
            } else {
                com.secret.prettyhezi.Registration.Digital.b.f7115b.add(fVar.data);
                com.secret.prettyhezi.Registration.Digital.b.f7114a = fVar.data.id;
                LbOH8SUL.this.finish();
                LbOH8SUL.this.N0(MADeAYL.class);
            }
        }
    }

    public static class f extends w {
        public com.secret.prettyhezi.Registration.Digital.c data;
    }

    public static class g extends w {
        public a data;

        public static class a implements Serializable {
            public int status;
        }
    }

    static class h implements Serializable {
        h() {
        }
    }

    public void T0() {
        J0();
        com.secret.prettyhezi.j.o(v.f7323a + "shop/reg/status", true, new c(this));
    }

    void U0() {
        J0();
        com.secret.prettyhezi.j.r(v.f7323a + "shop/reg/new", new h(), true, new e(this));
    }

    public void V0() {
        C("确定有可用的TRC20-USDT币?", new d(), false);
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LinearLayout linearLayoutD0 = D0();
        this.f7121r = linearLayoutD0;
        linearLayoutD0.setBackgroundColor(-1);
        this.f7121r.setGravity(5);
        N(this.f7121r, "购买注册码");
        W(this.f7121r, Color.parseColor("#cccccc"), 0.5f, 0, 0);
        LinearLayout linearLayoutE = e(this.f7121r);
        this.f7122s = linearLayoutE;
        linearLayoutE.setGravity(1);
        TextView textViewC = g4.d.c(this, 15, -1, "USDT购买系统注册码", 17);
        textViewC.setBackground(g4.h.d(g4.h.b(Color.parseColor("#333333"), 5.0f), g4.h.b(Color.parseColor("#aaaaaa"), 5.0f)));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(g4.h.r(180.0f), g4.h.r(38.0f));
        layoutParams.topMargin = g4.h.r(30.0f);
        this.f7122s.addView(textViewC, layoutParams);
        TextView textViewC2 = g4.d.c(this, 12, -65536, "若持有USDT数字货币，直接从系统购买注册码，快捷可靠", 1);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        int iR = g4.h.r(12.0f);
        layoutParams2.rightMargin = iR;
        layoutParams2.leftMargin = iR;
        layoutParams2.topMargin = g4.h.r(10.0f);
        this.f7122s.addView(textViewC2, layoutParams2);
        textViewC.setOnClickListener(new a());
        TextView textViewC3 = g4.d.c(this, 15, -1, "注册码市场购买", 17);
        textViewC3.setBackground(g4.h.d(g4.h.b(Color.parseColor("#333333"), 5.0f), g4.h.b(Color.parseColor("#aaaaaa"), 5.0f)));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(g4.h.r(180.0f), g4.h.r(38.0f));
        layoutParams3.topMargin = g4.h.r(80.0f);
        this.f7122s.addView(textViewC3, layoutParams3);
        TextView textViewC4 = g4.d.c(this, 12, -16777216, "从其他卖家购买，可以根据卖家支付方式选择", 1);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        int iR2 = g4.h.r(12.0f);
        layoutParams4.rightMargin = iR2;
        layoutParams4.leftMargin = iR2;
        layoutParams4.topMargin = g4.h.r(10.0f);
        this.f7122s.addView(textViewC4, layoutParams4);
        textViewC3.setOnClickListener(new b());
        T0();
    }
}
