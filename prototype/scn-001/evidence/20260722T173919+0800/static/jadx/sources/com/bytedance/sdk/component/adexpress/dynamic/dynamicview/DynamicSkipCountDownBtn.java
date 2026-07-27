package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.dynamic.cw.tl;
import com.bytedance.sdk.component.utils.kt;

/* JADX INFO: loaded from: classes2.dex */
public class DynamicSkipCountDownBtn extends DynamicButton implements com.bytedance.sdk.component.adexpress.dynamic.cw {
    private int[] j;
    private int kt;
    private int xt;

    public DynamicSkipCountDownBtn(Context context, DynamicRootView dynamicRootView, tl tlVar) {
        super(context, dynamicRootView, tlVar);
        dynamicRootView.setTimeOutListener(this);
    }

    private void g() {
        int iJ = (int) com.bytedance.sdk.component.adexpress.r.tl.j(this.qv, this.vl.up());
        this.xt = ((this.tl - iJ) / 2) - this.vl.j();
        this.kt = 0;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.cw
    @SuppressLint({"SetTextI18n"})
    public void j(CharSequence charSequence, boolean z, int i, boolean z2) {
        String strJ = kt.j(com.bytedance.sdk.component.adexpress.r.getContext(), "tt_reward_screen_skip_tx");
        if (i == 0) {
            this.az.setVisibility(0);
            ((TextView) this.az).setText("| ".concat(String.valueOf(strJ)));
            this.az.measure(-2, -2);
            this.j = new int[]{this.az.getMeasuredWidth() + 1, this.az.getMeasuredHeight()};
            View view = this.az;
            int[] iArr = this.j;
            view.setLayoutParams(new FrameLayout.LayoutParams(iArr[0], iArr[1]));
            ((TextView) this.az).setGravity(17);
            ((TextView) this.az).setIncludeFontPadding(false);
            g();
            this.az.setPadding(this.vl.cw(), this.xt, this.vl.r(), this.kt);
        }
        requestLayout();
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (TextUtils.isEmpty(((TextView) this.az).getText())) {
            setMeasuredDimension(0, this.tl);
        } else {
            setMeasuredDimension(this.ae, this.tl);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicButton, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.r
    public boolean tl() {
        super.tl();
        ((TextView) this.az).setText("");
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget
    public void up() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.ae, this.tl);
        layoutParams.gravity = 8388629;
        layoutParams.setMarginStart(layoutParams.leftMargin);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }
}
