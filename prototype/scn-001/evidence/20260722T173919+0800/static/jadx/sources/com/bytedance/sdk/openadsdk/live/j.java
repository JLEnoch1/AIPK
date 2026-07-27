package com.bytedance.sdk.openadsdk.live;

import android.util.SparseArray;
import com.bytedance.android.live.base.api.callback.Callback;
import defpackage.xy4;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class j implements Callback<Object> {
    private final Function<SparseArray<Object>, Object> j;

    public j(Function<SparseArray<Object>, Object> function) {
        this.j = function;
    }

    @Override // com.bytedance.android.live.base.api.callback.Callback
    public void invoke(Object obj) {
        if (this.j != null) {
            this.j.apply(xy4.a().g(0, obj).e(-99999987, 1).k().sparseArray());
        }
    }
}
