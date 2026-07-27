package com.google.zxing.qrcode.detector;

import com.google.zxing.h;
import com.google.zxing.k;
import com.google.zxing.p;
import com.google.zxing.qrcode.decoder.j;
import java.util.Map;
import s3.g;
import s3.i;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s3.b f6010a;

    public c(s3.b bVar) {
        this.f6010a = bVar;
    }

    private float b(p pVar, p pVar2) {
        float fJ = j((int) pVar.c(), (int) pVar.d(), (int) pVar2.c(), (int) pVar2.d());
        float fJ2 = j((int) pVar2.c(), (int) pVar2.d(), (int) pVar.c(), (int) pVar.d());
        return Float.isNaN(fJ) ? fJ2 / 7.0f : Float.isNaN(fJ2) ? fJ / 7.0f : (fJ + fJ2) / 14.0f;
    }

    private static int c(p pVar, p pVar2, p pVar3, float f6) throws k {
        int iC = ((t3.a.c(p.b(pVar, pVar2) / f6) + t3.a.c(p.b(pVar, pVar3) / f6)) / 2) + 7;
        int i6 = iC & 3;
        if (i6 == 0) {
            return iC + 1;
        }
        if (i6 == 2) {
            return iC - 1;
        }
        if (i6 != 3) {
            return iC;
        }
        throw k.getNotFoundInstance();
    }

    private static s3.k d(p pVar, p pVar2, p pVar3, p pVar4, int i6) {
        float fC;
        float fD;
        float f6;
        float f7 = i6 - 3.5f;
        if (pVar4 != null) {
            fC = pVar4.c();
            fD = pVar4.d();
            f6 = f7 - 3.0f;
        } else {
            fC = (pVar2.c() - pVar.c()) + pVar3.c();
            fD = (pVar2.d() - pVar.d()) + pVar3.d();
            f6 = f7;
        }
        return s3.k.b(3.5f, 3.5f, f7, 3.5f, f6, f6, 3.5f, f7, pVar.c(), pVar.d(), pVar2.c(), pVar2.d(), fC, fD, pVar3.c(), pVar3.d());
    }

    private static s3.b h(s3.b bVar, s3.k kVar, int i6) {
        return i.b().c(bVar, i6, i6, kVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0084, code lost:
    
        if (r15 != 2) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x008c, code lost:
    
        return t3.a.b(r19, r6, r1, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x008d, code lost:
    
        return Float.NaN;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private float i(int i6, int i7, int i8, int i9) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        c cVar;
        boolean z5;
        boolean z6;
        int i15 = 1;
        boolean z7 = Math.abs(i9 - i7) > Math.abs(i8 - i6);
        if (z7) {
            i11 = i6;
            i10 = i7;
            i13 = i8;
            i12 = i9;
        } else {
            i10 = i6;
            i11 = i7;
            i12 = i8;
            i13 = i9;
        }
        int iAbs = Math.abs(i12 - i10);
        int iAbs2 = Math.abs(i13 - i11);
        int i16 = (-iAbs) / 2;
        int i17 = i10 < i12 ? 1 : -1;
        int i18 = i11 < i13 ? 1 : -1;
        int i19 = i12 + i17;
        int i20 = i10;
        int i21 = i11;
        int i22 = 0;
        while (true) {
            if (i20 == i19) {
                i14 = i19;
                break;
            }
            int i23 = z7 ? i21 : i20;
            int i24 = z7 ? i20 : i21;
            if (i22 == i15) {
                cVar = this;
                z5 = z7;
                i14 = i19;
                z6 = true;
            } else {
                cVar = this;
                z5 = z7;
                i14 = i19;
                z6 = false;
            }
            if (z6 == cVar.f6010a.e(i23, i24)) {
                if (i22 == 2) {
                    return t3.a.b(i20, i21, i10, i11);
                }
                i22++;
            }
            i16 += iAbs2;
            if (i16 > 0) {
                if (i21 == i13) {
                    break;
                }
                i21 += i18;
                i16 -= iAbs;
            }
            i20 += i17;
            i19 = i14;
            z7 = z5;
            i15 = 1;
        }
    }

    private float j(int i6, int i7, int i8, int i9) {
        float fI;
        float fG;
        float fI2 = i(i6, i7, i8, i9);
        int i10 = i6 - (i8 - i6);
        int iG = 0;
        if (i10 < 0) {
            fI = i6 / (i6 - i10);
            i10 = 0;
        } else if (i10 >= this.f6010a.i()) {
            fI = ((this.f6010a.i() - 1) - i6) / (i10 - i6);
            i10 = this.f6010a.i() - 1;
        } else {
            fI = 1.0f;
        }
        float f6 = i7;
        int i11 = (int) (f6 - ((i9 - i7) * fI));
        if (i11 < 0) {
            fG = f6 / (i7 - i11);
        } else if (i11 >= this.f6010a.g()) {
            fG = ((this.f6010a.g() - 1) - i7) / (i11 - i7);
            iG = this.f6010a.g() - 1;
        } else {
            iG = i11;
            fG = 1.0f;
        }
        return (fI2 + i(i6, i7, (int) (i6 + ((i10 - i6) * fG)), iG)) - 1.0f;
    }

    protected final float a(p pVar, p pVar2, p pVar3) {
        return (b(pVar, pVar2) + b(pVar, pVar3)) / 2.0f;
    }

    public final g e(Map map) {
        if (map != null) {
            android.support.v4.media.a.a(map.get(com.google.zxing.e.NEED_RESULT_POINT_CALLBACK));
        }
        return g(new e(this.f6010a, null).f(map));
    }

    protected final a f(float f6, int i6, int i7, float f7) throws k {
        int i8 = (int) (f7 * f6);
        int iMax = Math.max(0, i6 - i8);
        int iMin = Math.min(this.f6010a.i() - 1, i6 + i8) - iMax;
        float f8 = 3.0f * f6;
        if (iMin < f8) {
            throw k.getNotFoundInstance();
        }
        int iMax2 = Math.max(0, i7 - i8);
        int iMin2 = Math.min(this.f6010a.g() - 1, i7 + i8) - iMax2;
        if (iMin2 >= f8) {
            return new b(this.f6010a, iMax, iMax2, iMin, iMin2, f6, null).c();
        }
        throw k.getNotFoundInstance();
    }

    protected final g g(f fVar) throws k, h {
        a aVarF;
        d dVarB = fVar.b();
        d dVarC = fVar.c();
        d dVarA = fVar.a();
        float fA = a(dVarB, dVarC, dVarA);
        if (fA < 1.0f) {
            throw k.getNotFoundInstance();
        }
        int iC = c(dVarB, dVarC, dVarA, fA);
        j jVarG = j.g(iC);
        int iE = jVarG.e() - 7;
        if (jVarG.d().length > 0) {
            float fC = (dVarC.c() - dVarB.c()) + dVarA.c();
            float fD = (dVarC.d() - dVarB.d()) + dVarA.d();
            float f6 = 1.0f - (3.0f / iE);
            int iC2 = (int) (dVarB.c() + ((fC - dVarB.c()) * f6));
            int iD = (int) (dVarB.d() + (f6 * (fD - dVarB.d())));
            for (int i6 = 4; i6 <= 16; i6 <<= 1) {
                try {
                    aVarF = f(fA, iC2, iD, i6);
                    break;
                } catch (k unused) {
                }
            }
            aVarF = null;
        } else {
            aVarF = null;
        }
        return new g(h(this.f6010a, d(dVarB, dVarC, dVarA, aVarF, iC), iC), aVarF == null ? new p[]{dVarA, dVarB, dVarC} : new p[]{dVarA, dVarB, dVarC, aVarF});
    }
}
