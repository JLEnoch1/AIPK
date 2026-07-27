package w1;

import android.content.Context;
import android.util.SparseArray;
import com.google.android.exoplayer2.source.dash.DashMediaSource;
import com.google.android.exoplayer2.source.hls.HlsMediaSource;
import com.google.android.exoplayer2.source.smoothstreaming.SsMediaSource;
import com.google.android.exoplayer2.w0;
import java.util.List;
import q2.l;
import w1.o0;
import w1.w0;

/* JADX INFO: loaded from: classes.dex */
public final class k implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w f14278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l.a f14279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SparseArray f14280c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int[] f14281d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.exoplayer2.drm.v f14282e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List f14283f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private q2.c0 f14284g;

    public k(Context context, c1.o oVar) {
        this(new q2.t(context), oVar);
    }

    private static SparseArray e(l.a aVar, c1.o oVar) {
        SparseArray sparseArray = new SparseArray();
        try {
            sparseArray.put(0, (g0) DashMediaSource.Factory.class.asSubclass(g0.class).getConstructor(l.a.class).newInstance(aVar));
        } catch (Exception unused) {
        }
        try {
            sparseArray.put(1, (g0) SsMediaSource.Factory.class.asSubclass(g0.class).getConstructor(l.a.class).newInstance(aVar));
        } catch (Exception unused2) {
        }
        try {
            sparseArray.put(2, (g0) HlsMediaSource.Factory.class.asSubclass(g0.class).getConstructor(l.a.class).newInstance(aVar));
        } catch (Exception unused3) {
        }
        sparseArray.put(3, new o0.b(aVar, oVar));
        return sparseArray;
    }

    private static v f(com.google.android.exoplayer2.w0 w0Var, v vVar) {
        w0.c cVar = w0Var.f4832d;
        long j6 = cVar.f4855a;
        if (j6 == 0 && cVar.f4856b == Long.MIN_VALUE && !cVar.f4858d) {
            return vVar;
        }
        long jA = com.google.android.exoplayer2.p.a(j6);
        long jA2 = com.google.android.exoplayer2.p.a(w0Var.f4832d.f4856b);
        w0.c cVar2 = w0Var.f4832d;
        return new e(vVar, jA, jA2, !cVar2.f4859e, cVar2.f4857c, cVar2.f4858d);
    }

    private v g(com.google.android.exoplayer2.w0 w0Var, v vVar) {
        com.google.android.exoplayer2.util.a.e(w0Var.f4830b);
        if (w0Var.f4830b.f4874g == null) {
            return vVar;
        }
        com.google.android.exoplayer2.util.n.h("DefaultMediaSourceFactory", "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
        return vVar;
    }

    @Override // w1.g0
    public v c(com.google.android.exoplayer2.w0 w0Var) {
        com.google.android.exoplayer2.util.a.e(w0Var.f4830b);
        w0.e eVar = w0Var.f4830b;
        int iK0 = com.google.android.exoplayer2.util.s0.k0(eVar.f4868a, eVar.f4869b);
        g0 g0Var = (g0) this.f14280c.get(iK0);
        StringBuilder sb = new StringBuilder(68);
        sb.append("No suitable media source factory found for content type: ");
        sb.append(iK0);
        com.google.android.exoplayer2.util.a.f(g0Var, sb.toString());
        com.google.android.exoplayer2.drm.v vVarA = this.f14282e;
        if (vVarA == null) {
            vVarA = this.f14278a.a(w0Var);
        }
        g0Var.b(vVarA);
        g0Var.a(!w0Var.f4830b.f4871d.isEmpty() ? w0Var.f4830b.f4871d : this.f14283f);
        g0Var.d(this.f14284g);
        v vVarC = g0Var.c(w0Var);
        List list = w0Var.f4830b.f4873f;
        if (!list.isEmpty()) {
            v[] vVarArr = new v[list.size() + 1];
            int i6 = 0;
            vVarArr[0] = vVarC;
            w0.b bVar = new w0.b(this.f14279b);
            while (i6 < list.size()) {
                int i7 = i6 + 1;
                android.support.v4.media.a.a(list.get(i6));
                vVarArr[i7] = bVar.a(null, -9223372036854775807L);
                i6 = i7;
            }
            vVarC = new i0(vVarArr);
        }
        return g(w0Var, f(w0Var, vVarC));
    }

    @Override // w1.g0
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public k b(com.google.android.exoplayer2.drm.v vVar) {
        this.f14282e = vVar;
        return this;
    }

    @Override // w1.g0
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public k d(q2.c0 c0Var) {
        this.f14284g = c0Var;
        return this;
    }

    @Override // w1.g0
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public k a(List list) {
        if (list == null || list.isEmpty()) {
            list = null;
        }
        this.f14283f = list;
        return this;
    }

    public k(l.a aVar, c1.o oVar) {
        this.f14279b = aVar;
        this.f14278a = new w();
        SparseArray sparseArrayE = e(aVar, oVar);
        this.f14280c = sparseArrayE;
        this.f14281d = new int[sparseArrayE.size()];
        for (int i6 = 0; i6 < this.f14280c.size(); i6++) {
            this.f14281d[i6] = this.f14280c.keyAt(i6);
        }
    }
}
