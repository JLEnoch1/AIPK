package com.bytedance.sdk.openadsdk.core.ugeno.component.skip;

import android.content.Context;
import androidx.annotation.NonNull;
import com.bytedance.adsdk.ugeno.xt.cw;

/* JADX INFO: loaded from: classes3.dex */
public class j extends cw<CycleSkipView> {
    public j(@NonNull Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.xt.cw
    /* JADX INFO: renamed from: ae, reason: merged with bridge method [inline-methods] */
    public CycleSkipView j() {
        return new CycleSkipView(this.xt);
    }

    @Override // com.bytedance.adsdk.ugeno.xt.cw
    public void xt() {
        super.xt();
    }

    public void xt(int i, int i2) {
        T t = this.up;
        if (t != 0) {
            ((CycleSkipView) t).j(i, i2);
        }
    }
}
