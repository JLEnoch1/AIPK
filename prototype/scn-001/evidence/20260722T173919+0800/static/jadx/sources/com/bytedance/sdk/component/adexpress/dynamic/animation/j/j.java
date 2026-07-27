package com.bytedance.sdk.component.adexpress.dynamic.animation.j;

import android.animation.ObjectAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class j extends r {
    public j(View view, com.bytedance.sdk.component.adexpress.dynamic.cw.j jVar) {
        super(view, jVar);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.j.r
    List<ObjectAnimator> j() {
        float fW = this.xt.w() / 100.0f;
        float fMi = this.xt.mi() / 100.0f;
        if ("reverse".equals(this.xt.av()) && this.xt.ws() <= 0.0d) {
            fMi = fW;
            fW = fMi;
        }
        this.cw.setAlpha(fW);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.cw, "alpha", fW, fMi).setDuration((int) (this.xt.oq() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(j(duration));
        return arrayList;
    }
}
