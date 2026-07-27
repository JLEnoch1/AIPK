package com.efs.sdk.memleaksdk.monitor.internal;

import com.efs.sdk.memleaksdk.monitor.internal.ba;
import com.efs.sdk.memleaksdk.monitor.internal.cb;
import com.efs.sdk.memleaksdk.monitor.internal.cm;
import com.netease.nimlib.sdk.ResponseCode;
import defpackage.iy0;
import defpackage.ok0;
import defpackage.pn1;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.b0;

/* JADX INFO: loaded from: classes3.dex */
public final class cf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f8689a = new a(0);
    private static final int e = br.BOOLEAN.i;
    private static final int f = br.CHAR.i;
    private static final int g = br.FLOAT.i;
    private static final int h = br.DOUBLE.i;
    private static final int i = br.BYTE.i;
    private static final int j = br.SHORT.i;
    private static final int k = br.INT.i;
    private static final int l = br.LONG.i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f8690b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f8691c;
    private final byte[] d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(byte b2) {
            this();
        }
    }

    public cf(int i2, byte[] bArr) {
        pn1.f(bArr, "classFieldBytes");
        this.f8691c = i2;
        this.d = bArr;
    }

    private final cb a(int i2) {
        if (i2 == 2) {
            return new cb.i(g());
        }
        if (i2 == e) {
            return new cb.a(h());
        }
        if (i2 == f) {
            return new cb.c((char) e());
        }
        if (i2 == g) {
            return new cb.f(i());
        }
        if (i2 == h) {
            return new cb.e(j());
        }
        if (i2 == i) {
            return new cb.b(b());
        }
        if (i2 == j) {
            return new cb.j(e());
        }
        if (i2 == k) {
            return new cb.g(c());
        }
        if (i2 == l) {
            return new cb.h(d());
        }
        throw new IllegalStateException("Unknown type " + i2);
    }

    private final byte b() {
        byte[] bArr = this.d;
        int i2 = this.f8690b;
        this.f8690b = i2 + 1;
        return bArr[i2];
    }

    private final int c() {
        byte[] bArr = this.d;
        int i2 = this.f8690b;
        int i3 = i2 + 1;
        int i4 = i3 + 1;
        int i5 = ((bArr[i2] & 255) << 24) | ((bArr[i3] & 255) << 16);
        int i6 = i4 + 1;
        int i7 = i5 | ((bArr[i4] & 255) << 8);
        this.f8690b = i6 + 1;
        return (bArr[i6] & 255) | i7;
    }

    private final long d() {
        byte[] bArr = this.d;
        int i2 = this.f8690b;
        int i3 = i2 + 1;
        long j2 = (((long) bArr[i2]) & 255) << 56;
        int i4 = i3 + 1;
        int i5 = i4 + 1;
        long j3 = j2 | ((((long) bArr[i3]) & 255) << 48) | ((((long) bArr[i4]) & 255) << 40);
        int i6 = i5 + 1;
        long j4 = j3 | ((((long) bArr[i5]) & 255) << 32);
        int i7 = i6 + 1;
        long j5 = j4 | ((((long) bArr[i6]) & 255) << 24);
        int i8 = i7 + 1;
        long j6 = j5 | ((((long) bArr[i7]) & 255) << 16);
        int i9 = i8 + 1;
        long j7 = j6 | ((((long) bArr[i8]) & 255) << 8);
        this.f8690b = i9 + 1;
        return j7 | (((long) bArr[i9]) & 255);
    }

    private final short e() {
        byte[] bArr = this.d;
        int i2 = this.f8690b;
        int i3 = i2 + 1;
        int i4 = (bArr[i2] & 255) << 8;
        this.f8690b = i3 + 1;
        return (short) ((bArr[i3] & 255) | i4);
    }

    private final int f() {
        return b() & 255;
    }

    private final long g() {
        int iB;
        int i2 = this.f8691c;
        if (i2 == 1) {
            iB = b();
        } else if (i2 == 2) {
            iB = e();
        } else {
            if (i2 != 4) {
                if (i2 == 8) {
                    return d();
                }
                throw new IllegalArgumentException("ID Length must be 1, 2, 4, or 8");
            }
            iB = c();
        }
        return iB;
    }

    private final boolean h() {
        return b() != 0;
    }

    private final float i() {
        iy0 iy0Var = iy0.f22900a;
        return Float.intBitsToFloat(c());
    }

    private final double j() {
        ok0 ok0Var = ok0.f24857a;
        return Double.longBitsToDouble(d());
    }

    public final List<ba.a.AbstractC0394a.C0395a.C0396a> b(cm.a aVar) {
        pn1.f(aVar, "indexedClass");
        this.f8690b = aVar.f8714c;
        a();
        int iE = e() & ResponseCode.RES_UNKNOWN;
        ArrayList arrayList = new ArrayList(iE);
        for (int i2 = 0; i2 < iE; i2++) {
            arrayList.add(new ba.a.AbstractC0394a.C0395a.C0396a(g(), f()));
        }
        return arrayList;
    }

    public final boolean c(cm.a aVar) {
        pn1.f(aVar, "indexedClass");
        this.f8690b = aVar.f8714c;
        a();
        int iE = e() & ResponseCode.RES_UNKNOWN;
        for (int i2 = 0; i2 < iE; i2++) {
            this.f8690b += this.f8691c;
            if (f() == 2) {
                return true;
            }
        }
        return false;
    }

    public final List<ba.a.AbstractC0394a.C0395a.b> a(cm.a aVar) {
        pn1.f(aVar, "indexedClass");
        this.f8690b = aVar.f8714c;
        int iE = e() & ResponseCode.RES_UNKNOWN;
        ArrayList arrayList = new ArrayList(iE);
        for (int i2 = 0; i2 < iE; i2++) {
            long jG = g();
            int iF = f();
            arrayList.add(new ba.a.AbstractC0394a.C0395a.b(jG, iF, a(iF)));
        }
        return arrayList;
    }

    private final void a() {
        int iIntValue;
        int iE = e() & ResponseCode.RES_UNKNOWN;
        for (int i2 = 0; i2 < iE; i2++) {
            this.f8690b += this.f8691c;
            int iF = f();
            int i3 = this.f8690b;
            if (iF == 2) {
                iIntValue = this.f8691c;
            } else {
                iIntValue = ((Number) b0.i(br.m, Integer.valueOf(iF))).intValue();
            }
            this.f8690b = i3 + iIntValue;
        }
    }
}
