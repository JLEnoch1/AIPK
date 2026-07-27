package com.bytedance.sdk.openadsdk.i;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import defpackage.o95;

/* JADX INFO: loaded from: classes3.dex */
public class j {
    private String cw;
    private boolean j;
    private PluginValueSet r;
    private int xt;

    public j(SparseArray<Object> sparseArray) {
        if (sparseArray != null) {
            PluginValueSet pluginValueSetK = o95.i(sparseArray).k();
            this.j = pluginValueSetK.booleanValue(-999903);
            this.xt = pluginValueSetK.intValue(-999900);
            this.cw = pluginValueSetK.stringValue(-999901);
            this.r = o95.i((SparseArray) pluginValueSetK.objectValue(-999902, SparseArray.class)).k();
        }
    }

    public String cw() {
        return this.cw;
    }

    public boolean j() {
        return this.j;
    }

    public PluginValueSet r() {
        return this.r;
    }

    public int xt() {
        return this.xt;
    }
}
