package com.secret.prettyhezi.share;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Registration.AmpQEoT;
import com.secret.prettyhezi.Registration.B8mgA;
import com.secret.prettyhezi.ScoreExchange.DmPULkH;
import com.secret.prettyhezi.ScoreExchange.XWO8XRKV;
import com.secret.prettyhezi.Server.a0;
import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.User.NbNhY;
import com.secret.prettyhezi.User.Ticket.O3FiaPAJ;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.ZIgnJ;
import com.secret.prettyhezi.controls.x;
import com.secret.prettyhezi.share.c;
import com.secret.prettyhezi.share.digital2.ED3oPN;
import com.secret.prettyhezi.t;

/* JADX INFO: loaded from: classes.dex */
public class HYAOV extends QxCkV {
    TextView G;
    TextView H;
    TextView I;
    TextView K;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f8975r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    LinearLayout f8976s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    LinearLayout f8978u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    TextView f8979v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    TextView f8980w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    TextView f8981x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    TextView f8982y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    TextView f8983z;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    int f8977t = Color.parseColor("#333333");
    TextView A = null;
    int B = 0;
    LinearLayout C = null;
    TextView D = null;
    TextView E = null;
    TextView F = null;
    TextView J = null;
    LinearLayout L = null;

    class a extends t.g {
        a(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            com.secret.prettyhezi.share.c cVar = (com.secret.prettyhezi.share.c) com.secret.prettyhezi.f.d(str, com.secret.prettyhezi.share.c.class);
            if (cVar.code == 200) {
                HYAOV.this.e1(cVar.data);
            } else {
                f(cVar.err);
            }
        }
    }

    class b extends g4.e {
        b() {
        }

        @Override // g4.e
        public void a(View view) {
            HYAOV.this.O0(FDl9tX.class, 1L);
        }
    }

    class c extends g4.e {
        c() {
        }

        @Override // g4.e
        public void a(View view) {
            HYAOV.this.O0(FDl9tX.class, 2L);
        }
    }

    class d extends g4.e {
        d() {
        }

        @Override // g4.e
        public void a(View view) {
            HYAOV.this.N0(O3FiaPAJ.class);
        }
    }

    class e extends g4.e {
        e() {
        }

        @Override // g4.e
        public void a(View view) {
            HYAOV.this.N0(NbNhY.class);
        }
    }

    class f extends g4.e {
        f() {
        }

        @Override // g4.e
        public void a(View view) {
            HYAOV.this.N0(DmPULkH.class);
        }
    }

    class g extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ double f8990d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f8991e;

        class a extends Yclh4J3zF.s {
            a() {
            }
        }

        g(double d6, int i6) {
            this.f8990d = d6;
            this.f8991e = i6;
        }

        @Override // g4.e
        public void a(View view) {
            if (this.f8990d >= this.f8991e || MainApplication.f6868r.r().integral.freeze != 0.0d) {
                HYAOV.this.N0(XWO8XRKV.class);
                return;
            }
            String str = "积分低于" + this.f8991e + "不能出售积分";
            if (MainApplication.f6868r.r().upload) {
                str = "上传者" + str;
            }
            HYAOV.this.E(str, new a(), true);
        }
    }

    class h extends g4.e {
        h() {
        }

        @Override // g4.e
        public void a(View view) {
            HYAOV.this.N0(STt3KWO9I.class);
        }
    }

    class i implements x.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Yclh4J3zF f8995a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ x f8996b;

        i(Yclh4J3zF yclh4J3zF, x xVar) {
            this.f8995a = yclh4J3zF;
            this.f8996b = xVar;
        }

        @Override // com.secret.prettyhezi.controls.x.c
        public void a(int i6) {
            if (this.f8995a.j(this.f8996b) && i6 == 1) {
                this.f8995a.startActivity(new Intent(this.f8995a, (Class<?>) HYAOV.class));
            }
        }
    }

    class j extends g4.e {
        j() {
        }

        @Override // g4.e
        public void a(View view) {
            HYAOV hyaov = HYAOV.this;
            hyaov.G("获得积分分成同时获得等量推广贡献值", null, hyaov.t0(R.string.IKnow), null, true);
        }
    }

    class k extends g4.e {
        k() {
        }

        @Override // g4.e
        public void a(View view) {
            HYAOV hyaov = HYAOV.this;
            hyaov.G("邀请一个新用户获得一个分享值", null, hyaov.t0(R.string.IKnow), null, true);
        }
    }

    class l extends g4.e {
        l() {
        }

        @Override // g4.e
        public void a(View view) {
            HYAOV.this.N0(Ywm3TdX.class);
        }
    }

    class m extends g4.e {
        m() {
        }

        @Override // g4.e
        public void a(View view) {
            HYAOV.this.N0(B8mgA.class);
        }
    }

    class n extends g4.e {
        n() {
        }

        @Override // g4.e
        public void a(View view) {
            HYAOV.this.N0(AmpQEoT.class);
        }
    }

    class o extends g4.e {
        o() {
        }

        @Override // g4.e
        public void a(View view) {
            HYAOV.this.N0(O3FiaPAJ.class);
        }
    }

    class p extends g4.e {
        p() {
        }

        @Override // g4.e
        public void a(View view) {
            HYAOV.this.N0(ED3oPN.class);
        }
    }

    class q extends g4.e {
        q() {
        }

        @Override // g4.e
        public void a(View view) {
            HYAOV.this.O0(ED3oPN.class, 1L);
        }
    }

    public static void T0(int i6) {
        Yclh4J3zF yclh4J3zFJ = g4.h.j();
        if (yclh4J3zFJ == null) {
            return;
        }
        U0(yclh4J3zFJ.t0(i6));
    }

    public static void U0(String str) {
        Yclh4J3zF yclh4J3zFJ = g4.h.j();
        if (yclh4J3zFJ == null) {
            return;
        }
        x xVar = new x(yclh4J3zFJ);
        xVar.f(str);
        xVar.d(new String[]{yclh4J3zFJ.t0(R.string.cancel), yclh4J3zFJ.t0(R.string.RedeemNow)}, new i(yclh4J3zFJ, xVar));
        yclh4J3zFJ.y(xVar, null, true);
    }

    public void V0() {
        TextView textView;
        String str;
        if (MainApplication.f6868r.k().sys.proxy) {
            com.secret.prettyhezi.User.a aVar = MainApplication.f6868r.f6885n;
            if (aVar == null) {
                this.J.setText("资源加速权限(视频&图片)：无");
                textView = this.K;
                str = "兑换";
            } else {
                this.J.setText("资源加速权限(视频&图片)：" + aVar.GetExpire());
                if (MainApplication.f6868r.B()) {
                    textView = this.K;
                    str = "开启";
                } else {
                    textView = this.K;
                    str = "切换";
                }
            }
            textView.setText(str);
        }
    }

    TextView W0(LinearLayout linearLayout, String str, boolean z5) {
        TextView textViewC = g4.d.c(this, 16, -1, str, 17);
        textViewC.setBackground(g4.h.d(g4.h.b(Color.parseColor(z5 ? "#333333" : "#888888"), 5.0f), g4.h.b(Color.parseColor("#aaaaaa"), 5.0f)));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(g4.h.r(60.0f), g4.h.r(38.0f));
        int iR = g4.h.r(15.0f);
        layoutParams.rightMargin = iR;
        layoutParams.leftMargin = iR;
        linearLayout.addView(textViewC, layoutParams);
        return textViewC;
    }

    void X0() {
        this.L.removeAllViews();
        if (MainApplication.f6868r.d()) {
            a0 a0VarR = MainApplication.f6868r.r();
            a0.e eVar = a0VarR.integral;
            com.secret.prettyhezi.Server.g gVarK = MainApplication.f6868r.k();
            double d6 = eVar.all;
            int i6 = a0VarR.upload ? gVarK.sys.upload_min_score : gVarK.sys.min_score;
            TextView textViewW0 = W0(this.L, "购买", true);
            TextView textViewW02 = W0(this.L, "出售", d6 >= ((double) i6) || eVar.freeze > 0.0d);
            textViewW0.setOnClickListener(new f());
            textViewW02.setOnClickListener(new g(d6, i6));
        }
        W0(this.L, "详情", true).setOnClickListener(new h());
    }

    LinearLayout Y0() {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        int iR = g4.h.r(6.0f);
        layoutParams.bottomMargin = iR;
        layoutParams.topMargin = iR;
        this.f8976s.addView(linearLayout, layoutParams);
        linearLayout.setBackground(g4.h.c(-1, 5.0f, -16777216, 1.0f));
        linearLayout.setPadding(g4.h.r(6.0f), g4.h.r(6.0f), g4.h.r(6.0f), g4.h.r(6.0f));
        return linearLayout;
    }

    void Z0() {
        TextView textViewB = g4.d.b(this, 16.0f, this.f8977t, "我的权限：");
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = g4.h.r(12.0f);
        layoutParams.bottomMargin = g4.h.r(2.0f);
        this.f8976s.addView(textViewB, layoutParams);
        LinearLayout linearLayoutB1 = b1("兑换");
        this.D = (TextView) linearLayoutB1.getChildAt(0);
        TextView textView = (TextView) linearLayoutB1.getChildAt(1);
        this.G = textView;
        textView.setOnClickListener(new b());
        this.G.setVisibility(8);
        LinearLayout linearLayoutB12 = b1("兑换");
        this.E = (TextView) linearLayoutB12.getChildAt(0);
        TextView textView2 = (TextView) linearLayoutB12.getChildAt(1);
        this.H = textView2;
        textView2.setOnClickListener(new c());
        this.H.setVisibility(8);
        LinearLayout linearLayoutB13 = b1("兑换");
        this.F = (TextView) linearLayoutB13.getChildAt(0);
        TextView textView3 = (TextView) linearLayoutB13.getChildAt(1);
        this.I = textView3;
        textView3.setOnClickListener(new d());
        if (MainApplication.f6868r.k().sys.proxy) {
            LinearLayout linearLayoutB14 = b1("兑换");
            this.J = (TextView) linearLayoutB14.getChildAt(0);
            TextView textView4 = (TextView) linearLayoutB14.getChildAt(1);
            this.K = textView4;
            textView4.setOnClickListener(new e());
            NbNhY.T0(this);
        }
    }

    void a1() {
        this.C.removeAllViews();
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        this.C.addView(linearLayout, new LinearLayout.LayoutParams(-2, -2));
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(1);
        this.C.addView(linearLayout2, new LinearLayout.LayoutParams(-2, -2));
        a0.e eVar = MainApplication.f6868r.r().integral;
        linearLayout.addView(g4.d.b(this, 16.0f, this.f8977t, "账户积分：" + g4.h.F(eVar.all + eVar.freeze)), new LinearLayout.LayoutParams(-2, -2));
        linearLayout2.addView(g4.d.b(this, 16.0f, 0, g4.h.F(eVar.all)), new LinearLayout.LayoutParams(-2, -2, -2.0f));
        if (eVar.freeze > 0.0d) {
            linearLayout.addView(g4.d.b(this, 16.0f, this.f8977t, "可用积分：" + g4.h.F(eVar.all)), new LinearLayout.LayoutParams(-2, -2));
            TextView textViewB = g4.d.b(this, 16.0f, this.f8977t, "冻结积分：" + g4.h.F(eVar.freeze));
            textViewB.setSingleLine();
            linearLayout2.addView(textViewB, new LinearLayout.LayoutParams(-2, -2));
        }
        linearLayout.addView(g4.d.b(this, 16.0f, this.f8977t, "自上次登录以来增加的积分："), new LinearLayout.LayoutParams(-2, -2));
        double d6 = eVar.last;
        StringBuilder sb = new StringBuilder();
        sb.append(d6 < 0.0d ? "-" : k5.d.ANY_NON_NULL_MARKER);
        sb.append(g4.h.F(Math.abs(d6)));
        linearLayout2.addView(g4.d.b(this, 16.0f, this.f8977t, sb.toString()), new LinearLayout.LayoutParams(-2, -2, -2.0f));
    }

    LinearLayout b1(String str) {
        LinearLayout linearLayoutY0 = Y0();
        linearLayoutY0.setOrientation(0);
        linearLayoutY0.addView(g4.d.b(this, 15.0f, -16777216, "一日全站超级浏览权限卡："), new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayoutY0.addView(c1(str), new LinearLayout.LayoutParams(g4.h.r(60.0f), g4.h.r(38.0f)));
        return linearLayoutY0;
    }

    TextView c1(String str) {
        TextView textViewC = g4.d.c(this, 15, -1, str, 17);
        textViewC.setBackground(g4.h.e(g4.h.b(Color.parseColor("#333333"), 5.0f), g4.h.b(Color.parseColor("#aaaaaa"), 5.0f), g4.h.b(Color.parseColor("#aaaaaa"), 5.0f)));
        return textViewC;
    }

    String d1(long j6) {
        if (j6 == 0) {
            return "无";
        }
        String strU = g4.h.u(j6);
        return strU.compareTo("2030") > 0 ? "永久" : strU;
    }

    void e1(c.a aVar) {
        a0 a0VarR = MainApplication.f6868r.r();
        a0VarR.integral = aVar.integral;
        a0VarR.expire = aVar.expire;
        MainApplication.f6868r.x();
        a1();
        this.f8979v.setText("推广贡献值：" + g4.h.F(a0VarR.integral.contribution));
        this.f8980w.setText("分享值：" + g4.h.F(a0VarR.integral.invite));
        ZIgnJ.N.f8280r.j();
        X0();
        this.B = aVar.cards;
        this.f8981x.setText("一日全站超级浏览权限卡：" + aVar.cards);
        this.f8982y.setEnabled(aVar.cards > 0);
        this.D.setText("热门内容权限：" + d1(a0VarR.expire.f7295p1));
        this.E.setText("精华上传内容权限：" + d1(a0VarR.expire.f7296p2));
        this.F.setText("全站超级浏览权限：" + d1(a0VarR.expire.f7297p3));
        this.G.setVisibility(d1(a0VarR.expire.f7295p1).equals("永久") ? 8 : 0);
        this.H.setVisibility(d1(a0VarR.expire.f7296p2).equals("永久") ? 8 : 0);
        if (MainApplication.f6868r.k().sys.proxy) {
            V0();
        }
    }

    void f1() {
        MainApplication.f6868r.r();
        if (!MainApplication.f6868r.d()) {
            TextView textView = this.f8983z;
            if (textView != null) {
                ((ViewGroup) textView.getParent()).removeView(this.f8983z);
                ((ViewGroup) this.A.getParent()).removeView(this.A);
                this.f8983z = null;
                this.A = null;
                return;
            }
            return;
        }
        if (this.f8983z == null) {
            LinearLayout linearLayout = new LinearLayout(this);
            linearLayout.setGravity(1);
            TextView textViewC = g4.d.c(this, 15, -1, "USDT充值积分", 17);
            this.f8983z = textViewC;
            textViewC.setBackground(g4.h.d(g4.h.b(Color.parseColor("#333333"), 5.0f), g4.h.b(Color.parseColor("#aaaaaa"), 5.0f)));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.bottomMargin = g4.h.r(6.0f);
            this.f8978u.addView(linearLayout, layoutParams);
            linearLayout.addView(this.f8983z, new LinearLayout.LayoutParams(g4.h.r(140.0f), g4.h.r(38.0f)));
            this.f8983z.setOnClickListener(new p());
            TextView textViewC2 = g4.d.c(this, 15, -1, "积分提取USDT", 17);
            this.A = textViewC2;
            textViewC2.setBackground(g4.h.d(g4.h.b(Color.parseColor("#333333"), 5.0f), g4.h.b(Color.parseColor("#aaaaaa"), 5.0f)));
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(g4.h.r(140.0f), g4.h.r(38.0f));
            layoutParams2.leftMargin = g4.h.r(12.0f);
            linearLayout.addView(this.A, layoutParams2);
            this.A.setOnClickListener(new q());
        }
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LinearLayout linearLayoutC0 = C0(3, 4);
        this.f8975r = linearLayoutC0;
        linearLayoutC0.setGravity(1);
        N(this.f8975r, t0(R.string.ScoreAndAccess));
        LinearLayout linearLayoutE = e(this.f8975r);
        this.f8976s = linearLayoutE;
        linearLayoutE.setGravity(3);
        this.f8976s.setPadding(g4.h.r(10.0f), g4.h.r(6.0f), g4.h.r(10.0f), g4.h.r(12.0f));
        this.f8978u = Y0();
        LinearLayout linearLayout = new LinearLayout(this);
        this.C = linearLayout;
        linearLayout.setOrientation(0);
        this.f8978u.addView(this.C, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout2 = new LinearLayout(this);
        this.L = linearLayout2;
        linearLayout2.setOrientation(0);
        this.L.setGravity(17);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = g4.h.r(6.0f);
        layoutParams.bottomMargin = g4.h.r(6.0f);
        this.f8978u.addView(this.L, layoutParams);
        a1();
        X0();
        this.f8983z = null;
        f1();
        LinearLayout linearLayoutY0 = Y0();
        linearLayoutY0.setOrientation(0);
        TextView textViewC = g4.d.c(this, 16, -16777216, "推广贡献值：0", 16);
        this.f8979v = textViewC;
        textViewC.setPadding(g4.h.r(6.0f), 0, 0, 0);
        linearLayoutY0.addView(this.f8979v, new LinearLayout.LayoutParams(0, g4.h.r(36.0f), 1.0f));
        linearLayoutY0.addView(g4.d.b(this, 14.0f, Color.parseColor("#333333"), "如何获取推广贡献值？"), new LinearLayout.LayoutParams(-2, -2));
        linearLayoutY0.setOnClickListener(new j());
        LinearLayout linearLayoutY02 = Y0();
        LinearLayout linearLayout3 = new LinearLayout(this);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(16);
        TextView textViewC2 = g4.d.c(this, 16, -65536, "分享值：0", 16);
        this.f8980w = textViewC2;
        textViewC2.setPadding(g4.h.r(6.0f), 0, 0, 0);
        linearLayout3.addView(this.f8980w, new LinearLayout.LayoutParams(0, g4.h.r(36.0f), 1.0f));
        linearLayout3.addView(g4.d.b(this, 14.0f, Color.parseColor("#333333"), "如何获取分享值？"), new LinearLayout.LayoutParams(-2, -2));
        linearLayout3.setOnClickListener(new k());
        linearLayoutY02.addView(linearLayout3, new LinearLayout.LayoutParams(-1, -2));
        View view = new View(this);
        view.setBackgroundColor(Color.parseColor("#333333"));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, g4.h.r(0.5f));
        int iR = g4.h.r(6.0f);
        layoutParams2.rightMargin = iR;
        layoutParams2.leftMargin = iR;
        linearLayoutY02.addView(view, layoutParams2);
        LinearLayout linearLayout4 = new LinearLayout(this);
        linearLayout4.setPadding(g4.h.r(6.0f), g4.h.r(6.0f), 0, 0);
        linearLayout4.setGravity(16);
        linearLayout4.addView(g4.d.b(this, 16.0f, -65536, "推广赚钱："), new LinearLayout.LayoutParams(-2, -2));
        linearLayout4.addView(g4.d.b(this, 14.0f, -16777216, "分享值+贡献值兑换积分卖钱"), new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textViewC3 = g4.d.c(this, 16, -1, "兑换", 17);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(g4.h.r(60.0f), g4.h.r(38.0f));
        textViewC3.setBackground(g4.h.e(g4.h.b(Color.parseColor("#333333"), 5.0f), g4.h.b(Color.parseColor("#aaaaaa"), 5.0f), g4.h.b(Color.parseColor("#aaaaaa"), 5.0f)));
        linearLayout4.addView(textViewC3, layoutParams3);
        linearLayout4.setOnClickListener(new l());
        linearLayoutY02.addView(linearLayout4, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout linearLayoutB1 = b1("兑换");
        ((TextView) linearLayoutB1.getChildAt(0)).setText("注册码");
        ((TextView) linearLayoutB1.getChildAt(1)).setOnClickListener(new m());
        TextView textViewC1 = c1("出售");
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(g4.h.r(60.0f), g4.h.r(38.0f));
        layoutParams4.rightMargin = g4.h.r(12.0f);
        linearLayoutB1.addView(textViewC1, 1, layoutParams4);
        textViewC1.setOnClickListener(new n());
        LinearLayout linearLayoutB12 = b1("使用");
        this.f8981x = (TextView) linearLayoutB12.getChildAt(0);
        TextView textView = (TextView) linearLayoutB12.getChildAt(1);
        this.f8982y = textView;
        textView.setOnClickListener(new o());
        Z0();
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onResume() {
        super.onResume();
        J0();
        com.secret.prettyhezi.j.o(v.f7323a + "user/expire/info/json", true, new a(this));
    }
}
