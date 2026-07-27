package com.bytedance.sdk.component.adexpress.dynamic.interact;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.bytedance.sdk.component.adexpress.widget.ClickSlideUpView;
import com.bytedance.sdk.component.adexpress.widget.SlideUpView;

/* JADX INFO: loaded from: classes2.dex */
public class r extends i<ClickSlideUpView> {
    public r(Context context, DynamicBaseWidget dynamicBaseWidget, com.bytedance.sdk.component.adexpress.dynamic.cw.ae aeVar) {
        super(context, dynamicBaseWidget, aeVar);
        j(aeVar);
    }

    private void j(com.bytedance.sdk.component.adexpress.dynamic.cw.ae aeVar) {
        this.j = new ClickSlideUpView(this.xt);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = (int) com.bytedance.sdk.component.adexpress.r.tl.j(this.xt, aeVar.z());
        this.j.setLayoutParams(layoutParams);
        this.j.setSlideText(this.r.q());
        SlideUpView slideUpView = this.j;
        if (slideUpView instanceof ClickSlideUpView) {
            ((ClickSlideUpView) slideUpView).setButtonText(this.r.oq());
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.i
    protected void r() {
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.i, com.bytedance.sdk.component.adexpress.dynamic.interact.ae
    public void xt() {
        this.j.xt();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.i, com.bytedance.sdk.component.adexpress.dynamic.interact.ae
    public void j() {
        this.j.j();
    }
}
