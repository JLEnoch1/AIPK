package com.google.common.collect;

/* JADX INFO: loaded from: classes2.dex */
public abstract class u {
    protected u() {
    }

    protected abstract Object delegate();

    public String toString() {
        return delegate().toString();
    }
}
