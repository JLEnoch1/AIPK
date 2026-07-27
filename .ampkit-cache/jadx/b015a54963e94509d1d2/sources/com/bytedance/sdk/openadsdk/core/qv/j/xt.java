package com.bytedance.sdk.openadsdk.core.qv.j;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.sdk.openadsdk.core.h;
import defpackage.o95;
import defpackage.v75;
import java.util.function.LongSupplier;

/* JADX INFO: loaded from: classes3.dex */
public abstract class xt extends com.bytedance.sdk.openadsdk.core.wq.r implements v75, LongSupplier {
    @Override // com.bytedance.sdk.openadsdk.core.wq.r
    public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        if (pluginValueSet == null) {
            return null;
        }
        if (i == 223100) {
            if (!com.bytedance.sdk.openadsdk.i.cw.r.j(h.xt)) {
                pluginValueSet = o95.i((SparseArray) pluginValueSet.objectValue(-99999979, SparseArray.class)).k();
            }
            j(o95.i((SparseArray) pluginValueSet.objectValue(-999902, SparseArray.class)).k().booleanValue(223101));
        } else if (i == 223110) {
            j();
        }
        return null;
    }

    @Override // java.util.function.LongSupplier
    public long getAsLong() {
        return -99999981L;
    }

    public abstract /* synthetic */ void j();

    public abstract /* synthetic */ void j(boolean z);
}
