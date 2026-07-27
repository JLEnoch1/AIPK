package com.bytedance.pangle.tl;

/* JADX INFO: loaded from: classes2.dex */
public class i extends Exception {
    public final int j;

    public i(int i, String str) {
        super(str);
        this.j = i;
    }

    public i(int i, String str, Throwable th) {
        super(str, th);
        this.j = i;
    }
}
