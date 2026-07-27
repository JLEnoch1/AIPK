package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.sdk.component.adexpress.dynamic.cw.tl;
import com.bytedance.sdk.component.adexpress.widget.DislikeView;
import com.bytedance.sdk.component.utils.kt;

/* JADX INFO: loaded from: classes2.dex */
public class DynamicDislike extends DynamicBaseWidgetImp {
    public DynamicDislike(Context context, DynamicRootView dynamicRootView, tl tlVar) {
        super(context, dynamicRootView, tlVar);
        if (com.bytedance.sdk.component.adexpress.r.j()) {
            this.az = new ImageView(context);
        } else {
            this.az = new DislikeView(context);
        }
        this.az.setTag(3);
        addView(this.az, getWidgetLayoutParams());
        dynamicRootView.setDislikeView(this.az);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.r
    public boolean tl() {
        super.tl();
        if (com.bytedance.sdk.component.adexpress.r.j()) {
            Drawable drawableJ = com.bytedance.sdk.component.adexpress.r.r.j(getContext(), this.vl);
            if (drawableJ != null) {
                this.az.setBackground(drawableJ);
            }
            int iUp = kt.up(getContext(), "tt_close_btn");
            if (iUp > 0) {
                ((ImageView) this.az).setImageResource(iUp);
            }
            ((ImageView) this.az).setScaleType(ImageView.ScaleType.FIT_XY);
            return true;
        }
        int iJ = (int) com.bytedance.sdk.component.adexpress.r.tl.j(this.qv, this.vl.i());
        View view = this.az;
        if (view instanceof DislikeView) {
            ((DislikeView) view).setRadius((int) com.bytedance.sdk.component.adexpress.r.tl.j(this.qv, this.vl.az()));
            ((DislikeView) this.az).setStrokeWidth(iJ);
            ((DislikeView) this.az).setStrokeColor(this.vl.av());
            ((DislikeView) this.az).setBgColor(this.vl.l());
            ((DislikeView) this.az).setDislikeColor(this.vl.ae());
            ((DislikeView) this.az).setDislikeWidth((int) com.bytedance.sdk.component.adexpress.r.tl.j(this.qv, 1.0f));
        }
        return true;
    }
}
