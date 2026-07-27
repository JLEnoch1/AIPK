package com.bytedance.sdk.openadsdk.mediation.xt.j;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.i.j.j.az;
import com.bytedance.sdk.openadsdk.mediation.ad.MediationAdDislike;
import defpackage.xy4;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class xt implements Function<SparseArray<Object>, Object> {
    private final MediationAdDislike j;

    public xt(MediationAdDislike mediationAdDislike) {
        this.j = mediationAdDislike;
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
            case 270032:
                this.j.showDislikeDialog();
                return null;
            case 270033:
                this.j.setDislikeCallback(new j(az.j(valueSetK.objectValue(0, Object.class))));
                return null;
            default:
                return null;
        }
    }
}
