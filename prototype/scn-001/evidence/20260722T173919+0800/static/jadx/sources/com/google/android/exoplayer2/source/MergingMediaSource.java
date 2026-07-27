package com.google.android.exoplayer2.source;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.h2;
import com.google.android.exoplayer2.source.o;
import com.google.android.exoplayer2.z0;
import com.google.common.collect.MultimapBuilder;
import defpackage.mf;
import defpackage.n10;
import defpackage.u5;
import defpackage.xc2;
import defpackage.xz3;
import defpackage.zd0;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class MergingMediaSource extends c<Integer> {
    private static final z0 v = new z0.c().d("MergingMediaSource").a();
    private final boolean k;
    private final boolean l;
    private final o[] m;
    private final h2[] n;
    private final ArrayList<o> o;
    private final n10 p;
    private final Map<Object, Long> q;
    private final xc2<Object, b> r;
    private int s;
    private long[][] t;

    @Nullable
    private IllegalMergeException u;

    public static final class IllegalMergeException extends IOException {
        public static final int REASON_PERIOD_COUNT_MISMATCH = 0;
        public final int reason;

        public IllegalMergeException(int i) {
            this.reason = i;
        }
    }

    private static final class a extends j {
        private final long[] g;
        private final long[] h;

        public a(h2 h2Var, Map<Object, Long> map) {
            super(h2Var);
            int iT = h2Var.t();
            this.h = new long[h2Var.t()];
            h2.d dVar = new h2.d();
            for (int i = 0; i < iT; i++) {
                this.h[i] = h2Var.r(i, dVar).n;
            }
            int iM = h2Var.m();
            this.g = new long[iM];
            h2.b bVar = new h2.b();
            for (int i2 = 0; i2 < iM; i2++) {
                h2Var.k(i2, bVar, true);
                long jLongValue = ((Long) mf.e(map.get(bVar.f9459b))).longValue();
                long[] jArr = this.g;
                jLongValue = jLongValue == Long.MIN_VALUE ? bVar.d : jLongValue;
                jArr[i2] = jLongValue;
                long j = bVar.d;
                if (j != -9223372036854775807L) {
                    long[] jArr2 = this.h;
                    int i3 = bVar.f9460c;
                    jArr2[i3] = jArr2[i3] - (j - jLongValue);
                }
            }
        }

        @Override // com.google.android.exoplayer2.source.j, com.google.android.exoplayer2.h2
        public h2.b k(int i, h2.b bVar, boolean z) {
            super.k(i, bVar, z);
            bVar.d = this.g[i];
            return bVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
        @Override // com.google.android.exoplayer2.source.j, com.google.android.exoplayer2.h2
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public com.google.android.exoplayer2.h2.d s(int r5, com.google.android.exoplayer2.h2.d r6, long r7) {
            /*
                r4 = this;
                super.s(r5, r6, r7)
                long[] r7 = r4.h
                r0 = r7[r5]
                r6.n = r0
                r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                int r5 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
                if (r5 == 0) goto L1e
                long r2 = r6.m
                int r5 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
                if (r5 != 0) goto L19
                goto L1e
            L19:
                long r7 = java.lang.Math.min(r2, r0)
                goto L20
            L1e:
                long r7 = r6.m
            L20:
                r6.m = r7
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.MergingMediaSource.a.s(int, com.google.android.exoplayer2.h2$d, long):com.google.android.exoplayer2.h2$d");
        }
    }

    public MergingMediaSource(o... oVarArr) {
        this(false, oVarArr);
    }

    private void L() {
        h2.b bVar = new h2.b();
        for (int i = 0; i < this.s; i++) {
            long j = -this.n[0].j(i, bVar).q();
            int i2 = 1;
            while (true) {
                h2[] h2VarArr = this.n;
                if (i2 < h2VarArr.length) {
                    this.t[i][i2] = j - (-h2VarArr[i2].j(i, bVar).q());
                    i2++;
                }
            }
        }
    }

    private void O() {
        h2[] h2VarArr;
        h2.b bVar = new h2.b();
        for (int i = 0; i < this.s; i++) {
            long j = Long.MIN_VALUE;
            int i2 = 0;
            while (true) {
                h2VarArr = this.n;
                if (i2 >= h2VarArr.length) {
                    break;
                }
                long jM = h2VarArr[i2].j(i, bVar).m();
                if (jM != -9223372036854775807L) {
                    long j2 = jM + this.t[i][i2];
                    if (j == Long.MIN_VALUE || j2 < j) {
                        j = j2;
                    }
                }
                i2++;
            }
            Object objQ = h2VarArr[0].q(i);
            this.q.put(objQ, Long.valueOf(j));
            Iterator<b> it = this.r.get(objQ).iterator();
            while (it.hasNext()) {
                it.next().v(0L, j);
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.c, com.google.android.exoplayer2.source.a
    protected void B(@Nullable xz3 xz3Var) {
        super.B(xz3Var);
        for (int i = 0; i < this.m.length; i++) {
            K(Integer.valueOf(i), this.m[i]);
        }
    }

    @Override // com.google.android.exoplayer2.source.c, com.google.android.exoplayer2.source.a
    protected void D() {
        super.D();
        Arrays.fill(this.n, (Object) null);
        this.s = -1;
        this.u = null;
        this.o.clear();
        Collections.addAll(this.o, this.m);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.source.c
    @Nullable
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public o.b F(Integer num, o.b bVar) {
        if (num.intValue() == 0) {
            return bVar;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.source.c
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public void I(Integer num, o oVar, h2 h2Var) {
        if (this.u != null) {
            return;
        }
        if (this.s == -1) {
            this.s = h2Var.m();
        } else if (h2Var.m() != this.s) {
            this.u = new IllegalMergeException(0);
            return;
        }
        if (this.t.length == 0) {
            this.t = (long[][]) Array.newInstance((Class<?>) Long.TYPE, this.s, this.n.length);
        }
        this.o.remove(oVar);
        this.n[num.intValue()] = h2Var;
        if (this.o.isEmpty()) {
            if (this.k) {
                L();
            }
            h2 aVar = this.n[0];
            if (this.l) {
                O();
                aVar = new a(aVar, this.q);
            }
            C(aVar);
        }
    }

    @Override // com.google.android.exoplayer2.source.o
    public n e(o.b bVar, u5 u5Var, long j) {
        int length = this.m.length;
        n[] nVarArr = new n[length];
        int iF = this.n[0].f(bVar.f23244a);
        for (int i = 0; i < length; i++) {
            nVarArr[i] = this.m[i].e(bVar.c(this.n[i].q(iF)), u5Var, j - this.t[iF][i]);
        }
        q qVar = new q(this.p, this.t[iF], nVarArr);
        if (!this.l) {
            return qVar;
        }
        b bVar2 = new b(qVar, true, 0L, ((Long) mf.e(this.q.get(bVar.f23244a))).longValue());
        this.r.put(bVar.f23244a, bVar2);
        return bVar2;
    }

    @Override // com.google.android.exoplayer2.source.o
    public void f(n nVar) {
        if (this.l) {
            b bVar = (b) nVar;
            Iterator<Map.Entry<Object, b>> it = this.r.entries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<Object, b> next = it.next();
                if (next.getValue().equals(bVar)) {
                    this.r.remove(next.getKey(), next.getValue());
                    break;
                }
            }
            nVar = bVar.f9691a;
        }
        q qVar = (q) nVar;
        int i = 0;
        while (true) {
            o[] oVarArr = this.m;
            if (i >= oVarArr.length) {
                return;
            }
            oVarArr[i].f(qVar.a(i));
            i++;
        }
    }

    @Override // com.google.android.exoplayer2.source.o
    public z0 getMediaItem() {
        o[] oVarArr = this.m;
        return oVarArr.length > 0 ? oVarArr[0].getMediaItem() : v;
    }

    @Override // com.google.android.exoplayer2.source.c, com.google.android.exoplayer2.source.o
    public void n() throws IOException {
        IllegalMergeException illegalMergeException = this.u;
        if (illegalMergeException != null) {
            throw illegalMergeException;
        }
        super.n();
    }

    public MergingMediaSource(boolean z, o... oVarArr) {
        this(z, false, oVarArr);
    }

    public MergingMediaSource(boolean z, boolean z2, o... oVarArr) {
        this(z, z2, new zd0(), oVarArr);
    }

    public MergingMediaSource(boolean z, boolean z2, n10 n10Var, o... oVarArr) {
        this.k = z;
        this.l = z2;
        this.m = oVarArr;
        this.p = n10Var;
        this.o = new ArrayList<>(Arrays.asList(oVarArr));
        this.s = -1;
        this.n = new h2[oVarArr.length];
        this.t = new long[0][];
        this.q = new HashMap();
        this.r = MultimapBuilder.a().a().e();
    }
}
