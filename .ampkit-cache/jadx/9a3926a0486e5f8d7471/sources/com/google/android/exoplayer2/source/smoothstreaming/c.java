package com.google.android.exoplayer2.source.smoothstreaming;

import com.google.android.exoplayer2.drm.t;
import com.google.android.exoplayer2.drm.v;
import com.google.android.exoplayer2.s1;
import com.google.android.exoplayer2.source.smoothstreaming.b;
import d2.a;
import java.util.ArrayList;
import o2.j;
import q2.c0;
import q2.e0;
import q2.i0;
import w1.e0;
import w1.i;
import w1.r0;
import w1.s0;
import w1.t;
import w1.x0;
import w1.y0;
import y1.h;

/* JADX INFO: loaded from: classes.dex */
final class c implements t, s0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b.a f4554a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i0 f4555b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e0 f4556c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final v f4557d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final t.a f4558e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c0 f4559f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final e0.a f4560g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final q2.b f4561h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final y0 f4562k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final i f4563l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private t.a f4564m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private d2.a f4565n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private h[] f4566o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private s0 f4567p;

    public c(d2.a aVar, b.a aVar2, i0 i0Var, i iVar, v vVar, t.a aVar3, c0 c0Var, e0.a aVar4, q2.e0 e0Var, q2.b bVar) {
        this.f4565n = aVar;
        this.f4554a = aVar2;
        this.f4555b = i0Var;
        this.f4556c = e0Var;
        this.f4557d = vVar;
        this.f4558e = aVar3;
        this.f4559f = c0Var;
        this.f4560g = aVar4;
        this.f4561h = bVar;
        this.f4563l = iVar;
        this.f4562k = k(aVar, vVar);
        h[] hVarArrP = p(0);
        this.f4566o = hVarArrP;
        this.f4567p = iVar.a(hVarArrP);
    }

    private h e(j jVar, long j6) {
        int iF = this.f4562k.f(jVar.k());
        return new h(this.f4565n.f9347f[iF].f9353a, null, null, this.f4554a.a(this.f4556c, this.f4565n, iF, jVar, this.f4555b), this, this.f4561h, j6, this.f4557d, this.f4558e, this.f4559f, this.f4560g);
    }

    private static y0 k(d2.a aVar, v vVar) {
        x0[] x0VarArr = new x0[aVar.f9347f.length];
        int i6 = 0;
        while (true) {
            a.b[] bVarArr = aVar.f9347f;
            if (i6 >= bVarArr.length) {
                return new y0(x0VarArr);
            }
            com.google.android.exoplayer2.s0[] s0VarArr = bVarArr[i6].f9362j;
            com.google.android.exoplayer2.s0[] s0VarArr2 = new com.google.android.exoplayer2.s0[s0VarArr.length];
            for (int i7 = 0; i7 < s0VarArr.length; i7++) {
                com.google.android.exoplayer2.s0 s0Var = s0VarArr[i7];
                s0VarArr2[i7] = s0Var.f(vVar.d(s0Var));
            }
            x0VarArr[i6] = new x0(s0VarArr2);
            i6++;
        }
    }

    private static h[] p(int i6) {
        return new h[i6];
    }

    @Override // w1.t, w1.s0
    public boolean a() {
        return this.f4567p.a();
    }

    @Override // w1.t
    public long c(long j6, s1 s1Var) {
        for (h hVar : this.f4566o) {
            if (hVar.f14704a == 2) {
                return hVar.c(j6, s1Var);
            }
        }
        return j6;
    }

    @Override // w1.t, w1.s0
    public long d() {
        return this.f4567p.d();
    }

    @Override // w1.t, w1.s0
    public long f() {
        return this.f4567p.f();
    }

    @Override // w1.t, w1.s0
    public boolean h(long j6) {
        return this.f4567p.h(j6);
    }

    @Override // w1.t, w1.s0
    public void i(long j6) {
        this.f4567p.i(j6);
    }

    @Override // w1.t
    public long l() {
        return -9223372036854775807L;
    }

    @Override // w1.t
    public y0 n() {
        return this.f4562k;
    }

    @Override // w1.t
    public void o(t.a aVar, long j6) {
        this.f4564m = aVar;
        aVar.g(this);
    }

    @Override // w1.t
    public long q(j[] jVarArr, boolean[] zArr, r0[] r0VarArr, boolean[] zArr2, long j6) {
        j jVar;
        ArrayList arrayList = new ArrayList();
        for (int i6 = 0; i6 < jVarArr.length; i6++) {
            r0 r0Var = r0VarArr[i6];
            if (r0Var != null) {
                h hVar = (h) r0Var;
                if (jVarArr[i6] == null || !zArr[i6]) {
                    hVar.P();
                    r0VarArr[i6] = null;
                } else {
                    ((b) hVar.E()).d(jVarArr[i6]);
                    arrayList.add(hVar);
                }
            }
            if (r0VarArr[i6] == null && (jVar = jVarArr[i6]) != null) {
                h hVarE = e(jVar, j6);
                arrayList.add(hVarE);
                r0VarArr[i6] = hVarE;
                zArr2[i6] = true;
            }
        }
        h[] hVarArrP = p(arrayList.size());
        this.f4566o = hVarArrP;
        arrayList.toArray(hVarArrP);
        this.f4567p = this.f4563l.a(this.f4566o);
        return j6;
    }

    @Override // w1.s0.a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public void j(h hVar) {
        this.f4564m.j(this);
    }

    @Override // w1.t
    public void s() {
        this.f4556c.b();
    }

    @Override // w1.t
    public void t(long j6, boolean z5) {
        for (h hVar : this.f4566o) {
            hVar.t(j6, z5);
        }
    }

    @Override // w1.t
    public long u(long j6) {
        for (h hVar : this.f4566o) {
            hVar.S(j6);
        }
        return j6;
    }

    public void v() {
        for (h hVar : this.f4566o) {
            hVar.P();
        }
        this.f4564m = null;
    }

    public void w(d2.a aVar) {
        this.f4565n = aVar;
        for (h hVar : this.f4566o) {
            ((b) hVar.E()).j(aVar);
        }
        this.f4564m.j(this);
    }
}
