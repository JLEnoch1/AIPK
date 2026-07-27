package com.bytedance.sdk.openadsdk.live.j;

import android.util.SparseArray;
import com.bytedance.android.live.base.api.ILiveHostActionParam;
import defpackage.xy4;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class xt implements ILiveHostActionParam {
    private Function<SparseArray<Object>, Object> j;

    public xt(Function<SparseArray<Object>, Object> function) {
        this.j = function;
    }

    @Override // com.bytedance.android.live.base.api.ILiveHostActionParam
    public void logEvent(boolean z, String str, String str2, Map<String, String> map) {
        if (this.j != null) {
            this.j.apply(xy4.a().i(0, z).h(1, str).h(2, str2).g(3, map).e(-99999987, 1).k().sparseArray());
        }
    }
}
