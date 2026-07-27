package com.bytedance.sdk.openadsdk.a.j.j.j;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.TTRewardVideoAd;
import com.bytedance.sdk.openadsdk.i.j.j.az;
import defpackage.xy4;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class xt implements Function<SparseArray<Object>, Object> {
    private final TTRewardVideoAd.RewardAdPlayAgainController j;

    public xt(TTRewardVideoAd.RewardAdPlayAgainController rewardAdPlayAgainController) {
        this.j = rewardAdPlayAgainController;
    }

    @Override // java.util.function.Function
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        if (this.j == null) {
            return null;
        }
        ValueSet valueSetK = xy4.j(sparseArray).k();
        if (valueSetK.intValue(-99999987) == 122101) {
            this.j.getPlayAgainCondition(valueSetK.intValue(0), new com.bytedance.sdk.openadsdk.w.j.j.j.j.j(az.j(valueSetK.objectValue(1, Object.class))));
        }
        return null;
    }
}
