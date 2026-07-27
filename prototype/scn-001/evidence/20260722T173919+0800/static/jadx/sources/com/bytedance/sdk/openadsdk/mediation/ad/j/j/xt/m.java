package com.bytedance.sdk.openadsdk.mediation.ad.j.j.xt;

import android.util.SparseArray;
import android.view.View;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.mediation.ad.MediationExpressRenderListener;
import defpackage.xy4;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class m implements Function<SparseArray<Object>, Object> {
    private final MediationExpressRenderListener j;

    public m(MediationExpressRenderListener mediationExpressRenderListener) {
        this.j = mediationExpressRenderListener;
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
            case 142101:
                this.j.onRenderSuccess((View) valueSetK.objectValue(0, View.class), valueSetK.floatValue(1), valueSetK.floatValue(2), valueSetK.booleanValue(3));
                return null;
            case 142102:
                this.j.onRenderFail((View) valueSetK.objectValue(0, View.class), valueSetK.stringValue(1), valueSetK.intValue(2));
                return null;
            case 142103:
                this.j.onAdClick();
                return null;
            case 142104:
                this.j.onAdShow();
                return null;
            default:
                return null;
        }
    }
}
