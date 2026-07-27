package com.bytedance.sdk.openadsdk.core.j;

import android.os.Looper;
import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.core.tj;
import com.bytedance.sdk.openadsdk.i.cw.xt.qv;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class m extends com.bytedance.sdk.openadsdk.tj.j.xt.j.r implements xt {
    private long j;

    public m(Function<SparseArray<Object>, Object> function) {
        super(function);
        this.j = System.currentTimeMillis();
    }

    @Override // com.bytedance.sdk.openadsdk.tj.j.xt.j.r
    public void xt(final qv qvVar) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            super.xt(qvVar);
        } else {
            tj.m().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.j.m.4
                @Override // java.lang.Runnable
                public void run() {
                    m.super.xt(qvVar);
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.tj.j.xt.j.r
    public void j(final int i, final String str) {
        if (str == null) {
            str = "未知异常";
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            super.j(i, str);
        } else {
            tj.m().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.j.m.1
                @Override // java.lang.Runnable
                public void run() {
                    m.super.j(i, str);
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.j.xt
    public long xt() {
        return this.j;
    }

    @Override // com.bytedance.sdk.openadsdk.tj.j.xt.j.r
    public void j(final qv qvVar) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            super.j(qvVar);
        } else {
            tj.m().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.j.m.2
                @Override // java.lang.Runnable
                public void run() {
                    m.super.j(qvVar);
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.tj.j.xt.j.r
    public void j() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            super.j();
        } else {
            tj.m().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.j.m.3
                @Override // java.lang.Runnable
                public void run() {
                    m.super.j();
                }
            });
        }
    }
}
