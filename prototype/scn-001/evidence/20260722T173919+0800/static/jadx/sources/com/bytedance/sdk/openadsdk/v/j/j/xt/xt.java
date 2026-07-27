package com.bytedance.sdk.openadsdk.v.j.j.xt;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.TTFeedAd;
import defpackage.xy4;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class xt implements Function<SparseArray<Object>, Object> {
    private final TTFeedAd.VideoRewardListener j;

    public xt(TTFeedAd.VideoRewardListener videoRewardListener) {
        this.j = videoRewardListener;
    }

    @Override // java.util.function.Function
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        if (this.j == null) {
            return null;
        }
        ValueSet valueSetK = xy4.j(sparseArray).k();
        if (valueSetK.intValue(-99999987) == 163101) {
            this.j.onFeedRewardCountDown(valueSetK.intValue(0));
        }
        return null;
    }
}
