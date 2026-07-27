package com.bytedance.sdk.component.adexpress.dynamic.interact;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.bytedance.sdk.component.adexpress.widget.CircleLongPressView;

/* JADX INFO: loaded from: classes2.dex */
public class xt implements ae {
    private CircleLongPressView j;

    public xt(Context context, DynamicBaseWidget dynamicBaseWidget, com.bytedance.sdk.component.adexpress.dynamic.cw.ae aeVar) {
        this.j = new CircleLongPressView(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.r.tl.j(context, 180.0f), (int) com.bytedance.sdk.component.adexpress.r.tl.j(context, 180.0f));
        layoutParams.gravity = 17;
        this.j.setLayoutParams(layoutParams);
        this.j.setGuideText(aeVar.q());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.ae
    public void j() {
        this.j.j();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.ae
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public CircleLongPressView cw() {
        return this.j;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.ae
    public void xt() {
        this.j.xt();
    }
}
