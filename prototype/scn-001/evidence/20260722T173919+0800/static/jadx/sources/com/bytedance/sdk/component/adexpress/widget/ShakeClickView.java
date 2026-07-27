package com.bytedance.sdk.component.adexpress.widget;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.dynamic.cw.oq;
import com.bytedance.sdk.component.utils.kt;
import com.bytedance.sdk.component.utils.vl;

/* JADX INFO: loaded from: classes2.dex */
public class ShakeClickView extends ShakeAnimationView {
    private TextView xt;

    public ShakeClickView(Context context, View view, oq oqVar, boolean z, int i) {
        super(context, view, oqVar, z, i);
    }

    @Override // com.bytedance.sdk.component.adexpress.widget.ShakeAnimationView
    protected void j(Context context, View view) {
        addView(view);
        this.xt = (TextView) findViewById(2097610747);
    }

    @Override // com.bytedance.sdk.component.adexpress.widget.ShakeAnimationView
    public void setShakeText(String str) {
        if (this.xt == null) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            this.xt.setText(str);
            return;
        }
        try {
            this.xt.setText(kt.xt(this.xt.getContext(), "tt_splash_default_click_shake"));
        } catch (Exception e) {
            vl.r("shakeClickView", e.getMessage());
        }
    }
}
