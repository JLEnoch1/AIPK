package com.bytedance.sdk.openadsdk.mediation.ad.j.j.j;

import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.mediation.ad.IMediationDislikeCallback;
import com.bytedance.sdk.openadsdk.mediation.ad.MediationAdDislike;
import defpackage.xy4;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class xt implements MediationAdDislike {
    private final Function<SparseArray<Object>, Object> j;

    public xt(Function<SparseArray<Object>, Object> function) {
        this.j = function == null ? xy4.e : function;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.MediationAdDislike
    public void setDislikeCallback(IMediationDislikeCallback iMediationDislikeCallback) {
        SparseArray sparseArray = new SparseArray(1);
        sparseArray.put(-99999987, 270033);
        sparseArray.put(-99999985, Void.class);
        sparseArray.put(0, new com.bytedance.sdk.openadsdk.mediation.ad.j.j.xt.xt(iMediationDislikeCallback));
        this.j.apply(sparseArray);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.MediationAdDislike
    public void showDislikeDialog() {
        SparseArray sparseArray = new SparseArray(1);
        sparseArray.put(-99999987, 270032);
        sparseArray.put(-99999985, Void.class);
        this.j.apply(sparseArray);
    }
}
