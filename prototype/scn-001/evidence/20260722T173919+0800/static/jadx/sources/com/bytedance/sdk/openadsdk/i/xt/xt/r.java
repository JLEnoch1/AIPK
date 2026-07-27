package com.bytedance.sdk.openadsdk.i.xt.xt;

import android.content.Context;
import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.Bridge;
import com.bykv.vk.openvk.api.proto.Loader;
import com.bykv.vk.openvk.api.proto.Manager;
import com.bykv.vk.openvk.api.proto.ValueSet;
import defpackage.xy4;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class r implements Bridge, Manager {
    private final Function<SparseArray<Object>, Object> j;

    public r(Function<SparseArray<Object>, Object> function) {
        this.j = function;
    }

    @Override // com.bykv.vk.openvk.api.proto.Caller
    public <T> T call(int i, ValueSet valueSet, Class<T> cls) {
        if (this.j == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.i.xt.j jVar = new com.bytedance.sdk.openadsdk.i.xt.j(valueSet);
        jVar.put(-99999987, Integer.valueOf(i));
        jVar.put(-99999985, cls);
        T t = (T) com.bytedance.sdk.openadsdk.i.xt.cw.j.xt(this.j.apply(jVar));
        return t != null ? t : (T) xy4.e.apply(jVar);
    }

    @Override // com.bykv.vk.openvk.api.proto.Manager
    public Loader createLoader(Context context) {
        if (this.j == null) {
            return null;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(-99999987, -999800);
        sparseArray.put(-99999985, Function.class);
        sparseArray.put(-998000, context);
        Object objApply = this.j.apply(sparseArray);
        if (objApply instanceof Function) {
            return new cw((Function) objApply);
        }
        return null;
    }

    @Override // com.bykv.vk.openvk.api.proto.Manager
    public Bridge getBridge(int i) {
        if (this.j == null) {
            return null;
        }
        SparseArray sparseArray = new SparseArray();
        if (i == 1) {
            i = 999801;
        }
        sparseArray.put(-99999987, Integer.valueOf(i));
        sparseArray.put(-99999985, Function.class);
        Object objApply = this.j.apply(sparseArray);
        if (objApply instanceof Function) {
            return new com.bytedance.sdk.openadsdk.i.xt.xt((Function) objApply);
        }
        return null;
    }

    @Override // com.bykv.vk.openvk.api.proto.Bridge
    public ValueSet values() {
        if (this.j == null) {
            return null;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(-99999987, -99999986);
        sparseArray.put(-99999985, SparseArray.class);
        Object objApply = this.j.apply(sparseArray);
        if (objApply instanceof SparseArray) {
            return com.bytedance.sdk.openadsdk.i.xt.cw.j.xt((SparseArray<Object>) objApply);
        }
        return null;
    }
}
