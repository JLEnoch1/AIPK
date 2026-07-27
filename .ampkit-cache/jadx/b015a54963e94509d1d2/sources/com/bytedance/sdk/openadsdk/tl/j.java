package com.bytedance.sdk.openadsdk.tl;

import android.util.SparseArray;
import com.bytedance.sdk.component.utils.vl;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
public abstract class j implements xt {
    private SparseArray<Method> j = new SparseArray<>();
    private Object xt;

    @Override // com.bytedance.sdk.openadsdk.tl.xt
    public <T> T call(int i, Object... objArr) {
        Object obj;
        Method method = this.j.get(i);
        if (method == null || (obj = this.xt) == null) {
            vl.xt(j(), "call method " + i + " failed for null ");
            return null;
        }
        try {
            return obj instanceof Class ? (T) method.invoke(null, objArr) : (T) method.invoke(obj, objArr);
        } catch (Throwable th) {
            vl.xt(j(), "call method " + i + " failed: " + th.getMessage());
            return null;
        }
    }

    public abstract String j();

    @Override // com.bytedance.sdk.openadsdk.tl.xt
    public void j(int i, Method method) {
        this.j.put(i, method);
    }

    @Override // com.bytedance.sdk.openadsdk.tl.xt
    public void j(Object obj) {
        this.xt = obj;
    }
}
