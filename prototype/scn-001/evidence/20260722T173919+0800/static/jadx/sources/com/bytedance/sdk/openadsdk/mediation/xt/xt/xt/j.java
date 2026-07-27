package com.bytedance.sdk.openadsdk.mediation.xt.xt.xt;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import defpackage.o95;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public abstract class j implements Function<SparseArray<Object>, Object> {
    private PluginValueSet j;

    private PluginValueSet xt() {
        return o95.a().k();
    }

    public PluginValueSet j() {
        PluginValueSet pluginValueSet = this.j;
        if (pluginValueSet != null) {
            return pluginValueSet;
        }
        PluginValueSet pluginValueSetXt = xt();
        this.j = pluginValueSetXt;
        return pluginValueSetXt;
    }

    public abstract void j(String str, com.bytedance.sdk.openadsdk.tj.j.xt.j.xt xtVar);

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
            return j().sparseArray();
        }
        if (iIntValue == 270031) {
            j((String) pluginValueSetK.objectValue(0, String.class), new com.bytedance.sdk.openadsdk.tj.j.xt.j.xt((Function) pluginValueSetK.objectValue(1, Function.class)));
        }
        return null;
    }
}
