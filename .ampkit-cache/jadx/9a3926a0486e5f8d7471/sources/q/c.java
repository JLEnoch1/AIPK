package q;

import java.util.ArrayList;
import java.util.Iterator;
import p.e;

/* JADX INFO: loaded from: classes.dex */
public class c extends m {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    ArrayList f12877k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f12878l;

    public c(p.e eVar, int i6) {
        super(eVar);
        this.f12877k = new ArrayList();
        this.f12919f = i6;
        q();
    }

    private void q() {
        p.e eVar;
        p.e eVarF = this.f12915b;
        do {
            eVar = eVarF;
            eVarF = eVarF.F(this.f12919f);
        } while (eVarF != null);
        this.f12915b = eVar;
        this.f12877k.add(eVar.H(this.f12919f));
        p.e eVarD = eVar.D(this.f12919f);
        while (eVarD != null) {
            this.f12877k.add(eVarD.H(this.f12919f));
            eVarD = eVarD.D(this.f12919f);
        }
        for (m mVar : this.f12877k) {
            int i6 = this.f12919f;
            if (i6 == 0) {
                mVar.f12915b.f12758c = this;
            } else if (i6 == 1) {
                mVar.f12915b.f12760d = this;
            }
        }
        if ((this.f12919f == 0 && ((p.f) this.f12915b.E()).V0()) && this.f12877k.size() > 1) {
            ArrayList arrayList = this.f12877k;
            this.f12915b = ((m) arrayList.get(arrayList.size() - 1)).f12915b;
        }
        this.f12878l = this.f12919f == 0 ? this.f12915b.v() : this.f12915b.J();
    }

    private p.e r() {
        for (int i6 = 0; i6 < this.f12877k.size(); i6++) {
            m mVar = (m) this.f12877k.get(i6);
            if (mVar.f12915b.M() != 8) {
                return mVar.f12915b;
            }
        }
        return null;
    }

    private p.e s() {
        for (int size = this.f12877k.size() - 1; size >= 0; size--) {
            m mVar = (m) this.f12877k.get(size);
            if (mVar.f12915b.M() != 8) {
                return mVar.f12915b;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x01c8 A[PHI: r1 r22 r23 r24
      0x01c8: PHI (r1v52 int) = (r1v50 int), (r1v58 int) binds: [B:119:0x01c6, B:110:0x01a0] A[DONT_GENERATE, DONT_INLINE]
      0x01c8: PHI (r22v3 float) = (r22v2 float), (r22v5 float) binds: [B:119:0x01c6, B:110:0x01a0] A[DONT_GENERATE, DONT_INLINE]
      0x01c8: PHI (r23v6 boolean) = (r23v5 boolean), (r23v8 boolean) binds: [B:119:0x01c6, B:110:0x01a0] A[DONT_GENERATE, DONT_INLINE]
      0x01c8: PHI (r24v6 int) = (r24v5 int), (r24v8 int) binds: [B:119:0x01c6, B:110:0x01a0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00eb  */
    @Override // q.m, q.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(d dVar) {
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        float f6;
        boolean z5;
        int i11;
        int i12;
        int i13;
        boolean z6;
        int i14;
        int i15;
        float f7;
        int i16;
        int iMax;
        int i17;
        int i18;
        if (this.f12921h.f12897j && this.f12922i.f12897j) {
            p.e eVarE = this.f12915b.E();
            boolean zV0 = (eVarE == null || !(eVarE instanceof p.f)) ? false : ((p.f) eVarE).V0();
            int i19 = this.f12922i.f12894g - this.f12921h.f12894g;
            int size = this.f12877k.size();
            int i20 = 0;
            while (true) {
                i6 = -1;
                i7 = 8;
                if (i20 >= size) {
                    i20 = -1;
                    break;
                } else if (((m) this.f12877k.get(i20)).f12915b.M() != 8) {
                    break;
                } else {
                    i20++;
                }
            }
            int i21 = size - 1;
            int i22 = i21;
            while (true) {
                if (i22 < 0) {
                    break;
                }
                if (((m) this.f12877k.get(i22)).f12915b.M() != 8) {
                    i6 = i22;
                    break;
                }
                i22--;
            }
            int i23 = 0;
            while (i23 < 2) {
                int i24 = 0;
                i9 = 0;
                i10 = 0;
                int i25 = 0;
                f6 = 0.0f;
                while (i24 < size) {
                    m mVar = (m) this.f12877k.get(i24);
                    if (mVar.f12915b.M() != i7) {
                        i25++;
                        if (i24 > 0 && i24 >= i20) {
                            i9 += mVar.f12921h.f12893f;
                        }
                        g gVar = mVar.f12918e;
                        int i26 = gVar.f12894g;
                        boolean z7 = mVar.f12917d != e.b.MATCH_CONSTRAINT;
                        if (z7) {
                            int i27 = this.f12919f;
                            if (i27 == 0 && !mVar.f12915b.f12762e.f12918e.f12897j) {
                                return;
                            }
                            if (i27 == 1 && !mVar.f12915b.f12764f.f12918e.f12897j) {
                                return;
                            } else {
                                i17 = i26;
                            }
                        } else {
                            i17 = i26;
                            if (mVar.f12914a == 1 && i23 == 0) {
                                i18 = gVar.f12900m;
                                i10++;
                            } else if (gVar.f12897j) {
                                i18 = i17;
                            }
                            z7 = true;
                            if (z7) {
                                i10++;
                                float f8 = mVar.f12915b.f12787q0[this.f12919f];
                                if (f8 >= 0.0f) {
                                    f6 += f8;
                                }
                            } else {
                                i9 += i18;
                            }
                            if (i24 >= i21 && i24 < i6) {
                                i9 += -mVar.f12922i.f12893f;
                            }
                        }
                        i18 = i17;
                        if (z7) {
                        }
                        if (i24 >= i21) {
                        }
                    }
                    i24++;
                    i7 = 8;
                }
                if (i9 < i19 || i10 == 0) {
                    i8 = i25;
                    break;
                } else {
                    i23++;
                    i7 = 8;
                }
            }
            i8 = 0;
            i9 = 0;
            i10 = 0;
            f6 = 0.0f;
            int i28 = this.f12921h.f12894g;
            if (zV0) {
                i28 = this.f12922i.f12894g;
            }
            if (i9 > i19) {
                int i29 = (int) (((i9 - i19) / 2.0f) + 0.5f);
                i28 = zV0 ? i28 + i29 : i28 - i29;
            }
            if (i10 > 0) {
                float f9 = i19 - i9;
                int i30 = (int) ((f9 / i10) + 0.5f);
                int i31 = 0;
                int i32 = 0;
                while (i31 < size) {
                    m mVar2 = (m) this.f12877k.get(i31);
                    int i33 = i30;
                    int i34 = i9;
                    if (mVar2.f12915b.M() != 8 && mVar2.f12917d == e.b.MATCH_CONSTRAINT) {
                        g gVar2 = mVar2.f12918e;
                        if (gVar2.f12897j) {
                            z6 = zV0;
                            i14 = i8;
                            i15 = i28;
                            f7 = f9;
                        } else {
                            if (f6 > 0.0f) {
                                i15 = i28;
                                i16 = (int) (((mVar2.f12915b.f12787q0[this.f12919f] * f9) / f6) + 0.5f);
                            } else {
                                i15 = i28;
                                i16 = i33;
                            }
                            if (this.f12919f == 0) {
                                p.e eVar = mVar2.f12915b;
                                f7 = f9;
                                int i35 = eVar.f12784p;
                                z6 = zV0;
                                i14 = i8;
                                iMax = Math.max(eVar.f12782o, mVar2.f12914a == 1 ? Math.min(i16, gVar2.f12900m) : i16);
                                if (i35 > 0) {
                                    iMax = Math.min(i35, iMax);
                                }
                                if (iMax != i16) {
                                    i32++;
                                    i16 = iMax;
                                }
                                mVar2.f12918e.d(i16);
                            } else {
                                z6 = zV0;
                                i14 = i8;
                                f7 = f9;
                                p.e eVar2 = mVar2.f12915b;
                                int i36 = eVar2.f12790s;
                                iMax = Math.max(eVar2.f12788r, mVar2.f12914a == 1 ? Math.min(i16, gVar2.f12900m) : i16);
                                if (i36 > 0) {
                                    iMax = Math.min(i36, iMax);
                                }
                                if (iMax != i16) {
                                }
                                mVar2.f12918e.d(i16);
                            }
                        }
                    }
                    i31++;
                    i30 = i33;
                    i9 = i34;
                    i28 = i15;
                    f9 = f7;
                    zV0 = z6;
                    i8 = i14;
                }
                z5 = zV0;
                i11 = i8;
                i12 = i28;
                int i37 = i9;
                if (i32 > 0) {
                    i10 -= i32;
                    int i38 = 0;
                    for (int i39 = 0; i39 < size; i39++) {
                        m mVar3 = (m) this.f12877k.get(i39);
                        if (mVar3.f12915b.M() != 8) {
                            if (i39 > 0 && i39 >= i20) {
                                i38 += mVar3.f12921h.f12893f;
                            }
                            i38 += mVar3.f12918e.f12894g;
                            if (i39 < i21 && i39 < i6) {
                                i38 += -mVar3.f12922i.f12893f;
                            }
                        }
                    }
                    i9 = i38;
                } else {
                    i9 = i37;
                }
                i13 = 2;
                if (this.f12878l == 2 && i32 == 0) {
                    this.f12878l = 0;
                }
            } else {
                z5 = zV0;
                i11 = i8;
                i12 = i28;
                i13 = 2;
            }
            if (i9 > i19) {
                this.f12878l = i13;
            }
            if (i11 > 0 && i10 == 0 && i20 == i6) {
                this.f12878l = i13;
            }
            int i40 = this.f12878l;
            int i41 = i11;
            if (i40 == 1) {
                int i42 = i41 > 1 ? (i19 - i9) / (i41 - 1) : i41 == 1 ? (i19 - i9) / 2 : 0;
                if (i10 > 0) {
                    i42 = 0;
                }
                int i43 = i12;
                for (int i44 = 0; i44 < size; i44++) {
                    m mVar4 = (m) this.f12877k.get(z5 ? size - (i44 + 1) : i44);
                    if (mVar4.f12915b.M() == 8) {
                        mVar4.f12921h.d(i43);
                        mVar4.f12922i.d(i43);
                    } else {
                        if (i44 > 0) {
                            i43 = z5 ? i43 - i42 : i43 + i42;
                        }
                        if (i44 > 0 && i44 >= i20) {
                            int i45 = mVar4.f12921h.f12893f;
                            i43 = z5 ? i43 - i45 : i43 + i45;
                        }
                        (z5 ? mVar4.f12922i : mVar4.f12921h).d(i43);
                        g gVar3 = mVar4.f12918e;
                        int i46 = gVar3.f12894g;
                        if (mVar4.f12917d == e.b.MATCH_CONSTRAINT && mVar4.f12914a == 1) {
                            i46 = gVar3.f12900m;
                        }
                        i43 = z5 ? i43 - i46 : i43 + i46;
                        (z5 ? mVar4.f12921h : mVar4.f12922i).d(i43);
                        mVar4.f12920g = true;
                        if (i44 < i21 && i44 < i6) {
                            int i47 = -mVar4.f12922i.f12893f;
                            i43 = z5 ? i43 - i47 : i43 + i47;
                        }
                    }
                }
                return;
            }
            if (i40 == 0) {
                int i48 = (i19 - i9) / (i41 + 1);
                if (i10 > 0) {
                    i48 = 0;
                }
                int i49 = i12;
                for (int i50 = 0; i50 < size; i50++) {
                    m mVar5 = (m) this.f12877k.get(z5 ? size - (i50 + 1) : i50);
                    if (mVar5.f12915b.M() == 8) {
                        mVar5.f12921h.d(i49);
                        mVar5.f12922i.d(i49);
                    } else {
                        int i51 = z5 ? i49 - i48 : i49 + i48;
                        if (i50 > 0 && i50 >= i20) {
                            int i52 = mVar5.f12921h.f12893f;
                            i51 = z5 ? i51 - i52 : i51 + i52;
                        }
                        (z5 ? mVar5.f12922i : mVar5.f12921h).d(i51);
                        g gVar4 = mVar5.f12918e;
                        int iMin = gVar4.f12894g;
                        if (mVar5.f12917d == e.b.MATCH_CONSTRAINT && mVar5.f12914a == 1) {
                            iMin = Math.min(iMin, gVar4.f12900m);
                        }
                        i49 = z5 ? i51 - iMin : i51 + iMin;
                        (z5 ? mVar5.f12921h : mVar5.f12922i).d(i49);
                        if (i50 < i21 && i50 < i6) {
                            int i53 = -mVar5.f12922i.f12893f;
                            i49 = z5 ? i49 - i53 : i49 + i53;
                        }
                    }
                }
                return;
            }
            if (i40 == 2) {
                float fU = this.f12919f == 0 ? this.f12915b.u() : this.f12915b.I();
                if (z5) {
                    fU = 1.0f - fU;
                }
                int i54 = (int) (((i19 - i9) * fU) + 0.5f);
                if (i54 < 0 || i10 > 0) {
                    i54 = 0;
                }
                int i55 = z5 ? i12 - i54 : i12 + i54;
                for (int i56 = 0; i56 < size; i56++) {
                    m mVar6 = (m) this.f12877k.get(z5 ? size - (i56 + 1) : i56);
                    if (mVar6.f12915b.M() == 8) {
                        mVar6.f12921h.d(i55);
                        mVar6.f12922i.d(i55);
                    } else {
                        if (i56 > 0 && i56 >= i20) {
                            int i57 = mVar6.f12921h.f12893f;
                            i55 = z5 ? i55 - i57 : i55 + i57;
                        }
                        (z5 ? mVar6.f12922i : mVar6.f12921h).d(i55);
                        g gVar5 = mVar6.f12918e;
                        int i58 = gVar5.f12894g;
                        if (mVar6.f12917d == e.b.MATCH_CONSTRAINT && mVar6.f12914a == 1) {
                            i58 = gVar5.f12900m;
                        }
                        i55 = z5 ? i55 - i58 : i55 + i58;
                        (z5 ? mVar6.f12921h : mVar6.f12922i).d(i55);
                        if (i56 < i21 && i56 < i6) {
                            int i59 = -mVar6.f12922i.f12893f;
                            i55 = z5 ? i55 - i59 : i55 + i59;
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00a5 A[PHI: r0 r1
      0x00a5: PHI (r0v13 int) = (r0v10 int), (r0v19 int) binds: [B:29:0x00a3, B:19:0x006d] A[DONT_GENERATE, DONT_INLINE]
      0x00a5: PHI (r1v3 q.f) = (r1v2 q.f), (r1v7 q.f) binds: [B:29:0x00a3, B:19:0x006d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // q.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void d() {
        f fVarI;
        int iB;
        Iterator it = this.f12877k.iterator();
        while (it.hasNext()) {
            ((m) it.next()).d();
        }
        int size = this.f12877k.size();
        if (size < 1) {
            return;
        }
        p.e eVar = ((m) this.f12877k.get(0)).f12915b;
        p.e eVar2 = ((m) this.f12877k.get(size - 1)).f12915b;
        if (this.f12919f == 0) {
            p.d dVar = eVar.B;
            p.d dVar2 = eVar2.D;
            f fVarI2 = i(dVar, 0);
            int iB2 = dVar.b();
            p.e eVarR = r();
            if (eVarR != null) {
                iB2 = eVarR.B.b();
            }
            if (fVarI2 != null) {
                b(this.f12921h, fVarI2, iB2);
            }
            fVarI = i(dVar2, 0);
            iB = dVar2.b();
            p.e eVarS = s();
            if (eVarS != null) {
                iB = eVarS.D.b();
            }
            if (fVarI != null) {
                b(this.f12922i, fVarI, -iB);
            }
        } else {
            p.d dVar3 = eVar.C;
            p.d dVar4 = eVar2.E;
            f fVarI3 = i(dVar3, 1);
            int iB3 = dVar3.b();
            p.e eVarR2 = r();
            if (eVarR2 != null) {
                iB3 = eVarR2.C.b();
            }
            if (fVarI3 != null) {
                b(this.f12921h, fVarI3, iB3);
            }
            fVarI = i(dVar4, 1);
            iB = dVar4.b();
            p.e eVarS2 = s();
            if (eVarS2 != null) {
                iB = eVarS2.E.b();
            }
            if (fVarI != null) {
            }
        }
        this.f12921h.f12888a = this;
        this.f12922i.f12888a = this;
    }

    @Override // q.m
    public void e() {
        for (int i6 = 0; i6 < this.f12877k.size(); i6++) {
            ((m) this.f12877k.get(i6)).e();
        }
    }

    @Override // q.m
    void f() {
        this.f12916c = null;
        Iterator it = this.f12877k.iterator();
        while (it.hasNext()) {
            ((m) it.next()).f();
        }
    }

    @Override // q.m
    public long j() {
        int size = this.f12877k.size();
        long j6 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            m mVar = (m) this.f12877k.get(i6);
            j6 = j6 + ((long) mVar.f12921h.f12893f) + mVar.j() + ((long) mVar.f12922i.f12893f);
        }
        return j6;
    }

    @Override // q.m
    boolean m() {
        int size = this.f12877k.size();
        for (int i6 = 0; i6 < size; i6++) {
            if (!((m) this.f12877k.get(i6)).m()) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ChainRun ");
        sb.append(this.f12919f == 0 ? "horizontal : " : "vertical : ");
        String string = sb.toString();
        Iterator it = this.f12877k.iterator();
        while (it.hasNext()) {
            String str = string + "<";
            string = (str + ((m) it.next())) + "> ";
        }
        return string;
    }
}
