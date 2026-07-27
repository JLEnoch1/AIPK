package com.secret.prettyhezi.Game;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.Device.a;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Server.a0;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.ZIgnJ;
import com.secret.prettyhezi.share.HYAOV;
import com.secret.prettyhezi.t;
import java.io.Serializable;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class I848yB extends QxCkV {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    com.secret.prettyhezi.controls.d f6333s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    TextView f6334t;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    boolean f6332r = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    long f6335u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    int f6336v = 0;

    class a extends g4.e {
        a() {
        }

        @Override // g4.e
        protected void a(View view) {
            String strTrim = I848yB.this.f6333s.f8426c.getText().toString().trim();
            if (strTrim.length() == 0) {
                return;
            }
            int i6 = Integer.parseInt(strTrim);
            if (i6 <= 0) {
                I848yB.this.z("请填写正确的金币数量");
            } else {
                I848yB.this.U0(i6);
            }
        }
    }

    class b extends g4.e {
        b() {
        }

        @Override // g4.e
        protected void a(View view) {
            I848yB.this.N0(HYAOV.class);
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            I848yB.this.V0();
        }
    }

    class d extends Yclh4J3zF.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f6340a;

        class a implements a.g {
            a() {
            }

            @Override // com.secret.prettyhezi.Device.a.g
            public void a(String str) {
                d dVar = d.this;
                I848yB.this.T0(dVar.f6340a);
            }
        }

        d(int i6) {
            this.f6340a = i6;
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void b() {
            com.secret.prettyhezi.Device.a.h();
            com.secret.prettyhezi.Device.a.b(I848yB.this, new a());
        }
    }

    class e extends t.g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f6343b;

        class a extends Yclh4J3zF.s {
            a() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Yclh4J3zF yclh4J3zF, int i6) {
            super(yclh4J3zF);
            this.f6343b = i6;
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            a0.e eVar;
            double d6;
            com.secret.prettyhezi.Server.z zVar = (com.secret.prettyhezi.Server.z) com.secret.prettyhezi.f.d(str, com.secret.prettyhezi.Server.z.class);
            if (zVar.code != 200) {
                f(zVar.err);
                return;
            }
            if (I848yB.this.f6332r) {
                j.f6687a.integral += this.f6343b;
                eVar = MainApplication.f6868r.r().integral;
                d6 = eVar.all - ((double) this.f6343b);
            } else {
                j.f6687a.integral -= this.f6343b;
                eVar = MainApplication.f6868r.r().integral;
                d6 = eVar.all + ((double) this.f6343b);
            }
            eVar.all = d6;
            MainApplication.f6868r.x();
            ZIgnJ.N.f8280r.j();
            I848yB.this.W0();
            I848yB.this.E("操作成功", new a(), true);
        }
    }

    static class f implements Serializable {
        int integral;
        String passwd = com.secret.prettyhezi.Device.a.a();

        f(int i6) {
            this.integral = i6;
        }
    }

    void T0(int i6) {
        J0();
        StringBuilder sb = new StringBuilder();
        sb.append(j.a());
        sb.append(this.f6332r ? "auth/payenter/json" : "auth/payout/json");
        com.secret.prettyhezi.j.t(sb.toString(), com.secret.prettyhezi.f.e(new f(i6)), j.f6687a.token.token, 3, new e(this, i6));
    }

    void U0(int i6) {
        StringBuilder sb = new StringBuilder();
        sb.append("确定");
        sb.append(i6);
        sb.append(this.f6332r ? "积分" : "金币");
        sb.append("兑换");
        sb.append(i6);
        sb.append(this.f6332r ? "金币" : "积分");
        sb.append("?");
        D(sb.toString(), new String[]{t0(R.string.cancel), "兑换"}, new d(i6), true);
    }

    void V0() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i6 = this.f6336v;
        if (i6 <= 0 || jCurrentTimeMillis - this.f6335u >= 500) {
            this.f6336v = 1;
            this.f6335u = jCurrentTimeMillis;
            return;
        }
        int i7 = i6 + 1;
        this.f6336v = i7;
        this.f6335u = jCurrentTimeMillis;
        if (i7 >= 3) {
            N0(NBlMeA.class);
        }
    }

    void W0() {
        this.f6334t.setText(String.format("当前金币: %d, 当前积分: ", Integer.valueOf(j.f6687a.integral)) + g4.h.F(MainApplication.f6868r.r().integral.all));
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        TextView textViewC;
        View.OnClickListener cVar;
        super.onCreate(bundle);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f6332r = extras.getLong("id") == 0;
        }
        LinearLayout linearLayoutD0 = D0();
        String str = this.f6332r ? "充值金币" : "提现金币";
        N(linearLayoutD0, str);
        linearLayoutD0.setBackgroundColor(-1);
        W(linearLayoutD0, Color.parseColor("#cccccc"), 0.5f, 0, 0);
        LinearLayout linearLayoutE = e(linearLayoutD0);
        linearLayoutE.setGravity(1);
        linearLayoutE.setPadding(0, g4.h.r(20.0f), 0, g4.h.r(20.0f));
        TextView textViewC2 = g4.d.c(this, 14, Color.parseColor("#333333"), HttpUrl.FRAGMENT_ENCODE_SET, 17);
        this.f6334t = textViewC2;
        linearLayoutE.addView(textViewC2, new LinearLayout.LayoutParams(-1, -2));
        W0();
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = g4.h.r(20.0f);
        layoutParams.topMargin = g4.h.r(20.0f);
        linearLayoutE.addView(linearLayout, layoutParams);
        com.secret.prettyhezi.controls.d dVar = new com.secret.prettyhezi.controls.d(this);
        this.f6333s = dVar;
        dVar.f8426c.setHint(str + "数额");
        this.f6333s.f8426c.setInputType(2);
        this.f6333s.setBackground(g4.h.c(-1, 5.0f, -16777216, 1.0f));
        com.secret.prettyhezi.controls.j.a(this.f6333s.f8426c, 8, 2);
        linearLayout.addView(this.f6333s, new LinearLayout.LayoutParams(g4.h.r(200.0f), g4.h.r(48.0f)));
        linearLayoutE.addView(g4.d.b(this, 14.0f, -65536, "*积分与金币1:1兑换*"), new LinearLayout.LayoutParams(-2, -2));
        TextView textViewC3 = g4.d.c(this, 16, -1, str, 17);
        textViewC3.setBackground(g4.h.e(g4.h.b(-16777216, 5.0f), g4.h.b(Color.parseColor("#666666"), 5.0f), g4.h.b(Color.parseColor("#666666"), 5.0f)));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(g4.h.r(160.0f), g4.h.r(38.0f));
        layoutParams2.topMargin = g4.h.r(20.0f);
        linearLayoutE.addView(textViewC3, layoutParams2);
        textViewC3.setOnClickListener(new a());
        if (this.f6332r) {
            textViewC = g4.d.c(this, 12, Color.parseColor("#666666"), "积分不够用？ 去看看积分市场", 17);
            textViewC.setBackground(g4.h.d(g4.h.c(0, 5.0f, Color.parseColor("#cccccc"), 1.0f), g4.h.c(Color.parseColor("#f0f0f0"), 5.0f, Color.parseColor("#cccccc"), 1.0f)));
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(g4.h.r(200.0f), g4.h.r(40.0f));
            layoutParams3.topMargin = g4.h.r(40.0f);
            linearLayoutE.addView(textViewC, layoutParams3);
            cVar = new b();
        } else {
            if (j.f6687a.f6708m != 1) {
                return;
            }
            textViewC = g4.d.c(this, 18, Color.parseColor("#cccccc"), ".", 17);
            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(g4.h.r(50.0f), g4.h.r(40.0f));
            layoutParams4.topMargin = g4.h.r(120.0f);
            linearLayoutE.addView(textViewC, layoutParams4);
            cVar = new c();
        }
        textViewC.setOnClickListener(cVar);
    }
}
