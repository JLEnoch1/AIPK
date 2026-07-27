package com.google.zxing.qrcode.detector;

import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.qrcode.decoder.g;
import defpackage.dx0;
import defpackage.q83;
import defpackage.qb1;
import defpackage.qm;
import defpackage.r12;
import defpackage.r83;
import defpackage.st2;
import defpackage.vh0;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final qm f11906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private r83 f11907b;

    public c(qm qmVar) {
        this.f11906a = qmVar;
    }

    private float b(q83 q83Var, q83 q83Var2) {
        float fJ = j((int) q83Var.c(), (int) q83Var.d(), (int) q83Var2.c(), (int) q83Var2.d());
        float fJ2 = j((int) q83Var2.c(), (int) q83Var2.d(), (int) q83Var.c(), (int) q83Var.d());
        return Float.isNaN(fJ) ? fJ2 / 7.0f : Float.isNaN(fJ2) ? fJ / 7.0f : (fJ + fJ2) / 14.0f;
    }

    private static int c(q83 q83Var, q83 q83Var2, q83 q83Var3, float f) throws NotFoundException {
        int iC = ((r12.c(q83.b(q83Var, q83Var2) / f) + r12.c(q83.b(q83Var, q83Var3) / f)) / 2) + 7;
        int i = iC & 3;
        if (i == 0) {
            return iC + 1;
        }
        if (i == 2) {
            return iC - 1;
        }
        if (i != 3) {
            return iC;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    private static st2 d(q83 q83Var, q83 q83Var2, q83 q83Var3, q83 q83Var4, int i) {
        float fC;
        float fD;
        float f;
        float f2 = i - 3.5f;
        if (q83Var4 != null) {
            fC = q83Var4.c();
            fD = q83Var4.d();
            f = f2 - 3.0f;
        } else {
            fC = (q83Var2.c() - q83Var.c()) + q83Var3.c();
            fD = (q83Var2.d() - q83Var.d()) + q83Var3.d();
            f = f2;
        }
        return st2.b(3.5f, 3.5f, f2, 3.5f, f, f, 3.5f, f2, q83Var.c(), q83Var.d(), q83Var2.c(), q83Var2.d(), fC, fD, q83Var3.c(), q83Var3.d());
    }

    private static qm h(qm qmVar, st2 st2Var, int i) throws NotFoundException {
        return qb1.b().d(qmVar, i, i, st2Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0084, code lost:
    
        if (r15 != 2) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x008c, code lost:
    
        return defpackage.r12.b(r19, r6, r1, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x008d, code lost:
    
        return Float.NaN;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private float i(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        c cVar;
        boolean z;
        boolean z2;
        int i10 = 1;
        boolean z3 = Math.abs(i4 - i2) > Math.abs(i3 - i);
        if (z3) {
            i6 = i;
            i5 = i2;
            i8 = i3;
            i7 = i4;
        } else {
            i5 = i;
            i6 = i2;
            i7 = i3;
            i8 = i4;
        }
        int iAbs = Math.abs(i7 - i5);
        int iAbs2 = Math.abs(i8 - i6);
        int i11 = (-iAbs) / 2;
        int i12 = i5 < i7 ? 1 : -1;
        int i13 = i6 < i8 ? 1 : -1;
        int i14 = i7 + i12;
        int i15 = i5;
        int i16 = i6;
        int i17 = 0;
        while (true) {
            if (i15 == i14) {
                i9 = i14;
                break;
            }
            int i18 = z3 ? i16 : i15;
            int i19 = z3 ? i15 : i16;
            if (i17 == i10) {
                cVar = this;
                z = z3;
                i9 = i14;
                z2 = true;
            } else {
                cVar = this;
                z = z3;
                i9 = i14;
                z2 = false;
            }
            if (z2 == cVar.f11906a.d(i18, i19)) {
                if (i17 == 2) {
                    return r12.b(i15, i16, i5, i6);
                }
                i17++;
            }
            i11 += iAbs2;
            if (i11 > 0) {
                if (i16 == i8) {
                    break;
                }
                i16 += i13;
                i11 -= iAbs;
            }
            i15 += i12;
            i14 = i9;
            z3 = z;
            i10 = 1;
        }
    }

    private float j(int i, int i2, int i3, int i4) {
        float fK;
        float fG;
        float fI = i(i, i2, i3, i4);
        int iK = i - (i3 - i);
        int iG = 0;
        if (iK < 0) {
            fK = i / (i - iK);
            iK = 0;
        } else if (iK >= this.f11906a.k()) {
            fK = ((this.f11906a.k() - 1) - i) / (iK - i);
            iK = this.f11906a.k() - 1;
        } else {
            fK = 1.0f;
        }
        float f = i2;
        int i5 = (int) (f - ((i4 - i2) * fK));
        if (i5 < 0) {
            fG = f / (i2 - i5);
        } else if (i5 >= this.f11906a.g()) {
            fG = ((this.f11906a.g() - 1) - i2) / (i5 - i2);
            iG = this.f11906a.g() - 1;
        } else {
            iG = i5;
            fG = 1.0f;
        }
        return (fI + i(i, i2, (int) (i + ((iK - i) * fG)), iG)) - 1.0f;
    }

    protected final float a(q83 q83Var, q83 q83Var2, q83 q83Var3) {
        return (b(q83Var, q83Var2) + b(q83Var, q83Var3)) / 2.0f;
    }

    public final vh0 e(Map<DecodeHintType, ?> map) throws NotFoundException, FormatException {
        r83 r83Var = map == null ? null : (r83) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK);
        this.f11907b = r83Var;
        return g(new FinderPatternFinder(this.f11906a, r83Var).e(map));
    }

    protected final a f(float f, int i, int i2, float f2) throws NotFoundException {
        int i3 = (int) (f2 * f);
        int iMax = Math.max(0, i - i3);
        int iMin = Math.min(this.f11906a.k() - 1, i + i3) - iMax;
        float f3 = 3.0f * f;
        if (iMin < f3) {
            throw NotFoundException.getNotFoundInstance();
        }
        int iMax2 = Math.max(0, i2 - i3);
        int iMin2 = Math.min(this.f11906a.g() - 1, i2 + i3) - iMax2;
        if (iMin2 >= f3) {
            return new b(this.f11906a, iMax, iMax2, iMin, iMin2, f, this.f11907b).c();
        }
        throw NotFoundException.getNotFoundInstance();
    }

    protected final vh0 g(dx0 dx0Var) throws NotFoundException, FormatException {
        a aVarF;
        d dVarB = dx0Var.b();
        d dVarC = dx0Var.c();
        d dVarA = dx0Var.a();
        float fA = a(dVarB, dVarC, dVarA);
        if (fA < 1.0f) {
            throw NotFoundException.getNotFoundInstance();
        }
        int iC = c(dVarB, dVarC, dVarA, fA);
        g gVarG = g.g(iC);
        int iE = gVarG.e() - 7;
        if (gVarG.d().length > 0) {
            float fC = (dVarC.c() - dVarB.c()) + dVarA.c();
            float fD = (dVarC.d() - dVarB.d()) + dVarA.d();
            float f = 1.0f - (3.0f / iE);
            int iC2 = (int) (dVarB.c() + ((fC - dVarB.c()) * f));
            int iD = (int) (dVarB.d() + (f * (fD - dVarB.d())));
            for (int i = 4; i <= 16; i <<= 1) {
                try {
                    aVarF = f(fA, iC2, iD, i);
                    break;
                } catch (NotFoundException unused) {
                }
            }
            aVarF = null;
        } else {
            aVarF = null;
        }
        return new vh0(h(this.f11906a, d(dVarB, dVarC, dVarA, aVarF, iC), iC), aVarF == null ? new q83[]{dVarA, dVarB, dVarC} : new q83[]{dVarA, dVarB, dVarC, aVarF});
    }
}
