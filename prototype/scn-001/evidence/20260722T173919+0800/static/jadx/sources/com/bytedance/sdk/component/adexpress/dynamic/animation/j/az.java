package com.bytedance.sdk.component.adexpress.dynamic.animation.j;

import android.animation.ObjectAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class az extends r {
    public az(View view, com.bytedance.sdk.component.adexpress.dynamic.cw.j jVar) {
        super(view, jVar);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.j.r
    List<ObjectAnimator> j() {
        float f;
        float fJ = com.bytedance.sdk.component.adexpress.r.tl.j(com.bytedance.sdk.component.adexpress.r.getContext(), this.xt.m());
        float fJ2 = com.bytedance.sdk.component.adexpress.r.tl.j(com.bytedance.sdk.component.adexpress.r.getContext(), this.xt.ae());
        float f2 = 0.0f;
        if ("reverse".equals(this.xt.av())) {
            f2 = fJ;
            f = fJ2;
            fJ = 0.0f;
            fJ2 = 0.0f;
        } else {
            f = 0.0f;
        }
        if (com.bytedance.sdk.component.adexpress.r.cw.j(this.cw.getContext())) {
            fJ = -fJ;
            f2 = -f2;
        }
        this.cw.setTranslationX(fJ);
        this.cw.setTranslationY(fJ2);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.cw, "translationX", fJ, f2).setDuration((int) (this.xt.oq() * 1000.0d));
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.cw, "translationY", fJ2, f).setDuration((int) (this.xt.oq() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(j(duration));
        arrayList.add(j(duration2));
        return arrayList;
    }
}
