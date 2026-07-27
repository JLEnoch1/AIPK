package com.bytedance.embedapplog;

/* JADX INFO: loaded from: classes2.dex */
abstract class wf<T> {
    private volatile T j;

    wf() {
    }

    protected abstract T j(Object... objArr);

    public final T xt(Object... objArr) {
        if (this.j == null) {
            synchronized (this) {
                if (this.j == null) {
                    this.j = j(objArr);
                }
            }
        }
        return this.j;
    }
}
