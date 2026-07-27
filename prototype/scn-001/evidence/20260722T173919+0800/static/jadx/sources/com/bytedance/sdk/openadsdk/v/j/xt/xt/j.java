package com.bytedance.sdk.openadsdk.v.j.xt.xt;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import defpackage.o95;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public abstract class j implements Function<SparseArray<Object>, Object> {
    private PluginValueSet j;

    private PluginValueSet m() {
        return o95.a().k();
    }

    public abstract void cw();

    public abstract void cw(long j);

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
            return up().sparseArray();
        }
        switch (iIntValue) {
            case 162101:
                return j();
            case 162102:
                xt();
                return null;
            case 162103:
                j(pluginValueSetK.longValue(0));
                return null;
            case 162104:
                xt(pluginValueSetK.longValue(0));
                return null;
            case 162105:
                cw();
                return null;
            case 162106:
                cw(pluginValueSetK.longValue(0));
                return null;
            case 162107:
                r();
                return null;
            case 162108:
                j(pluginValueSetK.intValue(0), pluginValueSetK.intValue(1));
                return null;
            case 162109:
                j(pluginValueSetK.longValue(0), pluginValueSetK.intValue(1), pluginValueSetK.intValue(2));
                return null;
            default:
                return null;
        }
    }

    public abstract String j();

    public abstract void j(int i, int i2);

    public abstract void j(long j);

    public abstract void j(long j, int i, int i2);

    public abstract void r();

    public PluginValueSet up() {
        PluginValueSet pluginValueSet = this.j;
        if (pluginValueSet != null) {
            return pluginValueSet;
        }
        PluginValueSet pluginValueSetM = m();
        this.j = pluginValueSetM;
        return pluginValueSetM;
    }

    public abstract void xt();

    public abstract void xt(long j);
}
