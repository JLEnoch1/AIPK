package com.bytedance.sdk.openadsdk.i.j.j;

import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.TTAdDislike;
import defpackage.xy4;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class ae implements TTAdDislike {
    private final Function<SparseArray<Object>, Object> j;

    public ae(Function<SparseArray<Object>, Object> function) {
        this.j = function == null ? xy4.e : function;
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdDislike
    public boolean isShow() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(-99999987, 240105);
        sparseArray.put(-99999985, Boolean.class);
        Boolean bool = (Boolean) this.j.apply(sparseArray);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdDislike
    public void resetDislikeStatus() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(-99999987, 240104);
        sparseArray.put(-99999985, Void.class);
        this.j.apply(sparseArray);
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdDislike
    public void setDislikeInteractionCallback(TTAdDislike.DislikeInteractionCallback dislikeInteractionCallback) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(-99999987, 240102);
        sparseArray.put(-99999985, Void.class);
        sparseArray.put(0, new com.bytedance.sdk.openadsdk.kt.j.j.j.j(dislikeInteractionCallback));
        this.j.apply(sparseArray);
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdDislike
    public void setDislikeSource(String str) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(-99999987, 240103);
        sparseArray.put(-99999985, Void.class);
        sparseArray.put(0, str);
        this.j.apply(sparseArray);
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdDislike
    public void showDislikeDialog() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(-99999987, 240101);
        sparseArray.put(-99999985, Void.class);
        this.j.apply(sparseArray);
    }
}
