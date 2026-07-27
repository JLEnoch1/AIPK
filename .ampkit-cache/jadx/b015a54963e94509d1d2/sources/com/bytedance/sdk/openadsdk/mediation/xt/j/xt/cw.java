package com.bytedance.sdk.openadsdk.mediation.xt.j.xt;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.i.j.j.az;
import com.bytedance.sdk.openadsdk.mediation.IMediationNativeAdTokenCallback;
import defpackage.xy4;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class cw implements Function<SparseArray<Object>, Object> {
    private final IMediationNativeAdTokenCallback j;

    public cw(IMediationNativeAdTokenCallback iMediationNativeAdTokenCallback) {
        this.j = iMediationNativeAdTokenCallback;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.function.Function
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        if (this.j == null) {
            return null;
        }
        ValueSet valueSetK = xy4.j(sparseArray).k();
        switch (valueSetK.intValue(-99999987)) {
            case 270026:
                this.j.onAdTokenLoaded(valueSetK.stringValue(0), new com.bytedance.sdk.openadsdk.mediation.xt.j.j.cw(az.j(valueSetK.objectValue(1, Object.class))));
                return null;
            case 270027:
                this.j.onAdTokenLoadedFail(valueSetK.intValue(0), valueSetK.stringValue(1));
                return null;
            default:
                return null;
        }
    }
}
