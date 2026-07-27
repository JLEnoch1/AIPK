package com.bytedance.sdk.openadsdk.core.wq;

import com.bykv.vk.openvk.api.proto.PluginValueSet;
import java.util.function.LongSupplier;

/* JADX INFO: loaded from: classes3.dex */
public abstract class j extends r implements LongSupplier {
    @Override // com.bytedance.sdk.openadsdk.core.wq.r
    public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        if (i == 0) {
            j();
            return null;
        }
        if (i != 1) {
            return null;
        }
        xt();
        return null;
    }

    @Override // java.util.function.LongSupplier
    public long getAsLong() {
        return -99999981L;
    }

    public abstract void j();

    public abstract void xt();
}
