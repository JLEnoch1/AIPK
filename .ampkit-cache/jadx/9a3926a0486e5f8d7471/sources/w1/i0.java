package w1;

import com.google.android.exoplayer2.w0;
import com.google.android.exoplayer2.y1;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import w1.v;

/* JADX INFO: loaded from: classes.dex */
public final class i0 extends g {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final com.google.android.exoplayer2.w0 f14269t = new w0.b().c("MergingMediaSource").a();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f14270l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final v[] f14271m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final y1[] f14272n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final ArrayList f14273o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final i f14274p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f14275q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long[][] f14276r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private a f14277s;

    public static final class a extends IOException {
        public static final int REASON_PERIOD_COUNT_MISMATCH = 0;
        public final int reason;

        public a(int i6) {
            this.reason = i6;
        }
    }

    public i0(boolean z5, i iVar, v... vVarArr) {
        this.f14270l = z5;
        this.f14271m = vVarArr;
        this.f14274p = iVar;
        this.f14273o = new ArrayList(Arrays.asList(vVarArr));
        this.f14275q = -1;
        this.f14272n = new y1[vVarArr.length];
        this.f14276r = new long[0][];
    }

    private void K() {
        y1.b bVar = new y1.b();
        for (int i6 = 0; i6 < this.f14275q; i6++) {
            long j6 = -this.f14272n[0].f(i6, bVar).k();
            int i7 = 1;
            while (true) {
                y1[] y1VarArr = this.f14272n;
                if (i7 < y1VarArr.length) {
                    this.f14276r[i6][i7] = j6 - (-y1VarArr[i7].f(i6, bVar).k());
                    i7++;
                }
            }
        }
    }

    @Override // w1.g, w1.a
    protected void A(q2.i0 i0Var) {
        super.A(i0Var);
        for (int i6 = 0; i6 < this.f14271m.length; i6++) {
            J(Integer.valueOf(i6), this.f14271m[i6]);
        }
    }

    @Override // w1.g, w1.a
    protected void C() {
        super.C();
        Arrays.fill(this.f14272n, (Object) null);
        this.f14275q = -1;
        this.f14277s = null;
        this.f14273o.clear();
        Collections.addAll(this.f14273o, this.f14271m);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // w1.g
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public v.a E(Integer num, v.a aVar) {
        if (num.intValue() == 0) {
            return aVar;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // w1.g
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public void H(Integer num, v vVar, y1 y1Var) {
        if (this.f14277s != null) {
            return;
        }
        if (this.f14275q == -1) {
            this.f14275q = y1Var.i();
        } else if (y1Var.i() != this.f14275q) {
            this.f14277s = new a(0);
            return;
        }
        if (this.f14276r.length == 0) {
            this.f14276r = (long[][]) Array.newInstance((Class<?>) Long.TYPE, this.f14275q, this.f14272n.length);
        }
        this.f14273o.remove(vVar);
        this.f14272n[num.intValue()] = y1Var;
        if (this.f14273o.isEmpty()) {
            if (this.f14270l) {
                K();
            }
            B(this.f14272n[0]);
        }
    }

    @Override // w1.v
    public com.google.android.exoplayer2.w0 a() {
        v[] vVarArr = this.f14271m;
        return vVarArr.length > 0 ? vVarArr[0].a() : f14269t;
    }

    @Override // w1.g, w1.v
    public void e() throws a {
        a aVar = this.f14277s;
        if (aVar != null) {
            throw aVar;
        }
        super.e();
    }

    @Override // w1.v
    public void i(t tVar) {
        h0 h0Var = (h0) tVar;
        int i6 = 0;
        while (true) {
            v[] vVarArr = this.f14271m;
            if (i6 >= vVarArr.length) {
                return;
            }
            vVarArr[i6].i(h0Var.e(i6));
            i6++;
        }
    }

    @Override // w1.v
    public t o(v.a aVar, q2.b bVar, long j6) {
        int length = this.f14271m.length;
        t[] tVarArr = new t[length];
        int iB = this.f14272n[0].b(aVar.f14464a);
        for (int i6 = 0; i6 < length; i6++) {
            tVarArr[i6] = this.f14271m[i6].o(aVar.a(this.f14272n[i6].l(iB)), bVar, j6 - this.f14276r[iB][i6]);
        }
        return new h0(this.f14274p, this.f14276r[iB], tVarArr);
    }

    public i0(boolean z5, v... vVarArr) {
        this(z5, new j(), vVarArr);
    }

    public i0(v... vVarArr) {
        this(false, vVarArr);
    }
}
