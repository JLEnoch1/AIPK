package com.google.common.collect;

/* JADX INFO: loaded from: classes.dex */
class p extends z {
    static final p INSTANCE = new p();
    private static final long serialVersionUID = 0;

    private p() {
        super(a0.of(), 0);
    }

    private Object readResolve() {
        return INSTANCE;
    }
}
