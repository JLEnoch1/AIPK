package com.efs.sdk.memleaksdk.monitor.internal;

import com.efs.sdk.memleaksdk.monitor.internal.ba;
import defpackage.pn1;

/* JADX INFO: loaded from: classes3.dex */
public final class ch {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f8696a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ba.a.AbstractC0394a.b f8697b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f8698c;

    public ch(ba.a.AbstractC0394a.b bVar, int i) {
        pn1.f(bVar, "record");
        this.f8697b = bVar;
        this.f8698c = i;
    }

    private final long b(int i, byte[] bArr) {
        int i2 = i + 1 + 1;
        return ((bArr[i] & 255) << 24) | ((bArr[r0] & 255) << 16) | ((bArr[i2] & 255) << 8) | (bArr[i2 + 1] & 255);
    }

    private final long c(int i, byte[] bArr) {
        int i2 = i + 1;
        long j = (((long) bArr[i]) & 255) << 56;
        int i3 = i2 + 1;
        int i4 = i3 + 1;
        long j2 = j | ((((long) bArr[i2]) & 255) << 48) | ((((long) bArr[i3]) & 255) << 40);
        int i5 = i4 + 1;
        long j3 = j2 | ((((long) bArr[i4]) & 255) << 32);
        int i6 = i5 + 1;
        long j4 = j3 | ((((long) bArr[i5]) & 255) << 24);
        int i7 = i6 + 1;
        long j5 = j4 | ((((long) bArr[i6]) & 255) << 16);
        int i8 = i7 + 1;
        return (((long) bArr[i8]) & 255) | j5 | ((((long) bArr[i7]) & 255) << 8);
    }

    public final long a() {
        long jA;
        int i = this.f8698c;
        if (i == 1) {
            jA = this.f8697b.f8563a[this.f8696a];
        } else if (i == 2) {
            jA = a(this.f8696a, this.f8697b.f8563a);
        } else if (i == 4) {
            jA = b(this.f8696a, this.f8697b.f8563a);
        } else {
            if (i != 8) {
                throw new IllegalStateException("ID Length must be 1, 2, 4, or 8".toString());
            }
            jA = c(this.f8696a, this.f8697b.f8563a);
        }
        this.f8696a += this.f8698c;
        return jA;
    }

    public final void a(int i) {
        this.f8696a += i;
    }

    private final long a(int i, byte[] bArr) {
        return ((bArr[i] & 255) << 8) | (bArr[i + 1] & 255);
    }
}
