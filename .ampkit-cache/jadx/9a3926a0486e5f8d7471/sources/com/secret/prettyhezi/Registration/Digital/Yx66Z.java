package com.secret.prettyhezi.Registration.Digital;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.LinearLayout;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.share.digital.JDBFXN;
import g4.h;

/* JADX INFO: loaded from: classes.dex */
public class Yx66Z extends QxCkV {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f7112r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    LinearLayout f7113s;

    public static LinearLayout T0(Yclh4J3zF yclh4J3zF) {
        LinearLayout linearLayout = new LinearLayout(yclh4J3zF);
        linearLayout.setOrientation(1);
        linearLayout.addView(g4.d.b(yclh4J3zF, 14.0f, Color.parseColor("#333333"), "TRC20-USDT购买注册码说明：\n\n1.数字货币只接受泰达币/USDT（只接收TRC20，不接收ERC20）；\n2.必须拥有数字货币（开通币安，火币或者OK账号获取TRC20-USDT币）；\n3.请按照支付金额转账。\n4.支付成功后，稍后点击已支付按钮刷新页面或重新登陆。"), new LinearLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout2 = new LinearLayout(yclh4J3zF);
        linearLayout2.setGravity(17);
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-1, h.r(60.0f)));
        String str = MainApplication.f6868r.p(17) + "coin/index.html";
        linearLayout2.addView(JDBFXN.U0(yclh4J3zF, "如何开通火币", str, 0, 10));
        linearLayout2.addView(JDBFXN.U0(yclh4J3zF, "如何开通币安", str, 0, 0));
        linearLayout2.addView(JDBFXN.U0(yclh4J3zF, "如何开OK币", str, 10, 0));
        return linearLayout;
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LinearLayout linearLayoutD0 = D0();
        this.f7112r = linearLayoutD0;
        N(linearLayoutD0, "USDT购买注册码说明");
        LinearLayout linearLayoutE = e(this.f7112r);
        this.f7113s = linearLayoutE;
        linearLayoutE.setGravity(1);
        this.f7113s.setPadding(h.r(12.0f), h.r(10.0f), h.r(12.0f), h.r(20.0f));
        this.f7113s.addView(T0(this), new LinearLayout.LayoutParams(-1, -2));
    }
}
