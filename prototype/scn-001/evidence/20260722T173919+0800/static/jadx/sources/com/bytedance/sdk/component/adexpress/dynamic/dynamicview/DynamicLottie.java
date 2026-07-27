package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.dynamic.cw.m;
import com.bytedance.sdk.component.adexpress.dynamic.cw.tl;
import com.bytedance.sdk.component.adexpress.widget.DynamicLottieView;

/* JADX INFO: loaded from: classes2.dex */
public class DynamicLottie extends DynamicBaseWidgetImp {
    String j;
    tl xt;

    public DynamicLottie(Context context, DynamicRootView dynamicRootView, tl tlVar, String str) {
        super(context, dynamicRootView, tlVar);
        this.j = str;
        this.xt = tlVar;
        DynamicLottieView lottieView = getLottieView();
        if (lottieView != null) {
            addView(lottieView, getWidgetLayoutParams());
        }
    }

    private DynamicLottieView getLottieView() {
        tl tlVar = this.jy;
        if (tlVar == null || tlVar.oq() == null || this.qv == null || TextUtils.isEmpty(this.j)) {
            return null;
        }
        m mVarUp = this.jy.oq().up();
        String strAq = mVarUp != null ? mVarUp.aq() : "";
        if (TextUtils.isEmpty(strAq)) {
            return null;
        }
        String str = this.j + "static/lotties/" + strAq + ".json";
        DynamicLottieView dynamicLottieView = new DynamicLottieView(this.qv);
        dynamicLottieView.setImageLottieTosPath(str);
        dynamicLottieView.g();
        return dynamicLottieView;
    }
}
