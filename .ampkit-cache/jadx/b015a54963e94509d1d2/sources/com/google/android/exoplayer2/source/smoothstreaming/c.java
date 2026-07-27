package com.google.android.exoplayer2.source.smoothstreaming;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.drm.h;
import com.google.android.exoplayer2.drm.i;
import com.google.android.exoplayer2.source.b0;
import com.google.android.exoplayer2.source.n;
import com.google.android.exoplayer2.source.p;
import com.google.android.exoplayer2.source.smoothstreaming.b;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.a;
import com.google.android.exoplayer2.v0;
import defpackage.bs0;
import defpackage.n10;
import defpackage.nb3;
import defpackage.td3;
import defpackage.u5;
import defpackage.uv1;
import defpackage.vw;
import defpackage.xy3;
import defpackage.xz3;
import defpackage.zy3;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
final class c implements n, b0.a<vw<b>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b.a f9992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final xz3 f9993b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final uv1 f9994c;
    private final i d;
    private final h.a e;
    private final com.google.android.exoplayer2.upstream.c f;
    private final p.a g;
    private final u5 h;
    private final zy3 i;
    private final n10 j;

    @Nullable
    private n.a k;
    private com.google.android.exoplayer2.source.smoothstreaming.manifest.a l;
    private vw<b>[] m;
    private b0 n;

    public c(com.google.android.exoplayer2.source.smoothstreaming.manifest.a aVar, b.a aVar2, @Nullable xz3 xz3Var, n10 n10Var, i iVar, h.a aVar3, com.google.android.exoplayer2.upstream.c cVar, p.a aVar4, uv1 uv1Var, u5 u5Var) {
        this.l = aVar;
        this.f9992a = aVar2;
        this.f9993b = xz3Var;
        this.f9994c = uv1Var;
        this.d = iVar;
        this.e = aVar3;
        this.f = cVar;
        this.g = aVar4;
        this.h = u5Var;
        this.j = n10Var;
        this.i = o(aVar, iVar);
        vw<b>[] vwVarArrP = p(0);
        this.m = vwVarArrP;
        this.n = n10Var.a(vwVarArrP);
    }

    private vw<b> a(bs0 bs0Var, long j) {
        int iC = this.i.c(bs0Var.d());
        return new vw<>(this.l.f[iC].f10005a, null, null, this.f9992a.a(this.f9994c, this.l, iC, bs0Var, this.f9993b), this, this.h, j, this.d, this.e, this.f, this.g);
    }

    private static zy3 o(com.google.android.exoplayer2.source.smoothstreaming.manifest.a aVar, i iVar) {
        xy3[] xy3VarArr = new xy3[aVar.f.length];
        int i = 0;
        while (true) {
            a.b[] bVarArr = aVar.f;
            if (i >= bVarArr.length) {
                return new zy3(xy3VarArr);
            }
            v0[] v0VarArr = bVarArr[i].j;
            v0[] v0VarArr2 = new v0[v0VarArr.length];
            for (int i2 = 0; i2 < v0VarArr.length; i2++) {
                v0 v0Var = v0VarArr[i2];
                v0VarArr2[i2] = v0Var.c(iVar.a(v0Var));
            }
            xy3VarArr[i] = new xy3(Integer.toString(i), v0VarArr2);
            i++;
        }
    }

    private static vw<b>[] p(int i) {
        return new vw[i];
    }

    @Override // com.google.android.exoplayer2.source.n, com.google.android.exoplayer2.source.b0
    public boolean b() {
        return this.n.b();
    }

    @Override // com.google.android.exoplayer2.source.n, com.google.android.exoplayer2.source.b0
    public long c() {
        return this.n.c();
    }

    @Override // com.google.android.exoplayer2.source.n
    public long d(long j, td3 td3Var) {
        for (vw<b> vwVar : this.m) {
            if (vwVar.f27233a == 2) {
                return vwVar.d(j, td3Var);
            }
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.n, com.google.android.exoplayer2.source.b0
    public boolean e(long j) {
        return this.n.e(j);
    }

    @Override // com.google.android.exoplayer2.source.n, com.google.android.exoplayer2.source.b0
    public long g() {
        return this.n.g();
    }

    @Override // com.google.android.exoplayer2.source.n, com.google.android.exoplayer2.source.b0
    public void h(long j) {
        this.n.h(j);
    }

    @Override // com.google.android.exoplayer2.source.n
    public long j(bs0[] bs0VarArr, boolean[] zArr, nb3[] nb3VarArr, boolean[] zArr2, long j) {
        bs0 bs0Var;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < bs0VarArr.length; i++) {
            nb3 nb3Var = nb3VarArr[i];
            if (nb3Var != null) {
                vw vwVar = (vw) nb3Var;
                if (bs0VarArr[i] == null || !zArr[i]) {
                    vwVar.O();
                    nb3VarArr[i] = null;
                } else {
                    ((b) vwVar.D()).b(bs0VarArr[i]);
                    arrayList.add(vwVar);
                }
            }
            if (nb3VarArr[i] == null && (bs0Var = bs0VarArr[i]) != null) {
                vw<b> vwVarA = a(bs0Var, j);
                arrayList.add(vwVarA);
                nb3VarArr[i] = vwVarA;
                zArr2[i] = true;
            }
        }
        vw<b>[] vwVarArrP = p(arrayList.size());
        this.m = vwVarArrP;
        arrayList.toArray(vwVarArrP);
        this.n = this.j.a(this.m);
        return j;
    }

    @Override // com.google.android.exoplayer2.source.n
    public long l(long j) {
        for (vw<b> vwVar : this.m) {
            vwVar.R(j);
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.n
    public long m() {
        return -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.source.n
    public void n(n.a aVar, long j) {
        this.k = aVar;
        aVar.k(this);
    }

    @Override // com.google.android.exoplayer2.source.b0.a
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public void f(vw<b> vwVar) {
        this.k.f(this);
    }

    @Override // com.google.android.exoplayer2.source.n
    public void r() throws IOException {
        this.f9994c.a();
    }

    public void s() {
        for (vw<b> vwVar : this.m) {
            vwVar.O();
        }
        this.k = null;
    }

    @Override // com.google.android.exoplayer2.source.n
    public zy3 t() {
        return this.i;
    }

    @Override // com.google.android.exoplayer2.source.n
    public void u(long j, boolean z) {
        for (vw<b> vwVar : this.m) {
            vwVar.u(j, z);
        }
    }

    public void v(com.google.android.exoplayer2.source.smoothstreaming.manifest.a aVar) {
        this.l = aVar;
        for (vw<b> vwVar : this.m) {
            ((b) vwVar.D()).c(aVar);
        }
        this.k.f(this);
    }
}
