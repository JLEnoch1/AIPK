package com.bytedance.msdk.api.r.j.xt.j;

import android.view.View;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.vl;

/* JADX INFO: loaded from: classes2.dex */
public abstract class j extends com.bytedance.msdk.api.r.j.xt.xt.j {
    public final View j() {
        try {
            return xt();
        } catch (Exception e) {
            vl.j(e);
            return null;
        }
    }

    @Nullable
    public abstract View xt();
}
