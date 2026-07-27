package com.bytedance.sdk.openadsdk.mediation.ad.j.j.xt;

import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.mediation.ad.MediationShakeViewListener;
import defpackage.xy4;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class ae implements Function<SparseArray<Object>, Object> {
    private final MediationShakeViewListener j;

    public ae(MediationShakeViewListener mediationShakeViewListener) {
        this.j = mediationShakeViewListener;
    }

    @Override // java.util.function.Function
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        if (this.j != null && xy4.j(sparseArray).k().intValue(-99999987) == 270012) {
            this.j.onDismissed();
        }
        return null;
    }
}
