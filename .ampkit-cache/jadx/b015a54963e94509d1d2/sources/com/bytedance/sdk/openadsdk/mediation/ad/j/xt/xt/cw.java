package com.bytedance.sdk.openadsdk.mediation.ad.j.xt.xt;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import defpackage.o95;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public abstract class cw implements Function<SparseArray<Object>, Object> {
    private PluginValueSet j;

    private PluginValueSet cw() {
        return o95.a().k();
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
                return xt().sparseArray();
            case 270032:
                j();
                return null;
            case 270033:
                j(new com.bytedance.sdk.openadsdk.mediation.ad.j.xt.j.j((Function) pluginValueSetK.objectValue(0, Function.class)));
                return null;
            default:
                return null;
        }
    }

    public abstract void j();

    public abstract void j(com.bytedance.sdk.openadsdk.mediation.ad.j.xt.j.j jVar);

    public PluginValueSet xt() {
        PluginValueSet pluginValueSet = this.j;
        if (pluginValueSet != null) {
            return pluginValueSet;
        }
        PluginValueSet pluginValueSetCw = cw();
        this.j = pluginValueSetCw;
        return pluginValueSetCw;
    }
}
