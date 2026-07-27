package com.bytedance.sdk.openadsdk.mediation.ad.j.xt.xt;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import defpackage.o95;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public abstract class xt implements Function<SparseArray<Object>, Object> {
    private PluginValueSet j;

    private PluginValueSet az() {
        return o95.a().k();
    }

    public abstract int ae();

    public abstract int cw();

    public abstract int g();

    public abstract int j();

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
            switch (iIntValue) {
            }
            return null;
        }
        PluginValueSet pluginValueSet = this.j;
        if (pluginValueSet != null) {
            return pluginValueSet.sparseArray();
        }
        PluginValueSet pluginValueSetAz = az();
        this.j = pluginValueSetAz;
        return pluginValueSetAz.sparseArray();
    }

    public abstract int jy();

    public abstract int m();

    public abstract int oq();

    public abstract int qv();

    public abstract int r();

    public abstract int tl();

    public abstract int up();

    public abstract int vl();

    public abstract Map<String, Integer> ws();

    public abstract int xt();
}
