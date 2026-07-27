package com.bytedance.sdk.openadsdk.i.cw.xt;

import android.graphics.Bitmap;
import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import defpackage.o95;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public abstract class g extends oq {
    private SparseArray<Object> j;

    private SparseArray<Object> s() {
        return super.u_();
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.oq, com.bytedance.sdk.openadsdk.i.cw.xt.jy, com.bytedance.sdk.openadsdk.i.cw.xt.tl, java.util.function.Function
    /* JADX INFO: renamed from: j */
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        PluginValueSet pluginValueSetK = o95.i(sparseArray).k();
        int iIntValue = pluginValueSetK.intValue(-99999987);
        pluginValueSetK.objectValue(-99999985, Class.class);
        if (iIntValue == -99999986) {
            return u_();
        }
        if (iIntValue != 140111) {
            switch (iIntValue) {
                case 170101:
                    j(pluginValueSetK.booleanValue(0));
                    break;
                case 170102:
                    j((Bitmap) pluginValueSetK.objectValue(0, Bitmap.class), pluginValueSetK.intValue(1));
                    break;
                case 170103:
                    j(new com.bytedance.sdk.openadsdk.f.j.xt.j.j((Function) pluginValueSetK.objectValue(0, Function.class)));
                    break;
                default:
                    return super.apply(sparseArray);
            }
        } else {
            Function function = (Function) pluginValueSetK.objectValue(0, Function.class);
            j(pluginValueSetK.intValue(1) == 1 ? new com.bytedance.sdk.openadsdk.mediation.ad.j.xt.j.up(function) : new com.bytedance.sdk.openadsdk.ch.j.xt.j.cw(function));
        }
        return null;
    }

    public abstract void j(Bitmap bitmap, int i);

    public abstract void j(com.bytedance.sdk.openadsdk.f.j.xt.j.j jVar);

    public abstract void j(boolean z);

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.oq, com.bytedance.sdk.openadsdk.i.cw.xt.jy
    public SparseArray<Object> u_() {
        SparseArray<Object> sparseArray = this.j;
        if (sparseArray != null) {
            return sparseArray;
        }
        SparseArray<Object> sparseArrayS = s();
        this.j = sparseArrayS;
        return sparseArrayS;
    }
}
