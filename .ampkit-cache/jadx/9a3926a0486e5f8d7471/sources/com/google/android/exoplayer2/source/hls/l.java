package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import android.text.TextUtils;
import b2.e;
import b2.j;
import com.google.android.exoplayer2.drm.t;
import com.google.android.exoplayer2.drm.v;
import com.google.android.exoplayer2.f1;
import com.google.android.exoplayer2.s0;
import com.google.android.exoplayer2.s1;
import com.google.android.exoplayer2.source.hls.q;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import q2.c0;
import q2.i0;
import w1.e0;
import w1.r0;
import w1.s0;
import w1.t;
import w1.x0;
import w1.y0;

/* JADX INFO: loaded from: classes.dex */
public final class l implements w1.t, q.b, j.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f4437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b2.j f4438b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f4439c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i0 f4440d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final v f4441e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final t.a f4442f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final c0 f4443g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final e0.a f4444h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final q2.b f4445k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final w1.i f4448n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f4449o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f4450p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f4451q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private t.a f4452r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f4453s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private y0 f4454t;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private s0 f4458x;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final IdentityHashMap f4446l = new IdentityHashMap();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final t f4447m = new t();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private q[] f4455u = new q[0];

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private q[] f4456v = new q[0];

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int[][] f4457w = new int[0][];

    public l(h hVar, b2.j jVar, g gVar, i0 i0Var, v vVar, t.a aVar, c0 c0Var, e0.a aVar2, q2.b bVar, w1.i iVar, boolean z5, int i6, boolean z6) {
        this.f4437a = hVar;
        this.f4438b = jVar;
        this.f4439c = gVar;
        this.f4440d = i0Var;
        this.f4441e = vVar;
        this.f4442f = aVar;
        this.f4443g = c0Var;
        this.f4444h = aVar2;
        this.f4445k = bVar;
        this.f4448n = iVar;
        this.f4449o = z5;
        this.f4450p = i6;
        this.f4451q = z6;
        this.f4458x = iVar.a(new s0[0]);
    }

    private void p(long j6, List list, List list2, List list3, Map map) {
        ArrayList arrayList = new ArrayList(list.size());
        ArrayList arrayList2 = new ArrayList(list.size());
        ArrayList arrayList3 = new ArrayList(list.size());
        HashSet hashSet = new HashSet();
        for (int i6 = 0; i6 < list.size(); i6++) {
            String str = ((e.a) list.get(i6)).f3081d;
            if (hashSet.add(str)) {
                arrayList.clear();
                arrayList2.clear();
                arrayList3.clear();
                boolean z5 = true;
                for (int i7 = 0; i7 < list.size(); i7++) {
                    if (com.google.android.exoplayer2.util.s0.c(str, ((e.a) list.get(i7)).f3081d)) {
                        e.a aVar = (e.a) list.get(i7);
                        arrayList3.add(Integer.valueOf(i7));
                        arrayList.add(aVar.f3078a);
                        arrayList2.add(aVar.f3079b);
                        z5 &= aVar.f3079b.f4181k != null;
                    }
                }
                q qVarW = w(1, (Uri[]) arrayList.toArray((Uri[]) com.google.android.exoplayer2.util.s0.k(new Uri[0])), (com.google.android.exoplayer2.s0[]) arrayList2.toArray(new com.google.android.exoplayer2.s0[0]), null, Collections.emptyList(), map, j6);
                list3.add(com.google.common.primitives.b.h(arrayList3));
                list2.add(qVarW);
                if (this.f4449o && z5) {
                    qVarW.b0(new x0[]{new x0((com.google.android.exoplayer2.s0[]) arrayList2.toArray(new com.google.android.exoplayer2.s0[0]))}, 0, new int[0]);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void r(b2.e eVar, long j6, List list, List list2, Map map) {
        boolean z5;
        boolean z6;
        int i6;
        int size = eVar.f3069e.size();
        int[] iArr = new int[size];
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < eVar.f3069e.size(); i9++) {
            com.google.android.exoplayer2.s0 s0Var = ((e.b) eVar.f3069e.get(i9)).f3083b;
            if (s0Var.f4190t > 0 || com.google.android.exoplayer2.util.s0.J(s0Var.f4181k, 2) != null) {
                iArr[i9] = 2;
                i7++;
            } else if (com.google.android.exoplayer2.util.s0.J(s0Var.f4181k, 1) != null) {
                iArr[i9] = 1;
                i8++;
            } else {
                iArr[i9] = -1;
            }
        }
        if (i7 > 0) {
            size = i7;
            z5 = true;
        } else {
            if (i8 < size) {
                size -= i8;
                z5 = false;
                z6 = true;
                Uri[] uriArr = new Uri[size];
                com.google.android.exoplayer2.s0[] s0VarArr = new com.google.android.exoplayer2.s0[size];
                int[] iArr2 = new int[size];
                int i10 = 0;
                for (i6 = 0; i6 < eVar.f3069e.size(); i6++) {
                    if ((!z5 || iArr[i6] == 2) && (!z6 || iArr[i6] != 1)) {
                        e.b bVar = (e.b) eVar.f3069e.get(i6);
                        uriArr[i10] = bVar.f3082a;
                        s0VarArr[i10] = bVar.f3083b;
                        iArr2[i10] = i6;
                        i10++;
                    }
                }
                String str = s0VarArr[0].f4181k;
                q qVarW = w(0, uriArr, s0VarArr, eVar.f3074j, eVar.f3075k, map, j6);
                list.add(qVarW);
                list2.add(iArr2);
                if (this.f4449o || str == null) {
                }
                boolean z7 = com.google.android.exoplayer2.util.s0.J(str, 2) != null;
                boolean z8 = com.google.android.exoplayer2.util.s0.J(str, 1) != null;
                ArrayList arrayList = new ArrayList();
                if (z7) {
                    com.google.android.exoplayer2.s0[] s0VarArr2 = new com.google.android.exoplayer2.s0[size];
                    for (int i11 = 0; i11 < size; i11++) {
                        s0VarArr2[i11] = z(s0VarArr[i11]);
                    }
                    arrayList.add(new x0(s0VarArr2));
                    if (z8 && (eVar.f3074j != null || eVar.f3071g.isEmpty())) {
                        arrayList.add(new x0(x(s0VarArr[0], eVar.f3074j, false)));
                    }
                    List list3 = eVar.f3075k;
                    if (list3 != null) {
                        for (int i12 = 0; i12 < list3.size(); i12++) {
                            arrayList.add(new x0((com.google.android.exoplayer2.s0) list3.get(i12)));
                        }
                    }
                } else {
                    if (!z8) {
                        throw new IllegalArgumentException(str.length() != 0 ? "Unexpected codecs attribute: ".concat(str) : new String("Unexpected codecs attribute: "));
                    }
                    com.google.android.exoplayer2.s0[] s0VarArr3 = new com.google.android.exoplayer2.s0[size];
                    for (int i13 = 0; i13 < size; i13++) {
                        s0VarArr3[i13] = x(s0VarArr[i13], eVar.f3074j, true);
                    }
                    arrayList.add(new x0(s0VarArr3));
                }
                x0 x0Var = new x0(new s0.b().S("ID3").e0("application/id3").E());
                arrayList.add(x0Var);
                qVarW.b0((x0[]) arrayList.toArray(new x0[0]), 0, arrayList.indexOf(x0Var));
                return;
            }
            z5 = false;
        }
        z6 = false;
        Uri[] uriArr2 = new Uri[size];
        com.google.android.exoplayer2.s0[] s0VarArr4 = new com.google.android.exoplayer2.s0[size];
        int[] iArr22 = new int[size];
        int i102 = 0;
        while (i6 < eVar.f3069e.size()) {
        }
        String str2 = s0VarArr4[0].f4181k;
        q qVarW2 = w(0, uriArr2, s0VarArr4, eVar.f3074j, eVar.f3075k, map, j6);
        list.add(qVarW2);
        list2.add(iArr22);
        if (this.f4449o) {
        }
    }

    private void v(long j6) {
        b2.e eVar = (b2.e) com.google.android.exoplayer2.util.a.e(this.f4438b.c());
        Map mapY = this.f4451q ? y(eVar.f3077m) : Collections.emptyMap();
        boolean z5 = !eVar.f3069e.isEmpty();
        List list = eVar.f3071g;
        List list2 = eVar.f3072h;
        this.f4453s = 0;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (z5) {
            r(eVar, j6, arrayList, arrayList2, mapY);
        }
        p(j6, list, arrayList, arrayList2, mapY);
        int i6 = 0;
        while (i6 < list2.size()) {
            e.a aVar = (e.a) list2.get(i6);
            int i7 = i6;
            q qVarW = w(3, new Uri[]{aVar.f3078a}, new com.google.android.exoplayer2.s0[]{aVar.f3079b}, null, Collections.emptyList(), mapY, j6);
            arrayList2.add(new int[]{i7});
            arrayList.add(qVarW);
            qVarW.b0(new x0[]{new x0(aVar.f3079b)}, 0, new int[0]);
            i6 = i7 + 1;
        }
        this.f4455u = (q[]) arrayList.toArray(new q[0]);
        this.f4457w = (int[][]) arrayList2.toArray(new int[0][]);
        q[] qVarArr = this.f4455u;
        this.f4453s = qVarArr.length;
        qVarArr[0].k0(true);
        for (q qVar : this.f4455u) {
            qVar.B();
        }
        this.f4456v = this.f4455u;
    }

    private q w(int i6, Uri[] uriArr, com.google.android.exoplayer2.s0[] s0VarArr, com.google.android.exoplayer2.s0 s0Var, List list, Map map, long j6) {
        return new q(i6, this, new f(this.f4437a, this.f4438b, uriArr, s0VarArr, this.f4439c, this.f4440d, this.f4447m, list), map, this.f4445k, j6, s0Var, this.f4441e, this.f4442f, this.f4443g, this.f4444h, this.f4450p);
    }

    private static com.google.android.exoplayer2.s0 x(com.google.android.exoplayer2.s0 s0Var, com.google.android.exoplayer2.s0 s0Var2, boolean z5) {
        String strJ;
        n1.a aVar;
        int i6;
        String str;
        String str2;
        int i7;
        int i8;
        if (s0Var2 != null) {
            strJ = s0Var2.f4181k;
            aVar = s0Var2.f4182l;
            i7 = s0Var2.A;
            i6 = s0Var2.f4176d;
            i8 = s0Var2.f4177e;
            str = s0Var2.f4175c;
            str2 = s0Var2.f4174b;
        } else {
            strJ = com.google.android.exoplayer2.util.s0.J(s0Var.f4181k, 1);
            aVar = s0Var.f4182l;
            if (z5) {
                i7 = s0Var.A;
                i6 = s0Var.f4176d;
                i8 = s0Var.f4177e;
                str = s0Var.f4175c;
                str2 = s0Var.f4174b;
            } else {
                i6 = 0;
                str = null;
                str2 = null;
                i7 = -1;
                i8 = 0;
            }
        }
        return new s0.b().S(s0Var.f4173a).U(str2).K(s0Var.f4183m).e0(com.google.android.exoplayer2.util.q.e(strJ)).I(strJ).X(aVar).G(z5 ? s0Var.f4178f : -1).Z(z5 ? s0Var.f4179g : -1).H(i7).g0(i6).c0(i8).V(str).E();
    }

    private static Map y(List list) {
        ArrayList arrayList = new ArrayList(list);
        HashMap map = new HashMap();
        int i6 = 0;
        while (i6 < arrayList.size()) {
            com.google.android.exoplayer2.drm.k kVarJ = (com.google.android.exoplayer2.drm.k) list.get(i6);
            String str = kVarJ.f3831c;
            i6++;
            int i7 = i6;
            while (i7 < arrayList.size()) {
                com.google.android.exoplayer2.drm.k kVar = (com.google.android.exoplayer2.drm.k) arrayList.get(i7);
                if (TextUtils.equals(kVar.f3831c, str)) {
                    kVarJ = kVarJ.j(kVar);
                    arrayList.remove(i7);
                } else {
                    i7++;
                }
            }
            map.put(str, kVarJ);
        }
        return map;
    }

    private static com.google.android.exoplayer2.s0 z(com.google.android.exoplayer2.s0 s0Var) {
        String strJ = com.google.android.exoplayer2.util.s0.J(s0Var.f4181k, 2);
        return new s0.b().S(s0Var.f4173a).U(s0Var.f4174b).K(s0Var.f4183m).e0(com.google.android.exoplayer2.util.q.e(strJ)).I(strJ).X(s0Var.f4182l).G(s0Var.f4178f).Z(s0Var.f4179g).j0(s0Var.f4189s).Q(s0Var.f4190t).P(s0Var.f4191u).g0(s0Var.f4176d).c0(s0Var.f4177e).E();
    }

    @Override // w1.s0.a
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public void j(q qVar) {
        this.f4452r.j(this);
    }

    public void B() {
        this.f4438b.b(this);
        for (q qVar : this.f4455u) {
            qVar.d0();
        }
        this.f4452r = null;
    }

    @Override // w1.t, w1.s0
    public boolean a() {
        return this.f4458x.a();
    }

    @Override // com.google.android.exoplayer2.source.hls.q.b
    public void b() {
        int i6 = this.f4453s - 1;
        this.f4453s = i6;
        if (i6 > 0) {
            return;
        }
        int i7 = 0;
        for (q qVar : this.f4455u) {
            i7 += qVar.n().f14514a;
        }
        x0[] x0VarArr = new x0[i7];
        int i8 = 0;
        for (q qVar2 : this.f4455u) {
            int i9 = qVar2.n().f14514a;
            int i10 = 0;
            while (i10 < i9) {
                x0VarArr[i8] = qVar2.n().e(i10);
                i10++;
                i8++;
            }
        }
        this.f4454t = new y0(x0VarArr);
        this.f4452r.g(this);
    }

    @Override // w1.t
    public long c(long j6, s1 s1Var) {
        return j6;
    }

    @Override // w1.t, w1.s0
    public long d() {
        return this.f4458x.d();
    }

    @Override // b2.j.b
    public void e() {
        this.f4452r.j(this);
    }

    @Override // w1.t, w1.s0
    public long f() {
        return this.f4458x.f();
    }

    @Override // w1.t, w1.s0
    public boolean h(long j6) {
        if (this.f4454t != null) {
            return this.f4458x.h(j6);
        }
        for (q qVar : this.f4455u) {
            qVar.B();
        }
        return false;
    }

    @Override // w1.t, w1.s0
    public void i(long j6) {
        this.f4458x.i(j6);
    }

    @Override // b2.j.b
    public boolean k(Uri uri, long j6) {
        boolean Z = true;
        for (q qVar : this.f4455u) {
            Z &= qVar.Z(uri, j6);
        }
        this.f4452r.j(this);
        return Z;
    }

    @Override // w1.t
    public long l() {
        return -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.source.hls.q.b
    public void m(Uri uri) {
        this.f4438b.g(uri);
    }

    @Override // w1.t
    public y0 n() {
        return (y0) com.google.android.exoplayer2.util.a.e(this.f4454t);
    }

    @Override // w1.t
    public void o(t.a aVar, long j6) {
        this.f4452r = aVar;
        this.f4438b.h(this);
        v(j6);
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00e0  */
    @Override // w1.t
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long q(o2.j[] jVarArr, boolean[] zArr, r0[] r0VarArr, boolean[] zArr2, long j6) {
        r0[] r0VarArr2 = r0VarArr;
        int[] iArr = new int[jVarArr.length];
        int[] iArr2 = new int[jVarArr.length];
        for (int i6 = 0; i6 < jVarArr.length; i6++) {
            r0 r0Var = r0VarArr2[i6];
            iArr[i6] = r0Var == null ? -1 : ((Integer) this.f4446l.get(r0Var)).intValue();
            iArr2[i6] = -1;
            o2.j jVar = jVarArr[i6];
            if (jVar != null) {
                x0 x0VarK = jVar.k();
                int i7 = 0;
                while (true) {
                    q[] qVarArr = this.f4455u;
                    if (i7 >= qVarArr.length) {
                        break;
                    }
                    if (qVarArr[i7].n().f(x0VarK) != -1) {
                        iArr2[i6] = i7;
                        break;
                    }
                    i7++;
                }
            }
        }
        this.f4446l.clear();
        int length = jVarArr.length;
        r0[] r0VarArr3 = new r0[length];
        r0[] r0VarArr4 = new r0[jVarArr.length];
        o2.j[] jVarArr2 = new o2.j[jVarArr.length];
        q[] qVarArr2 = new q[this.f4455u.length];
        int i8 = 0;
        int i9 = 0;
        boolean z5 = false;
        while (i9 < this.f4455u.length) {
            for (int i10 = 0; i10 < jVarArr.length; i10++) {
                o2.j jVar2 = null;
                r0VarArr4[i10] = iArr[i10] == i9 ? r0VarArr2[i10] : null;
                if (iArr2[i10] == i9) {
                    jVar2 = jVarArr[i10];
                }
                jVarArr2[i10] = jVar2;
            }
            q qVar = this.f4455u[i9];
            int i11 = i8;
            int i12 = length;
            int i13 = i9;
            o2.j[] jVarArr3 = jVarArr2;
            q[] qVarArr3 = qVarArr2;
            boolean zH0 = qVar.h0(jVarArr2, zArr, r0VarArr4, zArr2, j6, z5);
            int i14 = 0;
            boolean z6 = false;
            while (true) {
                if (i14 >= jVarArr.length) {
                    break;
                }
                r0 r0Var2 = r0VarArr4[i14];
                if (iArr2[i14] == i13) {
                    com.google.android.exoplayer2.util.a.e(r0Var2);
                    r0VarArr3[i14] = r0Var2;
                    this.f4446l.put(r0Var2, Integer.valueOf(i13));
                    z6 = true;
                } else if (iArr[i14] == i13) {
                    com.google.android.exoplayer2.util.a.g(r0Var2 == null);
                }
                i14++;
            }
            if (z6) {
                qVarArr3[i11] = qVar;
                i8 = i11 + 1;
                if (i11 == 0) {
                    qVar.k0(true);
                    if (!zH0) {
                        q[] qVarArr4 = this.f4456v;
                        if (qVarArr4.length != 0) {
                            if (qVar != qVarArr4[0]) {
                            }
                        }
                        this.f4447m.b();
                        z5 = true;
                    }
                } else {
                    qVar.k0(false);
                }
            } else {
                i8 = i11;
            }
            i9 = i13 + 1;
            r0VarArr2 = r0VarArr;
            qVarArr2 = qVarArr3;
            length = i12;
            jVarArr2 = jVarArr3;
        }
        System.arraycopy(r0VarArr3, 0, r0VarArr2, 0, length);
        q[] qVarArr5 = (q[]) com.google.android.exoplayer2.util.s0.y0(qVarArr2, i8);
        this.f4456v = qVarArr5;
        this.f4458x = this.f4448n.a(qVarArr5);
        return j6;
    }

    @Override // w1.t
    public void s() throws f1 {
        for (q qVar : this.f4455u) {
            qVar.s();
        }
    }

    @Override // w1.t
    public void t(long j6, boolean z5) {
        for (q qVar : this.f4456v) {
            qVar.t(j6, z5);
        }
    }

    @Override // w1.t
    public long u(long j6) {
        q[] qVarArr = this.f4456v;
        if (qVarArr.length > 0) {
            boolean zG0 = qVarArr[0].g0(j6, false);
            int i6 = 1;
            while (true) {
                q[] qVarArr2 = this.f4456v;
                if (i6 >= qVarArr2.length) {
                    break;
                }
                qVarArr2[i6].g0(j6, zG0);
                i6++;
            }
            if (zG0) {
                this.f4447m.b();
            }
        }
        return j6;
    }
}
