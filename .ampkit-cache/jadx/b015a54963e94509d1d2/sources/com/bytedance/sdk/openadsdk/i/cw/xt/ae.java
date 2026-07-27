package com.bytedance.sdk.openadsdk.i.cw.xt;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import defpackage.o95;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ae implements Function<SparseArray<Object>, Object> {
    public abstract boolean cw();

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
            return new SparseArray();
        }
        switch (iIntValue) {
            case 240101:
                j();
                return null;
            case 240102:
                j(new com.bytedance.sdk.openadsdk.kt.j.xt.j.j((Function) pluginValueSetK.objectValue(0, Function.class)));
                return null;
            case 240103:
                j((String) pluginValueSetK.objectValue(0, String.class));
                return null;
            case 240104:
                xt();
                return null;
            case 240105:
                return Boolean.class.cast(Boolean.valueOf(cw()));
            default:
                return null;
        }
    }

    public abstract void j();

    public abstract void j(com.bytedance.sdk.openadsdk.kt.j.xt.j.j jVar);

    public abstract void j(String str);

    public abstract void xt();
}
