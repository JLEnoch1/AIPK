package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.dynamic.cw.tl;
import com.bytedance.sdk.component.adexpress.dynamic.r.qv;
import com.bytedance.sdk.component.adexpress.r.ae;
import com.bytedance.sdk.component.utils.kt;

/* JADX INFO: loaded from: classes2.dex */
public class DynamicTimeOuter extends DynamicButton implements com.bytedance.sdk.component.adexpress.dynamic.cw {
    private boolean j;
    private boolean kt;
    private boolean xt;

    public DynamicTimeOuter(Context context, DynamicRootView dynamicRootView, tl tlVar) {
        super(context, dynamicRootView, tlVar);
        dynamicRootView.setTimeOutListener(this);
        if ("timedown".equals(tlVar.oq().getType())) {
            dynamicRootView.setTimedown(this.tl);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.cw
    public void j(CharSequence charSequence, boolean z, int i, boolean z2) {
        if (z2 || this.kt) {
            ((TextView) this.az).setText("");
            setVisibility(8);
            return;
        }
        try {
            if (Integer.parseInt((String) charSequence) <= 0) {
                setVisibility(8);
                return;
            }
        } catch (Exception unused) {
        }
        setVisibility(0);
        if (!z && this.ws.getRenderRequest().cw() && ae.xt(this.ws.getRenderRequest().m())) {
            if (com.bytedance.sdk.component.adexpress.r.j()) {
                ((TextView) this.az).setText(i + "s");
            } else {
                ((TextView) this.az).setText(String.format(kt.j(com.bytedance.sdk.component.adexpress.r.getContext(), "tt_reward_full_skip"), Integer.valueOf(i)));
            }
            this.j = true;
            return;
        }
        if (com.bytedance.sdk.component.adexpress.r.j() && !"open_ad".equals(this.ws.getRenderRequest().m()) && this.ws.getRenderRequest().cw()) {
            this.kt = true;
            setVisibility(8);
            return;
        }
        if ("timedown".equals(this.jy.oq().getType())) {
            ((TextView) this.az).setText(charSequence);
            return;
        }
        ((TextView) this.az).setText(((Object) charSequence) + "s");
        this.xt = true;
        if (this.j) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) (qv.xt(((TextView) this.az).getText() != null ? r5.toString() : "", this.vl.up(), true)[0] + com.bytedance.sdk.component.adexpress.r.tl.j(com.bytedance.sdk.component.adexpress.r.getContext(), this.vl.cw() + this.vl.r())), this.tl);
            layoutParams.gravity = 8388629;
            this.az.setLayoutParams(layoutParams);
            this.j = false;
            requestLayout();
        }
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
        if (ae.xt(this.ws.getRenderRequest().m())) {
            setVisibility(8);
        }
        if ("timedown".equals(this.jy.oq().getType())) {
            ((TextView) this.az).setText(String.valueOf((int) Double.parseDouble(this.vl.oq())));
            return true;
        }
        ((TextView) this.az).setText(((int) Double.parseDouble(this.vl.oq())) + "s");
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget
    public void up() {
        if (!TextUtils.equals("skip-with-countdowns-video-countdown", this.jy.oq().getType()) && !TextUtils.equals("skip-with-time-countdown", this.jy.oq().getType())) {
            super.up();
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.ae, this.tl);
        layoutParams.gravity = 8388627;
        if (com.bytedance.sdk.component.adexpress.r.j()) {
            layoutParams.leftMargin = this.g;
        }
        layoutParams.setMarginStart(layoutParams.leftMargin);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }
}
