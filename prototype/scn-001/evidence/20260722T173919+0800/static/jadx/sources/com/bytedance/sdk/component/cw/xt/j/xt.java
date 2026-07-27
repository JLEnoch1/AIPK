package com.bytedance.sdk.component.cw.xt.j;

/* JADX INFO: loaded from: classes2.dex */
public abstract class xt implements Runnable {
    protected final String xt;

    public xt(String str, Object... objArr) {
        this.xt = cw.j(str, objArr);
    }

    protected abstract void cw();

    @Override // java.lang.Runnable
    public final void run() {
        String name = Thread.currentThread().getName();
        Thread.currentThread().setName("csj_" + this.xt);
        try {
            cw();
        } finally {
            Thread.currentThread().setName(name);
        }
    }
}
