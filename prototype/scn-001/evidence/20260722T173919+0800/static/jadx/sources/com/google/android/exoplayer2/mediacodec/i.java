package com.google.android.exoplayer2.mediacodec;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f9548a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f9549b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9550c = 0;
    private int[] d = new int[16];
    private int e;

    public i() {
        this.e = r0.length - 1;
    }

    private void c() {
        int[] iArr = this.d;
        int length = iArr.length << 1;
        if (length < 0) {
            throw new IllegalStateException();
        }
        int[] iArr2 = new int[length];
        int length2 = iArr.length;
        int i = this.f9548a;
        int i2 = length2 - i;
        System.arraycopy(iArr, i, iArr2, 0, i2);
        System.arraycopy(this.d, 0, iArr2, i2, i);
        this.f9548a = 0;
        this.f9549b = this.f9550c - 1;
        this.d = iArr2;
        this.e = iArr2.length - 1;
    }

    public void a(int i) {
        if (this.f9550c == this.d.length) {
            c();
        }
        int i2 = (this.f9549b + 1) & this.e;
        this.f9549b = i2;
        this.d[i2] = i;
        this.f9550c++;
    }

    public void b() {
        this.f9548a = 0;
        this.f9549b = -1;
        this.f9550c = 0;
    }

    public boolean d() {
        return this.f9550c == 0;
    }

    public int e() {
        int i = this.f9550c;
        if (i == 0) {
            throw new NoSuchElementException();
        }
        int[] iArr = this.d;
        int i2 = this.f9548a;
        int i3 = iArr[i2];
        this.f9548a = (i2 + 1) & this.e;
        this.f9550c = i - 1;
        return i3;
    }
}
