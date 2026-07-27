package com.secret.prettyhezi.share.digital2;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.T02FXV;
import com.secret.prettyhezi.Yclh4J3zF;
import g4.h;

/* JADX INFO: loaded from: classes.dex */
public class P6r9K87EI extends QxCkV {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f9154r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    LinearLayout f9155s;

    class a extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Yclh4J3zF f9156d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f9157e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f9158f;

        a(Yclh4J3zF yclh4J3zF, String str, String str2) {
            this.f9156d = yclh4J3zF;
            this.f9157e = str;
            this.f9158f = str2;
        }

        @Override // g4.e
        public void a(View view) {
            T02FXV.T0(this.f9156d, this.f9157e, this.f9158f);
        }
    }

    public static LinearLayout T0(Yclh4J3zF yclh4J3zF) {
        LinearLayout linearLayout = new LinearLayout(yclh4J3zF);
        linearLayout.setOrientation(1);
        linearLayout.addView(g4.d.b(yclh4J3zF, 14.0f, Color.parseColor("#333333"), "TRC20-USDT兑换积分说明：\n\n1.单次兑换数量为万的整数倍积分，具体积分数量以数字货币到账时刻即时汇率计算为准；\n2.数字货币只接受泰达币/USDT（只接收TRC20，不接收ERC20）；\n3.必须拥有数字货币（开通币安，火币或者OK账号获取TRC20-USDT币）；\n4.数字货币兑换的积分可以在积分交易中心出售为人民币，也可以用来兑换系统权限和消费；\n5.为了保证系统平衡，每日积分兑换有限额，兑完即止。\n\n\n\n积分兑换TRC20-USDT说明：\n\n1.单次兑换数量为100的整数倍USDT，具体积分数量以审核通过时刻即时汇率计算为准；\n2.数字货币只支持泰达币/USDT（只支持TRC20，不支持ERC20）；\n3.必须拥有数字货币账号（开通币安，火币或者OK账号获取USDT币）；\n4.每次兑换USDT需要支付一定USDT作为转账手续费； \n5.为了保证系统平衡，每日USDT兑换有限额，兑完即止。\n"), new LinearLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout2 = new LinearLayout(yclh4J3zF);
        linearLayout2.setGravity(17);
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-1, h.r(60.0f)));
        String str = MainApplication.f6868r.p(17) + "coin/index.html";
        linearLayout2.addView(U0(yclh4J3zF, "如何开通火币", str, 0, 10));
        linearLayout2.addView(U0(yclh4J3zF, "如何开通币安", str, 0, 0));
        linearLayout2.addView(U0(yclh4J3zF, "如何开OK币", str, 10, 0));
        return linearLayout;
    }

    public static TextView U0(Yclh4J3zF yclh4J3zF, String str, String str2, int i6, int i7) {
        TextView textViewC = g4.d.c(yclh4J3zF, 12, -1, str, 17);
        textViewC.setBackground(h.d(h.b(Color.parseColor("#333333"), 5.0f), h.b(Color.parseColor("#000000"), 5.0f)));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(h.r(90.0f), h.r(32.0f));
        layoutParams.leftMargin = h.r(i6);
        layoutParams.rightMargin = h.r(i7);
        textViewC.setLayoutParams(layoutParams);
        textViewC.setOnClickListener(new a(yclh4J3zF, str, str2));
        return textViewC;
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LinearLayout linearLayoutD0 = D0();
        this.f9154r = linearLayoutD0;
        N(linearLayoutD0, "USDT兑换说明");
        LinearLayout linearLayoutE = e(this.f9154r);
        this.f9155s = linearLayoutE;
        linearLayoutE.setGravity(1);
        this.f9155s.setPadding(h.r(12.0f), h.r(10.0f), h.r(12.0f), h.r(20.0f));
        this.f9155s.addView(T0(this), new LinearLayout.LayoutParams(-1, -2));
    }
}
