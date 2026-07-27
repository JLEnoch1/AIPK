package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
class b0 extends c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Object[] f10658a = new Object[4];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f10659b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f10660c;

    b0(int i) {
    }

    private final void d(int i) {
        Object[] objArr = this.f10658a;
        int length = objArr.length;
        if (length >= i) {
            if (this.f10660c) {
                this.f10658a = (Object[]) objArr.clone();
                this.f10660c = false;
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
        this.f10658a = Arrays.copyOf(objArr, i2);
        this.f10660c = false;
    }

    public final b0 b(Object obj) {
        obj.getClass();
        d(this.f10659b + 1);
        Object[] objArr = this.f10658a;
        int i = this.f10659b;
        this.f10659b = i + 1;
        objArr[i] = obj;
        return this;
    }

    public final c0 c(Iterable iterable) {
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            d(this.f10659b + collection.size());
            if (collection instanceof zzcn) {
                this.f10659b = ((zzcn) collection).zza(this.f10658a, this.f10659b);
                return this;
            }
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            a(it.next());
        }
        return this;
    }
}
