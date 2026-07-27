package com.bytedance.sdk.openadsdk.mediation.xt.j.xt;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.i.j.j.az;
import com.bytedance.sdk.openadsdk.mediation.IMediationDrawAdTokenCallback;
import defpackage.xy4;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class j implements Function<SparseArray<Object>, Object> {
    private final IMediationDrawAdTokenCallback j;

    public j(IMediationDrawAdTokenCallback iMediationDrawAdTokenCallback) {
        this.j = iMediationDrawAdTokenCallback;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.function.Function
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        if (this.j == null) {
            return null;
        }
        ValueSet valueSetK = xy4.j(sparseArray).k();
        int iIntValue = valueSetK.intValue(-99999987);
        valueSetK.objectValue(-99999985, Class.class);
        switch (iIntValue) {
            case 270029:
                this.j.onAdTokenLoaded(valueSetK.stringValue(0), new com.bytedance.sdk.openadsdk.mediation.xt.j.j.j(az.j(valueSetK.objectValue(1, Object.class))));
                return null;
            case 270030:
                this.j.onAdTokenLoadedFail(valueSetK.intValue(0), valueSetK.stringValue(1));
                return null;
            default:
                return null;
        }
    }
}
