package com.xiaomi.push;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public class ix extends jb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final jg f19665a = new jg();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected int f946a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected boolean f947a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private byte[] f948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected boolean f19666b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private byte[] f949b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected boolean f19667c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private byte[] f950c;
    private byte[] d;
    private byte[] e;
    private byte[] f;
    private byte[] g;
    private byte[] h;

    public static class a implements jd {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected int f19668a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        protected boolean f951a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected boolean f19669b;

        public a() {
            this(false, true);
        }

        public a(boolean z, boolean z2) {
            this(z, z2, 0);
        }

        public a(boolean z, boolean z2, int i) {
            this.f951a = z;
            this.f19669b = z2;
            this.f19668a = i;
        }

        @Override // com.xiaomi.push.jd
        public jb a(jl jlVar) {
            ix ixVar = new ix(jlVar, this.f951a, this.f19669b);
            int i = this.f19668a;
            if (i != 0) {
                ixVar.b(i);
            }
            return ixVar;
        }
    }

    public ix(jl jlVar, boolean z, boolean z2) {
        super(jlVar);
        this.f19667c = false;
        this.f948a = new byte[1];
        this.f949b = new byte[2];
        this.f950c = new byte[4];
        this.d = new byte[8];
        this.e = new byte[1];
        this.f = new byte[2];
        this.g = new byte[4];
        this.h = new byte[8];
        this.f947a = z;
        this.f19666b = z2;
    }

    private int a(byte[] bArr, int i, int i2) throws iv {
        c(i2);
        return ((jb) this).f19677a.b(bArr, i, i2);
    }

    @Override // com.xiaomi.push.jb
    public byte a() throws iv {
        if (((jb) this).f19677a.b() < 1) {
            a(this.e, 0, 1);
            return this.e[0];
        }
        byte b2 = ((jb) this).f19677a.mo670a()[((jb) this).f19677a.a()];
        ((jb) this).f19677a.a(1);
        return b2;
    }

    @Override // com.xiaomi.push.jb
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public double mo655a() {
        return Double.longBitsToDouble(mo657a());
    }

    @Override // com.xiaomi.push.jb
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public int mo656a() throws iv {
        int iA;
        byte[] bArrMo670a = this.g;
        if (((jb) this).f19677a.b() >= 4) {
            bArrMo670a = ((jb) this).f19677a.mo670a();
            iA = ((jb) this).f19677a.a();
            ((jb) this).f19677a.a(4);
        } else {
            a(this.g, 0, 4);
            iA = 0;
        }
        return (bArrMo670a[iA + 3] & 255) | ((bArrMo670a[iA] & 255) << 24) | ((bArrMo670a[iA + 1] & 255) << 16) | ((bArrMo670a[iA + 2] & 255) << 8);
    }

    @Override // com.xiaomi.push.jb
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public long mo657a() throws iv {
        int iA;
        byte[] bArrMo670a = this.h;
        if (((jb) this).f19677a.b() >= 8) {
            bArrMo670a = ((jb) this).f19677a.mo670a();
            iA = ((jb) this).f19677a.a();
            ((jb) this).f19677a.a(8);
        } else {
            a(this.h, 0, 8);
            iA = 0;
        }
        return ((long) (bArrMo670a[iA + 7] & 255)) | (((long) (bArrMo670a[iA] & 255)) << 56) | (((long) (bArrMo670a[iA + 1] & 255)) << 48) | (((long) (bArrMo670a[iA + 2] & 255)) << 40) | (((long) (bArrMo670a[iA + 3] & 255)) << 32) | (((long) (bArrMo670a[iA + 4] & 255)) << 24) | (((long) (bArrMo670a[iA + 5] & 255)) << 16) | (((long) (bArrMo670a[iA + 6] & 255)) << 8);
    }

    @Override // com.xiaomi.push.jb
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public iy mo658a() throws iv {
        byte bA = a();
        return new iy("", bA, bA == 0 ? (short) 0 : mo665a());
    }

    @Override // com.xiaomi.push.jb
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public iz mo659a() {
        return new iz(a(), mo656a());
    }

    @Override // com.xiaomi.push.jb
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public ja mo660a() {
        return new ja(a(), a(), mo656a());
    }

    @Override // com.xiaomi.push.jb
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public jf mo661a() {
        return new jf(a(), mo656a());
    }

    @Override // com.xiaomi.push.jb
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public jg mo662a() {
        return f19665a;
    }

    @Override // com.xiaomi.push.jb
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String mo663a() throws iv {
        int iMo656a = mo656a();
        if (((jb) this).f19677a.b() < iMo656a) {
            return a(iMo656a);
        }
        try {
            String str = new String(((jb) this).f19677a.mo670a(), ((jb) this).f19677a.a(), iMo656a, "UTF-8");
            ((jb) this).f19677a.a(iMo656a);
            return str;
        } catch (UnsupportedEncodingException unused) {
            throw new iv("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    public String a(int i) throws iv {
        try {
            c(i);
            byte[] bArr = new byte[i];
            ((jb) this).f19677a.b(bArr, 0, i);
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            throw new iv("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    @Override // com.xiaomi.push.jb
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public ByteBuffer mo664a() throws iv {
        int iMo656a = mo656a();
        c(iMo656a);
        if (((jb) this).f19677a.b() >= iMo656a) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(((jb) this).f19677a.mo670a(), ((jb) this).f19677a.a(), iMo656a);
            ((jb) this).f19677a.a(iMo656a);
            return byteBufferWrap;
        }
        byte[] bArr = new byte[iMo656a];
        ((jb) this).f19677a.b(bArr, 0, iMo656a);
        return ByteBuffer.wrap(bArr);
    }

    @Override // com.xiaomi.push.jb
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public short mo665a() throws iv {
        int iA;
        byte[] bArrMo670a = this.f;
        if (((jb) this).f19677a.b() >= 2) {
            bArrMo670a = ((jb) this).f19677a.mo670a();
            iA = ((jb) this).f19677a.a();
            ((jb) this).f19677a.a(2);
        } else {
            a(this.f, 0, 2);
            iA = 0;
        }
        return (short) ((bArrMo670a[iA + 1] & 255) | ((bArrMo670a[iA] & 255) << 8));
    }

    @Override // com.xiaomi.push.jb
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void mo666a() {
    }

    @Override // com.xiaomi.push.jb
    public void a(byte b2) {
        byte[] bArr = this.f948a;
        bArr[0] = b2;
        ((jb) this).f19677a.mo669a(bArr, 0, 1);
    }

    @Override // com.xiaomi.push.jb
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void mo667a(int i) {
        byte[] bArr = this.f950c;
        bArr[0] = (byte) ((i >> 24) & 255);
        bArr[1] = (byte) ((i >> 16) & 255);
        bArr[2] = (byte) ((i >> 8) & 255);
        bArr[3] = (byte) (i & 255);
        ((jb) this).f19677a.mo669a(bArr, 0, 4);
    }

    @Override // com.xiaomi.push.jb
    public void a(long j) {
        byte[] bArr = this.d;
        bArr[0] = (byte) ((j >> 56) & 255);
        bArr[1] = (byte) ((j >> 48) & 255);
        bArr[2] = (byte) ((j >> 40) & 255);
        bArr[3] = (byte) ((j >> 32) & 255);
        bArr[4] = (byte) ((j >> 24) & 255);
        bArr[5] = (byte) ((j >> 16) & 255);
        bArr[6] = (byte) ((j >> 8) & 255);
        bArr[7] = (byte) (j & 255);
        ((jb) this).f19677a.mo669a(bArr, 0, 8);
    }

    @Override // com.xiaomi.push.jb
    public void a(iy iyVar) {
        a(iyVar.f19670a);
        a(iyVar.f953a);
    }

    @Override // com.xiaomi.push.jb
    public void a(iz izVar) {
        a(izVar.f19671a);
        mo667a(izVar.f954a);
    }

    @Override // com.xiaomi.push.jb
    public void a(ja jaVar) {
        a(jaVar.f19675a);
        a(jaVar.f19676b);
        mo667a(jaVar.f957a);
    }

    @Override // com.xiaomi.push.jb
    public void a(jg jgVar) {
    }

    @Override // com.xiaomi.push.jb
    public void a(String str) throws iv {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            mo667a(bytes.length);
            ((jb) this).f19677a.mo669a(bytes, 0, bytes.length);
        } catch (UnsupportedEncodingException unused) {
            throw new iv("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    @Override // com.xiaomi.push.jb
    public void a(ByteBuffer byteBuffer) {
        int iLimit = (byteBuffer.limit() - byteBuffer.position()) - byteBuffer.arrayOffset();
        mo667a(iLimit);
        ((jb) this).f19677a.mo669a(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), iLimit);
    }

    @Override // com.xiaomi.push.jb
    public void a(short s) {
        byte[] bArr = this.f949b;
        bArr[0] = (byte) ((s >> 8) & 255);
        bArr[1] = (byte) (s & 255);
        ((jb) this).f19677a.mo669a(bArr, 0, 2);
    }

    @Override // com.xiaomi.push.jb
    public void a(boolean z) {
        a(z ? (byte) 1 : (byte) 0);
    }

    @Override // com.xiaomi.push.jb
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean mo668a() {
        return a() == 1;
    }

    @Override // com.xiaomi.push.jb
    public void b() {
    }

    public void b(int i) {
        this.f946a = i;
        this.f19667c = true;
    }

    @Override // com.xiaomi.push.jb
    public void c() {
        a((byte) 0);
    }

    protected void c(int i) throws iv {
        if (i < 0) {
            throw new iv("Negative length: " + i);
        }
        if (this.f19667c) {
            int i2 = this.f946a - i;
            this.f946a = i2;
            if (i2 >= 0) {
                return;
            }
            throw new iv("Message length exceeded: " + i);
        }
    }

    @Override // com.xiaomi.push.jb
    public void d() {
    }

    @Override // com.xiaomi.push.jb
    public void e() {
    }

    @Override // com.xiaomi.push.jb
    public void f() {
    }

    @Override // com.xiaomi.push.jb
    public void g() {
    }

    @Override // com.xiaomi.push.jb
    public void h() {
    }

    @Override // com.xiaomi.push.jb
    public void i() {
    }

    @Override // com.xiaomi.push.jb
    public void j() {
    }
}
