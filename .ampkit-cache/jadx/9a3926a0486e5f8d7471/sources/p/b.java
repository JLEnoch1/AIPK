package p;

import java.util.ArrayList;
import p.e;

/* JADX INFO: loaded from: classes.dex */
abstract class b {
    static void a(f fVar, o.d dVar, int i6) {
        int i7;
        c[] cVarArr;
        int i8;
        if (i6 == 0) {
            i7 = fVar.G0;
            cVarArr = fVar.J0;
            i8 = 0;
        } else {
            i7 = fVar.H0;
            cVarArr = fVar.I0;
            i8 = 2;
        }
        for (int i9 = 0; i9 < i7; i9++) {
            c cVar = cVarArr[i9];
            cVar.a();
            b(fVar, dVar, i6, i8, cVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x003e A[PHI: r8 r15
      0x003e: PHI (r8v3 boolean) = (r8v1 boolean), (r8v45 boolean) binds: [B:24:0x003c, B:15:0x002d] A[DONT_GENERATE, DONT_INLINE]
      0x003e: PHI (r15v3 boolean) = (r15v1 boolean), (r15v35 boolean) binds: [B:24:0x003c, B:15:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0435  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0040 A[PHI: r8 r15
      0x0040: PHI (r8v43 boolean) = (r8v1 boolean), (r8v45 boolean) binds: [B:24:0x003c, B:15:0x002d] A[DONT_GENERATE, DONT_INLINE]
      0x0040: PHI (r15v33 boolean) = (r15v1 boolean), (r15v35 boolean) binds: [B:24:0x003c, B:15:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x015f  */
    /* JADX WARN: Type inference failed for: r38v0, types: [o.d] */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29, types: [o.i] */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v40 */
    /* JADX WARN: Type inference failed for: r8v41 */
    /* JADX WARN: Type inference failed for: r8v42 */
    /* JADX WARN: Type inference failed for: r8v47 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [p.e] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static void b(f fVar, o.d dVar, int i6, int i7, c cVar) {
        boolean z5;
        boolean z6;
        boolean z7;
        int i8;
        e eVar;
        int i9;
        d dVar2;
        o.i iVar;
        d dVar3;
        o.i iVar2;
        e eVar2;
        d dVar4;
        d dVar5;
        o.i iVar3;
        o.i iVar4;
        e eVar3;
        int size;
        ArrayList arrayList;
        boolean z8;
        boolean z9;
        boolean z10;
        e eVar4;
        int i10;
        e eVar5 = cVar.f12723a;
        e eVar6 = cVar.f12725c;
        e eVar7 = cVar.f12724b;
        e eVar8 = cVar.f12726d;
        e eVar9 = cVar.f12727e;
        float f6 = cVar.f12733k;
        boolean z11 = fVar.M[i6] == e.b.WRAP_CONTENT;
        if (i6 == 0) {
            int i11 = eVar9.f12779m0;
            z5 = i11 == 0;
            z6 = i11 == 1;
            z7 = i11 == 2;
        } else {
            int i12 = eVar9.f12781n0;
            z5 = i12 == 0;
            z6 = i12 == 1;
            if (i12 == 2) {
            }
        }
        boolean z12 = z6;
        boolean z13 = false;
        boolean z14 = z5;
        ?? r8 = eVar5;
        while (true) {
            if (z13) {
                break;
            }
            d dVar6 = r8.J[i7];
            int i13 = z7 ? 1 : 4;
            int iB = dVar6.b();
            e.b bVar = r8.M[i6];
            float f7 = f6;
            e.b bVar2 = e.b.MATCH_CONSTRAINT;
            if (bVar == bVar2 && r8.f12780n[i6] == 0) {
                z8 = z13;
                z9 = true;
            } else {
                z8 = z13;
                z9 = false;
            }
            d dVar7 = dVar6.f12748d;
            if (dVar7 != null && r8 != eVar5) {
                iB += dVar7.b();
            }
            int i14 = iB;
            if (!z7 || r8 == eVar5 || r8 == eVar7) {
                z10 = z14;
            } else {
                z10 = z14;
                i13 = 5;
            }
            d dVar8 = dVar6.f12748d;
            e eVar10 = eVar9;
            if (dVar8 != null) {
                if (r8 == eVar7) {
                    eVar4 = eVar5;
                    dVar.h(dVar6.f12751g, dVar8.f12751g, i14, 6);
                } else {
                    eVar4 = eVar5;
                    dVar.h(dVar6.f12751g, dVar8.f12751g, i14, 8);
                }
                dVar.e(dVar6.f12751g, dVar6.f12748d.f12751g, i14, (!z9 || z7) ? i13 : 5);
            } else {
                eVar4 = eVar5;
            }
            if (z11) {
                if (r8.M() == 8 || r8.M[i6] != bVar2) {
                    i10 = 0;
                } else {
                    d[] dVarArr = r8.J;
                    i10 = 0;
                    dVar.h(dVarArr[i7 + 1].f12751g, dVarArr[i7].f12751g, 0, 5);
                }
                dVar.h(r8.J[i7].f12751g, fVar.J[i7].f12751g, i10, 8);
            }
            d dVar9 = r8.J[i7 + 1].f12748d;
            if (dVar9 != null) {
                e eVar11 = dVar9.f12746b;
                d dVar10 = eVar11.J[i7].f12748d;
                if (dVar10 != null && dVar10.f12746b == r8) {
                    obj = eVar11;
                }
            }
            if (obj != null) {
                r8 = obj;
                z13 = z8;
            } else {
                z13 = true;
            }
            z14 = z10;
            f6 = f7;
            eVar9 = eVar10;
            eVar5 = eVar4;
            r8 = r8;
        }
        e eVar12 = eVar9;
        float f8 = f6;
        e eVar13 = eVar5;
        boolean z15 = z14;
        if (eVar8 != null) {
            int i15 = i7 + 1;
            if (eVar6.J[i15].f12748d != null) {
                d dVar11 = eVar8.J[i15];
                if (!(eVar8.M[i6] == e.b.MATCH_CONSTRAINT && eVar8.f12780n[i6] == 0) || z7) {
                    if (z7) {
                        d dVar12 = dVar11.f12748d;
                        if (dVar12.f12746b == fVar) {
                            dVar.e(dVar11.f12751g, dVar12.f12751g, -dVar11.b(), 4);
                        }
                    }
                    dVar.j(dVar11.f12751g, eVar6.J[i15].f12748d.f12751g, -dVar11.b(), 6);
                } else {
                    d dVar13 = dVar11.f12748d;
                    if (dVar13.f12746b == fVar) {
                        dVar.e(dVar11.f12751g, dVar13.f12751g, -dVar11.b(), 5);
                    }
                    dVar.j(dVar11.f12751g, eVar6.J[i15].f12748d.f12751g, -dVar11.b(), 6);
                }
            }
        }
        if (z11) {
            int i16 = i7 + 1;
            o.i iVar5 = fVar.J[i16].f12751g;
            d dVar14 = eVar6.J[i16];
            dVar.h(iVar5, dVar14.f12751g, dVar14.b(), 8);
        }
        ArrayList arrayList2 = cVar.f12730h;
        if (arrayList2 != null && (size = arrayList2.size()) > 1) {
            float f9 = (!cVar.f12740r || cVar.f12742t) ? f8 : cVar.f12732j;
            float f10 = 0.0f;
            e eVar14 = null;
            int i17 = 0;
            float f11 = 0.0f;
            while (i17 < size) {
                e eVar15 = (e) arrayList2.get(i17);
                float f12 = eVar15.f12787q0[i6];
                if (f12 < f10) {
                    if (cVar.f12742t) {
                        d[] dVarArr2 = eVar15.J;
                        dVar.e(dVarArr2[i7 + 1].f12751g, dVarArr2[i7].f12751g, 0, 4);
                        arrayList = arrayList2;
                        i17++;
                        arrayList2 = arrayList;
                        f10 = 0.0f;
                    } else {
                        f12 = 1.0f;
                    }
                }
                if (f12 == f10) {
                    d[] dVarArr3 = eVar15.J;
                    dVar.e(dVarArr3[i7 + 1].f12751g, dVarArr3[i7].f12751g, 0, 8);
                    arrayList = arrayList2;
                    i17++;
                    arrayList2 = arrayList;
                    f10 = 0.0f;
                } else {
                    if (eVar14 != null) {
                        d[] dVarArr4 = eVar14.J;
                        o.i iVar6 = dVarArr4[i7].f12751g;
                        int i18 = i7 + 1;
                        o.i iVar7 = dVarArr4[i18].f12751g;
                        d[] dVarArr5 = eVar15.J;
                        o.i iVar8 = dVarArr5[i7].f12751g;
                        o.i iVar9 = dVarArr5[i18].f12751g;
                        arrayList = arrayList2;
                        o.b bVarR = dVar.r();
                        bVarR.l(f11, f9, f12, iVar6, iVar7, iVar8, iVar9);
                        dVar.d(bVarR);
                    } else {
                        arrayList = arrayList2;
                    }
                    eVar14 = eVar15;
                    f11 = f12;
                    i17++;
                    arrayList2 = arrayList;
                    f10 = 0.0f;
                }
            }
        }
        if (eVar7 != null && (eVar7 == eVar8 || z7)) {
            d dVar15 = eVar13.J[i7];
            int i19 = i7 + 1;
            d dVar16 = eVar6.J[i19];
            d dVar17 = dVar15.f12748d;
            o.i iVar10 = dVar17 != null ? dVar17.f12751g : null;
            d dVar18 = dVar16.f12748d;
            o.i iVar11 = dVar18 != null ? dVar18.f12751g : null;
            d dVar19 = eVar7.J[i7];
            d dVar20 = eVar8.J[i19];
            if (iVar10 != null && iVar11 != null) {
                dVar.c(dVar19.f12751g, iVar10, dVar19.b(), i6 == 0 ? eVar12.f12757b0 : eVar12.f12759c0, iVar11, dVar20.f12751g, dVar20.b(), 7);
            }
        } else if (!z15 || eVar7 == null) {
            int i20 = 8;
            if (z12 && eVar7 != null) {
                int i21 = cVar.f12732j;
                boolean z16 = i21 > 0 && cVar.f12731i == i21;
                e eVar16 = eVar7;
                e eVar17 = eVar16;
                while (eVar16 != null) {
                    e eVar18 = eVar16.f12791s0[i6];
                    while (eVar18 != null && eVar18.M() == i20) {
                        eVar18 = eVar18.f12791s0[i6];
                    }
                    if (eVar16 == eVar7 || eVar16 == eVar8 || eVar18 == null) {
                        eVar = eVar17;
                        i9 = 8;
                    } else {
                        e eVar19 = eVar18 == eVar8 ? null : eVar18;
                        d dVar21 = eVar16.J[i7];
                        o.i iVar12 = dVar21.f12751g;
                        d dVar22 = dVar21.f12748d;
                        if (dVar22 != null) {
                            o.i iVar13 = dVar22.f12751g;
                        }
                        int i22 = i7 + 1;
                        o.i iVar14 = eVar17.J[i22].f12751g;
                        int iB2 = dVar21.b();
                        int iB3 = eVar16.J[i22].b();
                        if (eVar19 != null) {
                            dVar2 = eVar19.J[i7];
                            iVar = dVar2.f12751g;
                            dVar3 = dVar2.f12748d;
                            if (dVar3 == null) {
                                iVar2 = null;
                            }
                            if (dVar2 != null) {
                                iB3 += dVar2.b();
                            }
                            int i23 = iB3;
                            int iB4 = eVar17.J[i22].b() + iB2;
                            int i24 = !z16 ? 8 : 4;
                            if (iVar12 != null || iVar14 == null || iVar == null || iVar2 == null) {
                                eVar2 = eVar19;
                                eVar = eVar17;
                                i9 = 8;
                            } else {
                                eVar2 = eVar19;
                                eVar = eVar17;
                                i9 = 8;
                                dVar.c(iVar12, iVar14, iB4, 0.5f, iVar, iVar2, i23, i24);
                            }
                            eVar18 = eVar2;
                        } else {
                            dVar2 = eVar8.J[i7];
                            iVar = dVar2 != null ? dVar2.f12751g : null;
                            dVar3 = eVar16.J[i22];
                        }
                        iVar2 = dVar3.f12751g;
                        if (dVar2 != null) {
                        }
                        int i232 = iB3;
                        int iB42 = eVar17.J[i22].b() + iB2;
                        if (!z16) {
                        }
                        if (iVar12 != null) {
                            eVar2 = eVar19;
                            eVar = eVar17;
                            i9 = 8;
                            eVar18 = eVar2;
                        }
                    }
                    if (eVar16.M() == i9) {
                        eVar16 = eVar;
                    }
                    eVar17 = eVar16;
                    i20 = 8;
                    eVar16 = eVar18;
                }
                d dVar23 = eVar7.J[i7];
                d dVar24 = eVar13.J[i7].f12748d;
                int i25 = i7 + 1;
                d dVar25 = eVar8.J[i25];
                d dVar26 = eVar6.J[i25].f12748d;
                if (dVar24 == null) {
                    i8 = 5;
                } else if (eVar7 != eVar8) {
                    i8 = 5;
                    dVar.e(dVar23.f12751g, dVar24.f12751g, dVar23.b(), 5);
                } else {
                    i8 = 5;
                    if (dVar26 != null) {
                        dVar.c(dVar23.f12751g, dVar24.f12751g, dVar23.b(), 0.5f, dVar25.f12751g, dVar26.f12751g, dVar25.b(), 5);
                    }
                }
                if (dVar26 != null && eVar7 != eVar8) {
                    dVar.e(dVar25.f12751g, dVar26.f12751g, -dVar25.b(), i8);
                }
            }
        } else {
            int i26 = cVar.f12732j;
            boolean z17 = i26 > 0 && cVar.f12731i == i26;
            e eVar20 = eVar7;
            e eVar21 = eVar20;
            while (eVar20 != null) {
                e eVar22 = eVar20.f12791s0[i6];
                while (eVar22 != null && eVar22.M() == 8) {
                    eVar22 = eVar22.f12791s0[i6];
                }
                if (eVar22 != null || eVar20 == eVar8) {
                    d dVar27 = eVar20.J[i7];
                    o.i iVar15 = dVar27.f12751g;
                    d dVar28 = dVar27.f12748d;
                    o.i iVar16 = dVar28 != null ? dVar28.f12751g : null;
                    if (eVar21 != eVar20) {
                        dVar4 = eVar21.J[i7 + 1];
                    } else {
                        if (eVar20 == eVar7 && eVar21 == eVar20) {
                            dVar4 = eVar13.J[i7].f12748d;
                            if (dVar4 == null) {
                                iVar16 = null;
                            }
                        }
                        int iB5 = dVar27.b();
                        int i27 = i7 + 1;
                        int iB6 = eVar20.J[i27].b();
                        if (eVar22 == null) {
                            dVar5 = eVar22.J[i7];
                            o.i iVar17 = dVar5.f12751g;
                            iVar4 = eVar20.J[i27].f12751g;
                            iVar3 = iVar17;
                        } else {
                            dVar5 = eVar6.J[i27].f12748d;
                            iVar3 = dVar5 != null ? dVar5.f12751g : null;
                            iVar4 = eVar20.J[i27].f12751g;
                        }
                        if (dVar5 != null) {
                            iB6 += dVar5.b();
                        }
                        if (eVar21 != null) {
                            iB5 += eVar21.J[i27].b();
                        }
                        if (iVar15 != null || iVar16 == null || iVar3 == null || iVar4 == null) {
                            eVar3 = eVar22;
                        } else {
                            if (eVar20 == eVar7) {
                                iB5 = eVar7.J[i7].b();
                            }
                            int i28 = iB5;
                            eVar3 = eVar22;
                            dVar.c(iVar15, iVar16, i28, 0.5f, iVar3, iVar4, eVar20 == eVar8 ? eVar8.J[i27].b() : iB6, z17 ? 8 : 5);
                        }
                    }
                    iVar16 = dVar4.f12751g;
                    int iB52 = dVar27.b();
                    int i272 = i7 + 1;
                    int iB62 = eVar20.J[i272].b();
                    if (eVar22 == null) {
                    }
                    if (dVar5 != null) {
                    }
                    if (eVar21 != null) {
                    }
                    if (iVar15 != null) {
                        eVar3 = eVar22;
                    }
                }
                if (eVar20.M() != 8) {
                    eVar21 = eVar20;
                }
                eVar20 = eVar3;
            }
        }
        if ((!z15 && !z12) || eVar7 == null || eVar7 == eVar8) {
            return;
        }
        d[] dVarArr6 = eVar7.J;
        d dVar29 = dVarArr6[i7];
        int i29 = i7 + 1;
        d dVar30 = eVar8.J[i29];
        d dVar31 = dVar29.f12748d;
        o.i iVar18 = dVar31 != null ? dVar31.f12751g : null;
        d dVar32 = dVar30.f12748d;
        ?? r5 = dVar32 != null ? dVar32.f12751g : 0;
        if (eVar6 != eVar8) {
            d dVar33 = eVar6.J[i29].f12748d;
            r5 = dVar33 != null ? dVar33.f12751g : null;
        }
        if (eVar7 == eVar8) {
            dVar30 = dVarArr6[i29];
        }
        if (iVar18 == null || r5 == 0) {
            return;
        }
        dVar.c(dVar29.f12751g, iVar18, dVar29.b(), 0.5f, r5, dVar30.f12751g, eVar8.J[i29].b(), 5);
    }
}
