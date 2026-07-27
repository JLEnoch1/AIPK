package com.bytedance.sdk.openadsdk.w.j.j.j.j;

import android.os.Bundle;
import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.TTRewardVideoAd;
import defpackage.xy4;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class j implements TTRewardVideoAd.RewardAdPlayAgainController.Callback {
    private final Function<SparseArray<Object>, Object> j;

    public j(Function<SparseArray<Object>, Object> function) {
        this.j = function == null ? xy4.e : function;
    }

    @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdPlayAgainController.Callback
    public void onConditionReturn(Bundle bundle) {
        SparseArray sparseArray = new SparseArray(3);
        sparseArray.put(-99999987, 123101);
        sparseArray.put(-99999985, Void.class);
        sparseArray.put(0, bundle);
        this.j.apply(sparseArray);
    }
}
