package defpackage;

import com.google.zxing.NotFoundException;
import com.google.zxing.common.reedsolomon.ReedSolomonException;

/* JADX INFO: loaded from: classes4.dex */
public final class th0 {
    private static final int[] g = {3808, 476, 2107, 1799};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final qm f26495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f26496b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f26497c;
    private int d;
    private int e;
    private int f;

    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f26498a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f26499b;

        a(int i, int i2) {
            this.f26498a = i;
            this.f26499b = i2;
        }

        int a() {
            return this.f26498a;
        }

        int b() {
            return this.f26499b;
        }

        q83 c() {
            return new q83(a(), b());
        }

        public String toString() {
            return "<" + this.f26498a + ' ' + this.f26499b + '>';
        }
    }

    public th0(qm qmVar) {
        this.f26495a = qmVar;
    }

    private static float b(a aVar, a aVar2) {
        return r12.b(aVar.a(), aVar.b(), aVar2.a(), aVar2.b());
    }

    private static float c(q83 q83Var, q83 q83Var2) {
        return r12.a(q83Var.c(), q83Var.d(), q83Var2.c(), q83Var2.d());
    }

    private static q83[] d(q83[] q83VarArr, float f, float f2) {
        float f3 = f2 / (f * 2.0f);
        float fC = q83VarArr[0].c() - q83VarArr[2].c();
        float fD = q83VarArr[0].d() - q83VarArr[2].d();
        float fC2 = (q83VarArr[0].c() + q83VarArr[2].c()) / 2.0f;
        float fD2 = (q83VarArr[0].d() + q83VarArr[2].d()) / 2.0f;
        float f4 = fC * f3;
        float f5 = fD * f3;
        q83 q83Var = new q83(fC2 + f4, fD2 + f5);
        q83 q83Var2 = new q83(fC2 - f4, fD2 - f5);
        float fC3 = q83VarArr[1].c() - q83VarArr[3].c();
        float fD3 = q83VarArr[1].d() - q83VarArr[3].d();
        float fC4 = (q83VarArr[1].c() + q83VarArr[3].c()) / 2.0f;
        float fD4 = (q83VarArr[1].d() + q83VarArr[3].d()) / 2.0f;
        float f6 = fC3 * f3;
        float f7 = f3 * fD3;
        return new q83[]{q83Var, new q83(fC4 + f6, fD4 + f7), q83Var2, new q83(fC4 - f6, fD4 - f7)};
    }

    private void e(q83[] q83VarArr) throws NotFoundException {
        long j;
        long j2;
        if (!o(q83VarArr[0]) || !o(q83VarArr[1]) || !o(q83VarArr[2]) || !o(q83VarArr[3])) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i = this.e * 2;
        int[] iArr = {r(q83VarArr[0], q83VarArr[1], i), r(q83VarArr[1], q83VarArr[2], i), r(q83VarArr[2], q83VarArr[3], i), r(q83VarArr[3], q83VarArr[0], i)};
        this.f = m(iArr, i);
        long j3 = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            int i3 = iArr[(this.f + i2) % 4];
            if (this.f26496b) {
                j = j3 << 7;
                j2 = (i3 >> 1) & 127;
            } else {
                j = j3 << 10;
                j2 = ((i3 >> 2) & 992) + ((i3 >> 1) & 31);
            }
            j3 = j + j2;
        }
        int iH = h(j3, this.f26496b);
        if (this.f26496b) {
            this.f26497c = (iH >> 6) + 1;
            this.d = (iH & 63) + 1;
        } else {
            this.f26497c = (iH >> 11) + 1;
            this.d = (iH & 2047) + 1;
        }
    }

    private q83[] f(a aVar) throws NotFoundException {
        this.e = 1;
        a aVar2 = aVar;
        a aVar3 = aVar2;
        a aVar4 = aVar3;
        a aVar5 = aVar4;
        boolean z = true;
        while (this.e < 9) {
            a aVarJ = j(aVar2, z, 1, -1);
            a aVarJ2 = j(aVar3, z, 1, 1);
            a aVarJ3 = j(aVar4, z, -1, 1);
            a aVarJ4 = j(aVar5, z, -1, -1);
            if (this.e > 2) {
                double dB = (b(aVarJ4, aVarJ) * this.e) / (b(aVar5, aVar2) * (this.e + 2));
                if (dB < 0.75d || dB > 1.25d || !p(aVarJ, aVarJ2, aVarJ3, aVarJ4)) {
                    break;
                }
            }
            z = !z;
            this.e++;
            aVar5 = aVarJ4;
            aVar2 = aVarJ;
            aVar3 = aVarJ2;
            aVar4 = aVarJ3;
        }
        int i = this.e;
        if (i != 5 && i != 7) {
            throw NotFoundException.getNotFoundInstance();
        }
        this.f26496b = i == 5;
        q83[] q83VarArr = {new q83(aVar2.a() + 0.5f, aVar2.b() - 0.5f), new q83(aVar3.a() + 0.5f, aVar3.b() + 0.5f), new q83(aVar4.a() - 0.5f, aVar4.b() + 0.5f), new q83(aVar5.a() - 0.5f, aVar5.b() - 0.5f)};
        int i2 = this.e;
        return d(q83VarArr, (i2 * 2) - 3, i2 * 2);
    }

    private int g(a aVar, a aVar2) {
        float fB = b(aVar, aVar2);
        float fA = (aVar2.a() - aVar.a()) / fB;
        float fB2 = (aVar2.b() - aVar.b()) / fB;
        float fA2 = aVar.a();
        float fB3 = aVar.b();
        boolean zD = this.f26495a.d(aVar.a(), aVar.b());
        int iCeil = (int) Math.ceil(fB);
        int i = 0;
        for (int i2 = 0; i2 < iCeil; i2++) {
            fA2 += fA;
            fB3 += fB2;
            if (this.f26495a.d(r12.c(fA2), r12.c(fB3)) != zD) {
                i++;
            }
        }
        float f = i / fB;
        if (f <= 0.1f || f >= 0.9f) {
            return (f <= 0.1f) == zD ? 1 : -1;
        }
        return 0;
    }

    private static int h(long j, boolean z) throws NotFoundException {
        int i;
        int i2;
        if (z) {
            i = 7;
            i2 = 2;
        } else {
            i = 10;
            i2 = 4;
        }
        int i3 = i - i2;
        int[] iArr = new int[i];
        for (int i4 = i - 1; i4 >= 0; i4--) {
            iArr[i4] = ((int) j) & 15;
            j >>= 4;
        }
        try {
            new s43(l91.k).a(iArr, i3);
            int i5 = 0;
            for (int i6 = 0; i6 < i2; i6++) {
                i5 = (i5 << 4) + iArr[i6];
            }
            return i5;
        } catch (ReedSolomonException unused) {
            throw NotFoundException.getNotFoundInstance();
        }
    }

    private int i() {
        if (this.f26496b) {
            return (this.f26497c * 4) + 11;
        }
        int i = this.f26497c;
        return i <= 4 ? (i * 4) + 15 : (i * 4) + ((((i - 4) / 8) + 1) * 2) + 15;
    }

    private a j(a aVar, boolean z, int i, int i2) {
        int iA = aVar.a() + i;
        int iB = aVar.b();
        while (true) {
            iB += i2;
            if (!n(iA, iB) || this.f26495a.d(iA, iB) != z) {
                break;
            }
            iA += i;
        }
        int i3 = iA - i;
        int i4 = iB - i2;
        while (n(i3, i4) && this.f26495a.d(i3, i4) == z) {
            i3 += i;
        }
        int i5 = i3 - i;
        while (n(i5, i4) && this.f26495a.d(i5, i4) == z) {
            i4 += i2;
        }
        return new a(i5, i4 - i2);
    }

    private a k() {
        q83 q83VarC;
        q83 q83Var;
        q83 q83Var2;
        q83 q83Var3;
        q83 q83VarC2;
        q83 q83VarC3;
        q83 q83VarC4;
        q83 q83VarC5;
        try {
            q83[] q83VarArrC = new sd4(this.f26495a).c();
            q83Var2 = q83VarArrC[0];
            q83Var3 = q83VarArrC[1];
            q83Var = q83VarArrC[2];
            q83VarC = q83VarArrC[3];
        } catch (NotFoundException unused) {
            int iK = this.f26495a.k() / 2;
            int iG = this.f26495a.g() / 2;
            int i = iK + 7;
            int i2 = iG - 7;
            q83 q83VarC6 = j(new a(i, i2), false, 1, -1).c();
            int i3 = iG + 7;
            q83 q83VarC7 = j(new a(i, i3), false, 1, 1).c();
            int i4 = iK - 7;
            q83 q83VarC8 = j(new a(i4, i3), false, -1, 1).c();
            q83VarC = j(new a(i4, i2), false, -1, -1).c();
            q83Var = q83VarC8;
            q83Var2 = q83VarC6;
            q83Var3 = q83VarC7;
        }
        int iC = r12.c((((q83Var2.c() + q83VarC.c()) + q83Var3.c()) + q83Var.c()) / 4.0f);
        int iC2 = r12.c((((q83Var2.d() + q83VarC.d()) + q83Var3.d()) + q83Var.d()) / 4.0f);
        try {
            q83[] q83VarArrC2 = new sd4(this.f26495a, 15, iC, iC2).c();
            q83VarC2 = q83VarArrC2[0];
            q83VarC3 = q83VarArrC2[1];
            q83VarC4 = q83VarArrC2[2];
            q83VarC5 = q83VarArrC2[3];
        } catch (NotFoundException unused2) {
            int i5 = iC + 7;
            int i6 = iC2 - 7;
            q83VarC2 = j(new a(i5, i6), false, 1, -1).c();
            int i7 = iC2 + 7;
            q83VarC3 = j(new a(i5, i7), false, 1, 1).c();
            int i8 = iC - 7;
            q83VarC4 = j(new a(i8, i7), false, -1, 1).c();
            q83VarC5 = j(new a(i8, i6), false, -1, -1).c();
        }
        return new a(r12.c((((q83VarC2.c() + q83VarC5.c()) + q83VarC3.c()) + q83VarC4.c()) / 4.0f), r12.c((((q83VarC2.d() + q83VarC5.d()) + q83VarC3.d()) + q83VarC4.d()) / 4.0f));
    }

    private q83[] l(q83[] q83VarArr) {
        return d(q83VarArr, this.e * 2, i());
    }

    private static int m(int[] iArr, int i) throws NotFoundException {
        int i2 = 0;
        for (int i3 : iArr) {
            i2 = (i2 << 3) + ((i3 >> (i - 2)) << 1) + (i3 & 1);
        }
        int i4 = ((i2 & 1) << 11) + (i2 >> 1);
        for (int i5 = 0; i5 < 4; i5++) {
            if (Integer.bitCount(g[i5] ^ i4) <= 2) {
                return i5;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    private boolean n(int i, int i2) {
        return i >= 0 && i < this.f26495a.k() && i2 > 0 && i2 < this.f26495a.g();
    }

    private boolean o(q83 q83Var) {
        return n(r12.c(q83Var.c()), r12.c(q83Var.d()));
    }

    private boolean p(a aVar, a aVar2, a aVar3, a aVar4) {
        a aVar5 = new a(aVar.a() - 3, aVar.b() + 3);
        a aVar6 = new a(aVar2.a() - 3, aVar2.b() - 3);
        a aVar7 = new a(aVar3.a() + 3, aVar3.b() - 3);
        a aVar8 = new a(aVar4.a() + 3, aVar4.b() + 3);
        int iG = g(aVar8, aVar5);
        return iG != 0 && g(aVar5, aVar6) == iG && g(aVar6, aVar7) == iG && g(aVar7, aVar8) == iG;
    }

    private qm q(qm qmVar, q83 q83Var, q83 q83Var2, q83 q83Var3, q83 q83Var4) throws NotFoundException {
        qb1 qb1VarB = qb1.b();
        int i = i();
        float f = i / 2.0f;
        int i2 = this.e;
        float f2 = f - i2;
        float f3 = f + i2;
        return qb1VarB.c(qmVar, i, i, f2, f2, f3, f2, f3, f3, f2, f3, q83Var.c(), q83Var.d(), q83Var2.c(), q83Var2.d(), q83Var3.c(), q83Var3.d(), q83Var4.c(), q83Var4.d());
    }

    private int r(q83 q83Var, q83 q83Var2, int i) {
        float fC = c(q83Var, q83Var2);
        float f = fC / i;
        float fC2 = q83Var.c();
        float fD = q83Var.d();
        float fC3 = ((q83Var2.c() - q83Var.c()) * f) / fC;
        float fD2 = (f * (q83Var2.d() - q83Var.d())) / fC;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            float f2 = i3;
            if (this.f26495a.d(r12.c((f2 * fC3) + fC2), r12.c((f2 * fD2) + fD))) {
                i2 |= 1 << ((i - i3) - 1);
            }
        }
        return i2;
    }

    public mj a(boolean z) throws NotFoundException {
        q83[] q83VarArrF = f(k());
        if (z) {
            q83 q83Var = q83VarArrF[0];
            q83VarArrF[0] = q83VarArrF[2];
            q83VarArrF[2] = q83Var;
        }
        e(q83VarArrF);
        qm qmVar = this.f26495a;
        int i = this.f;
        return new mj(q(qmVar, q83VarArrF[i % 4], q83VarArrF[(i + 1) % 4], q83VarArrF[(i + 2) % 4], q83VarArrF[(i + 3) % 4]), l(q83VarArrF), this.f26496b, this.d, this.f26497c);
    }
}
