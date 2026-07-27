package com.bytedance.sdk.openadsdk.ch.j.j.j;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.TTNativeAd;
import defpackage.xy4;
import java.util.function.Function;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class xt implements Function<SparseArray<Object>, Object> {
    private final TTNativeAd.EasyPlayWidgetListener j;

    public xt(TTNativeAd.EasyPlayWidgetListener easyPlayWidgetListener) {
        this.j = easyPlayWidgetListener;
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
            case 144101:
                this.j.onInfo((JSONObject) valueSetK.objectValue(0, JSONObject.class));
                return null;
            case 144102:
                return this.j.getEstimatedInteractionArea();
            case 144103:
                this.j.onCanRenderSuccess((JSONObject) valueSetK.objectValue(0, JSONObject.class));
                return null;
            case 144104:
                this.j.onCanRenderFail((JSONObject) valueSetK.objectValue(0, JSONObject.class));
                return null;
            case 144105:
                this.j.onClose();
                return null;
            default:
                return null;
        }
    }
}
