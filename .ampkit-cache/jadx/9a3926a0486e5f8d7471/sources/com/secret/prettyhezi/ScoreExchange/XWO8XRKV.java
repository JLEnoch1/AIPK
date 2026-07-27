package com.secret.prettyhezi.ScoreExchange;

import android.graphics.Color;
import android.os.Bundle;
import android.util.ArrayMap;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.Device.a;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.Payment.HRIkwzDBN;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.ScoreExchange.f;
import com.secret.prettyhezi.Server.a0;
import com.secret.prettyhezi.Server.g;
import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.controls.x;
import com.secret.prettyhezi.i;
import com.secret.prettyhezi.j;
import com.secret.prettyhezi.t;
import g4.h;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class XWO8XRKV extends QxCkV {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f7238r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    LinearLayout f7239s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    LinearLayout f7242v;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    LinearLayout f7240t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    long f7241u = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    ArrayMap f7243w = new ArrayMap();

    class a extends t.g {

        /* JADX INFO: renamed from: com.secret.prettyhezi.ScoreExchange.XWO8XRKV$a$a, reason: collision with other inner class name */
        class C0101a implements com.secret.prettyhezi.e {
            C0101a() {
            }

            @Override // com.secret.prettyhezi.e
            public void a(int i6) {
                XWO8XRKV.this.U0();
            }
        }

        a(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            XWO8XRKV.this.f7243w.clear();
            com.secret.prettyhezi.ScoreExchange.c cVar = (com.secret.prettyhezi.ScoreExchange.c) com.secret.prettyhezi.f.d(str, com.secret.prettyhezi.ScoreExchange.c.class);
            if (cVar.code != 200) {
                d(cVar.err);
                return;
            }
            com.secret.prettyhezi.ScoreExchange.b[] bVarArr = cVar.data;
            if (bVarArr != null && bVarArr.length > 0) {
                XWO8XRKV.this.f7242v = new LinearLayout(XWO8XRKV.this);
                XWO8XRKV.this.f7242v.setOrientation(1);
                XWO8XRKV xwo8xrkv = XWO8XRKV.this;
                xwo8xrkv.f7239s.addView(xwo8xrkv.f7242v, new LinearLayout.LayoutParams(-1, -2));
                int i6 = 0;
                int i7 = 0;
                int i8 = 0;
                for (com.secret.prettyhezi.ScoreExchange.b bVar : cVar.data) {
                    if (XWO8XRKV.this.f7243w.get(Integer.valueOf(bVar.amount)) == null) {
                        XWO8XRKV.this.f7243w.put(Integer.valueOf(bVar.amount), 0);
                    }
                    int i9 = bVar.status;
                    if (i9 == 0) {
                        i6++;
                    } else if (i9 == 1 || i9 == 2) {
                        i7++;
                    } else {
                        if (i9 == 4) {
                            i8++;
                        }
                        XWO8XRKV xwo8xrkv2 = XWO8XRKV.this;
                        xwo8xrkv2.X(xwo8xrkv2.f7242v, Color.parseColor("#cccccc"), 0.5f, 12, 0, 12);
                        e eVar = new e(XWO8XRKV.this, bVar);
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, eVar.getItemHeight());
                        int iR = h.r(2.0f);
                        layoutParams.bottomMargin = iR;
                        layoutParams.topMargin = iR;
                        XWO8XRKV.this.f7242v.addView(eVar, layoutParams);
                    }
                    XWO8XRKV.this.f7243w.put(Integer.valueOf(bVar.amount), Integer.valueOf(((Integer) XWO8XRKV.this.f7243w.get(Integer.valueOf(bVar.amount))).intValue() + 1));
                    XWO8XRKV xwo8xrkv22 = XWO8XRKV.this;
                    xwo8xrkv22.X(xwo8xrkv22.f7242v, Color.parseColor("#cccccc"), 0.5f, 12, 0, 12);
                    e eVar2 = new e(XWO8XRKV.this, bVar);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, eVar2.getItemHeight());
                    int iR2 = h.r(2.0f);
                    layoutParams2.bottomMargin = iR2;
                    layoutParams2.topMargin = iR2;
                    XWO8XRKV.this.f7242v.addView(eVar2, layoutParams2);
                }
                if (i6 + i7 + i8 > 0) {
                    i.f8614j.g(1);
                }
            }
            f.a(XWO8XRKV.this, new C0101a());
        }
    }

    class b extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ f.c f7246d;

        b(f.c cVar) {
            this.f7246d = cVar;
        }

        @Override // g4.e
        public void a(View view) {
            XWO8XRKV.this.V0(this.f7246d);
        }
    }

    class c implements x.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ x f7248a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f.c f7249b;

        class a implements a.g {

            /* JADX INFO: renamed from: com.secret.prettyhezi.ScoreExchange.XWO8XRKV$c$a$a, reason: collision with other inner class name */
            class C0102a implements t.f {
                C0102a() {
                }

                @Override // com.secret.prettyhezi.t.f
                public void a(String str) {
                    MainApplication.f6868r.r().integral.all -= (double) c.this.f7249b.amount;
                    MainApplication.f6868r.x();
                    XWO8XRKV.this.I("挂单成功");
                    i.f8614j.g(1);
                    XWO8XRKV.this.T0();
                }
            }

            class b extends t.e {

                /* JADX INFO: renamed from: com.secret.prettyhezi.ScoreExchange.XWO8XRKV$c$a$b$a, reason: collision with other inner class name */
                class RunnableC0103a implements Runnable {

                    /* JADX INFO: renamed from: com.secret.prettyhezi.ScoreExchange.XWO8XRKV$c$a$b$a$a, reason: collision with other inner class name */
                    class C0104a extends Yclh4J3zF.s {
                        C0104a() {
                        }

                        @Override // com.secret.prettyhezi.Yclh4J3zF.s
                        public void b() {
                            XWO8XRKV.this.N0(HRIkwzDBN.class);
                        }
                    }

                    RunnableC0103a() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        XWO8XRKV xwo8xrkv = XWO8XRKV.this;
                        xwo8xrkv.D("请先设置收款方式", new String[]{xwo8xrkv.t0(R.string.cancel), XWO8XRKV.this.t0(R.string.ok)}, new C0104a(), false);
                    }
                }

                b(Yclh4J3zF yclh4J3zF, t.f fVar) {
                    super(yclh4J3zF, fVar);
                }

                @Override // com.secret.prettyhezi.t.g
                public void d(String str) {
                    if (str == null || !str.equals("EmptyPayCode")) {
                        super.d(str);
                    } else {
                        XWO8XRKV.this.runOnUiThread(new RunnableC0103a());
                    }
                }
            }

            a() {
            }

            @Override // com.secret.prettyhezi.Device.a.g
            public void a(String str) {
                XWO8XRKV.this.J0();
                j.r(v.f7323a + "transaction/seller/new/json", new com.secret.prettyhezi.ScoreExchange.a(c.this.f7249b.id), true, new b(XWO8XRKV.this, new C0102a()));
            }
        }

        c(x xVar, f.c cVar) {
            this.f7248a = xVar;
            this.f7249b = cVar;
        }

        @Override // com.secret.prettyhezi.controls.x.c
        public void a(int i6) {
            XWO8XRKV.this.j(this.f7248a);
            if (i6 == 1) {
                com.secret.prettyhezi.Device.a.h();
                com.secret.prettyhezi.Device.a.b(XWO8XRKV.this, new a());
            }
        }
    }

    public void T0() {
        if (!M0() && System.currentTimeMillis() - this.f7241u >= 1000) {
            this.f7241u = System.currentTimeMillis();
            this.f7243w.clear();
            this.f7239s.removeAllViews();
            this.f7240t = null;
            J0();
            j.o(v.f7323a + "transaction/seller/json", true, new a(this));
        }
    }

    void U0() {
        f.c[] cVarArr = f.f7289a.news;
        g.d dVar = MainApplication.f6868r.k().sys;
        a0 a0VarR = MainApplication.f6868r.r();
        boolean z5 = false;
        for (f.c cVar : cVarArr) {
            if (this.f7243w.get(Integer.valueOf(cVar.amount)) == null) {
                this.f7243w.put(Integer.valueOf(cVar.amount), 0);
            }
            double d6 = a0VarR.integral.all;
            int i6 = cVar.amount;
            if (d6 >= i6 && ((Integer) this.f7243w.get(Integer.valueOf(i6))).intValue() < dVar.msopt) {
                z5 = true;
            }
        }
        if (!z5) {
            this.f7239s.addView(g4.d.c(this, 16, -65536, "您的订单额度已用完，请等待现有订单成交或取消订单", 17), 0, new LinearLayout.LayoutParams(-1, h.r(80.0f)));
            return;
        }
        LinearLayout linearLayout = this.f7240t;
        if (linearLayout != null && linearLayout.getParent() != null) {
            this.f7239s.removeView(this.f7240t);
            this.f7240t = null;
        }
        LinearLayout linearLayout2 = new LinearLayout(this);
        this.f7240t = linearLayout2;
        linearLayout2.setOrientation(1);
        this.f7240t.setGravity(1);
        this.f7240t.setPadding(0, h.r(20.0f), 0, h.r(30.0f));
        this.f7239s.addView(this.f7240t, 0, new LinearLayout.LayoutParams(-1, -2));
        TextView textViewC = g4.d.c(this, 16, -65536, "*若要快速卖出积分，请选择平价交易*", 17);
        textViewC.setPadding(0, h.r(6.0f), 0, h.r(20.0f));
        this.f7240t.addView(textViewC, new LinearLayout.LayoutParams(-2, -2));
        int i7 = a0VarR.upload ? dVar.upload_min_score : dVar.min_score;
        TextView textViewC2 = g4.d.c(this, 16, -16777216, "当前积分：" + h.F(a0VarR.integral.all), 17);
        textViewC2.setPadding(0, h.r(10.0f), 0, 0);
        this.f7240t.addView(textViewC2, new LinearLayout.LayoutParams(-2, -2));
        if (a0VarR.integral.all < i7) {
            TextView textViewC3 = g4.d.c(this, 16, -65536, "积分超过" + i7 + "才可出售", 17);
            textViewC3.setPadding(0, h.r(10.0f), 0, 0);
            this.f7240t.addView(textViewC3, new LinearLayout.LayoutParams(-2, -2));
            return;
        }
        int i8 = 0;
        while (i8 < cVarArr.length) {
            f.c cVar2 = cVarArr[i8];
            double d7 = a0VarR.integral.all;
            int i9 = cVar2.amount;
            int i10 = i8;
            if (d7 >= i9 && ((Integer) this.f7243w.get(Integer.valueOf(i9))).intValue() < dVar.msopt) {
                boolean z6 = ((double) Math.abs(((float) (cVar2.amount / 100)) - cVar2.cny)) < 0.01d;
                com.secret.prettyhezi.controls.f fVar = new com.secret.prettyhezi.controls.f(this);
                fVar.a("以", -1, 14.0f);
                fVar.a(h.B(cVar2.cny) + "元", -65536, 18.0f);
                fVar.a("出售", -1, 14.0f);
                fVar.a(HttpUrl.FRAGMENT_ENCODE_SET + cVar2.amount, -65536, 18.0f);
                fVar.a("积分", -1, 14.0f);
                if (z6) {
                    fVar.a("\n(平价更快成交)", -65536, 16.0f);
                }
                fVar.b();
                TextView textView = fVar.f8440b;
                textView.setGravity(17);
                textView.setOnClickListener(new b(cVar2));
                textView.setBackground(h.d(h.b(Color.parseColor("#333333"), 5.0f), h.b(Color.parseColor("#aaaaaa"), 5.0f)));
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(h.r(220.0f), h.r(z6 ? 66.0f : 46.0f));
                layoutParams.topMargin = h.r(20.0f);
                this.f7240t.addView(textView, layoutParams);
            }
            i8 = i10 + 1;
        }
        TextView textViewB = g4.d.b(this, 14.0f, Color.parseColor("#333333"), "系统会根据当前买卖方情况智能计算出合适价格挂单");
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        int iR = h.r(20.0f);
        layoutParams2.bottomMargin = iR;
        layoutParams2.topMargin = iR;
        this.f7240t.addView(textViewB, layoutParams2);
        TextView textViewC4 = g4.d.c(this, 14, -65536, "*当区域积分市场挂单量少于" + dVar.msoapt + "个时才能挂单成功*", 17);
        textViewC4.setPadding(0, h.r(20.0f), 0, h.r(5.0f));
        this.f7240t.addView(textViewC4, new LinearLayout.LayoutParams(-2, -2));
        TextView textViewC5 = g4.d.c(this, 14, -65536, "*平价区域挂单会根据情况适当放开挂单量*", 17);
        textViewC5.setPadding(0, h.r(5.0f), 0, h.r(20.0f));
        this.f7240t.addView(textViewC5, new LinearLayout.LayoutParams(-2, -2));
    }

    void V0(f.c cVar) {
        x xVar = new x(this);
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        xVar.e(linearLayout);
        TextView textViewB = g4.d.b(this, 16.0f, -16777216, "交易须知");
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.bottomMargin = h.r(10.0f);
        linearLayout.addView(textViewB, layoutParams);
        linearLayout.addView(g4.d.b(this, 14.0f, -16777216, "1. 卖家须抱着诚信为本的原则交易。\n2. 买家支付后，卖家须在60分钟内确认，超时积分自动给对方。\n3. 交易中间有任何问题，请使用仲裁系统，包括并不限于未收到款，未收到全款，收款金额大于订单金额等。\n4. 超时，不诚信等行为会有惩罚措施，封禁交易权限1天 - 永久。"), new LinearLayout.LayoutParams(-1, -2));
        linearLayout.addView(g4.d.c(this, 16, -65536, "以" + h.B(cVar.cny) + "元出售" + cVar.amount + "积分", 17), new LinearLayout.LayoutParams(-1, h.r(40.0f)));
        StringBuilder sb = new StringBuilder();
        sb.append("确认挂单");
        sb.append(cVar.amount);
        sb.append("积分");
        xVar.d(new String[]{"暂不挂单", sb.toString()}, new c(xVar, cVar));
        y(xVar, null, true);
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LinearLayout linearLayoutD0 = D0();
        this.f7238r = linearLayoutD0;
        N(linearLayoutD0, "卖积分");
        W(this.f7238r, Color.parseColor("#cccccc"), 0.5f, 0, 0);
        LinearLayout linearLayoutE = e(this.f7238r);
        this.f7239s = linearLayoutE;
        linearLayoutE.setGravity(1);
        this.f7239s.setBackgroundColor(-1);
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onResume() {
        super.onResume();
        T0();
    }
}
