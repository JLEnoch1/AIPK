package com.secret.prettyhezi.share.digital;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.f;
import g4.h;

/* JADX INFO: loaded from: classes.dex */
public class CExiNYJkS extends QxCkV {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    a f9029r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    LinearLayout f9030s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    LinearLayout f9031t;

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        String str;
        String string;
        super.onCreate(bundle);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f9029r = (a) f.d(extras.getString("extra"), a.class);
        }
        LinearLayout linearLayoutD0 = D0();
        this.f9030s = linearLayoutD0;
        N(linearLayoutD0, "兑换USDT详情");
        this.f9030s.setBackgroundColor(-1);
        W(this.f9030s, Color.parseColor("#cccccc"), 0.5f, 0, 0);
        LinearLayout linearLayoutE = e(this.f9030s);
        this.f9031t = linearLayoutE;
        linearLayoutE.setPadding(h.r(12.0f), h.r(6.0f), h.r(12.0f), h.r(20.0f));
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        this.f9031t.addView(linearLayout, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(1);
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textViewB = g4.d.b(this, 14.0f, -16777216, "预兑换USDT: " + this.f9029r.amount);
        StringBuilder sb = new StringBuilder();
        if (this.f9029r.status == 2) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("消耗: ");
            str = "#cccccc";
            sb2.append(h.F(this.f9029r.score2));
            string = sb2.toString();
        } else {
            str = "#cccccc";
            string = "冻结: " + h.F(this.f9029r.score1);
        }
        sb.append(string);
        sb.append("积分");
        TextView textViewB2 = g4.d.b(this, 14.0f, -16777216, sb.toString());
        linearLayout2.addView(textViewB, new LinearLayout.LayoutParams(-2, h.r(22.0f)));
        linearLayout2.addView(textViewB2, new LinearLayout.LayoutParams(-2, h.r(22.0f)));
        if (this.f9029r.fee > 0.0d) {
            LinearLayout linearLayout3 = new LinearLayout(this);
            linearLayout3.setOrientation(0);
            linearLayout3.setGravity(16);
            linearLayout2.addView(linearLayout3, new LinearLayout.LayoutParams(-1, h.r(22.0f)));
            StringBuilder sb3 = new StringBuilder();
            sb3.append(this.f9029r.status == 2 ? "到账: " : "预到账: ");
            sb3.append(h.C(this.f9029r.actual_amount));
            sb3.append("USDT");
            TextView textViewB3 = g4.d.b(this, 14.0f, -65536, sb3.toString());
            TextView textViewB4 = g4.d.b(this, 14.0f, -65536, "  手续费: " + h.C(this.f9029r.fee) + "USDT");
            linearLayout3.addView(textViewB3, new LinearLayout.LayoutParams(-2, -2));
            linearLayout3.addView(textViewB4, new LinearLayout.LayoutParams(-2, -2));
        }
        View viewC = g4.d.c(this, 14, -16777216, this.f9029r.Status(), 17);
        viewC.setBackground(h.c(-1, 5.0f, Color.parseColor(str), 1.0f));
        linearLayout.addView(viewC, new LinearLayout.LayoutParams(h.r(70.0f), h.r(40.0f)));
        R(this.f9031t, Color.parseColor(str), 0.5f, 0, 6, 0);
        TextView textViewB5 = g4.d.b(this, 12.0f, -65536, "申请时人民币兑USDT汇率: " + h.C(this.f9029r.cny1));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = h.r(6.0f);
        layoutParams.bottomMargin = h.r(4.0f);
        this.f9031t.addView(textViewB5, layoutParams);
        com.secret.prettyhezi.controls.f fVar = new com.secret.prettyhezi.controls.f();
        fVar.a("由于币的价格波动,为了保证交易能够完成，冻结的积分会比需要的积分多,", Color.parseColor("#666666"), 12.0f);
        fVar.a("审核通过后系统会根据即时价格计算出积分", -65536, 12.0f);
        TextView textViewA = g4.d.a(this, 14.0f, Color.parseColor("#666666"));
        textViewA.setText(fVar.f8442d);
        this.f9031t.addView(textViewA, new LinearLayout.LayoutParams(-1, -2));
        TextView textViewB6 = g4.d.b(this, 12.0f, Color.parseColor("#333333"), "提币地址: " + this.f9029r.address);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = h.r(8.0f);
        this.f9031t.addView(textViewB6, layoutParams2);
        TextView textViewB7 = g4.d.b(this, 12.0f, Color.parseColor("#666666"), "申请时间: " + h.v(this.f9029r.created_at));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.topMargin = h.r(6.0f);
        this.f9031t.addView(textViewB7, layoutParams3);
        String str2 = this.f9029r.txid;
        if (str2 != null && !str2.isEmpty()) {
            R(this.f9031t, Color.parseColor(str), 0.5f, 0, 10, 0);
            TextView textViewB8 = g4.d.b(this, 12.0f, -65536, "结算时人民币兑USDT汇率: " + h.C(this.f9029r.cny2));
            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams4.topMargin = h.r(6.0f);
            layoutParams4.bottomMargin = h.r(6.0f);
            this.f9031t.addView(textViewB8, layoutParams4);
            String str3 = this.f9029r.amount + "/" + this.f9029r.cny2 + "*100=" + h.F(this.f9029r.score2);
            this.f9031t.addView(g4.d.b(this, 12.0f, Color.parseColor("#666666"), "所需积分: " + str3), new LinearLayout.LayoutParams(-1, -2));
            TextView textViewB9 = g4.d.b(this, 12.0f, Color.parseColor("#333333"), "TXID: " + this.f9029r.txid);
            LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams5.topMargin = h.r(6.0f);
            this.f9031t.addView(textViewB9, layoutParams5);
        }
        if (this.f9029r.updated_at > 0) {
            TextView textViewB10 = g4.d.b(this, 12.0f, Color.parseColor("#666666"), "更新时间: " + h.v(this.f9029r.updated_at));
            LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams6.topMargin = h.r(6.0f);
            this.f9031t.addView(textViewB10, layoutParams6);
        }
    }
}
