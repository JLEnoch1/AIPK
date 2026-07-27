package com.bytedance.sdk.openadsdk.core.qv.j;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.sdk.openadsdk.core.h;
import defpackage.al5;
import defpackage.dz4;
import defpackage.ly4;
import defpackage.o95;
import defpackage.w95;
import java.util.function.Function;
import java.util.function.LongSupplier;

/* JADX INFO: loaded from: classes3.dex */
public abstract class up extends com.bytedance.sdk.openadsdk.core.wq.r implements ly4, LongSupplier {
    private void onItemClick(Function<SparseArray<Object>, Object> function, Function<SparseArray<Object>, Object> function2, Function<SparseArray<Object>, Object> function3) {
        onItemClick();
    }

    @Override // com.bytedance.sdk.openadsdk.core.wq.r
    public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        if (pluginValueSet == null) {
            return null;
        }
        if (!com.bytedance.sdk.openadsdk.i.cw.r.j(h.xt)) {
            pluginValueSet = o95.i((SparseArray) pluginValueSet.objectValue(-99999979, SparseArray.class)).k();
        }
        if (i == 223200 && pluginValueSet != null) {
            PluginValueSet pluginValueSetK = o95.i((SparseArray) pluginValueSet.objectValue(-999902, SparseArray.class)).k();
            onItemClick((Function<SparseArray<Object>, Object>) pluginValueSetK.objectValue(223201, Function.class), (Function<SparseArray<Object>, Object>) pluginValueSetK.objectValue(223202, Function.class), (Function<SparseArray<Object>, Object>) pluginValueSetK.objectValue(223203, Function.class));
        }
        return null;
    }

    @Override // java.util.function.LongSupplier
    public long getAsLong() {
        return -99999981L;
    }

    public abstract void onItemClick();

    @Override // defpackage.ly4
    public void onItemClick(dz4 dz4Var, al5 al5Var, w95 w95Var) {
        onItemClick();
    }
}
