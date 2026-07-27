package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import com.bytedance.component.sdk.annotation.ColorInt;
import com.bytedance.sdk.component.adexpress.dynamic.cw.tl;

/* JADX INFO: loaded from: classes2.dex */
public class DynamicRoot extends DynamicBaseWidgetImp {
    public xt j;

    public DynamicRoot(Context context, DynamicRootView dynamicRootView, tl tlVar) {
        super(context, dynamicRootView, tlVar);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget
    protected GradientDrawable getDrawable() {
        xt xtVar = new xt();
        this.j = xtVar;
        return xtVar;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget
    protected xt j(Bitmap bitmap) {
        j jVar = new j(bitmap, this.j);
        this.j = jVar;
        return jVar;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.r
    public boolean tl() {
        return super.tl();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget
    protected GradientDrawable j(GradientDrawable.Orientation orientation, @ColorInt int[] iArr) {
        xt xtVar = new xt(orientation, iArr);
        this.j = xtVar;
        return xtVar;
    }
}
