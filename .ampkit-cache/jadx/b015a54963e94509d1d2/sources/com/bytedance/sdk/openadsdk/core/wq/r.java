package com.bytedance.sdk.openadsdk.core.wq;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import defpackage.o95;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public abstract class r implements Function<SparseArray<Object>, Object> {
    public abstract <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls);

    @Override // java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        PluginValueSet pluginValueSetK = o95.i(sparseArray).k();
        return applyFunction(pluginValueSetK.intValue(-99999987, 0), pluginValueSetK, (Class) pluginValueSetK.objectValue(-99999985, Class.class));
    }
}
