package r3;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f13267a = {4, 6, 6, 8, 8, 8, 8, 8, 8, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12};

    private static int[] a(s3.a aVar, int i6, int i7) {
        int[] iArr = new int[i7];
        int iG = aVar.g() / i6;
        for (int i8 = 0; i8 < iG; i8++) {
            int i9 = 0;
            for (int i10 = 0; i10 < i6; i10++) {
                i9 |= aVar.f((i8 * i6) + i10) ? 1 << ((i6 - i10) - 1) : 0;
            }
            iArr[i8] = i9;
        }
        return iArr;
    }

    private static void b(s3.b bVar, int i6, int i7) {
        for (int i8 = 0; i8 < i7; i8 += 2) {
            int i9 = i6 - i8;
            int i10 = i9;
            while (true) {
                int i11 = i6 + i8;
                if (i10 <= i11) {
                    bVar.j(i10, i9);
                    bVar.j(i10, i11);
                    bVar.j(i9, i10);
                    bVar.j(i11, i10);
                    i10++;
                }
            }
        }
        int i12 = i6 - i7;
        bVar.j(i12, i12);
        int i13 = i12 + 1;
        bVar.j(i13, i12);
        bVar.j(i12, i13);
        int i14 = i6 + i7;
        bVar.j(i14, i12);
        bVar.j(i14, i13);
        bVar.j(i14, i14 - 1);
    }

    private static void c(s3.b bVar, boolean z5, int i6, s3.a aVar) {
        int i7 = i6 / 2;
        int i8 = 0;
        if (z5) {
            while (i8 < 7) {
                int i9 = (i7 - 3) + i8;
                if (aVar.f(i8)) {
                    bVar.j(i9, i7 - 5);
                }
                if (aVar.f(i8 + 7)) {
                    bVar.j(i7 + 5, i9);
                }
                if (aVar.f(20 - i8)) {
                    bVar.j(i9, i7 + 5);
                }
                if (aVar.f(27 - i8)) {
                    bVar.j(i7 - 5, i9);
                }
                i8++;
            }
            return;
        }
        while (i8 < 10) {
            int i10 = (i7 - 5) + i8 + (i8 / 5);
            if (aVar.f(i8)) {
                bVar.j(i10, i7 - 7);
            }
            if (aVar.f(i8 + 10)) {
                bVar.j(i7 + 7, i10);
            }
            if (aVar.f(29 - i8)) {
                bVar.j(i10, i7 + 7);
            }
            if (aVar.f(39 - i8)) {
                bVar.j(i7 - 7, i10);
            }
            i8++;
        }
    }

    public static a d(byte[] bArr, int i6, int i7) {
        s3.a aVarH;
        boolean z5;
        int iAbs;
        int i8;
        int i9;
        int i10;
        s3.a aVarA = new d(bArr).a();
        int iG = ((aVarA.g() * i6) / 100) + 11;
        int iG2 = aVarA.g() + iG;
        int i11 = 0;
        int i12 = 1;
        if (i7 == 0) {
            s3.a aVarH2 = null;
            int i13 = 0;
            int i14 = 0;
            while (i13 <= 32) {
                boolean z6 = i13 <= 3;
                int i15 = z6 ? i13 + 1 : i13;
                int i16 = i(i15, z6);
                if (iG2 <= i16) {
                    int i17 = f13267a[i15];
                    if (i14 != i17) {
                        aVarH2 = h(aVarA, i17);
                    } else {
                        i17 = i14;
                    }
                    int i18 = i16 - (i16 % i17);
                    if ((!z6 || aVarH2.g() <= (i17 << 6)) && aVarH2.g() + iG <= i18) {
                        aVarH = aVarH2;
                        z5 = z6;
                        iAbs = i15;
                        i8 = i16;
                        i9 = i17;
                    } else {
                        i14 = i17;
                    }
                }
                i13++;
                i11 = 0;
                i12 = 1;
            }
            throw new IllegalArgumentException("Data too large for an Aztec code");
        }
        z5 = i7 < 0;
        iAbs = Math.abs(i7);
        if (iAbs > (z5 ? 4 : 32)) {
            throw new IllegalArgumentException(String.format("Illegal value %s for layers", Integer.valueOf(i7)));
        }
        i8 = i(iAbs, z5);
        i9 = f13267a[iAbs];
        int i19 = i8 - (i8 % i9);
        aVarH = h(aVarA, i9);
        if (aVarH.g() + iG > i19) {
            throw new IllegalArgumentException("Data to large for user specified layer");
        }
        if (z5 && aVarH.g() > (i9 << 6)) {
            throw new IllegalArgumentException("Data to large for user specified layer");
        }
        s3.a aVarE = e(aVarH, i8, i9);
        int iG3 = aVarH.g() / i9;
        s3.a aVarF = f(z5, iAbs, iG3);
        int i20 = (z5 ? 11 : 14) + (iAbs << 2);
        int[] iArr = new int[i20];
        int i21 = 2;
        if (z5) {
            for (int i22 = 0; i22 < i20; i22++) {
                iArr[i22] = i22;
            }
            i10 = i20;
        } else {
            int i23 = i20 / 2;
            i10 = i20 + 1 + (((i23 - 1) / 15) * 2);
            int i24 = i10 / 2;
            for (int i25 = 0; i25 < i23; i25++) {
                iArr[(i23 - i25) - i12] = (i24 - r14) - 1;
                iArr[i23 + i25] = (i25 / 15) + i25 + i24 + i12;
            }
        }
        s3.b bVar = new s3.b(i10);
        int i26 = 0;
        int i27 = 0;
        while (i26 < iAbs) {
            int i28 = ((iAbs - i26) << i21) + (z5 ? 9 : 12);
            int i29 = 0;
            while (i29 < i28) {
                int i30 = i29 << 1;
                while (i11 < i21) {
                    if (aVarE.f(i27 + i30 + i11)) {
                        int i31 = i26 << 1;
                        bVar.j(iArr[i31 + i11], iArr[i31 + i29]);
                    }
                    if (aVarE.f((i28 << 1) + i27 + i30 + i11)) {
                        int i32 = i26 << 1;
                        bVar.j(iArr[i32 + i29], iArr[((i20 - 1) - i32) - i11]);
                    }
                    if (aVarE.f((i28 << 2) + i27 + i30 + i11)) {
                        int i33 = (i20 - 1) - (i26 << 1);
                        bVar.j(iArr[i33 - i11], iArr[i33 - i29]);
                    }
                    if (aVarE.f((i28 * 6) + i27 + i30 + i11)) {
                        int i34 = i26 << 1;
                        bVar.j(iArr[((i20 - 1) - i34) - i29], iArr[i34 + i11]);
                    }
                    i11++;
                    i21 = 2;
                }
                i29++;
                i11 = 0;
                i21 = 2;
            }
            i27 += i28 << 3;
            i26++;
            i11 = 0;
            i21 = 2;
        }
        c(bVar, z5, i10, aVarF);
        int i35 = i10 / 2;
        if (z5) {
            b(bVar, i35, 5);
        } else {
            b(bVar, i35, 7);
            int i36 = 0;
            int i37 = 0;
            while (i37 < (i20 / 2) - 1) {
                for (int i38 = i35 & 1; i38 < i10; i38 += 2) {
                    int i39 = i35 - i36;
                    bVar.j(i39, i38);
                    int i40 = i35 + i36;
                    bVar.j(i40, i38);
                    bVar.j(i38, i39);
                    bVar.j(i38, i40);
                }
                i37 += 15;
                i36 += 16;
            }
        }
        a aVar = new a();
        aVar.c(z5);
        aVar.f(i10);
        aVar.d(iAbs);
        aVar.b(iG3);
        aVar.e(bVar);
        return aVar;
    }

    private static s3.a e(s3.a aVar, int i6, int i7) {
        int iG = aVar.g() / i7;
        u3.d dVar = new u3.d(g(i7));
        int i8 = i6 / i7;
        int[] iArrA = a(aVar, i7, i8);
        dVar.b(iArrA, i8 - iG);
        s3.a aVar2 = new s3.a();
        aVar2.c(0, i6 % i7);
        for (int i9 : iArrA) {
            aVar2.c(i9, i7);
        }
        return aVar2;
    }

    static s3.a f(boolean z5, int i6, int i7) {
        int i8;
        s3.a aVar = new s3.a();
        int i9 = i6 - 1;
        if (z5) {
            aVar.c(i9, 2);
            aVar.c(i7 - 1, 6);
            i8 = 28;
        } else {
            aVar.c(i9, 5);
            aVar.c(i7 - 1, 11);
            i8 = 40;
        }
        return e(aVar, i8, 4);
    }

    private static u3.a g(int i6) {
        if (i6 == 4) {
            return u3.a.f14021k;
        }
        if (i6 == 6) {
            return u3.a.f14020j;
        }
        if (i6 == 8) {
            return u3.a.f14024n;
        }
        if (i6 == 10) {
            return u3.a.f14019i;
        }
        if (i6 == 12) {
            return u3.a.f14018h;
        }
        throw new IllegalArgumentException("Unsupported word size " + i6);
    }

    static s3.a h(s3.a aVar, int i6) {
        s3.a aVar2 = new s3.a();
        int iG = aVar.g();
        int i7 = (1 << i6) - 2;
        int i8 = 0;
        while (i8 < iG) {
            int i9 = 0;
            for (int i10 = 0; i10 < i6; i10++) {
                int i11 = i8 + i10;
                if (i11 >= iG || aVar.f(i11)) {
                    i9 |= 1 << ((i6 - 1) - i10);
                }
            }
            int i12 = i9 & i7;
            if (i12 == i7) {
                aVar2.c(i12, i6);
                i8--;
            } else if (i12 == 0) {
                i12 = i9 | 1;
                aVar2.c(i12, i6);
                i8--;
            } else {
                aVar2.c(i9, i6);
            }
            i8 += i6;
        }
        return aVar2;
    }

    private static int i(int i6, boolean z5) {
        return ((z5 ? 88 : 112) + (i6 << 4)) * i6;
    }
}
