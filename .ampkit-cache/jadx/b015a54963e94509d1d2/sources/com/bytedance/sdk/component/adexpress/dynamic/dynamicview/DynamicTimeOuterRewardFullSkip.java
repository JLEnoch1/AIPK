package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.bytedance.sdk.component.adexpress.dynamic.cw.tl;
import com.bytedance.sdk.component.utils.kt;

/* JADX INFO: loaded from: classes2.dex */
public class DynamicTimeOuterRewardFullSkip extends DynamicBaseWidgetImp implements com.bytedance.sdk.component.adexpress.dynamic.cw {
    private boolean j;

    public DynamicTimeOuterRewardFullSkip(Context context, DynamicRootView dynamicRootView, tl tlVar) {
        super(context, dynamicRootView, tlVar);
        if (dynamicRootView.getRenderRequest() != null) {
            this.j = dynamicRootView.getRenderRequest().av();
        }
        this.ae = this.tl;
        ImageView imageView = new ImageView(context);
        this.az = imageView;
        imageView.setTag(Integer.valueOf(getClickArea()));
        addView(this.az, getWidgetLayoutParams());
        dynamicRootView.setTimeOutListener(this);
        if (dynamicRootView.getRenderRequest() == null || dynamicRootView.getRenderRequest().l()) {
            return;
        }
        this.az.setVisibility(8);
        setVisibility(8);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.cw
    public void j(CharSequence charSequence, boolean z, int i, boolean z2) {
        int i2 = 0;
        if (!z && !z2) {
            i2 = 8;
        }
        setVisibility(i2);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.r
    public boolean tl() {
        Drawable drawableCw;
        super.tl();
        ((ImageView) this.az).setScaleType(ImageView.ScaleType.CENTER_CROP);
        Drawable drawableJ = com.bytedance.sdk.component.adexpress.r.r.j(getContext(), this.vl);
        if (drawableJ != null) {
            ((ImageView) this.az).setBackground(drawableJ);
        }
        if (this.j) {
            drawableCw = kt.cw(getContext(), "tt_close_btn");
        } else {
            drawableCw = kt.cw(getContext(), "tt_skip_btn");
            if (drawableCw != null) {
                drawableCw.setAutoMirrored(true);
            }
        }
        if (drawableCw != null) {
            ((ImageView) this.az).setImageDrawable(drawableCw);
        }
        setVisibility(8);
        return true;
    }
}
