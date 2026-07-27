package com.bytedance.sdk.openadsdk.mediation.ad.j.j.xt;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.i.j.j.az;
import com.bytedance.sdk.openadsdk.mediation.ad.IMediationNativeToBannerListener;
import defpackage.xy4;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class cw implements Function<SparseArray<Object>, Object> {
    private final IMediationNativeToBannerListener j;

    public cw(IMediationNativeToBannerListener iMediationNativeToBannerListener) {
        this.j = iMediationNativeToBannerListener;
    }

    @Override // java.util.function.Function
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        if (this.j == null) {
            return null;
        }
        ValueSet valueSetK = xy4.j(sparseArray).k();
        if (valueSetK.intValue(-99999987) != 266013) {
            return null;
        }
        return this.j.getMediationBannerViewFromNativeAd(new com.bytedance.sdk.openadsdk.mediation.ad.j.j.j.j(az.j(valueSetK.objectValue(0, Object.class))));
    }
}
