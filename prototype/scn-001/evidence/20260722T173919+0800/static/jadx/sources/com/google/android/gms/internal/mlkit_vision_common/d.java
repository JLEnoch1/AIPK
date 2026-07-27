package com.google.android.gms.internal.mlkit_vision_common;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
class d extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Object[] f10944a = new Object[4];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f10945b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f10946c;

    d(int i) {
    }

    private final void b(int i) {
        Object[] objArr = this.f10944a;
        int length = objArr.length;
        if (length >= i) {
            if (this.f10946c) {
                this.f10944a = (Object[]) objArr.clone();
                this.f10946c = false;
                return;
            }
            return;
        }
        int i2 = length + (length >> 1) + 1;
        if (i2 < i) {
            int iHighestOneBit = Integer.highestOneBit(i - 1);
            i2 = iHighestOneBit + iHighestOneBit;
        }
        if (i2 < 0) {
            i2 = Integer.MAX_VALUE;
        }
        this.f10944a = Arrays.copyOf(objArr, i2);
        this.f10946c = false;
    }

    public final d a(Object obj) {
        obj.getClass();
        b(this.f10945b + 1);
        Object[] objArr = this.f10944a;
        int i = this.f10945b;
        this.f10945b = i + 1;
        objArr[i] = obj;
        return this;
    }
}
