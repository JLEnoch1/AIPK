package com.efs.sdk.memleaksdk.monitor.internal;

import com.efs.sdk.memleaksdk.monitor.internal.ba;
import com.efs.sdk.memleaksdk.monitor.internal.cb;
import defpackage.hw;
import defpackage.iy0;
import defpackage.ok0;
import defpackage.pn1;

/* JADX INFO: loaded from: classes3.dex */
public final class ci {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f8699a = new a(0);
    private static final int e = br.BOOLEAN.i;
    private static final int f = br.CHAR.i;
    private static final int g = br.FLOAT.i;
    private static final int h = br.DOUBLE.i;
    private static final int i = br.BYTE.i;
    private static final int j = br.SHORT.i;
    private static final int k = br.INT.i;
    private static final int l = br.LONG.i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f8700b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ba.a.AbstractC0394a.b f8701c;
    private final int d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(byte b2) {
            this();
        }
    }

    public ci(ba.a.AbstractC0394a.b bVar, int i2) {
        pn1.f(bVar, "record");
        this.f8701c = bVar;
        this.d = i2;
    }

    private final long a() {
        int iC;
        int i2 = this.d;
        if (i2 == 1) {
            iC = c();
        } else if (i2 == 2) {
            iC = e();
        } else {
            if (i2 != 4) {
                if (i2 == 8) {
                    return f();
                }
                throw new IllegalArgumentException("ID Length must be 1, 2, 4, or 8");
            }
            iC = d();
        }
        return iC;
    }

    private final boolean b() {
        byte[] bArr = this.f8701c.f8563a;
        int i2 = this.f8700b;
        byte b2 = bArr[i2];
        this.f8700b = i2 + 1;
        return b2 != ((byte) 0);
    }

    private final byte c() {
        byte[] bArr = this.f8701c.f8563a;
        int i2 = this.f8700b;
        byte b2 = bArr[i2];
        this.f8700b = i2 + 1;
        return b2;
    }

    private final int d() {
        int iB = ce.b(this.f8701c.f8563a, this.f8700b);
        this.f8700b += 4;
        return iB;
    }

    private final short e() {
        short sA = ce.a(this.f8701c.f8563a, this.f8700b);
        this.f8700b += 2;
        return sA;
    }

    private final long f() {
        long jC = ce.c(this.f8701c.f8563a, this.f8700b);
        this.f8700b += 8;
        return jC;
    }

    private final float g() {
        iy0 iy0Var = iy0.f22900a;
        return Float.intBitsToFloat(d());
    }

    private final double h() {
        ok0 ok0Var = ok0.f24857a;
        return Double.longBitsToDouble(f());
    }

    private final char i() {
        String str = new String(this.f8701c.f8563a, this.f8700b, 2, hw.d);
        this.f8700b += 2;
        return str.charAt(0);
    }

    public final cb a(ba.a.AbstractC0394a.C0395a.C0396a c0396a) {
        pn1.f(c0396a, "field");
        int i2 = c0396a.f8559b;
        if (i2 == 2) {
            return new cb.i(a());
        }
        if (i2 == e) {
            return new cb.a(b());
        }
        if (i2 == f) {
            return new cb.c(i());
        }
        if (i2 == g) {
            return new cb.f(g());
        }
        if (i2 == h) {
            return new cb.e(h());
        }
        if (i2 == i) {
            return new cb.b(c());
        }
        if (i2 == j) {
            return new cb.j(e());
        }
        if (i2 == k) {
            return new cb.g(d());
        }
        if (i2 == l) {
            return new cb.h(f());
        }
        throw new IllegalStateException("Unknown type " + c0396a.f8559b);
    }
}
