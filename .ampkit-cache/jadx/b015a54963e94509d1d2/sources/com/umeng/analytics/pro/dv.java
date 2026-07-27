package com.umeng.analytics.pro;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public class dv extends eb {
    private static final eg d = new eg("");
    private static final dw e = new dw("", (byte) 0, 0);
    private static final byte[] f = {0, 0, 1, 3, 7, 0, 4, 0, 5, 0, 6, 8, 12, 11, 10, 9};
    private static final byte h = -126;
    private static final byte i = 1;
    private static final byte j = 31;
    private static final byte k = -32;
    private static final int l = 5;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    byte[] f18437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    byte[] f18438b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    byte[] f18439c;
    private da m;
    private short n;
    private dw o;
    private Boolean p;
    private final long q;
    private byte[] r;

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final byte f18441a = 1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final byte f18442b = 2;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final byte f18443c = 3;
        public static final byte d = 4;
        public static final byte e = 5;
        public static final byte f = 6;
        public static final byte g = 7;
        public static final byte h = 8;
        public static final byte i = 9;
        public static final byte j = 10;
        public static final byte k = 11;
        public static final byte l = 12;

        private b() {
        }
    }

    public dv(ep epVar, long j2) {
        super(epVar);
        this.m = new da(15);
        this.n = (short) 0;
        this.o = null;
        this.p = null;
        this.f18437a = new byte[5];
        this.f18438b = new byte[10];
        this.r = new byte[1];
        this.f18439c = new byte[1];
        this.q = j2;
    }

    private int E() throws di {
        int i2 = 0;
        if (this.g.h() >= 5) {
            byte[] bArrF = this.g.f();
            int iG = this.g.g();
            int i3 = 0;
            int i4 = 0;
            while (true) {
                byte b2 = bArrF[iG + i2];
                i3 |= (b2 & 127) << i4;
                if ((b2 & 128) != 128) {
                    this.g.a(i2 + 1);
                    return i3;
                }
                i4 += 7;
                i2++;
            }
        } else {
            int i5 = 0;
            while (true) {
                byte bU = u();
                i2 |= (bU & 127) << i5;
                if ((bU & 128) != 128) {
                    return i2;
                }
                i5 += 7;
            }
        }
    }

    private long F() throws di {
        int i2 = 0;
        long j2 = 0;
        if (this.g.h() >= 10) {
            byte[] bArrF = this.g.f();
            int iG = this.g.g();
            long j3 = 0;
            int i3 = 0;
            while (true) {
                byte b2 = bArrF[iG + i2];
                j3 |= ((long) (b2 & 127)) << i3;
                if ((b2 & 128) != 128) {
                    this.g.a(i2 + 1);
                    return j3;
                }
                i3 += 7;
                i2++;
            }
        } else {
            while (true) {
                byte bU = u();
                j2 |= ((long) (bU & 127)) << i2;
                if ((bU & 128) != 128) {
                    return j2;
                }
                i2 += 7;
            }
        }
    }

    private int c(int i2) {
        return (i2 >> 31) ^ (i2 << 1);
    }

    private long c(long j2) {
        return (j2 >> 63) ^ (j2 << 1);
    }

    private boolean c(byte b2) {
        int i2 = b2 & ei.m;
        return i2 == 1 || i2 == 2;
    }

    private long d(long j2) {
        return (-(j2 & 1)) ^ (j2 >>> 1);
    }

    private byte[] e(int i2) throws di {
        if (i2 == 0) {
            return new byte[0];
        }
        byte[] bArr = new byte[i2];
        this.g.d(bArr, 0, i2);
        return bArr;
    }

    private void f(int i2) throws ec {
        if (i2 < 0) {
            throw new ec("Negative length: " + i2);
        }
        long j2 = this.q;
        if (j2 == -1 || i2 <= j2) {
            return;
        }
        throw new ec("Length exceeded max allowed: " + i2);
    }

    private int g(int i2) {
        return (-(i2 & 1)) ^ (i2 >>> 1);
    }

    @Override // com.umeng.analytics.pro.eb
    public ByteBuffer A() throws di {
        int iE = E();
        f(iE);
        if (iE == 0) {
            return ByteBuffer.wrap(new byte[0]);
        }
        byte[] bArr = new byte[iE];
        this.g.d(bArr, 0, iE);
        return ByteBuffer.wrap(bArr);
    }

    @Override // com.umeng.analytics.pro.eb
    public void B() {
        this.m.c();
        this.n = (short) 0;
    }

    @Override // com.umeng.analytics.pro.eb
    public void a() throws di {
    }

    @Override // com.umeng.analytics.pro.eb
    public void a(dz dzVar) throws di {
        b(h);
        d(((dzVar.f18453b << 5) & (-32)) | 1);
        b(dzVar.f18454c);
        a(dzVar.f18452a);
    }

    @Override // com.umeng.analytics.pro.eb
    public void b() throws di {
        this.n = this.m.a();
    }

    @Override // com.umeng.analytics.pro.eb
    public void c() throws di {
    }

    @Override // com.umeng.analytics.pro.eb
    public void d() throws di {
        b((byte) 0);
    }

    @Override // com.umeng.analytics.pro.eb
    public void e() throws di {
    }

    @Override // com.umeng.analytics.pro.eb
    public void f() throws di {
    }

    @Override // com.umeng.analytics.pro.eb
    public void g() throws di {
    }

    @Override // com.umeng.analytics.pro.eb
    public dz h() throws di {
        byte bU = u();
        if (bU != -126) {
            throw new ec("Expected protocol id " + Integer.toHexString(-126) + " but got " + Integer.toHexString(bU));
        }
        byte bU2 = u();
        byte b2 = (byte) (bU2 & j);
        if (b2 == 1) {
            return new dz(z(), (byte) ((bU2 >> 5) & 3), E());
        }
        throw new ec("Expected version 1 but got " + ((int) b2));
    }

    @Override // com.umeng.analytics.pro.eb
    public void i() throws di {
    }

    @Override // com.umeng.analytics.pro.eb
    public eg j() throws di {
        this.m.a(this.n);
        this.n = (short) 0;
        return d;
    }

    @Override // com.umeng.analytics.pro.eb
    public void k() throws di {
        this.n = this.m.a();
    }

    @Override // com.umeng.analytics.pro.eb
    public dw l() throws di {
        byte bU = u();
        if (bU == 0) {
            return e;
        }
        short s = (short) ((bU & 240) >> 4);
        short sV = s == 0 ? v() : (short) (this.n + s);
        byte b2 = (byte) (bU & ei.m);
        dw dwVar = new dw("", d(b2), sV);
        if (c(bU)) {
            this.p = b2 == 1 ? Boolean.TRUE : Boolean.FALSE;
        }
        this.n = dwVar.f18446c;
        return dwVar;
    }

    @Override // com.umeng.analytics.pro.eb
    public void m() throws di {
    }

    @Override // com.umeng.analytics.pro.eb
    public dy n() throws di {
        int iE = E();
        byte bU = iE == 0 ? (byte) 0 : u();
        return new dy(d((byte) (bU >> 4)), d((byte) (bU & ei.m)), iE);
    }

    @Override // com.umeng.analytics.pro.eb
    public void o() throws di {
    }

    @Override // com.umeng.analytics.pro.eb
    public dx p() throws di {
        byte bU = u();
        int iE = (bU >> 4) & 15;
        if (iE == 15) {
            iE = E();
        }
        return new dx(d(bU), iE);
    }

    @Override // com.umeng.analytics.pro.eb
    public void q() throws di {
    }

    @Override // com.umeng.analytics.pro.eb
    public ef r() throws di {
        return new ef(p());
    }

    @Override // com.umeng.analytics.pro.eb
    public void s() throws di {
    }

    @Override // com.umeng.analytics.pro.eb
    public boolean t() throws di {
        Boolean bool = this.p;
        if (bool == null) {
            return u() == 1;
        }
        boolean zBooleanValue = bool.booleanValue();
        this.p = null;
        return zBooleanValue;
    }

    @Override // com.umeng.analytics.pro.eb
    public byte u() throws di {
        if (this.g.h() <= 0) {
            this.g.d(this.f18439c, 0, 1);
            return this.f18439c[0];
        }
        byte b2 = this.g.f()[this.g.g()];
        this.g.a(1);
        return b2;
    }

    @Override // com.umeng.analytics.pro.eb
    public short v() throws di {
        return (short) g(E());
    }

    @Override // com.umeng.analytics.pro.eb
    public int w() throws di {
        return g(E());
    }

    @Override // com.umeng.analytics.pro.eb
    public long x() throws di {
        return d(F());
    }

    @Override // com.umeng.analytics.pro.eb
    public double y() throws di {
        byte[] bArr = new byte[8];
        this.g.d(bArr, 0, 8);
        return Double.longBitsToDouble(a(bArr));
    }

    @Override // com.umeng.analytics.pro.eb
    public String z() throws di {
        int iE = E();
        f(iE);
        if (iE == 0) {
            return "";
        }
        try {
            if (this.g.h() < iE) {
                return new String(e(iE), "UTF-8");
            }
            String str = new String(this.g.f(), this.g.g(), iE, "UTF-8");
            this.g.a(iE);
            return str;
        } catch (UnsupportedEncodingException unused) {
            throw new di("UTF-8 not supported!");
        }
    }

    public static class a implements ed {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f18440a;

        public a() {
            this.f18440a = -1L;
        }

        @Override // com.umeng.analytics.pro.ed
        public eb a(ep epVar) {
            return new dv(epVar, this.f18440a);
        }

        public a(int i) {
            this.f18440a = i;
        }
    }

    private void b(int i2) throws di {
        int i3 = 0;
        while ((i2 & (-128)) != 0) {
            this.f18437a[i3] = (byte) ((i2 & 127) | 128);
            i2 >>>= 7;
            i3++;
        }
        byte[] bArr = this.f18437a;
        bArr[i3] = (byte) i2;
        this.g.b(bArr, 0, i3 + 1);
    }

    private void d(int i2) throws di {
        b((byte) i2);
    }

    private byte d(byte b2) throws ec {
        byte b3 = (byte) (b2 & ei.m);
        switch (b3) {
            case 0:
                return (byte) 0;
            case 1:
            case 2:
                return (byte) 2;
            case 3:
                return (byte) 3;
            case 4:
                return (byte) 6;
            case 5:
                return (byte) 8;
            case 6:
                return (byte) 10;
            case 7:
                return (byte) 4;
            case 8:
                return (byte) 11;
            case 9:
                return ei.m;
            case 10:
                return ei.l;
            case 11:
                return ei.k;
            case 12:
                return (byte) 12;
            default:
                throw new ec("don't know what type: " + ((int) b3));
        }
    }

    private byte e(byte b2) {
        return f[b2];
    }

    private void b(long j2) throws di {
        int i2 = 0;
        while (((-128) & j2) != 0) {
            this.f18438b[i2] = (byte) ((127 & j2) | 128);
            j2 >>>= 7;
            i2++;
        }
        byte[] bArr = this.f18438b;
        bArr[i2] = (byte) j2;
        this.g.b(bArr, 0, i2 + 1);
    }

    @Override // com.umeng.analytics.pro.eb
    public void a(eg egVar) throws di {
        this.m.a(this.n);
        this.n = (short) 0;
    }

    @Override // com.umeng.analytics.pro.eb
    public void a(dw dwVar) throws di {
        if (dwVar.f18445b == 2) {
            this.o = dwVar;
        } else {
            a(dwVar, (byte) -1);
        }
    }

    private void b(byte b2) throws di {
        byte[] bArr = this.r;
        bArr[0] = b2;
        this.g.b(bArr);
    }

    private void a(dw dwVar, byte b2) throws di {
        if (b2 == -1) {
            b2 = e(dwVar.f18445b);
        }
        short s = dwVar.f18446c;
        short s2 = this.n;
        if (s > s2 && s - s2 <= 15) {
            d(b2 | ((s - s2) << 4));
        } else {
            b(b2);
            a(dwVar.f18446c);
        }
        this.n = dwVar.f18446c;
    }

    public dv(ep epVar) {
        this(epVar, -1L);
    }

    @Override // com.umeng.analytics.pro.eb
    public void a(dy dyVar) throws di {
        int i2 = dyVar.f18451c;
        if (i2 == 0) {
            d(0);
            return;
        }
        b(i2);
        d(e(dyVar.f18450b) | (e(dyVar.f18449a) << 4));
    }

    @Override // com.umeng.analytics.pro.eb
    public void a(dx dxVar) throws di {
        a(dxVar.f18447a, dxVar.f18448b);
    }

    @Override // com.umeng.analytics.pro.eb
    public void a(ef efVar) throws di {
        a(efVar.f18463a, efVar.f18464b);
    }

    @Override // com.umeng.analytics.pro.eb
    public void a(boolean z) throws di {
        dw dwVar = this.o;
        if (dwVar != null) {
            a(dwVar, z ? (byte) 1 : (byte) 2);
            this.o = null;
        } else {
            b(z ? (byte) 1 : (byte) 2);
        }
    }

    @Override // com.umeng.analytics.pro.eb
    public void a(byte b2) throws di {
        b(b2);
    }

    @Override // com.umeng.analytics.pro.eb
    public void a(short s) throws di {
        b(c((int) s));
    }

    @Override // com.umeng.analytics.pro.eb
    public void a(int i2) throws di {
        b(c(i2));
    }

    @Override // com.umeng.analytics.pro.eb
    public void a(long j2) throws di {
        b(c(j2));
    }

    @Override // com.umeng.analytics.pro.eb
    public void a(double d2) throws di {
        byte[] bArr = {0, 0, 0, 0, 0, 0, 0, 0};
        a(Double.doubleToLongBits(d2), bArr, 0);
        this.g.b(bArr);
    }

    @Override // com.umeng.analytics.pro.eb
    public void a(String str) throws di {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            a(bytes, 0, bytes.length);
        } catch (UnsupportedEncodingException unused) {
            throw new di("UTF-8 not supported!");
        }
    }

    @Override // com.umeng.analytics.pro.eb
    public void a(ByteBuffer byteBuffer) throws di {
        a(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), byteBuffer.limit() - byteBuffer.position());
    }

    private void a(byte[] bArr, int i2, int i3) throws di {
        b(i3);
        this.g.b(bArr, i2, i3);
    }

    protected void a(byte b2, int i2) throws di {
        if (i2 <= 14) {
            d(e(b2) | (i2 << 4));
        } else {
            d(e(b2) | 240);
            b(i2);
        }
    }

    private void a(long j2, byte[] bArr, int i2) {
        bArr[i2 + 0] = (byte) (j2 & 255);
        bArr[i2 + 1] = (byte) ((j2 >> 8) & 255);
        bArr[i2 + 2] = (byte) ((j2 >> 16) & 255);
        bArr[i2 + 3] = (byte) ((j2 >> 24) & 255);
        bArr[i2 + 4] = (byte) ((j2 >> 32) & 255);
        bArr[i2 + 5] = (byte) ((j2 >> 40) & 255);
        bArr[i2 + 6] = (byte) ((j2 >> 48) & 255);
        bArr[i2 + 7] = (byte) ((j2 >> 56) & 255);
    }

    private long a(byte[] bArr) {
        return ((((long) bArr[7]) & 255) << 56) | ((((long) bArr[6]) & 255) << 48) | ((((long) bArr[5]) & 255) << 40) | ((((long) bArr[4]) & 255) << 32) | ((((long) bArr[3]) & 255) << 24) | ((((long) bArr[2]) & 255) << 16) | ((((long) bArr[1]) & 255) << 8) | (255 & ((long) bArr[0]));
    }
}
