package com.bytedance.sdk.openadsdk.a.j.j.j;

import android.os.Bundle;
import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.TTRewardVideoAd;
import defpackage.xy4;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class j implements Function<SparseArray<Object>, Object> {
    private final TTRewardVideoAd.RewardAdInteractionListener j;

    public j(TTRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener) {
        this.j = rewardAdInteractionListener;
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
            case 121101:
                this.j.onAdShow();
                return null;
            case 121102:
                this.j.onAdVideoBarClick();
                return null;
            case 121103:
                this.j.onAdClose();
                return null;
            case 121104:
                this.j.onVideoComplete();
                return null;
            case 121105:
                this.j.onVideoError();
                return null;
            case 121106:
                this.j.onRewardVerify(valueSetK.booleanValue(0), valueSetK.intValue(1), valueSetK.stringValue(2), valueSetK.intValue(3), valueSetK.stringValue(4));
                return null;
            case 121107:
                this.j.onRewardArrived(valueSetK.booleanValue(0), valueSetK.intValue(1), (Bundle) valueSetK.objectValue(2, Bundle.class));
                return null;
            case 121108:
                this.j.onSkippedVideo();
                return null;
            default:
                return null;
        }
    }
}
