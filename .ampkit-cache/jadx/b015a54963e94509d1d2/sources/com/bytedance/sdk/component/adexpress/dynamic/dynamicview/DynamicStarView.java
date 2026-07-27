package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.cw.tl;
import com.bytedance.sdk.component.adexpress.widget.TTRatingBar2;

/* JADX INFO: loaded from: classes2.dex */
public class DynamicStarView extends DynamicBaseWidgetImp {
    private int j;

    public DynamicStarView(Context context, DynamicRootView dynamicRootView, tl tlVar) {
        super(context, dynamicRootView, tlVar);
        this.j = 0;
        TTRatingBar2 tTRatingBar2 = new TTRatingBar2(context, null);
        this.az = tTRatingBar2;
        tTRatingBar2.setTag(Integer.valueOf(getClickArea()));
        addView(this.az, getWidgetLayoutParams());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp
    protected FrameLayout.LayoutParams getWidgetLayoutParams() {
        int iJ = (int) ((com.bytedance.sdk.component.adexpress.r.tl.j(com.bytedance.sdk.component.adexpress.r.getContext(), this.vl.up()) * 5.0f) + com.bytedance.sdk.component.adexpress.r.tl.j(com.bytedance.sdk.component.adexpress.r.getContext(), this.vl.cw() + com.bytedance.sdk.component.adexpress.r.tl.j(com.bytedance.sdk.component.adexpress.r.getContext(), this.vl.r())));
        if (this.ae > iJ && 4 == this.vl.tl()) {
            this.j = (this.ae - iJ) / 2;
        }
        this.ae = iJ;
        return new FrameLayout.LayoutParams(this.ae, this.tl);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.r
    public boolean tl() {
        DynamicRootView dynamicRootView;
        super.tl();
        double dJy = this.vl.jy();
        if (com.bytedance.sdk.component.adexpress.r.j() && (dJy < 0.0d || dJy > 5.0d || ((dynamicRootView = this.ws) != null && dynamicRootView.getRenderRequest() != null && this.ws.getRenderRequest().jy() != 4))) {
            this.az.setVisibility(8);
            return true;
        }
        double d = (dJy < 0.0d || dJy > 5.0d) ? 5.0d : dJy;
        this.az.setVisibility(0);
        ((TTRatingBar2) this.az).j(d, this.vl.ae(), (int) this.vl.up(), ((int) com.bytedance.sdk.component.adexpress.r.tl.j(this.qv, this.vl.xt())) + ((int) com.bytedance.sdk.component.adexpress.r.tl.j(this.qv, this.vl.j())) + ((int) com.bytedance.sdk.component.adexpress.r.tl.j(this.qv, this.vl.up())));
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget
    public void up() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.ae, this.tl);
        layoutParams.topMargin = this.oq;
        int i = this.g + this.j;
        layoutParams.leftMargin = i;
        layoutParams.setMarginStart(i);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }
}
