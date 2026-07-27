package com.secret.prettyhezi.share.digital2;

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
import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.Server.w;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.controls.x;
import com.secret.prettyhezi.t;
import java.io.Serializable;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class ED3oPN extends QxCkV {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f9124r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    TextView f9125s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    LinearLayout f9126t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    LinearLayout f9127u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    TextView f9128v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    TextView f9130x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    EditText f9131y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    LinearLayout f9132z;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    EditText f9129w = null;
    boolean A = true;
    long B = 0;
    long C = -1;
    long D = -1;

    class a extends t.g {
        a(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            n nVar = (n) com.secret.prettyhezi.f.d(str, n.class);
            if (nVar.code == 200) {
                ED3oPN eD3oPN = ED3oPN.this;
                n.a aVar = nVar.data;
                eD3oPN.C = aVar.min / 1000000;
                eD3oPN.D = aVar.max / 1000000;
                eD3oPN.f9130x.setText("目前支持每次最少提取" + ED3oPN.this.C + "USDT，最多" + ED3oPN.this.D + "USDT");
                EditText editText = ED3oPN.this.f9129w;
                StringBuilder sb = new StringBuilder();
                sb.append(HttpUrl.FRAGMENT_ENCODE_SET);
                sb.append(ED3oPN.this.D);
                com.secret.prettyhezi.controls.j.a(editText, sb.toString().length(), 2);
            }
        }
    }

    class b extends g4.e {
        b() {
        }

        @Override // g4.e
        public void a(View view) {
            ED3oPN.this.N0(P6r9K87EI.class);
        }
    }

    class c extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ com.secret.prettyhezi.share.digital2.d f9135d;

        c(com.secret.prettyhezi.share.digital2.d dVar) {
            this.f9135d = dVar;
        }

        @Override // g4.e
        public void a(View view) {
            ED3oPN.this.O0(RA6PB.class, this.f9135d.id);
        }
    }

    class d implements com.secret.prettyhezi.e {

        class a extends Yclh4J3zF.s {
            a() {
            }

            @Override // com.secret.prettyhezi.Yclh4J3zF.s
            public void b() {
                ED3oPN eD3oPN = ED3oPN.this;
                long j6 = com.secret.prettyhezi.share.digital2.c.f9200a;
                eD3oPN.B = j6;
                eD3oPN.O0(RA6PB.class, j6);
            }
        }

        d() {
        }

        @Override // com.secret.prettyhezi.e
        public void a(int i6) {
            if (i6 == 200) {
                ED3oPN.this.f9127u.setVisibility(com.secret.prettyhezi.share.digital2.c.f9200a >= 0 ? 8 : 0);
                long j6 = com.secret.prettyhezi.share.digital2.c.f9200a;
                if (j6 >= 0) {
                    boolean z5 = ED3oPN.this.A;
                    ED3oPN.this.c1(com.secret.prettyhezi.share.digital2.c.a(j6).IsBuyScore());
                    ED3oPN eD3oPN = ED3oPN.this;
                    if (eD3oPN.A) {
                        if (com.secret.prettyhezi.share.digital2.c.f9200a != eD3oPN.B) {
                            eD3oPN.E("你有未支付的充值订单，请尽快支付", new a(), false);
                        }
                    } else if (z5) {
                        eD3oPN.E("你有未结束的提取USDT订单，请先等待该订单结束或取消", null, true);
                    }
                }
                ED3oPN.this.d1();
            }
        }
    }

    class e extends g4.e {
        e() {
        }

        @Override // g4.e
        public void a(View view) {
            ED3oPN.this.W0();
        }
    }

    class f extends g4.e {
        f() {
        }

        @Override // g4.e
        public void a(View view) {
            ED3oPN.this.X0();
        }
    }

    class g implements x.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ x f9141a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ EditText f9142b;

        g(x xVar, EditText editText) {
            this.f9141a = xVar;
            this.f9142b = editText;
        }

        @Override // com.secret.prettyhezi.controls.x.c
        public void a(int i6) {
            ED3oPN eD3oPN;
            String str;
            if (i6 == 0) {
                ED3oPN.this.j(this.f9141a);
                return;
            }
            String strTrim = this.f9142b.getText().toString().trim();
            if (strTrim.length() == 0) {
                eD3oPN = ED3oPN.this;
                str = "请输入积分数目";
            } else {
                long j6 = Long.parseLong(strTrim);
                if (j6 >= 1 && j6 <= 1000) {
                    ED3oPN.this.j(this.f9141a);
                    ED3oPN.this.Z0(j6 * 10000);
                    return;
                } else {
                    eD3oPN = ED3oPN.this;
                    str = "请输入1到1000之间的数字";
                }
            }
            eD3oPN.z(str);
        }
    }

    class h implements a.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f9144a;

        class a extends t.g {
            a(Yclh4J3zF yclh4J3zF) {
                super(yclh4J3zF);
            }

            @Override // com.secret.prettyhezi.t.g
            public void g(String str) {
                k kVar = (k) com.secret.prettyhezi.f.d(str, k.class);
                if (kVar.code != 200) {
                    f(kVar.err);
                    return;
                }
                ED3oPN eD3oPN = ED3oPN.this;
                com.secret.prettyhezi.share.digital2.d dVar = kVar.data;
                eD3oPN.B = dVar.id;
                com.secret.prettyhezi.share.digital2.c.f9201b.add(0, dVar);
                ED3oPN.this.f9127u.setVisibility(8);
                ED3oPN.this.O0(RA6PB.class, kVar.data.id);
            }
        }

        h(long j6) {
            this.f9144a = j6;
        }

        @Override // com.secret.prettyhezi.Device.a.g
        public void a(String str) {
            ED3oPN.this.J0();
            com.secret.prettyhezi.j.r(v.f7323a + "shop/score/recharge", new m(this.f9144a), true, new a(ED3oPN.this));
        }
    }

    class i extends Yclh4J3zF.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f9147a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f9148b;

        i(String str, long j6) {
            this.f9147a = str;
            this.f9148b = j6;
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void b() {
            ED3oPN.this.Y0(this.f9147a, this.f9148b);
        }
    }

    class j implements a.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f9150a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f9151b;

        class a extends t.g {
            a(Yclh4J3zF yclh4J3zF) {
                super(yclh4J3zF);
            }

            @Override // com.secret.prettyhezi.t.g
            public void g(String str) {
                k kVar = (k) com.secret.prettyhezi.f.d(str, k.class);
                if (kVar.code == 200) {
                    com.secret.prettyhezi.share.digital2.c.f9201b.add(0, kVar.data);
                    ED3oPN.this.f9127u.setVisibility(8);
                    ED3oPN.this.d1();
                } else if (kVar.err.equals("TronAddressFormat")) {
                    ED3oPN.this.z("请输入正确的TRC20-USDT地址");
                } else {
                    f(kVar.err);
                }
            }
        }

        j(String str, long j6) {
            this.f9150a = str;
            this.f9151b = j6;
        }

        @Override // com.secret.prettyhezi.Device.a.g
        public void a(String str) {
            ED3oPN.this.J0();
            com.secret.prettyhezi.j.r(v.f7323a + "shop/score/withdraw", new l(this.f9150a, this.f9151b), true, new a(ED3oPN.this));
        }
    }

    static class k extends w {
        public com.secret.prettyhezi.share.digital2.d data;

        k() {
        }
    }

    static class l extends com.secret.prettyhezi.Registration.l {
        public String to_addr;
        public long usdt;

        public l(String str, long j6) {
            super("g");
            this.to_addr = str;
            this.usdt = j6 * 1000000;
        }
    }

    static class m implements Serializable {
        public long score;

        public m(long j6) {
            this.score = j6;
        }
    }

    static class n extends w {
        public a data;

        public static class a implements Serializable {
            public long max;
            public long min;
        }

        n() {
        }
    }

    void T0() {
        LinearLayout linearLayout = new LinearLayout(this);
        this.f9127u = linearLayout;
        linearLayout.setOrientation(1);
        this.f9127u.setGravity(1);
        this.f9126t.addView(this.f9127u, new LinearLayout.LayoutParams(-1, -2));
        if (this.A) {
            V0();
        } else {
            U0();
        }
    }

    void U0() {
        this.f9127u.removeAllViews();
        EditText editText = new EditText(this);
        this.f9131y = editText;
        g4.d.d(editText, 14.0f, -16777216);
        this.f9131y.setHintTextColor(Color.parseColor("#666666"));
        this.f9131y.setHint("TRC20-USDT地址");
        this.f9131y.setBackground(g4.h.c(-1, 5.0f, -16777216, 1.0f));
        this.f9131y.setPadding(g4.h.r(6.0f), g4.h.r(6.0f), 0, g4.h.r(6.0f));
        com.secret.prettyhezi.controls.j.a(this.f9131y, 40, 7);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(g4.h.r(320.0f), g4.h.r(40.0f));
        layoutParams.topMargin = g4.h.r(6.0f);
        this.f9127u.addView(this.f9131y, layoutParams);
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(81);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = g4.h.r(10.0f);
        layoutParams2.bottomMargin = g4.h.r(6.0f);
        this.f9127u.addView(linearLayout, layoutParams2);
        linearLayout.addView(g4.d.b(this, 14.0f, Color.parseColor("#333333"), "提现数量:"), new LinearLayout.LayoutParams(-2, -2));
        EditText editText2 = new EditText(this);
        this.f9129w = editText2;
        g4.d.d(editText2, 16.0f, -16777216);
        this.f9129w.setBackground(g4.h.c(-1, 5.0f, -16777216, 1.0f));
        this.f9129w.setPadding(g4.h.r(5.0f), 0, g4.h.r(5.0f), 0);
        this.f9129w.setGravity(17);
        this.f9129w.setInputType(2);
        com.secret.prettyhezi.controls.j.a(this.f9129w, 5, 2);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(g4.h.r(60.0f), g4.h.r(32.0f));
        int iR = g4.h.r(6.0f);
        layoutParams3.rightMargin = iR;
        layoutParams3.leftMargin = iR;
        linearLayout.addView(this.f9129w, layoutParams3);
        linearLayout.addView(g4.d.b(this, 16.0f, -16777216, "USDT"), new LinearLayout.LayoutParams(-2, -2));
        double d6 = MainApplication.f6868r.r().integral.all;
        TextView textViewB = g4.d.b(this, 14.0f, Color.parseColor("#666666"), "当前积分:" + g4.h.F(d6));
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.bottomMargin = g4.h.r(12.0f);
        this.f9127u.addView(textViewB, layoutParams4);
        TextView textViewC = g4.d.c(this, 14, Color.parseColor("#333333"), "目前支持每次最少提取1USDT，最多100000USDT", 17);
        this.f9130x = textViewC;
        this.f9127u.addView(textViewC, new LinearLayout.LayoutParams(-1, -2));
        TextView textViewC2 = g4.d.c(this, 16, -1, "提取TRC20-USDT", 17);
        textViewC2.setBackground(g4.h.d(g4.h.b(Color.parseColor("#333333"), 5.0f), g4.h.b(Color.parseColor("#aaaaaa"), 5.0f)));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(g4.h.r(200.0f), g4.h.r(38.0f));
        layoutParams5.topMargin = g4.h.r(10.0f);
        layoutParams5.bottomMargin = g4.h.r(20.0f);
        this.f9127u.addView(textViewC2, layoutParams5);
        textViewC2.setOnClickListener(new f());
        if (this.C < 0) {
            b1();
        }
    }

    void V0() {
        this.f9127u.removeAllViews();
        TextView textViewC = g4.d.c(this, 16, -1, "TRC20-USDT充值积分", 17);
        this.f9128v = textViewC;
        textViewC.setBackground(g4.h.d(g4.h.b(Color.parseColor("#333333"), 5.0f), g4.h.b(Color.parseColor("#aaaaaa"), 5.0f)));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(g4.h.r(200.0f), g4.h.r(38.0f));
        layoutParams.topMargin = g4.h.r(6.0f);
        layoutParams.bottomMargin = g4.h.r(20.0f);
        this.f9127u.addView(this.f9128v, layoutParams);
        this.f9128v.setOnClickListener(new e());
    }

    void W0() {
        x xVar = new x(this);
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.addView(g4.d.b(this, 18.0f, -16777216, "充值积分数量"), new LinearLayout.LayoutParams(-2, -2));
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-2, -2));
        EditText editText = new EditText(this);
        editText.setText("5");
        editText.setTextColor(-16777216);
        editText.setTextSize(18.0f);
        editText.setBackground(g4.h.c(-1, 5.0f, -16777216, 1.0f));
        editText.setPadding(g4.h.r(5.0f), 0, g4.h.r(5.0f), 0);
        editText.setGravity(16);
        editText.setInputType(2);
        com.secret.prettyhezi.controls.j.a(editText, 4, 2);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(g4.h.r(80.0f), g4.h.r(36.0f));
        int iR = g4.h.r(6.0f);
        layoutParams.rightMargin = iR;
        layoutParams.leftMargin = iR;
        int iR2 = g4.h.r(10.0f);
        layoutParams.bottomMargin = iR2;
        layoutParams.topMargin = iR2;
        linearLayout2.addView(editText, layoutParams);
        linearLayout2.addView(g4.d.b(this, 18.0f, -16777216, "0000积分"), new LinearLayout.LayoutParams(-2, -2));
        linearLayout.addView(g4.d.c(this, 14, Color.parseColor("#333333"), "目前支持每次最少充值1万，最多1000万", 3), new LinearLayout.LayoutParams(-2, -2));
        xVar.e(linearLayout);
        xVar.d(new String[]{t0(R.string.cancel), t0(R.string.ok)}, new g(xVar, editText));
        y(xVar, null, true);
    }

    void X0() {
        String strTrim = this.f9131y.getText().toString().trim();
        if (strTrim.length() < 10) {
            z("请输入正确的TRC20-USDT地址");
            return;
        }
        String strTrim2 = this.f9129w.getText().toString().trim();
        if (strTrim2.isEmpty()) {
            z("请输入正确的USDT数量");
            return;
        }
        if (this.C <= 0) {
            z("请等待页面加载");
            return;
        }
        long j6 = Long.parseLong(strTrim2);
        if (j6 < this.C || j6 > this.D) {
            z("请输入" + this.C + "到" + this.D + "之间的USDT数字");
            return;
        }
        if (100 * j6 * 6 > MainApplication.f6868r.r().integral.all) {
            z("当前积分不够提取所需USDT");
            return;
        }
        C("确认提取 " + j6 + " USDT?", new i(strTrim, j6), false);
    }

    void Y0(String str, long j6) {
        com.secret.prettyhezi.Device.a.h();
        com.secret.prettyhezi.Device.a.b(this, new j(str, j6));
    }

    void Z0(long j6) {
        com.secret.prettyhezi.Device.a.b(this, new h(j6));
    }

    void a1() {
        com.secret.prettyhezi.share.digital2.c.b(this, new d());
    }

    void b1() {
        if (this.C == 0) {
            return;
        }
        com.secret.prettyhezi.j.o(v.f7323a + "shop/score/status", true, new a(this));
    }

    void c1(boolean z5) {
        if (this.A != z5) {
            this.A = z5;
            this.f9125s.setText(z5 ? "TRC20-USDT充值积分" : "提取TRC20-USDT");
            if (z5) {
                V0();
            } else {
                U0();
            }
        }
    }

    void d1() {
        this.f9132z.removeAllViews();
        for (com.secret.prettyhezi.share.digital2.d dVar : com.secret.prettyhezi.share.digital2.c.f9201b) {
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            int iR = g4.h.r(4.0f);
            layoutParams.bottomMargin = iR;
            layoutParams.topMargin = iR;
            if (this.A && dVar.IsBuyScore()) {
                com.secret.prettyhezi.share.digital2.e eVar = new com.secret.prettyhezi.share.digital2.e(this);
                eVar.b(dVar);
                this.f9132z.addView(eVar, layoutParams);
                int i6 = dVar.status;
                if (i6 != 3 && i6 != 2) {
                    eVar.setOnClickListener(new c(dVar));
                }
            } else if (!this.A && !dVar.IsBuyScore()) {
                this.f9132z.addView(new com.secret.prettyhezi.share.digital2.a(this, dVar), layoutParams);
            }
        }
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.A = extras.getLong("id", 0L) == 0;
        }
        LinearLayout linearLayoutD0 = D0();
        this.f9124r = linearLayoutD0;
        this.f9125s = (TextView) O(linearLayoutD0, this.A ? "TRC20-USDT充值积分" : "提取TRC20-USDT", "兑换说明", new b()).findViewById(12);
        LinearLayout linearLayoutE = e(this.f9124r);
        this.f9126t = linearLayoutE;
        linearLayoutE.setGravity(1);
        this.f9126t.setPadding(g4.h.r(12.0f), g4.h.r(10.0f), g4.h.r(12.0f), g4.h.r(20.0f));
        T0();
        LinearLayout linearLayout = new LinearLayout(this);
        this.f9132z = linearLayout;
        linearLayout.setOrientation(1);
        this.f9126t.addView(this.f9132z, new LinearLayout.LayoutParams(-1, -2));
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onResume() {
        super.onResume();
        J0();
        a1();
    }
}
