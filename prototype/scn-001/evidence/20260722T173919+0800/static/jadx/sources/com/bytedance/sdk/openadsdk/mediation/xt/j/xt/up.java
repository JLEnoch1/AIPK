package com.bytedance.sdk.openadsdk.mediation.xt.j.xt;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.mediation.MediationAppDialogClickListener;
import defpackage.xy4;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class up implements Function<SparseArray<Object>, Object> {
    private final MediationAppDialogClickListener j;

    public up(MediationAppDialogClickListener mediationAppDialogClickListener) {
        this.j = mediationAppDialogClickListener;
    }

    @Override // java.util.function.Function
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        if (this.j == null) {
            return null;
        }
        ValueSet valueSetK = xy4.j(sparseArray).k();
        if (valueSetK.intValue(-99999987) == 270025) {
            this.j.onButtonClick(valueSetK.intValue(0));
        }
        return null;
    }
}
