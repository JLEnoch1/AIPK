package com.secret.prettyhezi.share.digital2;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.f;
import com.secret.prettyhezi.j;
import com.secret.prettyhezi.share.digital2.ED3oPN;
import com.secret.prettyhezi.t;
import g4.h;

/* JADX INFO: loaded from: classes.dex */
public class WuiXR4N extends QxCkV {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    com.secret.prettyhezi.share.digital2.d f9182r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    LinearLayout f9183s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    LinearLayout f9184t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    long f9185u = 0;

    class a extends g4.e {
        a() {
        }

        @Override // g4.e
        protected void a(View view) {
            WuiXR4N.this.T0();
        }
    }

    class b extends g4.e {
        b() {
        }

        @Override // g4.e
        protected void a(View view) {
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            WuiXR4N wuiXR4N = WuiXR4N.this;
            if (jCurrentTimeMillis - wuiXR4N.f9185u < 180) {
                wuiXR4N.E("3分钟内只能查询一次，请稍后再试", null, false);
            } else {
                wuiXR4N.f9185u = System.currentTimeMillis() / 1000;
                WuiXR4N.this.U0();
            }
        }
    }

    class c extends Yclh4J3zF.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Yclh4J3zF f9188a;

        class a implements t.f {

            /* JADX INFO: renamed from: com.secret.prettyhezi.share.digital2.WuiXR4N$c$a$a, reason: collision with other inner class name */
            class C0148a extends Yclh4J3zF.s {
                C0148a() {
                }

                @Override // com.secret.prettyhezi.Yclh4J3zF.s
                public void b() {
                    WuiXR4N.this.finish();
                }
            }

            a() {
            }

            @Override // com.secret.prettyhezi.t.f
            public void a(String str) {
                c.this.f9188a.E("取消成功", new C0148a(), false);
            }
        }

        c(Yclh4J3zF yclh4J3zF) {
            this.f9188a = yclh4J3zF;
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void b() {
            this.f9188a.J0();
            j.o(v.f7323a + "shop/score/withdraw/cancel?id=" + WuiXR4N.this.f9182r.id, true, new t.e(this.f9188a, new a()));
        }
    }

    class d extends t.g {

        class a extends Yclh4J3zF.s {
            a() {
            }

            @Override // com.secret.prettyhezi.Yclh4J3zF.s
            public void b() {
                WuiXR4N.this.finish();
            }
        }

        d(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            ED3oPN.k kVar = (ED3oPN.k) f.d(str, ED3oPN.k.class);
            if (kVar.code != 200) {
                f(kVar.err);
                return;
            }
            com.secret.prettyhezi.share.digital2.d dVar = kVar.data;
            if (dVar.status == 1) {
                WuiXR4N wuiXR4N = WuiXR4N.this;
                wuiXR4N.f9182r = dVar;
                wuiXR4N.V0();
                WuiXR4N.this.E("系统已支付币，交易完成，请查看积分和USDT账号变化", new a(), false);
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            WuiXR4N wuiXR4N2 = WuiXR4N.this;
            if (jCurrentTimeMillis - wuiXR4N2.f9185u < 3 && wuiXR4N2.f9182r.status == kVar.data.status) {
                wuiXR4N2.E("暂未结算，请稍后再试。", null, true);
            } else {
                wuiXR4N2.f9182r = kVar.data;
                wuiXR4N2.V0();
            }
        }
    }

    void T0() {
        if ((System.currentTimeMillis() / 1000) - (this.f9182r.cancel_at + ((long) h.o())) <= 0) {
            D("取消会影响诚信值，多次取消可能导致取消数字货币权限", new String[]{"暂不取消", "取消提取"}, new c(this), true);
            return;
        }
        com.secret.prettyhezi.share.digital2.d dVar = this.f9182r;
        z("创建订单超过" + (((dVar.cancel_at - dVar.created_at) + 59) / 60) + "分钟后不能取消");
    }

    void U0() {
        j.o(v.f7323a + "shop/score/withdraw/result?id=" + this.f9182r.id, true, new d(this));
    }

    void V0() {
        StringBuilder sb;
        double d6;
        StringBuilder sb2;
        long j6;
        float f6;
        this.f9184t.removeAllViews();
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        this.f9184t.addView(linearLayout, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(1);
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(0, -2, 1.0f));
        StringBuilder sb3 = new StringBuilder();
        sb3.append("预兑换USDT: ");
        com.secret.prettyhezi.share.digital2.d dVar = this.f9182r;
        sb3.append(h.H(dVar.usdt0 + dVar.fee));
        TextView textViewB = g4.d.b(this, 14.0f, -16777216, sb3.toString());
        StringBuilder sb4 = new StringBuilder();
        if (this.f9182r.status == 1) {
            sb = new StringBuilder();
            sb.append("消耗: ");
            d6 = this.f9182r.score1;
        } else {
            sb = new StringBuilder();
            sb.append("冻结: ");
            d6 = this.f9182r.score0;
        }
        sb.append(h.F(d6));
        sb4.append(sb.toString());
        sb4.append("积分");
        TextView textViewB2 = g4.d.b(this, 14.0f, -16777216, sb4.toString());
        linearLayout2.addView(textViewB, new LinearLayout.LayoutParams(-2, h.r(22.0f)));
        linearLayout2.addView(textViewB2, new LinearLayout.LayoutParams(-2, h.r(22.0f)));
        LinearLayout linearLayout3 = new LinearLayout(this);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(16);
        linearLayout2.addView(linearLayout3, new LinearLayout.LayoutParams(-1, h.r(22.0f)));
        StringBuilder sb5 = new StringBuilder();
        if (this.f9182r.status == 1) {
            sb2 = new StringBuilder();
            sb2.append("到账: ");
            j6 = this.f9182r.usdt1;
        } else {
            sb2 = new StringBuilder();
            sb2.append("预到账: ");
            j6 = this.f9182r.usdt0;
        }
        sb2.append(h.H(j6));
        sb5.append(sb2.toString());
        sb5.append("USDT");
        TextView textViewB3 = g4.d.b(this, 14.0f, -65536, sb5.toString());
        TextView textViewB4 = g4.d.b(this, 14.0f, -65536, "  手续费: " + h.H(this.f9182r.fee) + "USDT");
        linearLayout3.addView(textViewB3, new LinearLayout.LayoutParams(-2, -2));
        linearLayout3.addView(textViewB4, new LinearLayout.LayoutParams(-2, -2));
        View viewC = g4.d.c(this, 14, -16777216, this.f9182r.Status(), 17);
        viewC.setBackground(h.c(-1, 5.0f, Color.parseColor("#cccccc"), 1.0f));
        linearLayout.addView(viewC, new LinearLayout.LayoutParams(h.r(70.0f), h.r(40.0f)));
        R(this.f9184t, Color.parseColor("#cccccc"), 0.5f, 0, 6, 0);
        TextView textViewB5 = g4.d.b(this, 12.0f, -65536, "申请时USDT兑人民币汇率: " + h.C(this.f9182r.cny0));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = h.r(6.0f);
        layoutParams.bottomMargin = h.r(4.0f);
        this.f9184t.addView(textViewB5, layoutParams);
        com.secret.prettyhezi.controls.f fVar = new com.secret.prettyhezi.controls.f();
        fVar.a("由于币的价格波动,为了保证交易能够完成，冻结的积分会比需要的积分多,", Color.parseColor("#666666"), 12.0f);
        fVar.a("审核通过后系统会根据即时价格计算出积分", -65536, 12.0f);
        TextView textViewA = g4.d.a(this, 14.0f, Color.parseColor("#666666"));
        textViewA.setText(fVar.f8442d);
        this.f9184t.addView(textViewA, new LinearLayout.LayoutParams(-1, -2));
        TextView textViewB6 = g4.d.b(this, 12.0f, Color.parseColor("#333333"), "提币地址: " + this.f9182r.to_addr);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = h.r(8.0f);
        this.f9184t.addView(textViewB6, layoutParams2);
        TextView textViewB7 = g4.d.b(this, 12.0f, Color.parseColor("#666666"), "申请时间: " + h.v(this.f9182r.created_at));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = h.r(6.0f);
        this.f9184t.addView(textViewB7, layoutParams3);
        String str = this.f9182r.txid;
        if (str == null || str.isEmpty()) {
            f6 = 12.0f;
        } else {
            f6 = 12.0f;
            R(this.f9184t, Color.parseColor("#cccccc"), 0.5f, 0, 10, 0);
            TextView textViewB8 = g4.d.b(this, 12.0f, -65536, "结算时USDT兑人民币汇率: " + h.C(this.f9182r.cny1));
            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams4.topMargin = h.r(6.0f);
            layoutParams4.bottomMargin = h.r(6.0f);
            this.f9184t.addView(textViewB8, layoutParams4);
            StringBuilder sb6 = new StringBuilder();
            com.secret.prettyhezi.share.digital2.d dVar2 = this.f9182r;
            sb6.append((dVar2.usdt0 + dVar2.fee) / 1000000);
            sb6.append(k5.d.ANY_MARKER);
            sb6.append(this.f9182r.cny1);
            sb6.append("*100=");
            sb6.append(h.F(this.f9182r.score1));
            String string = sb6.toString();
            this.f9184t.addView(g4.d.b(this, 12.0f, Color.parseColor("#666666"), "所需积分: " + string), new LinearLayout.LayoutParams(-1, -2));
            TextView textViewB9 = g4.d.b(this, 12.0f, Color.parseColor("#333333"), "TXID: " + this.f9182r.txid);
            LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams5.topMargin = h.r(6.0f);
            this.f9184t.addView(textViewB9, layoutParams5);
        }
        if (this.f9182r.updated_at > 0) {
            TextView textViewB10 = g4.d.b(this, f6, Color.parseColor("#666666"), "更新时间: " + h.v(this.f9182r.updated_at));
            LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams6.topMargin = h.r(6.0f);
            this.f9184t.addView(textViewB10, layoutParams6);
        }
        if (this.f9182r.status == 0) {
            TextView textViewC = g4.d.c(this, 14, -65536, "取消", 17);
            LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(h.r(160.0f), h.r(40.0f));
            layoutParams7.topMargin = h.r(30.0f);
            this.f9184t.addView(textViewC, layoutParams7);
            textViewC.setBackground(h.d(h.b(Color.parseColor("#333333"), 5.0f), h.b(Color.parseColor("#aaaaaa"), 5.0f)));
            textViewC.setOnClickListener(new a());
            TextView textViewC2 = g4.d.c(this, 14, -1, "查询状态", 17);
            LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(h.r(160.0f), h.r(40.0f));
            layoutParams8.topMargin = h.r(30.0f);
            this.f9184t.addView(textViewC2, layoutParams8);
            textViewC2.setBackground(h.d(h.b(Color.parseColor("#333333"), 5.0f), h.b(Color.parseColor("#aaaaaa"), 5.0f)));
            textViewC2.setOnClickListener(new b());
            StringBuilder sb7 = new StringBuilder();
            sb7.append("订单提交后，系统需要");
            com.secret.prettyhezi.share.digital2.d dVar3 = this.f9182r;
            sb7.append(((dVar3.cancel_at - dVar3.created_at) + 59) / 60);
            sb7.append("分钟以上的审核时间，请耐心等待");
            TextView textViewB11 = g4.d.b(this, f6, Color.parseColor("#666666"), sb7.toString());
            LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams9.topMargin = h.r(30.0f);
            this.f9184t.addView(textViewB11, layoutParams9);
        }
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f9182r = com.secret.prettyhezi.share.digital2.c.a(extras.getLong("id"));
        }
        LinearLayout linearLayoutD0 = D0();
        this.f9183s = linearLayoutD0;
        N(linearLayoutD0, "兑换USDT详情");
        this.f9183s.setBackgroundColor(-1);
        W(this.f9183s, Color.parseColor("#cccccc"), 0.5f, 0, 0);
        LinearLayout linearLayoutE = e(this.f9183s);
        this.f9184t = linearLayoutE;
        linearLayoutE.setPadding(h.r(12.0f), h.r(6.0f), h.r(12.0f), h.r(20.0f));
        this.f9184t.setGravity(1);
        V0();
    }
}
