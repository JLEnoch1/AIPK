package com.bytedance.msdk.m.xt;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public class cw {
    private final PluginValueSet j;

    private cw(PluginValueSet pluginValueSet) {
        this.j = pluginValueSet;
    }

    public static cw j(PluginValueSet pluginValueSet) {
        return new cw(pluginValueSet);
    }

    private boolean xt() {
        PluginValueSet pluginValueSet = this.j;
        return (pluginValueSet == null || pluginValueSet.isEmpty()) ? false : true;
    }

    public Function<SparseArray<Object>, Object> j() {
        if (xt()) {
            return (Function) this.j.objectValue(8301, Function.class);
        }
        return null;
    }
}
