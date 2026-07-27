package com.google.android.exoplayer2.util;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f4767a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4768b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f4769c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int[] f4770d = new int[16];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f4771e;

    public m() {
        this.f4771e = r0.length - 1;
    }

    private void c() {
        int[] iArr = this.f4770d;
        int length = iArr.length << 1;
        if (length < 0) {
            throw new IllegalStateException();
        }
        int[] iArr2 = new int[length];
        int length2 = iArr.length;
        int i6 = this.f4767a;
        int i7 = length2 - i6;
        System.arraycopy(iArr, i6, iArr2, 0, i7);
        System.arraycopy(this.f4770d, 0, iArr2, i7, i6);
        this.f4767a = 0;
        this.f4768b = this.f4769c - 1;
        this.f4770d = iArr2;
        this.f4771e = iArr2.length - 1;
    }

    public void a(int i6) {
        if (this.f4769c == this.f4770d.length) {
            c();
        }
        int i7 = (this.f4768b + 1) & this.f4771e;
        this.f4768b = i7;
        this.f4770d[i7] = i6;
        this.f4769c++;
    }

    public void b() {
        this.f4767a = 0;
        this.f4768b = -1;
        this.f4769c = 0;
    }

    public boolean d() {
        return this.f4769c == 0;
    }

    public int e() {
        int i6 = this.f4769c;
        if (i6 == 0) {
            throw new NoSuchElementException();
        }
        int[] iArr = this.f4770d;
        int i7 = this.f4767a;
        int i8 = iArr[i7];
        this.f4767a = (i7 + 1) & this.f4771e;
        this.f4769c = i6 - 1;
        return i8;
    }
}
