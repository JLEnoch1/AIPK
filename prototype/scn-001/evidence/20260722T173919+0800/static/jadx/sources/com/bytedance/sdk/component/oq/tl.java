package com.bytedance.sdk.component.oq;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes2.dex */
public class tl<V> extends FutureTask<V> implements Comparable<tl<V>> {
    private int j;
    private int xt;

    public tl(Callable<V> callable, int i, int i2) {
        super(callable);
        this.j = i == -1 ? 5 : i;
        this.xt = i2;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public int compareTo(tl tlVar) {
        if (j() < tlVar.j()) {
            return 1;
        }
        return j() > tlVar.j() ? -1 : 0;
    }

    public int j() {
        return this.j;
    }

    public tl(Runnable runnable, V v, int i, int i2) {
        super(runnable, v);
        this.j = i == -1 ? 5 : i;
        this.xt = i2;
    }
}
