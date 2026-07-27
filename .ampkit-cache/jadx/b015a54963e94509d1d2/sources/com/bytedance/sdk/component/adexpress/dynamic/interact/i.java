package com.bytedance.sdk.component.adexpress.dynamic.interact;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.bytedance.sdk.component.adexpress.widget.SlideUpView;

/* JADX INFO: loaded from: classes2.dex */
public class i<E extends SlideUpView> implements ae<E> {
    protected DynamicBaseWidget cw;
    protected SlideUpView j;
    protected com.bytedance.sdk.component.adexpress.dynamic.cw.ae r;
    protected int up;
    protected Context xt;

    public i(Context context, DynamicBaseWidget dynamicBaseWidget, com.bytedance.sdk.component.adexpress.dynamic.cw.ae aeVar, int i) {
        this.up = i;
        this.xt = context;
        this.cw = dynamicBaseWidget;
        this.r = aeVar;
        r();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.ae
    public void j() {
        this.j.j();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.ae
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public E cw() {
        return (E) this.j;
    }

    protected void r() {
        this.j = new SlideUpView(this.xt, this.r.nd());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) com.bytedance.sdk.component.adexpress.r.tl.j(this.xt, 200.0f));
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = (int) com.bytedance.sdk.component.adexpress.r.tl.j(this.xt, 100 - this.up);
        this.j.setLayoutParams(layoutParams);
        try {
            this.j.setGuideText(this.r.q());
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.ae
    public void xt() {
        this.j.xt();
    }

    public i(Context context, DynamicBaseWidget dynamicBaseWidget, com.bytedance.sdk.component.adexpress.dynamic.cw.ae aeVar) {
        this(context, dynamicBaseWidget, aeVar, 0);
    }
}
