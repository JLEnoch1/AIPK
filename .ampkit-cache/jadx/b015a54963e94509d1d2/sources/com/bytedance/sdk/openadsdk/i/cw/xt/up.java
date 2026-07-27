package com.bytedance.sdk.openadsdk.i.cw.xt;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import defpackage.o95;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public abstract class up implements Function<SparseArray<Object>, Object> {
    private PluginValueSet j;

    private PluginValueSet r() {
        return o95.a().k();
    }

    public PluginValueSet cw() {
        PluginValueSet pluginValueSet = this.j;
        if (pluginValueSet != null) {
            return pluginValueSet;
        }
        PluginValueSet pluginValueSetR = r();
        this.j = pluginValueSetR;
        return pluginValueSetR;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.function.Function
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        PluginValueSet pluginValueSetK = o95.i(sparseArray).k();
        int iIntValue = pluginValueSetK.intValue(-99999987);
        pluginValueSetK.objectValue(-99999985, Class.class);
        switch (iIntValue) {
            case -99999986:
                return cw().sparseArray();
            case 222101:
                j();
                return null;
            case 222102:
                xt();
                return null;
            default:
                return null;
        }
    }

    public abstract void j();

    public abstract void xt();
}
