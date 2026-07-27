package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.dynamic.cw.tl;
import com.bytedance.sdk.component.utils.kt;

/* JADX INFO: loaded from: classes2.dex */
public class DynamicTimeOuterSkip extends DynamicButton implements com.bytedance.sdk.component.adexpress.dynamic.cw {
    private boolean j;

    public DynamicTimeOuterSkip(Context context, DynamicRootView dynamicRootView, tl tlVar) {
        super(context, dynamicRootView, tlVar);
        dynamicRootView.setTimeOutListener(this);
        if (dynamicRootView.getRenderRequest() != null) {
            this.j = dynamicRootView.getRenderRequest().av();
        }
    }

    private String j(boolean z) {
        String strJ = kt.j(com.bytedance.sdk.component.adexpress.r.getContext(), "tt_reward_screen_skip_tx");
        if (!"skip-with-time-skip-btn".equals(this.jy.oq().getType())) {
            return strJ;
        }
        if (com.bytedance.sdk.component.adexpress.r.j() && this.j) {
            strJ = "X";
        }
        return z ? strJ : "| ".concat(String.valueOf(strJ));
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (TextUtils.isEmpty(((TextView) this.az).getText())) {
            setMeasuredDimension(0, this.tl);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicButton, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.r
    public boolean tl() {
        super.tl();
        if (!TextUtils.equals(this.jy.oq().getType(), "skip-with-time-skip-btn")) {
            return true;
        }
        ((TextView) this.az).setText("");
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget
    public void up() {
        if (TextUtils.equals("skip-with-time-skip-btn", this.jy.oq().getType())) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.ae, this.tl);
            layoutParams.gravity = 8388629;
            setLayoutParams(layoutParams);
            this.az.setTextAlignment(1);
            ((TextView) this.az).setGravity(17);
        } else {
            super.up();
        }
        if (!"skip-with-time-skip-btn".equals(this.jy.oq().getType())) {
            this.az.setTextAlignment(1);
            ((TextView) this.az).setGravity(17);
        }
        setVisibility(8);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.cw
    public void j(CharSequence charSequence, boolean z, int i, boolean z2) {
        int i2 = 0;
        if (z) {
            ((TextView) this.az).setText(j(z2));
        } else {
            if (z2) {
                ((TextView) this.az).setText(j(z2));
            }
            if (!z2) {
                i2 = 8;
            }
        }
        setVisibility(i2);
    }
}
