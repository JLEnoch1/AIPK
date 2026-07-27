package com.bytedance.sdk.openadsdk.core.qv.j;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.sdk.openadsdk.core.h;
import defpackage.o95;
import defpackage.ph5;
import java.util.Map;
import java.util.function.LongSupplier;

/* JADX INFO: loaded from: classes3.dex */
public abstract class r extends com.bytedance.sdk.openadsdk.core.wq.r implements ph5, LongSupplier {
    @Override // com.bytedance.sdk.openadsdk.core.wq.r
    public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        if (pluginValueSet != null && i == 223901) {
            if (!com.bytedance.sdk.openadsdk.i.cw.r.j(h.xt)) {
                pluginValueSet = o95.i((SparseArray) pluginValueSet.objectValue(-99999979, SparseArray.class)).k();
            }
            if (pluginValueSet != null) {
                return (T) com.bytedance.sdk.openadsdk.i.r.j().j(223902, j((Map) o95.i((SparseArray) pluginValueSet.objectValue(-999902, SparseArray.class)).k().objectValue(223902, Map.class))).xt();
            }
        }
        return null;
    }

    @Override // java.util.function.LongSupplier
    public long getAsLong() {
        return -99999981L;
    }

    public abstract /* synthetic */ Map<String, Object> j(Map<String, Object> map);
}
