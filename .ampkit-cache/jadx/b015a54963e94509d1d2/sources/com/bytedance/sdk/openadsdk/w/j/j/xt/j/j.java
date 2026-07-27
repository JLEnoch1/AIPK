package com.bytedance.sdk.openadsdk.w.j.j.xt.j;

import android.os.Bundle;
import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import defpackage.o95;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public abstract class j implements Function<SparseArray<Object>, Object> {
    private PluginValueSet j;

    private PluginValueSet j() {
        return o95.a().k();
    }

    public abstract void j(Bundle bundle);

    @Override // java.util.function.Function
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        PluginValueSet pluginValueSetK = o95.i(sparseArray).k();
        int iIntValue = pluginValueSetK.intValue(-99999987);
        pluginValueSetK.objectValue(-99999985, Class.class);
        if (iIntValue != -99999986) {
            if (iIntValue == 123101) {
                j((Bundle) pluginValueSetK.objectValue(0, Bundle.class));
            }
            return null;
        }
        PluginValueSet pluginValueSet = this.j;
        if (pluginValueSet != null) {
            return pluginValueSet.sparseArray();
        }
        PluginValueSet pluginValueSetJ = j();
        this.j = pluginValueSetJ;
        return pluginValueSetJ.sparseArray();
    }
}
