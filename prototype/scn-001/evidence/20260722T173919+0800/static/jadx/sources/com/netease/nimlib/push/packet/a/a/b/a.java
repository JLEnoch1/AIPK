package com.netease.nimlib.push.packet.a.a.b;

import com.netease.nimlib.push.packet.a.a.c.f;
import com.netease.nimlib.push.packet.a.a.c.g;
import com.netease.nimlib.push.packet.a.a.c.i;
import com.netease.nimlib.push.packet.a.a.c.k;
import com.netease.nimlib.push.packet.a.a.e;
import com.netease.nimlib.push.packet.a.b.a.h;
import com.netease.nimlib.push.packet.a.b.a.j;
import com.netease.nimlib.push.packet.a.c.d;
import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f16048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final EnumC0571a f16049b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f16050c;
    private g d;
    private f e;
    private int f;
    private SecureRandom g;

    /* JADX INFO: renamed from: com.netease.nimlib.push.packet.a.a.b.a$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f16051a;

        static {
            int[] iArr = new int[EnumC0571a.values().length];
            f16051a = iArr;
            try {
                iArr[EnumC0571a.C1C3C2.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.netease.nimlib.push.packet.a.a.b.a$a, reason: collision with other inner class name */
    public enum EnumC0571a {
        C1C2C3,
        C1C3C2
    }

    public a() {
        this(new com.netease.nimlib.push.packet.a.a.a.b());
    }

    private byte[] b(byte[] bArr, int i, int i2) throws com.netease.nimlib.push.packet.a.a.g {
        byte[] bArrA;
        h hVarN;
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        com.netease.nimlib.push.packet.a.b.a.g gVarA = a();
        do {
            BigInteger bigIntegerB = b();
            bArrA = gVarA.a(this.e.b(), bigIntegerB).n().a(false);
            hVarN = ((i) this.d).b().a(bigIntegerB).n();
            a(this.f16048a, hVarN, bArr2);
        } while (a(bArr2, bArr, i));
        byte[] bArr3 = new byte[this.f16048a.a()];
        a(this.f16048a, hVarN.e());
        this.f16048a.a(bArr, i, i2);
        a(this.f16048a, hVarN.f());
        this.f16048a.a(bArr3, 0);
        return AnonymousClass1.f16051a[this.f16049b.ordinal()] != 1 ? com.netease.nimlib.push.packet.a.c.a.a(bArrA, bArr2, bArr3) : com.netease.nimlib.push.packet.a.c.a.a(bArrA, bArr3, bArr2);
    }

    private byte[] c(byte[] bArr, int i, int i2) throws com.netease.nimlib.push.packet.a.a.g {
        int i3;
        int i4 = (this.f * 2) + 1;
        byte[] bArr2 = new byte[i4];
        System.arraycopy(bArr, i, bArr2, 0, i4);
        h hVarA = this.e.a().a(bArr2);
        if (hVarA.a(this.e.d()).o()) {
            throw new com.netease.nimlib.push.packet.a.a.g("[h]C1 at infinity");
        }
        h hVarN = hVarA.a(((com.netease.nimlib.push.packet.a.a.c.h) this.d).b()).n();
        int iA = this.f16048a.a();
        int i5 = (i2 - i4) - iA;
        byte[] bArr3 = new byte[i5];
        EnumC0571a enumC0571a = this.f16049b;
        EnumC0571a enumC0571a2 = EnumC0571a.C1C3C2;
        if (enumC0571a == enumC0571a2) {
            System.arraycopy(bArr, i + i4 + iA, bArr3, 0, i5);
        } else {
            System.arraycopy(bArr, i + i4, bArr3, 0, i5);
        }
        a(this.f16048a, hVarN, bArr3);
        int iA2 = this.f16048a.a();
        byte[] bArr4 = new byte[iA2];
        a(this.f16048a, hVarN.e());
        this.f16048a.a(bArr3, 0, i5);
        a(this.f16048a, hVarN.f());
        this.f16048a.a(bArr4, 0);
        if (this.f16049b == enumC0571a2) {
            i3 = 0;
            for (int i6 = 0; i6 != iA2; i6++) {
                i3 |= bArr4[i6] ^ bArr[(i + i4) + i6];
            }
        } else {
            i3 = 0;
            for (int i7 = 0; i7 != iA2; i7++) {
                i3 |= bArr4[i7] ^ bArr[((i + i4) + i5) + i7];
            }
        }
        com.netease.nimlib.push.packet.a.c.a.a(bArr2, (byte) 0);
        com.netease.nimlib.push.packet.a.c.a.a(bArr4, (byte) 0);
        if (i3 == 0) {
            return bArr3;
        }
        com.netease.nimlib.push.packet.a.c.a.a(bArr3, (byte) 0);
        throw new com.netease.nimlib.push.packet.a.a.g("invalid cipher text");
    }

    public void a(boolean z, com.netease.nimlib.push.packet.a.a.a aVar) {
        this.f16050c = z;
        if (z) {
            k kVar = (k) aVar;
            g gVar = (g) kVar.b();
            this.d = gVar;
            this.e = gVar.a();
            if (((i) this.d).b().a(this.e.d()).o()) {
                throw new IllegalArgumentException("invalid key: [h]Q at infinity");
            }
            this.g = kVar.a();
        } else {
            g gVar2 = (g) aVar;
            this.d = gVar2;
            this.e = gVar2.a();
        }
        this.f = (this.e.a().a() + 7) / 8;
    }

    public a(EnumC0571a enumC0571a) {
        this(new com.netease.nimlib.push.packet.a.a.a.b(), enumC0571a);
    }

    public a(e eVar) {
        this(eVar, EnumC0571a.C1C2C3);
    }

    public a(e eVar, EnumC0571a enumC0571a) {
        if (enumC0571a != null) {
            this.f16048a = eVar;
            this.f16049b = enumC0571a;
            return;
        }
        throw new IllegalArgumentException("mode cannot be NULL");
    }

    public byte[] a(byte[] bArr, int i, int i2) throws com.netease.nimlib.push.packet.a.a.g {
        if (this.f16050c) {
            return b(bArr, i, i2);
        }
        return c(bArr, i, i2);
    }

    protected com.netease.nimlib.push.packet.a.b.a.g a() {
        return new j();
    }

    private boolean a(byte[] bArr, byte[] bArr2, int i) {
        for (int i2 = 0; i2 != bArr.length; i2++) {
            if (bArr[i2] != bArr2[i + i2]) {
                return false;
            }
        }
        return true;
    }

    private void a(e eVar, h hVar, byte[] bArr) {
        d dVar;
        d dVarE;
        int iA = eVar.a();
        byte[] bArr2 = new byte[Math.max(4, iA)];
        if (eVar instanceof d) {
            a(eVar, hVar.e());
            a(eVar, hVar.f());
            dVar = (d) eVar;
            dVarE = dVar.e();
        } else {
            dVar = null;
            dVarE = null;
        }
        int i = 0;
        int i2 = 0;
        while (i < bArr.length) {
            if (dVar != null) {
                dVar.a(dVarE);
            } else {
                a(eVar, hVar.e());
                a(eVar, hVar.f());
            }
            i2++;
            com.netease.nimlib.push.packet.a.c.e.a(i2, bArr2, 0);
            eVar.a(bArr2, 0, 4);
            eVar.a(bArr2, 0);
            int iMin = Math.min(iA, bArr.length - i);
            a(bArr, bArr2, i, iMin);
            i += iMin;
        }
    }

    private BigInteger b() {
        int iBitLength = this.e.c().bitLength();
        while (true) {
            BigInteger bigIntegerA = com.netease.nimlib.push.packet.a.c.b.a(iBitLength, this.g);
            if (!bigIntegerA.equals(com.netease.nimlib.push.packet.a.c.b.f16134a) && bigIntegerA.compareTo(this.e.c()) < 0) {
                return bigIntegerA;
            }
        }
    }

    private void a(byte[] bArr, byte[] bArr2, int i, int i2) {
        for (int i3 = 0; i3 != i2; i3++) {
            int i4 = i + i3;
            bArr[i4] = (byte) (bArr[i4] ^ bArr2[i3]);
        }
    }

    private void a(e eVar, com.netease.nimlib.push.packet.a.b.a.e eVar2) {
        byte[] bArrA = com.netease.nimlib.push.packet.a.c.b.a(this.f, eVar2.a());
        eVar.a(bArrA, 0, bArrA.length);
    }
}
