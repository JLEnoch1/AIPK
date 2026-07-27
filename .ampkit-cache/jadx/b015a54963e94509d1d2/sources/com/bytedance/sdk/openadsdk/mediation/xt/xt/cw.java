package com.bytedance.sdk.openadsdk.mediation.xt.xt;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import defpackage.o95;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public abstract class cw implements Function<SparseArray<Object>, Object> {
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
        if (iIntValue == -99999986) {
            return cw().sparseArray();
        }
        switch (iIntValue) {
            case 268013:
                j(pluginValueSetK.intValue(0), (String) pluginValueSetK.objectValue(1, String.class));
                return null;
            case 268014:
                j();
                return null;
            case 268015:
                xt();
                return null;
            default:
                return null;
        }
    }

    public abstract void j();

    public abstract void j(int i, String str);

    public abstract void xt();
}
