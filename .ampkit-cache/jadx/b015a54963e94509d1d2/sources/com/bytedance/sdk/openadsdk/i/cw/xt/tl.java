package com.bytedance.sdk.openadsdk.i.cw.xt;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import defpackage.o95;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public abstract class tl implements Function<SparseArray<Object>, Object> {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.function.Function
    /* JADX INFO: renamed from: j */
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        PluginValueSet pluginValueSetK = o95.i(sparseArray).k();
        int iIntValue = pluginValueSetK.intValue(-99999987);
        pluginValueSetK.objectValue(-99999985, Class.class);
        if (iIntValue == -99999986) {
            return new SparseArray();
        }
        switch (iIntValue) {
            case 210101:
                j(Double.valueOf(pluginValueSetK.doubleValue(0)));
                return null;
            case 210102:
                j(Double.valueOf(pluginValueSetK.doubleValue(0)), (String) pluginValueSetK.objectValue(1, String.class), (String) pluginValueSetK.objectValue(2, String.class));
                return null;
            case 210103:
                xt(Double.valueOf(pluginValueSetK.doubleValue(0)));
                return null;
            case 210104:
                j(new com.bytedance.sdk.openadsdk.i.cw.j.xt((Function) pluginValueSetK.objectValue(0, Function.class)));
                return null;
            default:
                return null;
        }
    }

    public abstract void j(com.bytedance.sdk.openadsdk.i.cw.j.xt xtVar);

    public abstract void j(Double d);

    public abstract void j(Double d, String str, String str2);

    public abstract void xt(Double d);
}
