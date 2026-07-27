package com.bytedance.sdk.component.adexpress.widget;

import android.content.Context;
import android.text.TextUtils;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.adexpress.dynamic.cw.oq;

/* JADX INFO: loaded from: classes2.dex */
public class ClickSlideUpShakeView extends SlideUpView {
    private ShakeClickView j;

    public ClickSlideUpShakeView(Context context, oq oqVar, boolean z, int i) {
        super(context);
        j(context, oqVar, z, i);
    }

    private void j(Context context, oq oqVar, boolean z, int i) {
        ShakeClickView shakeClickView = new ShakeClickView(context, com.bytedance.sdk.component.adexpress.cw.j.cw(context), oqVar, z, i);
        this.j = shakeClickView;
        addView(shakeClickView);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14);
        layoutParams.addRule(12);
        this.j.setLayoutParams(layoutParams);
    }

    public ShakeClickView getShakeView() {
        return this.j;
    }

    public void setShakeText(String str) {
        if (this.j == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            this.j.setShakeText("");
        } else {
            this.j.setShakeText(str);
        }
    }
}
