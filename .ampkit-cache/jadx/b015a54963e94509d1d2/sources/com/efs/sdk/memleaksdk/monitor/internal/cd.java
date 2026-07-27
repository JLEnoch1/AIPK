package com.efs.sdk.memleaksdk.monitor.internal;

import defpackage.pn1;

/* JADX INFO: loaded from: classes3.dex */
public final class cd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f8686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f8687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f8688c;
    private final int d;
    private final boolean e;

    public cd(byte[] bArr, int i, int i2, boolean z) {
        pn1.f(bArr, "array");
        this.f8688c = bArr;
        this.d = i;
        this.e = z;
        this.f8686a = i2 - 1;
    }

    public final byte a() {
        int i = this.f8687b;
        this.f8687b = i + 1;
        if (i >= 0 && this.f8686a >= i) {
            return this.f8688c[this.d + i];
        }
        throw new IllegalArgumentException(("Index " + i + " should be between 0 and " + this.f8686a).toString());
    }

    public final long b() {
        return this.e ? d() : c();
    }

    public final int c() {
        int i = this.f8687b;
        this.f8687b = i + 4;
        if (i >= 0 && i <= this.f8686a + (-3)) {
            return ce.b(this.f8688c, this.d + i);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Index ");
        sb.append(i);
        sb.append(" should be between 0 and ");
        sb.append(this.f8686a - 3);
        throw new IllegalArgumentException(sb.toString().toString());
    }

    public final long d() {
        int i = this.f8687b;
        this.f8687b = i + 8;
        if (i >= 0 && i <= this.f8686a + (-7)) {
            return ce.c(this.f8688c, this.d + i);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Index ");
        sb.append(i);
        sb.append(" should be between 0 and ");
        sb.append(this.f8686a - 7);
        throw new IllegalArgumentException(sb.toString().toString());
    }

    public final long a(int i) {
        int i2 = this.f8687b;
        this.f8687b = i2 + i;
        if (i2 >= 0 && i2 <= this.f8686a - (i + (-1))) {
            int i3 = this.d + i2;
            byte[] bArr = this.f8688c;
            int i4 = (i - 1) * 8;
            long j = 0;
            while (i4 >= 8) {
                j |= (255 & ((long) bArr[i3])) << i4;
                i4 -= 8;
                i3++;
            }
            return (((long) bArr[i3]) & 255) | j;
        }
        throw new IllegalArgumentException(("Index " + i2 + " should be between 0 and " + (this.f8686a - (i - 1))).toString());
    }
}
