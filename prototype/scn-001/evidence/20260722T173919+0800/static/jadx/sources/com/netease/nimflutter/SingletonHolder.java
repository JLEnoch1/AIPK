package com.netease.nimflutter;

import defpackage.pn1;
import defpackage.s31;

/* JADX INFO: loaded from: classes4.dex */
public class SingletonHolder<T, A, B> {
    private final s31<A, B, T> creator;
    private volatile T instance;

    /* JADX WARN: Multi-variable type inference failed */
    public SingletonHolder(s31<? super A, ? super B, ? extends T> s31Var) {
        pn1.f(s31Var, "creator");
        this.creator = s31Var;
    }

    public final T getInstance(A a2, B b2) {
        T tInvoke;
        T t = this.instance;
        if (t != null) {
            return t;
        }
        synchronized (this) {
            tInvoke = this.instance;
            if (tInvoke == null) {
                tInvoke = this.creator.invoke(a2, b2);
                this.instance = tInvoke;
            }
        }
        return tInvoke;
    }
}
