package com.bytedance.sdk.gromore.init;

import android.content.Context;
import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.sdk.openadsdk.core.la;
import defpackage.o95;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public class oq implements Function<SparseArray<Object>, Object> {
    private ae cw;
    private la j;
    private r xt = new r();

    public oq(la laVar) {
        this.j = laVar;
        this.cw = new ae(this.j);
    }

    @Override // java.util.function.Function
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        PluginValueSet pluginValueSetK = o95.i(sparseArray).k();
        int iIntValue = pluginValueSetK.intValue(-99999987);
        if (iIntValue == -99999986) {
            la laVar = this.j;
            if (laVar != null) {
                return laVar.j();
            }
        } else if (iIntValue != -999800) {
            if (iIntValue == 8303 || iIntValue == 999801) {
                if (iIntValue == 8303) {
                    com.bytedance.msdk.j.up.cw.xt("TMe", "initRequestCondition getBridge");
                    return this.xt;
                }
                if (this.j != null) {
                    return this.cw;
                }
            }
        } else if (this.j != null) {
            Context context = (Context) pluginValueSetK.objectValue(-998000, Context.class);
            return new m(context, this.j.j(context));
        }
        return null;
    }
}
