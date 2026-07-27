package com.google.android.gms.internal.common;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Object[] f10616a = new Object[4];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f10617b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f10618c;

    a(int i) {
    }

    @CanIgnoreReturnValue
    public final a a(Object obj) {
        obj.getClass();
        int i = this.f10617b + 1;
        Object[] objArr = this.f10616a;
        int length = objArr.length;
        if (length < i) {
            int i2 = length + (length >> 1) + 1;
            if (i2 < i) {
                int iHighestOneBit = Integer.highestOneBit(i - 1);
                i2 = iHighestOneBit + iHighestOneBit;
            }
            if (i2 < 0) {
                i2 = Integer.MAX_VALUE;
            }
            this.f10616a = Arrays.copyOf(objArr, i2);
            this.f10618c = false;
        } else if (this.f10618c) {
            this.f10616a = (Object[]) objArr.clone();
            this.f10618c = false;
        }
        Object[] objArr2 = this.f10616a;
        int i3 = this.f10617b;
        this.f10617b = i3 + 1;
        objArr2[i3] = obj;
        return this;
    }
}
