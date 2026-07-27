package com.bytedance.sdk.openadsdk.api;

import android.content.Context;
import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.Bridge;
import com.bykv.vk.openvk.api.proto.Loader;
import com.bykv.vk.openvk.api.proto.Manager;
import com.bykv.vk.openvk.api.proto.ValueSet;
import defpackage.xy4;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class cw implements Manager {
    private final Function<SparseArray<Object>, Object> j;

    public cw(Function<SparseArray<Object>, Object> function) {
        this.j = function == null ? xy4.e : function;
    }

    @Override // com.bykv.vk.openvk.api.proto.Manager
    public Loader createLoader(Context context) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(-99999987, -999800);
        sparseArray.put(-998000, context);
        sparseArray.put(-99999985, Function.class);
        return new xt((Function) this.j.apply(sparseArray));
    }

    @Override // com.bykv.vk.openvk.api.proto.Manager
    public Bridge getBridge(int i) {
        return null;
    }

    public Function<SparseArray<Object>, Object> j(int i) {
        SparseArray sparseArray = new SparseArray();
        if (i == 1) {
            i = 999801;
        }
        sparseArray.put(-99999987, Integer.valueOf(i));
        Object objApply = this.j.apply(sparseArray);
        if (objApply instanceof Function) {
            return (Function) objApply;
        }
        return null;
    }

    @Override // com.bykv.vk.openvk.api.proto.Manager
    public ValueSet values() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(-99999987, -99999986);
        Object objApply = this.j.apply(sparseArray);
        if (objApply instanceof SparseArray) {
            return xy4.j((SparseArray) objApply).k();
        }
        return null;
    }
}
