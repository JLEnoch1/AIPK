package com.bytedance.sdk.openadsdk.mediation.xt.j.xt;

import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.mediation.IMediationPreloadRequestInfo;
import defpackage.xy4;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class r implements Function<SparseArray<Object>, Object> {
    private final IMediationPreloadRequestInfo j;

    public r(IMediationPreloadRequestInfo iMediationPreloadRequestInfo) {
        this.j = iMediationPreloadRequestInfo;
    }

    @Override // java.util.function.Function
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        if (this.j == null) {
            return null;
        }
        switch (xy4.j(sparseArray).k().intValue(-99999987)) {
            case 271044:
                return Integer.class.cast(Integer.valueOf(this.j.getAdType()));
            case 271045:
                SparseArray<Object> sparseArrayJ = com.bytedance.sdk.openadsdk.i.j.cw.xt.j(this.j.getAdSlot());
                return sparseArrayJ != null ? sparseArrayJ : new SparseArray();
            case 271046:
                return this.j.getPrimeRitList();
            default:
                return xy4.e.apply(sparseArray);
        }
    }
}
