package com.bytedance.sdk.openadsdk.mediation.ad.j.xt.xt;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import defpackage.o95;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public abstract class r implements Function<SparseArray<Object>, Object> {
    private PluginValueSet j;

    public abstract String ae();

    public abstract long cw();

    public abstract String g();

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
            if (iIntValue == 271047) {
                return tl();
            }
            if (iIntValue == 271051) {
                return g();
            }
            switch (iIntValue) {
            }
            return null;
        }
        PluginValueSet pluginValueSet = this.j;
        if (pluginValueSet != null) {
            return pluginValueSet.sparseArray();
        }
        PluginValueSet pluginValueSetQv = qv();
        this.j = pluginValueSetQv;
        return pluginValueSetQv.sparseArray();
    }

    public abstract String j();

    public abstract String m();

    public abstract Map<String, Object> oq();

    protected PluginValueSet qv() {
        return o95.a().k();
    }

    public abstract String r();

    public abstract String tl();

    public abstract Map<String, String> up();

    public abstract String xt();
}
