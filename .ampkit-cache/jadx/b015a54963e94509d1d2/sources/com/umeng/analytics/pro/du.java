package com.umeng.analytics.pro;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public class du extends eb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static final int f18431a = -65536;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static final int f18432b = -2147418112;
    private static final eg h = new eg();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected boolean f18433c;
    protected boolean d;
    protected int e;
    protected boolean f;
    private byte[] i;
    private byte[] j;
    private byte[] k;
    private byte[] l;
    private byte[] m;
    private byte[] n;
    private byte[] o;
    private byte[] p;

    public static class a implements ed {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected boolean f18434a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected boolean f18435b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected int f18436c;

        public a() {
            this(false, true);
        }

        @Override // com.umeng.analytics.pro.ed
        public eb a(ep epVar) {
            du duVar = new du(epVar, this.f18434a, this.f18435b);
            int i = this.f18436c;
            if (i != 0) {
                duVar.c(i);
            }
            return duVar;
        }

        public a(boolean z, boolean z2) {
            this(z, z2, 0);
        }

        public a(boolean z, boolean z2, int i) {
            this.f18434a = z;
            this.f18435b = z2;
            this.f18436c = i;
        }
    }

    public du(ep epVar) {
        this(epVar, false, true);
    }

    @Override // com.umeng.analytics.pro.eb
    public ByteBuffer A() throws di {
        int iW = w();
        d(iW);
        if (this.g.h() >= iW) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(this.g.f(), this.g.g(), iW);
            this.g.a(iW);
            return byteBufferWrap;
        }
        byte[] bArr = new byte[iW];
        this.g.d(bArr, 0, iW);
        return ByteBuffer.wrap(bArr);
    }

    @Override // com.umeng.analytics.pro.eb
    public void a() {
    }

    @Override // com.umeng.analytics.pro.eb
    public void a(dz dzVar) throws di {
        if (this.d) {
            a(dzVar.f18453b | f18432b);
            a(dzVar.f18452a);
            a(dzVar.f18454c);
        } else {
            a(dzVar.f18452a);
            a(dzVar.f18453b);
            a(dzVar.f18454c);
        }
    }

    @Override // com.umeng.analytics.pro.eb
    public void a(eg egVar) {
    }

    public String b(int i) throws di {
        try {
            d(i);
            byte[] bArr = new byte[i];
            this.g.d(bArr, 0, i);
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            throw new di("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    @Override // com.umeng.analytics.pro.eb
    public void b() {
    }

    @Override // com.umeng.analytics.pro.eb
    public void c() {
    }

    public void c(int i) {
        this.e = i;
        this.f = true;
    }

    @Override // com.umeng.analytics.pro.eb
    public void d() throws di {
        a((byte) 0);
    }

    @Override // com.umeng.analytics.pro.eb
    public void e() {
    }

    @Override // com.umeng.analytics.pro.eb
    public void f() {
    }

    @Override // com.umeng.analytics.pro.eb
    public void g() {
    }

    @Override // com.umeng.analytics.pro.eb
    public dz h() throws di {
        int iW = w();
        if (iW < 0) {
            if (((-65536) & iW) == f18432b) {
                return new dz(z(), (byte) (iW & 255), w());
            }
            throw new ec(4, "Bad version in readMessageBegin");
        }
        if (this.f18433c) {
            throw new ec(4, "Missing version in readMessageBegin, old client?");
        }
        return new dz(b(iW), u(), w());
    }

    @Override // com.umeng.analytics.pro.eb
    public void i() {
    }

    @Override // com.umeng.analytics.pro.eb
    public eg j() {
        return h;
    }

    @Override // com.umeng.analytics.pro.eb
    public void k() {
    }

    @Override // com.umeng.analytics.pro.eb
    public dw l() throws di {
        byte bU = u();
        return new dw("", bU, bU == 0 ? (short) 0 : v());
    }

    @Override // com.umeng.analytics.pro.eb
    public void m() {
    }

    @Override // com.umeng.analytics.pro.eb
    public dy n() throws di {
        return new dy(u(), u(), w());
    }

    @Override // com.umeng.analytics.pro.eb
    public void o() {
    }

    @Override // com.umeng.analytics.pro.eb
    public dx p() throws di {
        return new dx(u(), w());
    }

    @Override // com.umeng.analytics.pro.eb
    public void q() {
    }

    @Override // com.umeng.analytics.pro.eb
    public ef r() throws di {
        return new ef(u(), w());
    }

    @Override // com.umeng.analytics.pro.eb
    public void s() {
    }

    @Override // com.umeng.analytics.pro.eb
    public boolean t() throws di {
        return u() == 1;
    }

    @Override // com.umeng.analytics.pro.eb
    public byte u() throws di {
        if (this.g.h() < 1) {
            a(this.m, 0, 1);
            return this.m[0];
        }
        byte b2 = this.g.f()[this.g.g()];
        this.g.a(1);
        return b2;
    }

    @Override // com.umeng.analytics.pro.eb
    public short v() throws di {
        int iG;
        byte[] bArrF = this.n;
        if (this.g.h() >= 2) {
            bArrF = this.g.f();
            iG = this.g.g();
            this.g.a(2);
        } else {
            a(this.n, 0, 2);
            iG = 0;
        }
        return (short) ((bArrF[iG + 1] & 255) | ((bArrF[iG] & 255) << 8));
    }

    @Override // com.umeng.analytics.pro.eb
    public int w() throws di {
        int iG;
        byte[] bArrF = this.o;
        if (this.g.h() >= 4) {
            bArrF = this.g.f();
            iG = this.g.g();
            this.g.a(4);
        } else {
            a(this.o, 0, 4);
            iG = 0;
        }
        return (bArrF[iG + 3] & 255) | ((bArrF[iG] & 255) << 24) | ((bArrF[iG + 1] & 255) << 16) | ((bArrF[iG + 2] & 255) << 8);
    }

    @Override // com.umeng.analytics.pro.eb
    public long x() throws di {
        int iG;
        byte[] bArrF = this.p;
        if (this.g.h() >= 8) {
            bArrF = this.g.f();
            iG = this.g.g();
            this.g.a(8);
        } else {
            a(this.p, 0, 8);
            iG = 0;
        }
        return ((long) (bArrF[iG + 7] & 255)) | (((long) (bArrF[iG] & 255)) << 56) | (((long) (bArrF[iG + 1] & 255)) << 48) | (((long) (bArrF[iG + 2] & 255)) << 40) | (((long) (bArrF[iG + 3] & 255)) << 32) | (((long) (bArrF[iG + 4] & 255)) << 24) | (((long) (bArrF[iG + 5] & 255)) << 16) | (((long) (bArrF[iG + 6] & 255)) << 8);
    }

    @Override // com.umeng.analytics.pro.eb
    public double y() throws di {
        return Double.longBitsToDouble(x());
    }

    @Override // com.umeng.analytics.pro.eb
    public String z() throws di {
        int iW = w();
        if (this.g.h() < iW) {
            return b(iW);
        }
        try {
            String str = new String(this.g.f(), this.g.g(), iW, "UTF-8");
            this.g.a(iW);
            return str;
        } catch (UnsupportedEncodingException unused) {
            throw new di("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    public du(ep epVar, boolean z, boolean z2) {
        super(epVar);
        this.f = false;
        this.i = new byte[1];
        this.j = new byte[2];
        this.k = new byte[4];
        this.l = new byte[8];
        this.m = new byte[1];
        this.n = new byte[2];
        this.o = new byte[4];
        this.p = new byte[8];
        this.f18433c = z;
        this.d = z2;
    }

    protected void d(int i) throws di {
        if (i < 0) {
            throw new ec("Negative length: " + i);
        }
        if (this.f) {
            int i2 = this.e - i;
            this.e = i2;
            if (i2 >= 0) {
                return;
            }
            throw new ec("Message length exceeded: " + i);
        }
    }

    @Override // com.umeng.analytics.pro.eb
    public void a(dw dwVar) throws di {
        a(dwVar.f18445b);
        a(dwVar.f18446c);
    }

    @Override // com.umeng.analytics.pro.eb
    public void a(dy dyVar) throws di {
        a(dyVar.f18449a);
        a(dyVar.f18450b);
        a(dyVar.f18451c);
    }

    @Override // com.umeng.analytics.pro.eb
    public void a(dx dxVar) throws di {
        a(dxVar.f18447a);
        a(dxVar.f18448b);
    }

    @Override // com.umeng.analytics.pro.eb
    public void a(ef efVar) throws di {
        a(efVar.f18463a);
        a(efVar.f18464b);
    }

    @Override // com.umeng.analytics.pro.eb
    public void a(boolean z) throws di {
        a(z ? (byte) 1 : (byte) 0);
    }

    @Override // com.umeng.analytics.pro.eb
    public void a(byte b2) throws di {
        byte[] bArr = this.i;
        bArr[0] = b2;
        this.g.b(bArr, 0, 1);
    }

    @Override // com.umeng.analytics.pro.eb
    public void a(short s) throws di {
        byte[] bArr = this.j;
        bArr[0] = (byte) ((s >> 8) & 255);
        bArr[1] = (byte) (s & 255);
        this.g.b(bArr, 0, 2);
    }

    @Override // com.umeng.analytics.pro.eb
    public void a(int i) throws di {
        byte[] bArr = this.k;
        bArr[0] = (byte) ((i >> 24) & 255);
        bArr[1] = (byte) ((i >> 16) & 255);
        bArr[2] = (byte) ((i >> 8) & 255);
        bArr[3] = (byte) (i & 255);
        this.g.b(bArr, 0, 4);
    }

    @Override // com.umeng.analytics.pro.eb
    public void a(long j) throws di {
        byte[] bArr = this.l;
        bArr[0] = (byte) ((j >> 56) & 255);
        bArr[1] = (byte) ((j >> 48) & 255);
        bArr[2] = (byte) ((j >> 40) & 255);
        bArr[3] = (byte) ((j >> 32) & 255);
        bArr[4] = (byte) ((j >> 24) & 255);
        bArr[5] = (byte) ((j >> 16) & 255);
        bArr[6] = (byte) ((j >> 8) & 255);
        bArr[7] = (byte) (j & 255);
        this.g.b(bArr, 0, 8);
    }

    @Override // com.umeng.analytics.pro.eb
    public void a(double d) throws di {
        a(Double.doubleToLongBits(d));
    }

    @Override // com.umeng.analytics.pro.eb
    public void a(String str) throws di {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            a(bytes.length);
            this.g.b(bytes, 0, bytes.length);
        } catch (UnsupportedEncodingException unused) {
            throw new di("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    @Override // com.umeng.analytics.pro.eb
    public void a(ByteBuffer byteBuffer) throws di {
        int iLimit = byteBuffer.limit() - byteBuffer.position();
        a(iLimit);
        this.g.b(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), iLimit);
    }

    private int a(byte[] bArr, int i, int i2) throws di {
        d(i2);
        return this.g.d(bArr, i, i2);
    }
}
