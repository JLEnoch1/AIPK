package com.bytedance.sdk.gromore.init;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.la;
import com.bytedance.sdk.openadsdk.core.wq.j.r;
import defpackage.o95;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public class ae extends com.bytedance.sdk.openadsdk.core.wq.r {
    private final la j;
    private tl xt;

    public ae(la laVar) {
        this.j = laVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.wq.r
    public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        Object objApply;
        if (i == -99999986) {
            la laVar = this.j;
            if (laVar != null) {
                return (T) laVar.j();
            }
        } else if (i == 6) {
            Bundle bundle = pluginValueSet != null ? (Bundle) pluginValueSet.objectValue(10, Bundle.class) : null;
            Class cls2 = pluginValueSet != null ? (Class) pluginValueSet.objectValue(9, Class.class) : null;
            if (bundle != null && TextUtils.equals(bundle.getString("mediation_manager"), "mediation_manager")) {
                if (this.xt == null) {
                    this.xt = new tl();
                }
                return (T) this.xt;
            }
            if (com.bytedance.sdk.openadsdk.core.wq.j.r.j(cls2, bundle)) {
                la laVar2 = this.j;
                if (laVar2 != null) {
                    Object objApply2 = laVar2.apply(pluginValueSet.sparseArray());
                    if (objApply2 instanceof r.j) {
                        return (T) com.bytedance.sdk.openadsdk.core.wq.j.r.j(new g((r.j) objApply2), cls2, bundle);
                    }
                }
                return null;
            }
            la laVar3 = this.j;
            if (laVar3 != null) {
                return (T) laVar3.apply(pluginValueSet.sparseArray());
            }
        } else if (i == 4) {
            Object objObjectValue = pluginValueSet != null ? pluginValueSet.objectValue(8, Object.class) : null;
            if (h.m() && (objObjectValue instanceof Function)) {
                Function function = (Function) objObjectValue;
                PluginValueSet pluginValueSetK = o95.i(com.bytedance.sdk.openadsdk.i.cw.j((Function<SparseArray<Object>, Object>) function)).k();
                if (pluginValueSetK != null && pluginValueSetK.intValue(10000) == 1 && (objApply = function.apply(com.bytedance.sdk.openadsdk.i.r.j().j(5).j(Object.class).xt())) != null) {
                    com.bytedance.msdk.core.j.qv().j(objApply);
                }
            }
            la laVar4 = this.j;
            if (laVar4 != null) {
                return (T) laVar4.apply(pluginValueSet.sparseArray());
            }
        } else {
            la laVar5 = this.j;
            if (laVar5 != null) {
                return (T) laVar5.apply(pluginValueSet.sparseArray());
            }
        }
        return null;
    }
}
