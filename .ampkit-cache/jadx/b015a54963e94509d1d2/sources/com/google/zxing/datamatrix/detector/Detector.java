package com.google.zxing.datamatrix.detector;

import com.google.zxing.NotFoundException;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import defpackage.q83;
import defpackage.qb1;
import defpackage.qm;
import defpackage.r12;
import defpackage.sd4;
import defpackage.vh0;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class Detector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final qm f11829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final sd4 f11830b;

    private static final class ResultPointsAndTransitionsComparator implements Serializable, Comparator<b> {
        private ResultPointsAndTransitionsComparator() {
        }

        @Override // java.util.Comparator
        public int compare(b bVar, b bVar2) {
            return bVar.c() - bVar2.c();
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final q83 f11831a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final q83 f11832b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f11833c;

        q83 a() {
            return this.f11831a;
        }

        q83 b() {
            return this.f11832b;
        }

        int c() {
            return this.f11833c;
        }

        public String toString() {
            return this.f11831a + HXBridgeUtil.SPLIT_MARK + this.f11832b + '/' + this.f11833c;
        }

        private b(q83 q83Var, q83 q83Var2, int i) {
            this.f11831a = q83Var;
            this.f11832b = q83Var2;
            this.f11833c = i;
        }
    }

    public Detector(qm qmVar) throws NotFoundException {
        this.f11829a = qmVar;
        this.f11830b = new sd4(qmVar);
    }

    private q83 a(q83 q83Var, q83 q83Var2, q83 q83Var3, q83 q83Var4, int i) {
        float f = i;
        float fD = d(q83Var, q83Var2) / f;
        float fD2 = d(q83Var3, q83Var4);
        q83 q83Var5 = new q83(q83Var4.c() + (((q83Var4.c() - q83Var3.c()) / fD2) * fD), q83Var4.d() + (fD * ((q83Var4.d() - q83Var3.d()) / fD2)));
        float fD3 = d(q83Var, q83Var3) / f;
        float fD4 = d(q83Var2, q83Var4);
        q83 q83Var6 = new q83(q83Var4.c() + (((q83Var4.c() - q83Var2.c()) / fD4) * fD3), q83Var4.d() + (fD3 * ((q83Var4.d() - q83Var2.d()) / fD4)));
        if (f(q83Var5)) {
            return (f(q83Var6) && Math.abs(h(q83Var3, q83Var5).c() - h(q83Var2, q83Var5).c()) > Math.abs(h(q83Var3, q83Var6).c() - h(q83Var2, q83Var6).c())) ? q83Var6 : q83Var5;
        }
        if (f(q83Var6)) {
            return q83Var6;
        }
        return null;
    }

    private q83 b(q83 q83Var, q83 q83Var2, q83 q83Var3, q83 q83Var4, int i, int i2) {
        float fD = d(q83Var, q83Var2) / i;
        float fD2 = d(q83Var3, q83Var4);
        q83 q83Var5 = new q83(q83Var4.c() + (((q83Var4.c() - q83Var3.c()) / fD2) * fD), q83Var4.d() + (fD * ((q83Var4.d() - q83Var3.d()) / fD2)));
        float fD3 = d(q83Var, q83Var3) / i2;
        float fD4 = d(q83Var2, q83Var4);
        q83 q83Var6 = new q83(q83Var4.c() + (((q83Var4.c() - q83Var2.c()) / fD4) * fD3), q83Var4.d() + (fD3 * ((q83Var4.d() - q83Var2.d()) / fD4)));
        if (f(q83Var5)) {
            return (f(q83Var6) && Math.abs(i - h(q83Var3, q83Var5).c()) + Math.abs(i2 - h(q83Var2, q83Var5).c()) > Math.abs(i - h(q83Var3, q83Var6).c()) + Math.abs(i2 - h(q83Var2, q83Var6).c())) ? q83Var6 : q83Var5;
        }
        if (f(q83Var6)) {
            return q83Var6;
        }
        return null;
    }

    private static int d(q83 q83Var, q83 q83Var2) {
        return r12.c(q83.b(q83Var, q83Var2));
    }

    private static void e(Map<q83, Integer> map, q83 q83Var) {
        Integer num = map.get(q83Var);
        map.put(q83Var, Integer.valueOf(num != null ? 1 + num.intValue() : 1));
    }

    private boolean f(q83 q83Var) {
        return q83Var.c() >= 0.0f && q83Var.c() < ((float) this.f11829a.k()) && q83Var.d() > 0.0f && q83Var.d() < ((float) this.f11829a.g());
    }

    private static qm g(qm qmVar, q83 q83Var, q83 q83Var2, q83 q83Var3, q83 q83Var4, int i, int i2) throws NotFoundException {
        float f = i - 0.5f;
        float f2 = i2 - 0.5f;
        return qb1.b().c(qmVar, i, i2, 0.5f, 0.5f, f, 0.5f, f, f2, 0.5f, f2, q83Var.c(), q83Var.d(), q83Var4.c(), q83Var4.d(), q83Var3.c(), q83Var3.d(), q83Var2.c(), q83Var2.d());
    }

    private b h(q83 q83Var, q83 q83Var2) {
        int iC = (int) q83Var.c();
        int iD = (int) q83Var.d();
        int iC2 = (int) q83Var2.c();
        int iD2 = (int) q83Var2.d();
        int i = 0;
        boolean z = Math.abs(iD2 - iD) > Math.abs(iC2 - iC);
        if (z) {
            iD = iC;
            iC = iD;
            iD2 = iC2;
            iC2 = iD2;
        }
        int iAbs = Math.abs(iC2 - iC);
        int iAbs2 = Math.abs(iD2 - iD);
        int i2 = (-iAbs) / 2;
        int i3 = iD < iD2 ? 1 : -1;
        int i4 = iC >= iC2 ? -1 : 1;
        boolean zD = this.f11829a.d(z ? iD : iC, z ? iC : iD);
        while (iC != iC2) {
            boolean zD2 = this.f11829a.d(z ? iD : iC, z ? iC : iD);
            if (zD2 != zD) {
                i++;
                zD = zD2;
            }
            i2 += iAbs2;
            if (i2 > 0) {
                if (iD == iD2) {
                    break;
                }
                iD += i3;
                i2 -= iAbs;
            }
            iC += i4;
        }
        return new b(q83Var, q83Var2, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public vh0 c() throws NotFoundException {
        q83 q83Var;
        qm qmVarG;
        q83[] q83VarArrC = this.f11830b.c();
        q83 q83Var2 = q83VarArrC[0];
        q83 q83Var3 = q83VarArrC[1];
        q83 q83Var4 = q83VarArrC[2];
        q83 q83Var5 = q83VarArrC[3];
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(h(q83Var2, q83Var3));
        arrayList.add(h(q83Var2, q83Var4));
        arrayList.add(h(q83Var3, q83Var5));
        arrayList.add(h(q83Var4, q83Var5));
        q83 q83Var6 = null;
        Collections.sort(arrayList, new ResultPointsAndTransitionsComparator());
        b bVar = (b) arrayList.get(0);
        b bVar2 = (b) arrayList.get(1);
        HashMap map = new HashMap();
        e(map, bVar.a());
        e(map, bVar.b());
        e(map, bVar2.a());
        e(map, bVar2.b());
        q83 q83Var7 = null;
        q83 q83Var8 = null;
        for (Map.Entry entry : map.entrySet()) {
            q83 q83Var9 = (q83) entry.getKey();
            if (((Integer) entry.getValue()).intValue() == 2) {
                q83Var7 = q83Var9;
            } else if (q83Var6 == null) {
                q83Var6 = q83Var9;
            } else {
                q83Var8 = q83Var9;
            }
        }
        if (q83Var6 == null || q83Var7 == null || q83Var8 == null) {
            throw NotFoundException.getNotFoundInstance();
        }
        q83[] q83VarArr = {q83Var6, q83Var7, q83Var8};
        q83.e(q83VarArr);
        q83 q83Var10 = q83VarArr[0];
        q83 q83Var11 = q83VarArr[1];
        q83 q83Var12 = q83VarArr[2];
        q83 q83Var13 = !map.containsKey(q83Var2) ? q83Var2 : !map.containsKey(q83Var3) ? q83Var3 : !map.containsKey(q83Var4) ? q83Var4 : q83Var5;
        int iC = h(q83Var12, q83Var13).c();
        int iC2 = h(q83Var10, q83Var13).c();
        if ((iC & 1) == 1) {
            iC++;
        }
        int i = iC + 2;
        if ((iC2 & 1) == 1) {
            iC2++;
        }
        int i2 = iC2 + 2;
        if (i * 4 >= i2 * 7 || i2 * 4 >= i * 7) {
            q83Var = q83Var12;
            q83 q83VarB = b(q83Var11, q83Var10, q83Var12, q83Var13, i, i2);
            if (q83VarB != null) {
                q83Var13 = q83VarB;
            }
            int iC3 = h(q83Var, q83Var13).c();
            int iC4 = h(q83Var10, q83Var13).c();
            if ((iC3 & 1) == 1) {
                iC3++;
            }
            int i3 = iC3;
            if ((iC4 & 1) == 1) {
                iC4++;
            }
            qmVarG = g(this.f11829a, q83Var, q83Var11, q83Var10, q83Var13, i3, iC4);
        } else {
            q83 q83VarA = a(q83Var11, q83Var10, q83Var12, q83Var13, Math.min(i2, i));
            if (q83VarA != null) {
                q83Var13 = q83VarA;
            }
            int iMax = Math.max(h(q83Var12, q83Var13).c(), h(q83Var10, q83Var13).c()) + 1;
            if ((iMax & 1) == 1) {
                iMax++;
            }
            int i4 = iMax;
            qmVarG = g(this.f11829a, q83Var12, q83Var11, q83Var10, q83Var13, i4, i4);
            q83Var = q83Var12;
        }
        return new vh0(qmVarG, new q83[]{q83Var, q83Var11, q83Var10, q83Var13});
    }
}
