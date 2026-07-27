package com.netease.nimlib.push.packet.a.b.a;

import java.math.BigInteger;
import java.util.Hashtable;

/* JADX INFO: loaded from: classes4.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected com.netease.nimlib.push.packet.a.b.b.a f16090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected e f16091b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected e f16092c;
    protected BigInteger d;
    protected BigInteger e;
    protected int f = 0;
    protected com.netease.nimlib.push.packet.a.b.a.b.a g = null;
    protected g h = null;

    public static abstract class a extends d {
        protected a(BigInteger bigInteger) {
            super(com.netease.nimlib.push.packet.a.b.b.b.a(bigInteger));
        }

        @Override // com.netease.nimlib.push.packet.a.b.a.d
        protected h a(int i, BigInteger bigInteger) {
            e eVarA = a(bigInteger);
            e eVarF = eVarA.d().a(this.f16091b).b(eVarA).a(this.f16092c).f();
            if (eVarF == null) {
                throw new IllegalArgumentException("Invalid point compression");
            }
            if (eVarF.j() != (i == 1)) {
                eVarF = eVarF.c();
            }
            return a(eVarA, eVarF, true);
        }
    }

    protected d(com.netease.nimlib.push.packet.a.b.b.a aVar) {
        this.f16090a = aVar;
    }

    public abstract int a();

    public abstract e a(BigInteger bigInteger);

    protected abstract h a(int i, BigInteger bigInteger);

    protected abstract h a(e eVar, e eVar2, boolean z);

    protected abstract h a(e eVar, e eVar2, e[] eVarArr, boolean z);

    public h a(BigInteger bigInteger, BigInteger bigInteger2) {
        h hVarB = b(bigInteger, bigInteger2);
        if (hVarB.p()) {
            return hVarB;
        }
        throw new IllegalArgumentException("Invalid point coordinates");
    }

    public h b(BigInteger bigInteger, BigInteger bigInteger2) {
        return a(bigInteger, bigInteger2, false);
    }

    public abstract h c();

    public com.netease.nimlib.push.packet.a.b.b.a d() {
        return this.f16090a;
    }

    public e e() {
        return this.f16091b;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof d) && a((d) obj));
    }

    public e f() {
        return this.f16092c;
    }

    public BigInteger g() {
        return this.d;
    }

    public BigInteger h() {
        return this.e;
    }

    public int hashCode() {
        return (d().hashCode() ^ com.netease.nimlib.push.packet.a.c.c.a(e().a().hashCode(), 8)) ^ com.netease.nimlib.push.packet.a.c.c.a(f().a().hashCode(), 16);
    }

    public int i() {
        return this.f;
    }

    public synchronized g j() {
        if (this.h == null) {
            this.h = b();
        }
        return this.h;
    }

    protected g b() {
        com.netease.nimlib.push.packet.a.b.a.b.a aVar = this.g;
        return aVar instanceof com.netease.nimlib.push.packet.a.b.a.b.b ? new m(this, (com.netease.nimlib.push.packet.a.b.a.b.b) aVar) : new r();
    }

    public h a(BigInteger bigInteger, BigInteger bigInteger2, boolean z) {
        return a(a(bigInteger), a(bigInteger2), z);
    }

    public p a(h hVar, String str) {
        Hashtable hashtable;
        p pVar;
        b(hVar);
        synchronized (hVar) {
            hashtable = hVar.g;
        }
        if (hashtable == null) {
            return null;
        }
        synchronized (hashtable) {
            pVar = (p) hashtable.get(str);
        }
        return pVar;
    }

    protected void b(h hVar) {
        if (hVar == null || this != hVar.c()) {
            throw new IllegalArgumentException("'point' must be non-null and on this curve");
        }
    }

    protected void b(h[] hVarArr, int i, int i2) {
        if (hVarArr != null) {
            if (i < 0 || i2 < 0 || i > hVarArr.length - i2) {
                throw new IllegalArgumentException("invalid range specified for 'points'");
            }
            for (int i3 = 0; i3 < i2; i3++) {
                h hVar = hVarArr[i + i3];
                if (hVar != null && this != hVar.c()) {
                    throw new IllegalArgumentException("'points' entries must be null or on this curve");
                }
            }
            return;
        }
        throw new IllegalArgumentException("'points' cannot be null");
    }

    public p a(h hVar, String str, o oVar) {
        Hashtable hashtable;
        p pVarA;
        b(hVar);
        synchronized (hVar) {
            hashtable = hVar.g;
            if (hashtable == null) {
                hashtable = new Hashtable(4);
                hVar.g = hashtable;
            }
        }
        synchronized (hashtable) {
            p pVar = (p) hashtable.get(str);
            pVarA = oVar.a(pVar);
            if (pVarA != pVar) {
                hashtable.put(str, pVarA);
            }
        }
        return pVarA;
    }

    public h a(h hVar) {
        if (this == hVar.c()) {
            return hVar;
        }
        if (hVar.o()) {
            return c();
        }
        h hVarN = hVar.n();
        return a(hVarN.g().a(), hVarN.h().a(), hVarN.f);
    }

    public void a(h[] hVarArr) {
        a(hVarArr, 0, hVarArr.length, (e) null);
    }

    public void a(h[] hVarArr, int i, int i2, e eVar) {
        b(hVarArr, i, i2);
        int i3 = i();
        if (i3 == 0 || i3 == 5) {
            if (eVar != null) {
                throw new IllegalArgumentException("'iso' not valid for affine coordinates");
            }
            return;
        }
        e[] eVarArr = new e[i2];
        int[] iArr = new int[i2];
        int i4 = 0;
        for (int i5 = 0; i5 < i2; i5++) {
            int i6 = i + i5;
            h hVar = hVarArr[i6];
            if (hVar != null && (eVar != null || !hVar.m())) {
                eVarArr[i4] = hVar.a(0);
                iArr[i4] = i6;
                i4++;
            }
        }
        if (i4 == 0) {
            return;
        }
        b.a(eVarArr, 0, i4, eVar);
        for (int i7 = 0; i7 < i4; i7++) {
            int i8 = iArr[i7];
            hVarArr[i8] = hVarArr[i8].a(eVarArr[i7]);
        }
    }

    public h a(byte[] bArr) {
        h hVarC;
        int iA = (a() + 7) / 8;
        byte b2 = bArr[0];
        if (b2 != 0) {
            if (b2 == 2 || b2 == 3) {
                if (bArr.length == iA + 1) {
                    hVarC = a(b2 & 1, com.netease.nimlib.push.packet.a.c.b.a(bArr, 1, iA));
                    if (!hVarC.a(true, true)) {
                        throw new IllegalArgumentException("Invalid point");
                    }
                } else {
                    throw new IllegalArgumentException("Incorrect length for compressed encoding");
                }
            } else if (b2 != 4) {
                if (b2 != 6 && b2 != 7) {
                    throw new IllegalArgumentException("Invalid point encoding 0x" + Integer.toString(b2, 16));
                }
                if (bArr.length == (iA * 2) + 1) {
                    BigInteger bigIntegerA = com.netease.nimlib.push.packet.a.c.b.a(bArr, 1, iA);
                    BigInteger bigIntegerA2 = com.netease.nimlib.push.packet.a.c.b.a(bArr, iA + 1, iA);
                    if (bigIntegerA2.testBit(0) == (b2 == 7)) {
                        hVarC = a(bigIntegerA, bigIntegerA2);
                    } else {
                        throw new IllegalArgumentException("Inconsistent Y coordinate in hybrid encoding");
                    }
                } else {
                    throw new IllegalArgumentException("Incorrect length for hybrid encoding");
                }
            } else if (bArr.length == (iA * 2) + 1) {
                hVarC = a(com.netease.nimlib.push.packet.a.c.b.a(bArr, 1, iA), com.netease.nimlib.push.packet.a.c.b.a(bArr, iA + 1, iA));
            } else {
                throw new IllegalArgumentException("Incorrect length for uncompressed encoding");
            }
        } else if (bArr.length == 1) {
            hVarC = c();
        } else {
            throw new IllegalArgumentException("Incorrect length for infinity encoding");
        }
        if (b2 == 0 || !hVarC.o()) {
            return hVarC;
        }
        throw new IllegalArgumentException("Invalid infinity encoding");
    }

    public f a(h[] hVarArr, int i, final int i2) {
        final int iA = (a() + 7) >>> 3;
        final byte[] bArr = new byte[i2 * iA * 2];
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            h hVar = hVarArr[i + i4];
            byte[] byteArray = hVar.i().a().toByteArray();
            byte[] byteArray2 = hVar.j().a().toByteArray();
            int i5 = 1;
            int i6 = byteArray.length > iA ? 1 : 0;
            int length = byteArray.length - i6;
            if (byteArray2.length <= iA) {
                i5 = 0;
            }
            int length2 = byteArray2.length - i5;
            int i7 = i3 + iA;
            System.arraycopy(byteArray, i6, bArr, i7 - length, length);
            i3 = i7 + iA;
            System.arraycopy(byteArray2, i5, bArr, i3 - length2, length2);
        }
        return new f() { // from class: com.netease.nimlib.push.packet.a.b.a.d.1
            @Override // com.netease.nimlib.push.packet.a.b.a.f
            public int a() {
                return i2;
            }

            @Override // com.netease.nimlib.push.packet.a.b.a.f
            public h a(int i8) {
                int i9;
                int i10 = iA;
                byte[] bArr2 = new byte[i10];
                byte[] bArr3 = new byte[i10];
                int i11 = 0;
                for (int i12 = 0; i12 < i2; i12++) {
                    int i13 = ((i12 ^ i8) - 1) >> 31;
                    int i14 = 0;
                    while (true) {
                        i9 = iA;
                        if (i14 < i9) {
                            byte b2 = bArr2[i14];
                            byte[] bArr4 = bArr;
                            bArr2[i14] = (byte) (b2 ^ (bArr4[i11 + i14] & i13));
                            bArr3[i14] = (byte) ((bArr4[(i9 + i11) + i14] & i13) ^ bArr3[i14]);
                            i14++;
                        }
                    }
                    i11 += i9 * 2;
                }
                d dVar = d.this;
                return dVar.a(dVar.a(new BigInteger(1, bArr2)), d.this.a(new BigInteger(1, bArr3)), false);
            }
        };
    }

    public boolean a(d dVar) {
        return this == dVar || (dVar != null && d().equals(dVar.d()) && e().a().equals(dVar.e().a()) && f().a().equals(dVar.f().a()));
    }
}
