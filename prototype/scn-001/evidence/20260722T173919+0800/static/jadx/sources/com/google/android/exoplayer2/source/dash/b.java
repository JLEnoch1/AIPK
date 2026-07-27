package com.google.android.exoplayer2.source.dash;

import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseIntArray;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.drm.h;
import com.google.android.exoplayer2.drm.i;
import com.google.android.exoplayer2.source.b0;
import com.google.android.exoplayer2.source.dash.a;
import com.google.android.exoplayer2.source.dash.e;
import com.google.android.exoplayer2.source.n;
import com.google.android.exoplayer2.source.p;
import com.google.android.exoplayer2.v0;
import com.google.common.primitives.Ints;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.bs0;
import defpackage.d5;
import defpackage.do0;
import defpackage.e70;
import defpackage.fq0;
import defpackage.l63;
import defpackage.ml;
import defpackage.n10;
import defpackage.nb3;
import defpackage.p54;
import defpackage.qx2;
import defpackage.rh0;
import defpackage.td3;
import defpackage.u5;
import defpackage.ur2;
import defpackage.uv1;
import defpackage.vw;
import defpackage.xy3;
import defpackage.xz3;
import defpackage.zy3;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
final class b implements n, b0.a<vw<com.google.android.exoplayer2.source.dash.a>>, vw.b<com.google.android.exoplayer2.source.dash.a> {
    private static final Pattern y = Pattern.compile("CC([1-4])=(.+)");
    private static final Pattern z = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f9726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a.InterfaceC0427a f9727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final xz3 f9728c;
    private final i d;
    private final com.google.android.exoplayer2.upstream.c e;
    private final ml f;
    private final long g;
    private final uv1 h;
    private final u5 i;
    private final zy3 j;
    private final a[] k;
    private final n10 l;
    private final e m;
    private final p.a o;
    private final h.a p;
    private final qx2 q;

    @Nullable
    private n.a r;
    private b0 u;
    private e70 v;
    private int w;
    private List<fq0> x;
    private vw<com.google.android.exoplayer2.source.dash.a>[] s = E(0);
    private d[] t = new d[0];
    private final IdentityHashMap<vw<com.google.android.exoplayer2.source.dash.a>, e.c> n = new IdentityHashMap<>();

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int[] f9729a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f9730b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f9731c;
        public final int d;
        public final int e;
        public final int f;
        public final int g;

        private a(int i, int i2, int[] iArr, int i3, int i4, int i5, int i6) {
            this.f9730b = i;
            this.f9729a = iArr;
            this.f9731c = i2;
            this.e = i3;
            this.f = i4;
            this.g = i5;
            this.d = i6;
        }

        public static a a(int[] iArr, int i) {
            return new a(3, 1, iArr, i, -1, -1, -1);
        }

        public static a b(int[] iArr, int i) {
            return new a(5, 1, iArr, i, -1, -1, -1);
        }

        public static a c(int i) {
            return new a(5, 2, new int[0], -1, -1, -1, i);
        }

        public static a d(int i, int[] iArr, int i2, int i3, int i4) {
            return new a(i, 0, iArr, i2, i3, i4, -1);
        }
    }

    public b(int i, e70 e70Var, ml mlVar, int i2, a.InterfaceC0427a interfaceC0427a, @Nullable xz3 xz3Var, i iVar, h.a aVar, com.google.android.exoplayer2.upstream.c cVar, p.a aVar2, long j, uv1 uv1Var, u5 u5Var, n10 n10Var, e.b bVar, qx2 qx2Var) {
        this.f9726a = i;
        this.v = e70Var;
        this.f = mlVar;
        this.w = i2;
        this.f9727b = interfaceC0427a;
        this.f9728c = xz3Var;
        this.d = iVar;
        this.p = aVar;
        this.e = cVar;
        this.o = aVar2;
        this.g = j;
        this.h = uv1Var;
        this.i = u5Var;
        this.l = n10Var;
        this.q = qx2Var;
        this.m = new e(e70Var, bVar, u5Var);
        this.u = n10Var.a(this.s);
        ur2 ur2VarD = e70Var.d(i2);
        List<fq0> list = ur2VarD.d;
        this.x = list;
        Pair<zy3, a[]> pairS = s(iVar, ur2VarD.f26878c, list);
        this.j = (zy3) pairS.first;
        this.k = (a[]) pairS.second;
    }

    private int A(int i, int[] iArr) {
        int i2 = iArr[i];
        if (i2 == -1) {
            return -1;
        }
        int i3 = this.k[i2].e;
        for (int i4 = 0; i4 < iArr.length; i4++) {
            int i5 = iArr[i4];
            if (i5 == i3 && this.k[i5].f9731c == 0) {
                return i4;
            }
        }
        return -1;
    }

    private int[] B(bs0[] bs0VarArr) {
        int[] iArr = new int[bs0VarArr.length];
        for (int i = 0; i < bs0VarArr.length; i++) {
            bs0 bs0Var = bs0VarArr[i];
            if (bs0Var != null) {
                iArr[i] = this.j.c(bs0Var.d());
            } else {
                iArr[i] = -1;
            }
        }
        return iArr;
    }

    private static boolean C(List<d5> list, int[] iArr) {
        for (int i : iArr) {
            List<l63> list2 = list.get(i).f20024c;
            for (int i2 = 0; i2 < list2.size(); i2++) {
                if (!list2.get(i2).e.isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    private static int D(int i, List<d5> list, int[][] iArr, boolean[] zArr, v0[][] v0VarArr) {
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            if (C(list, iArr[i3])) {
                zArr[i3] = true;
                i2++;
            }
            v0[] v0VarArrY = y(list, iArr[i3]);
            v0VarArr[i3] = v0VarArrY;
            if (v0VarArrY.length != 0) {
                i2++;
            }
        }
        return i2;
    }

    private static vw<com.google.android.exoplayer2.source.dash.a>[] E(int i) {
        return new vw[i];
    }

    private static v0[] G(rh0 rh0Var, Pattern pattern, v0 v0Var) {
        String str = rh0Var.f25915b;
        if (str == null) {
            return new v0[]{v0Var};
        }
        String[] strArrW0 = p54.W0(str, ";");
        v0[] v0VarArr = new v0[strArrW0.length];
        for (int i = 0; i < strArrW0.length; i++) {
            Matcher matcher = pattern.matcher(strArrW0[i]);
            if (!matcher.matches()) {
                return new v0[]{v0Var};
            }
            int i2 = Integer.parseInt(matcher.group(1));
            v0VarArr[i] = v0Var.b().U(v0Var.f10199a + Constants.COLON_SEPARATOR + i2).H(i2).X(matcher.group(2)).G();
        }
        return v0VarArr;
    }

    private void I(bs0[] bs0VarArr, boolean[] zArr, nb3[] nb3VarArr) {
        for (int i = 0; i < bs0VarArr.length; i++) {
            if (bs0VarArr[i] == null || !zArr[i]) {
                nb3 nb3Var = nb3VarArr[i];
                if (nb3Var instanceof vw) {
                    ((vw) nb3Var).P(this);
                } else if (nb3Var instanceof vw.a) {
                    ((vw.a) nb3Var).c();
                }
                nb3VarArr[i] = null;
            }
        }
    }

    private void J(bs0[] bs0VarArr, nb3[] nb3VarArr, int[] iArr) {
        boolean z2;
        for (int i = 0; i < bs0VarArr.length; i++) {
            nb3 nb3Var = nb3VarArr[i];
            if ((nb3Var instanceof do0) || (nb3Var instanceof vw.a)) {
                int iA = A(i, iArr);
                if (iA == -1) {
                    z2 = nb3VarArr[i] instanceof do0;
                } else {
                    nb3 nb3Var2 = nb3VarArr[i];
                    z2 = (nb3Var2 instanceof vw.a) && ((vw.a) nb3Var2).f27236a == nb3VarArr[iA];
                }
                if (!z2) {
                    nb3 nb3Var3 = nb3VarArr[i];
                    if (nb3Var3 instanceof vw.a) {
                        ((vw.a) nb3Var3).c();
                    }
                    nb3VarArr[i] = null;
                }
            }
        }
    }

    private void K(bs0[] bs0VarArr, nb3[] nb3VarArr, boolean[] zArr, long j, int[] iArr) {
        for (int i = 0; i < bs0VarArr.length; i++) {
            bs0 bs0Var = bs0VarArr[i];
            if (bs0Var != null) {
                nb3 nb3Var = nb3VarArr[i];
                if (nb3Var == null) {
                    zArr[i] = true;
                    a aVar = this.k[iArr[i]];
                    int i2 = aVar.f9731c;
                    if (i2 == 0) {
                        nb3VarArr[i] = q(aVar, bs0Var, j);
                    } else if (i2 == 2) {
                        nb3VarArr[i] = new d(this.x.get(aVar.d), bs0Var.d().c(0), this.v.d);
                    }
                } else if (nb3Var instanceof vw) {
                    ((com.google.android.exoplayer2.source.dash.a) ((vw) nb3Var).D()).b(bs0Var);
                }
            }
        }
        for (int i3 = 0; i3 < bs0VarArr.length; i3++) {
            if (nb3VarArr[i3] == null && bs0VarArr[i3] != null) {
                a aVar2 = this.k[iArr[i3]];
                if (aVar2.f9731c == 1) {
                    int iA = A(i3, iArr);
                    if (iA == -1) {
                        nb3VarArr[i3] = new do0();
                    } else {
                        nb3VarArr[i3] = ((vw) nb3VarArr[iA]).S(j, aVar2.f9730b);
                    }
                }
            }
        }
    }

    private static void o(List<fq0> list, xy3[] xy3VarArr, a[] aVarArr, int i) {
        int i2 = 0;
        while (i2 < list.size()) {
            fq0 fq0Var = list.get(i2);
            xy3VarArr[i] = new xy3(fq0Var.a() + Constants.COLON_SEPARATOR + i2, new v0.b().U(fq0Var.a()).g0("application/x-emsg").G());
            aVarArr[i] = a.c(i2);
            i2++;
            i++;
        }
    }

    private static int p(i iVar, List<d5> list, int[][] iArr, int i, boolean[] zArr, v0[][] v0VarArr, xy3[] xy3VarArr, a[] aVarArr) {
        int i2;
        int i3;
        int i4 = 0;
        int i5 = 0;
        while (i4 < i) {
            int[] iArr2 = iArr[i4];
            ArrayList arrayList = new ArrayList();
            for (int i6 : iArr2) {
                arrayList.addAll(list.get(i6).f20024c);
            }
            int size = arrayList.size();
            v0[] v0VarArr2 = new v0[size];
            for (int i7 = 0; i7 < size; i7++) {
                v0 v0Var = ((l63) arrayList.get(i7)).f23833b;
                v0VarArr2[i7] = v0Var.c(iVar.a(v0Var));
            }
            d5 d5Var = list.get(iArr2[0]);
            int i8 = d5Var.f20022a;
            String string = i8 != -1 ? Integer.toString(i8) : "unset:" + i4;
            int i9 = i5 + 1;
            if (zArr[i4]) {
                i2 = i9 + 1;
            } else {
                i2 = i9;
                i9 = -1;
            }
            if (v0VarArr[i4].length != 0) {
                i3 = i2 + 1;
            } else {
                i3 = i2;
                i2 = -1;
            }
            xy3VarArr[i5] = new xy3(string, v0VarArr2);
            aVarArr[i5] = a.d(d5Var.f20023b, iArr2, i5, i9, i2);
            if (i9 != -1) {
                String str = string + ":emsg";
                xy3VarArr[i9] = new xy3(str, new v0.b().U(str).g0("application/x-emsg").G());
                aVarArr[i9] = a.b(iArr2, i5);
            }
            if (i2 != -1) {
                xy3VarArr[i2] = new xy3(string + ":cc", v0VarArr[i4]);
                aVarArr[i2] = a.a(iArr2, i5);
            }
            i4++;
            i5 = i3;
        }
        return i5;
    }

    private vw<com.google.android.exoplayer2.source.dash.a> q(a aVar, bs0 bs0Var, long j) {
        xy3 xy3VarB;
        int i;
        xy3 xy3VarB2;
        int i2;
        int i3 = aVar.f;
        boolean z2 = i3 != -1;
        e.c cVarK = null;
        if (z2) {
            xy3VarB = this.j.b(i3);
            i = 1;
        } else {
            xy3VarB = null;
            i = 0;
        }
        int i4 = aVar.g;
        boolean z3 = i4 != -1;
        if (z3) {
            xy3VarB2 = this.j.b(i4);
            i += xy3VarB2.f27904a;
        } else {
            xy3VarB2 = null;
        }
        v0[] v0VarArr = new v0[i];
        int[] iArr = new int[i];
        if (z2) {
            v0VarArr[0] = xy3VarB.c(0);
            iArr[0] = 5;
            i2 = 1;
        } else {
            i2 = 0;
        }
        ArrayList arrayList = new ArrayList();
        if (z3) {
            for (int i5 = 0; i5 < xy3VarB2.f27904a; i5++) {
                v0 v0VarC = xy3VarB2.c(i5);
                v0VarArr[i2] = v0VarC;
                iArr[i2] = 3;
                arrayList.add(v0VarC);
                i2++;
            }
        }
        if (this.v.d && z2) {
            cVarK = this.m.k();
        }
        e.c cVar = cVarK;
        vw<com.google.android.exoplayer2.source.dash.a> vwVar = new vw<>(aVar.f9730b, iArr, v0VarArr, this.f9727b.a(this.h, this.v, this.f, this.w, aVar.f9729a, bs0Var, aVar.f9730b, this.g, z2, arrayList, cVar, this.f9728c, this.q), this, this.i, j, this.d, this.p, this.e, this.o);
        synchronized (this) {
            this.n.put(vwVar, cVar);
        }
        return vwVar;
    }

    private static Pair<zy3, a[]> s(i iVar, List<d5> list, List<fq0> list2) {
        int[][] iArrZ = z(list);
        int length = iArrZ.length;
        boolean[] zArr = new boolean[length];
        v0[][] v0VarArr = new v0[length][];
        int iD = D(length, list, iArrZ, zArr, v0VarArr) + length + list2.size();
        xy3[] xy3VarArr = new xy3[iD];
        a[] aVarArr = new a[iD];
        o(list2, xy3VarArr, aVarArr, p(iVar, list, iArrZ, length, zArr, v0VarArr, xy3VarArr, aVarArr));
        return Pair.create(new zy3(xy3VarArr), aVarArr);
    }

    @Nullable
    private static rh0 v(List<rh0> list) {
        return w(list, "urn:mpeg:dash:adaptation-set-switching:2016");
    }

    @Nullable
    private static rh0 w(List<rh0> list, String str) {
        for (int i = 0; i < list.size(); i++) {
            rh0 rh0Var = list.get(i);
            if (str.equals(rh0Var.f25914a)) {
                return rh0Var;
            }
        }
        return null;
    }

    @Nullable
    private static rh0 x(List<rh0> list) {
        return w(list, "http://dashif.org/guidelines/trickmode");
    }

    private static v0[] y(List<d5> list, int[] iArr) {
        for (int i : iArr) {
            d5 d5Var = list.get(i);
            List<rh0> list2 = list.get(i).d;
            for (int i2 = 0; i2 < list2.size(); i2++) {
                rh0 rh0Var = list2.get(i2);
                if ("urn:scte:dash:cc:cea-608:2015".equals(rh0Var.f25914a)) {
                    return G(rh0Var, y, new v0.b().g0("application/cea-608").U(d5Var.f20022a + ":cea608").G());
                }
                if ("urn:scte:dash:cc:cea-708:2015".equals(rh0Var.f25914a)) {
                    return G(rh0Var, z, new v0.b().g0("application/cea-708").U(d5Var.f20022a + ":cea708").G());
                }
            }
        }
        return new v0[0];
    }

    private static int[][] z(List<d5> list) {
        int iMin;
        rh0 rh0VarV;
        int size = list.size();
        SparseIntArray sparseIntArray = new SparseIntArray(size);
        ArrayList arrayList = new ArrayList(size);
        SparseArray sparseArray = new SparseArray(size);
        for (int i = 0; i < size; i++) {
            sparseIntArray.put(list.get(i).f20022a, i);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(i));
            arrayList.add(arrayList2);
            sparseArray.put(i, arrayList2);
        }
        for (int i2 = 0; i2 < size; i2++) {
            d5 d5Var = list.get(i2);
            rh0 rh0VarX = x(d5Var.e);
            if (rh0VarX == null) {
                rh0VarX = x(d5Var.f);
            }
            if (rh0VarX == null || (iMin = sparseIntArray.get(Integer.parseInt(rh0VarX.f25915b), -1)) == -1) {
                iMin = i2;
            }
            if (iMin == i2 && (rh0VarV = v(d5Var.f)) != null) {
                for (String str : p54.W0(rh0VarV.f25915b, Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                    int i3 = sparseIntArray.get(Integer.parseInt(str), -1);
                    if (i3 != -1) {
                        iMin = Math.min(iMin, i3);
                    }
                }
            }
            if (iMin != i2) {
                List list2 = (List) sparseArray.get(i2);
                List list3 = (List) sparseArray.get(iMin);
                list3.addAll(list2);
                sparseArray.put(i2, list3);
                arrayList.remove(list2);
            }
        }
        int size2 = arrayList.size();
        int[][] iArr = new int[size2][];
        for (int i4 = 0; i4 < size2; i4++) {
            int[] iArrN = Ints.n((Collection) arrayList.get(i4));
            iArr[i4] = iArrN;
            Arrays.sort(iArrN);
        }
        return iArr;
    }

    @Override // com.google.android.exoplayer2.source.b0.a
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public void f(vw<com.google.android.exoplayer2.source.dash.a> vwVar) {
        this.r.f(this);
    }

    public void H() {
        this.m.o();
        for (vw<com.google.android.exoplayer2.source.dash.a> vwVar : this.s) {
            vwVar.P(this);
        }
        this.r = null;
    }

    public void L(e70 e70Var, int i) {
        this.v = e70Var;
        this.w = i;
        this.m.q(e70Var);
        vw<com.google.android.exoplayer2.source.dash.a>[] vwVarArr = this.s;
        if (vwVarArr != null) {
            for (vw<com.google.android.exoplayer2.source.dash.a> vwVar : vwVarArr) {
                ((com.google.android.exoplayer2.source.dash.a) vwVar.D()).g(e70Var, i);
            }
            this.r.f(this);
        }
        this.x = e70Var.d(i).d;
        for (d dVar : this.t) {
            Iterator<fq0> it = this.x.iterator();
            while (true) {
                if (it.hasNext()) {
                    fq0 next = it.next();
                    if (next.a().equals(dVar.b())) {
                        dVar.d(next, e70Var.d && i == e70Var.e() - 1);
                    }
                }
            }
        }
    }

    @Override // vw.b
    public synchronized void a(vw<com.google.android.exoplayer2.source.dash.a> vwVar) {
        e.c cVarRemove = this.n.remove(vwVar);
        if (cVarRemove != null) {
            cVarRemove.n();
        }
    }

    @Override // com.google.android.exoplayer2.source.n, com.google.android.exoplayer2.source.b0
    public boolean b() {
        return this.u.b();
    }

    @Override // com.google.android.exoplayer2.source.n, com.google.android.exoplayer2.source.b0
    public long c() {
        return this.u.c();
    }

    @Override // com.google.android.exoplayer2.source.n
    public long d(long j, td3 td3Var) {
        for (vw<com.google.android.exoplayer2.source.dash.a> vwVar : this.s) {
            if (vwVar.f27233a == 2) {
                return vwVar.d(j, td3Var);
            }
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.n, com.google.android.exoplayer2.source.b0
    public boolean e(long j) {
        return this.u.e(j);
    }

    @Override // com.google.android.exoplayer2.source.n, com.google.android.exoplayer2.source.b0
    public long g() {
        return this.u.g();
    }

    @Override // com.google.android.exoplayer2.source.n, com.google.android.exoplayer2.source.b0
    public void h(long j) {
        this.u.h(j);
    }

    @Override // com.google.android.exoplayer2.source.n
    public long j(bs0[] bs0VarArr, boolean[] zArr, nb3[] nb3VarArr, boolean[] zArr2, long j) {
        int[] iArrB = B(bs0VarArr);
        I(bs0VarArr, zArr, nb3VarArr);
        J(bs0VarArr, nb3VarArr, iArrB);
        K(bs0VarArr, nb3VarArr, zArr2, j, iArrB);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (nb3 nb3Var : nb3VarArr) {
            if (nb3Var instanceof vw) {
                arrayList.add((vw) nb3Var);
            } else if (nb3Var instanceof d) {
                arrayList2.add((d) nb3Var);
            }
        }
        vw<com.google.android.exoplayer2.source.dash.a>[] vwVarArrE = E(arrayList.size());
        this.s = vwVarArrE;
        arrayList.toArray(vwVarArrE);
        d[] dVarArr = new d[arrayList2.size()];
        this.t = dVarArr;
        arrayList2.toArray(dVarArr);
        this.u = this.l.a(this.s);
        return j;
    }

    @Override // com.google.android.exoplayer2.source.n
    public long l(long j) {
        for (vw<com.google.android.exoplayer2.source.dash.a> vwVar : this.s) {
            vwVar.R(j);
        }
        for (d dVar : this.t) {
            dVar.c(j);
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.n
    public long m() {
        return -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.source.n
    public void n(n.a aVar, long j) {
        this.r = aVar;
        aVar.k(this);
    }

    @Override // com.google.android.exoplayer2.source.n
    public void r() throws IOException {
        this.h.a();
    }

    @Override // com.google.android.exoplayer2.source.n
    public zy3 t() {
        return this.j;
    }

    @Override // com.google.android.exoplayer2.source.n
    public void u(long j, boolean z2) {
        for (vw<com.google.android.exoplayer2.source.dash.a> vwVar : this.s) {
            vwVar.u(j, z2);
        }
    }
}
