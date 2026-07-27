package com.bytedance.sdk.component.adexpress.dynamic.interact;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.bytedance.sdk.component.adexpress.widget.SlideRightView;

/* JADX INFO: loaded from: classes2.dex */
public class av implements ae {
    private DynamicBaseWidget cw;
    private SlideRightView j;
    private com.bytedance.sdk.component.adexpress.dynamic.cw.ae r;
    private Context xt;

    public av(Context context, DynamicBaseWidget dynamicBaseWidget, com.bytedance.sdk.component.adexpress.dynamic.cw.ae aeVar) {
        this.xt = context;
        this.cw = dynamicBaseWidget;
        this.r = aeVar;
        r();
    }

    private void r() {
        this.j = new SlideRightView(this.xt);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, (int) com.bytedance.sdk.component.adexpress.r.tl.j(this.xt, 120.0f));
        layoutParams.gravity = 17;
        this.j.setLayoutParams(layoutParams);
        this.j.setClipChildren(false);
        this.j.setGuideText(this.r.q());
        DynamicBaseWidget dynamicBaseWidget = this.cw;
        if (dynamicBaseWidget != null) {
            this.j.setOnClickListener((View.OnClickListener) dynamicBaseWidget.getDynamicClickListener());
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.ae
    public ViewGroup cw() {
        return this.j;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.ae
    public void j() {
        SlideRightView slideRightView = this.j;
        if (slideRightView != null) {
            slideRightView.j();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.ae
    public void xt() {
        SlideRightView slideRightView = this.j;
        if (slideRightView != null) {
            slideRightView.xt();
        }
    }
}
