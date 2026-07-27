package com.bytedance.sdk.openadsdk.core.j;

import android.os.Looper;
import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.core.tj;
import com.bytedance.sdk.openadsdk.i.cw.xt.jy;
import java.util.List;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class ae extends com.bytedance.sdk.openadsdk.tj.j.xt.j.up implements xt {
    private long j;

    public ae(Function<SparseArray<Object>, Object> function) {
        super(function);
        this.j = System.currentTimeMillis();
    }

    @Override // com.bytedance.sdk.openadsdk.core.j.xt
    public long xt() {
        return this.j;
    }

    @Override // com.bytedance.sdk.openadsdk.tj.j.xt.j.up
    public void j(final int i, final String str) {
        if (str == null) {
            str = "未知异常";
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            super.j(i, str);
        } else {
            tj.m().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.j.ae.1
                @Override // java.lang.Runnable
                public void run() {
                    ae.super.j(i, str);
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.tj.j.xt.j.up
    public void j(final List<jy> list) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            super.j(list);
        } else {
            tj.m().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.j.ae.2
                @Override // java.lang.Runnable
                public void run() {
                    ae.super.j(list);
                }
            });
        }
    }
}
