package com.secret.prettyhezi.Registration;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.R;

/* JADX INFO: loaded from: classes.dex */
public class BdjWNIeF extends QxCkV {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f7077r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    LinearLayout f7078s;

    class a extends g4.e {
        a() {
        }

        @Override // g4.e
        public void a(View view) {
            g4.f.a().o("buyCodeExampleRead", 1);
            BdjWNIeF.this.finish();
        }
    }

    public static boolean T0() {
        return g4.f.a().d("buyCodeExampleRead", 0) == 1;
    }

    void U0(LinearLayout linearLayout, int i6) {
        View view = new View(this);
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(getResources(), i6);
        int iR = o().x - g4.h.r(24.0f);
        int height = (bitmapDecodeResource.getHeight() * iR) / bitmapDecodeResource.getWidth();
        view.setBackgroundResource(i6);
        bitmapDecodeResource.recycle();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iR, height);
        layoutParams.bottomMargin = g4.h.r(6.0f);
        linearLayout.addView(view, layoutParams);
    }

    void V0() {
        LinearLayout linearLayoutZ0 = Z0("第一步：选择卖家买入");
        TextView textViewA = g4.d.a(this, 16.0f, Color.parseColor("#333333"));
        textViewA.setText("每个订单标识了付款方式，价格和发布时间， 排最前面的是最近刚发布的，说明卖家越有可能还在使用App，能及时确认成交，请选择自己方便的支付方式。");
        linearLayoutZ0.addView(textViewA, new LinearLayout.LayoutParams(-1, -2));
        U0(linearLayoutZ0, R.drawable.buy_code_step1);
    }

    void W0() {
        LinearLayout linearLayoutZ0 = Z0("第二步：扫码支付");
        TextView textViewA = g4.d.a(this, 16.0f, Color.parseColor("#333333"));
        textViewA.setText("根据卖家的收款方式，扫卖家微信或支付宝收款码，支付订单的准确金额给卖家。点击“支付方式”按钮，可以显示和隐藏卖家收款码，可以通过保存收款码到相册，然后通过微信或支付宝识别收款码付款。");
        linearLayoutZ0.addView(textViewA, new LinearLayout.LayoutParams(-1, -2));
    }

    void X0() {
        LinearLayout linearLayoutZ0 = Z0("第三步：点击已付款");
        TextView textViewA = g4.d.a(this, 16.0f, Color.parseColor("#333333"));
        textViewA.setText("支付成功后，点击已付款按钮，等待卖家确认收到款。");
        linearLayoutZ0.addView(textViewA, new LinearLayout.LayoutParams(-1, -2));
        U0(linearLayoutZ0, R.drawable.buy_step2);
    }

    void Y0() {
        LinearLayout linearLayoutZ0 = Z0("第四步：与卖家沟通分歧");
        TextView textViewA = g4.d.a(this, 16.0f, Color.parseColor("#333333"));
        textViewA.setText("若卖方表示未收到款，可以先与卖家沟通，出示更多的支付凭证或信息，如沟通无法解决问题，可以“申请仲裁”，如果确认自己未付款成功，可以点击“我未付款”按钮取消订单。");
        linearLayoutZ0.addView(textViewA, new LinearLayout.LayoutParams(-1, -2));
        U0(linearLayoutZ0, R.drawable.buy_step4);
    }

    LinearLayout Z0(String str) {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(g4.h.r(12.0f), g4.h.r(10.0f), g4.h.r(12.0f), g4.h.r(6.0f));
        this.f7078s.addView(linearLayout, new LinearLayout.LayoutParams(-1, -2));
        TextView textViewC = g4.d.c(this, 18, -16777216, str, 17);
        textViewC.setPadding(0, 0, 0, g4.h.r(4.0f));
        linearLayout.addView(textViewC, new LinearLayout.LayoutParams(-1, -2));
        return linearLayout;
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LinearLayout linearLayoutD0 = D0();
        this.f7077r = linearLayoutD0;
        N(linearLayoutD0, "买注册码流程");
        LinearLayout linearLayoutE = e(this.f7077r);
        this.f7078s = linearLayoutE;
        linearLayoutE.setPadding(0, 0, 0, g4.h.r(20.0f));
        V0();
        W0();
        X0();
        Y0();
        V(this.f7078s, "我已阅读", 12, 30).setOnClickListener(new a());
    }
}
