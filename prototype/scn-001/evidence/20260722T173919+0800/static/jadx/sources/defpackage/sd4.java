package defpackage;

import com.google.zxing.NotFoundException;

/* JADX INFO: loaded from: classes4.dex */
public final class sd4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final qm f26163a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f26164b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f26165c;
    private final int d;
    private final int e;
    private final int f;
    private final int g;

    public sd4(qm qmVar) throws NotFoundException {
        this(qmVar, 10, qmVar.k() / 2, qmVar.g() / 2);
    }

    private q83[] a(q83 q83Var, q83 q83Var2, q83 q83Var3, q83 q83Var4) {
        float fC = q83Var.c();
        float fD = q83Var.d();
        float fC2 = q83Var2.c();
        float fD2 = q83Var2.d();
        float fC3 = q83Var3.c();
        float fD3 = q83Var3.d();
        float fC4 = q83Var4.c();
        float fD4 = q83Var4.d();
        return fC < ((float) this.f26165c) / 2.0f ? new q83[]{new q83(fC4 - 1.0f, fD4 + 1.0f), new q83(fC2 + 1.0f, fD2 + 1.0f), new q83(fC3 - 1.0f, fD3 - 1.0f), new q83(fC + 1.0f, fD - 1.0f)} : new q83[]{new q83(fC4 + 1.0f, fD4 + 1.0f), new q83(fC2 + 1.0f, fD2 - 1.0f), new q83(fC3 - 1.0f, fD3 + 1.0f), new q83(fC - 1.0f, fD - 1.0f)};
    }

    private boolean b(int i, int i2, int i3, boolean z) {
        if (z) {
            while (i <= i2) {
                if (this.f26163a.d(i, i3)) {
                    return true;
                }
                i++;
            }
            return false;
        }
        while (i <= i2) {
            if (this.f26163a.d(i3, i)) {
                return true;
            }
            i++;
        }
        return false;
    }

    private q83 d(float f, float f2, float f3, float f4) {
        int iC = r12.c(r12.a(f, f2, f3, f4));
        float f5 = iC;
        float f6 = (f3 - f) / f5;
        float f7 = (f4 - f2) / f5;
        for (int i = 0; i < iC; i++) {
            float f8 = i;
            int iC2 = r12.c((f8 * f6) + f);
            int iC3 = r12.c((f8 * f7) + f2);
            if (this.f26163a.d(iC2, iC3)) {
                return new q83(iC2, iC3);
            }
        }
        return null;
    }

    public q83[] c() throws NotFoundException {
        int i = this.d;
        int i2 = this.e;
        int i3 = this.g;
        int i4 = this.f;
        boolean z = false;
        boolean z2 = true;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        while (z2) {
            boolean zB = true;
            boolean z8 = false;
            while (true) {
                if ((!zB && z3) || i2 >= this.f26165c) {
                    break;
                }
                zB = b(i3, i4, i2, false);
                if (zB) {
                    i2++;
                    z3 = true;
                    z8 = true;
                } else if (!z3) {
                    i2++;
                }
            }
            if (i2 < this.f26165c) {
                boolean zB2 = true;
                while (true) {
                    if ((!zB2 && z4) || i4 >= this.f26164b) {
                        break;
                    }
                    zB2 = b(i, i2, i4, true);
                    if (zB2) {
                        i4++;
                        z4 = true;
                        z8 = true;
                    } else if (!z4) {
                        i4++;
                    }
                }
                if (i4 < this.f26164b) {
                    boolean zB3 = true;
                    while (true) {
                        if ((!zB3 && z5) || i < 0) {
                            break;
                        }
                        zB3 = b(i3, i4, i, false);
                        if (zB3) {
                            i--;
                            z5 = true;
                            z8 = true;
                        } else if (!z5) {
                            i--;
                        }
                    }
                    if (i >= 0) {
                        z2 = z8;
                        boolean zB4 = true;
                        while (true) {
                            if ((!zB4 && z7) || i3 < 0) {
                                break;
                            }
                            zB4 = b(i, i2, i3, true);
                            if (zB4) {
                                i3--;
                                z2 = true;
                                z7 = true;
                            } else if (!z7) {
                                i3--;
                            }
                        }
                        if (i3 >= 0) {
                            if (z2) {
                                z6 = true;
                            }
                        }
                    }
                }
            }
            z = true;
            break;
        }
        if (z || !z6) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i5 = i2 - i;
        q83 q83VarD = null;
        q83 q83VarD2 = null;
        for (int i6 = 1; q83VarD2 == null && i6 < i5; i6++) {
            q83VarD2 = d(i, i4 - i6, i + i6, i4);
        }
        if (q83VarD2 == null) {
            throw NotFoundException.getNotFoundInstance();
        }
        q83 q83VarD3 = null;
        for (int i7 = 1; q83VarD3 == null && i7 < i5; i7++) {
            q83VarD3 = d(i, i3 + i7, i + i7, i3);
        }
        if (q83VarD3 == null) {
            throw NotFoundException.getNotFoundInstance();
        }
        q83 q83VarD4 = null;
        for (int i8 = 1; q83VarD4 == null && i8 < i5; i8++) {
            q83VarD4 = d(i2, i3 + i8, i2 - i8, i3);
        }
        if (q83VarD4 == null) {
            throw NotFoundException.getNotFoundInstance();
        }
        for (int i9 = 1; q83VarD == null && i9 < i5; i9++) {
            q83VarD = d(i2, i4 - i9, i2 - i9, i4);
        }
        if (q83VarD != null) {
            return a(q83VarD, q83VarD2, q83VarD4, q83VarD3);
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public sd4(qm qmVar, int i, int i2, int i3) throws NotFoundException {
        this.f26163a = qmVar;
        int iG = qmVar.g();
        this.f26164b = iG;
        int iK = qmVar.k();
        this.f26165c = iK;
        int i4 = i / 2;
        int i5 = i2 - i4;
        this.d = i5;
        int i6 = i2 + i4;
        this.e = i6;
        int i7 = i3 - i4;
        this.g = i7;
        int i8 = i3 + i4;
        this.f = i8;
        if (i7 < 0 || i5 < 0 || i8 >= iG || i6 >= iK) {
            throw NotFoundException.getNotFoundInstance();
        }
    }
}
