package com.bytedance.sdk.openadsdk.i.xt;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.Bridge;
import com.bykv.vk.openvk.api.proto.ValueSet;
import defpackage.xy4;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class cw implements Function<SparseArray<Object>, Object> {
    private final Bridge j;

    public cw(Bridge bridge) {
        this.j = bridge;
    }

    @Override // java.util.function.Function
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        Object objCall;
        if (sparseArray == null || this.j == null) {
            return xy4.e.apply(sparseArray);
        }
        int iIntValue = ((Integer) sparseArray.get(-99999987)).intValue();
        Class cls = (Class) sparseArray.get(-99999985);
        if (iIntValue == -99999977) {
            Bridge bridge = this.j;
            return (!(bridge instanceof xt) || (objCall = bridge.call(-99999977, xy4.f27907c, Object.class)) == null) ? this.j : objCall;
        }
        if (iIntValue != -99999986) {
            return com.bytedance.sdk.openadsdk.i.xt.cw.j.j(this.j.call(iIntValue, com.bytedance.sdk.openadsdk.i.xt.cw.j.xt(sparseArray), cls));
        }
        ValueSet valueSetValues = this.j.values();
        if (valueSetValues == null) {
            return null;
        }
        return new j(valueSetValues);
    }
}
