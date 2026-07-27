package com.bytedance.sdk.openadsdk.mediation.xt.j.j;

import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.mediation.IMediationDrawTokenInfo;
import defpackage.xy4;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class j implements IMediationDrawTokenInfo {
    private final Function<SparseArray<Object>, Object> j;

    public j(Function<SparseArray<Object>, Object> function) {
        this.j = function == null ? xy4.e : function;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.IMediationDrawTokenInfo
    public void loadDrawAdByAdm(String str, TTAdNative.DrawFeedAdListener drawFeedAdListener) {
        SparseArray sparseArray = new SparseArray(3);
        sparseArray.put(-99999987, 270031);
        sparseArray.put(-99999985, Void.class);
        sparseArray.put(0, str);
        sparseArray.put(1, new com.bytedance.sdk.openadsdk.tj.j.j.j.j(drawFeedAdListener));
        this.j.apply(sparseArray);
    }
}
