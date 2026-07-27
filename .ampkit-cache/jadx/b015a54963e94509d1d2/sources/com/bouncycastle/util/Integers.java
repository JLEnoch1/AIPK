package com.bouncycastle.util;

/* JADX INFO: loaded from: classes2.dex */
public class Integers {
    public static int rotateLeft(int i, int i2) {
        return (i >>> (-i2)) ^ (i << i2);
    }

    public static int rotateRight(int i, int i2) {
        return (i << (-i2)) ^ (i >>> i2);
    }

    public static Integer valueOf(int i) {
        return new Integer(i);
    }
}
