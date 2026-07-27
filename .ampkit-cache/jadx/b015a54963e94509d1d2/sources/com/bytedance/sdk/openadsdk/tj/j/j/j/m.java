package com.bytedance.sdk.openadsdk.tj.j.j.j;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.i.j.j.az;
import com.bytedance.sdk.openadsdk.i.j.j.ws;
import defpackage.xy4;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class m implements Function<SparseArray<Object>, Object> {
    private final TTAdNative.RewardVideoAdListener j;

    public m(TTAdNative.RewardVideoAdListener rewardVideoAdListener) {
        this.j = rewardVideoAdListener;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.function.Function
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        ValueSet valueSetK;
        if (this.j != null && (valueSetK = xy4.j(sparseArray).k()) != null) {
            switch (valueSetK.intValue(-99999987)) {
                case 124101:
                    this.j.onError(valueSetK.intValue(0), valueSetK.stringValue(1));
                    break;
                case 124102:
                    this.j.onRewardVideoAdLoad(new ws(az.j(valueSetK.objectValue(0, Object.class))));
                    break;
                case 124103:
                    this.j.onRewardVideoCached(new ws(az.j(valueSetK.objectValue(0, Object.class))));
                    break;
                case 124104:
                    this.j.onRewardVideoCached();
                    break;
            }
        }
        return null;
    }
}
