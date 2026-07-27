package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import android.os.SystemClock;
import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker;
import com.google.android.exoplayer2.source.hls.playlist.d;
import com.google.android.exoplayer2.upstream.a;
import com.google.android.exoplayer2.v0;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.b0;
import com.google.common.primitives.Ints;
import defpackage.bs0;
import defpackage.g22;
import defpackage.h22;
import defpackage.jl;
import defpackage.mf;
import defpackage.n70;
import defpackage.p54;
import defpackage.pd1;
import defpackage.q44;
import defpackage.qd1;
import defpackage.qw;
import defpackage.qx2;
import defpackage.td3;
import defpackage.x70;
import defpackage.xk;
import defpackage.xx3;
import defpackage.xy3;
import defpackage.xz3;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final qd1 f9775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x70 f9776b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x70 f9777c;
    private final xx3 d;
    private final Uri[] e;
    private final v0[] f;
    private final HlsPlaylistTracker g;
    private final xy3 h;

    @Nullable
    private final List<v0> i;
    private final qx2 k;
    private boolean l;

    @Nullable
    private IOException n;

    @Nullable
    private Uri o;
    private boolean p;
    private bs0 q;
    private boolean s;
    private final FullSegmentEncryptionKeyCache j = new FullSegmentEncryptionKeyCache(4);
    private byte[] m = p54.f;
    private long r = -9223372036854775807L;

    private static final class a extends n70 {
        private byte[] l;

        public a(x70 x70Var, com.google.android.exoplayer2.upstream.a aVar, v0 v0Var, int i, @Nullable Object obj, byte[] bArr) {
            super(x70Var, aVar, 3, v0Var, i, obj, bArr);
        }

        @Override // defpackage.n70
        protected void g(byte[] bArr, int i) {
            this.l = Arrays.copyOf(bArr, i);
        }

        @Nullable
        public byte[] j() {
            return this.l;
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.source.hls.b$b, reason: collision with other inner class name */
    public static final class C0429b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public qw f9778a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f9779b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public Uri f9780c;

        public C0429b() {
            a();
        }

        public void a() {
            this.f9778a = null;
            this.f9779b = false;
            this.f9780c = null;
        }
    }

    @VisibleForTesting
    static final class c extends xk {
        private final List<d.e> e;
        private final long f;
        private final String g;

        public c(String str, long j, List<d.e> list) {
            super(0L, list.size() - 1);
            this.g = str;
            this.f = j;
            this.e = list;
        }

        @Override // defpackage.h22
        public long a() {
            c();
            return this.f + this.e.get((int) d()).e;
        }

        @Override // defpackage.h22
        public long b() {
            c();
            d.e eVar = this.e.get((int) d());
            return this.f + eVar.e + eVar.f9822c;
        }
    }

    private static final class d extends jl {
        private int h;

        public d(xy3 xy3Var, int[] iArr) {
            super(xy3Var, iArr);
            this.h = q(xy3Var.c(iArr[0]));
        }

        @Override // defpackage.bs0
        public int f() {
            return this.h;
        }

        @Override // defpackage.bs0
        @Nullable
        public Object k() {
            return null;
        }

        @Override // defpackage.bs0
        public void m(long j, long j2, long j3, List<? extends g22> list, h22[] h22VarArr) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (i(this.h, jElapsedRealtime)) {
                for (int i = this.f23108b - 1; i >= 0; i--) {
                    if (!i(i, jElapsedRealtime)) {
                        this.h = i;
                        return;
                    }
                }
                throw new IllegalStateException();
            }
        }

        @Override // defpackage.bs0
        public int t() {
            return 0;
        }
    }

    static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d.e f9781a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f9782b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f9783c;
        public final boolean d;

        public e(d.e eVar, long j, int i) {
            this.f9781a = eVar;
            this.f9782b = j;
            this.f9783c = i;
            this.d = (eVar instanceof d.b) && ((d.b) eVar).m;
        }
    }

    public b(qd1 qd1Var, HlsPlaylistTracker hlsPlaylistTracker, Uri[] uriArr, v0[] v0VarArr, pd1 pd1Var, @Nullable xz3 xz3Var, xx3 xx3Var, @Nullable List<v0> list, qx2 qx2Var) {
        this.f9775a = qd1Var;
        this.g = hlsPlaylistTracker;
        this.e = uriArr;
        this.f = v0VarArr;
        this.d = xx3Var;
        this.i = list;
        this.k = qx2Var;
        x70 x70VarA = pd1Var.a(1);
        this.f9776b = x70VarA;
        if (xz3Var != null) {
            x70VarA.g(xz3Var);
        }
        this.f9777c = pd1Var.a(3);
        this.h = new xy3(v0VarArr);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < uriArr.length; i++) {
            if ((v0VarArr[i].e & 16384) == 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        this.q = new d(this.h, Ints.n(arrayList));
    }

    @Nullable
    private static Uri d(com.google.android.exoplayer2.source.hls.playlist.d dVar, @Nullable d.e eVar) {
        String str;
        if (eVar == null || (str = eVar.g) == null) {
            return null;
        }
        return q44.e(dVar.f26154a, str);
    }

    private Pair<Long, Integer> f(@Nullable com.google.android.exoplayer2.source.hls.d dVar, boolean z, com.google.android.exoplayer2.source.hls.playlist.d dVar2, long j, long j2) {
        if (dVar != null && !z) {
            if (!dVar.h()) {
                return new Pair<>(Long.valueOf(dVar.j), Integer.valueOf(dVar.o));
            }
            Long lValueOf = Long.valueOf(dVar.o == -1 ? dVar.g() : dVar.j);
            int i = dVar.o;
            return new Pair<>(lValueOf, Integer.valueOf(i != -1 ? i + 1 : -1));
        }
        long j3 = dVar2.u + j;
        if (dVar != null && !this.p) {
            j2 = dVar.g;
        }
        if (!dVar2.o && j2 >= j3) {
            return new Pair<>(Long.valueOf(dVar2.k + ((long) dVar2.r.size())), -1);
        }
        long j4 = j2 - j;
        int i2 = 0;
        int iG = p54.g(dVar2.r, Long.valueOf(j4), true, !this.g.h() || dVar == null);
        long j5 = ((long) iG) + dVar2.k;
        if (iG >= 0) {
            d.C0431d c0431d = dVar2.r.get(iG);
            List<d.b> list = j4 < c0431d.e + c0431d.f9822c ? c0431d.m : dVar2.s;
            while (true) {
                if (i2 >= list.size()) {
                    break;
                }
                d.b bVar = list.get(i2);
                if (j4 >= bVar.e + bVar.f9822c) {
                    i2++;
                } else if (bVar.l) {
                    j5 += list == dVar2.s ? 1L : 0L;
                    i = i2;
                }
            }
        }
        return new Pair<>(Long.valueOf(j5), Integer.valueOf(i));
    }

    @Nullable
    private static e g(com.google.android.exoplayer2.source.hls.playlist.d dVar, long j, int i) {
        int i2 = (int) (j - dVar.k);
        if (i2 == dVar.r.size()) {
            if (i == -1) {
                i = 0;
            }
            if (i < dVar.s.size()) {
                return new e(dVar.s.get(i), j, i);
            }
            return null;
        }
        d.C0431d c0431d = dVar.r.get(i2);
        if (i == -1) {
            return new e(c0431d, j, -1);
        }
        if (i < c0431d.m.size()) {
            return new e(c0431d.m.get(i), j, i);
        }
        int i3 = i2 + 1;
        if (i3 < dVar.r.size()) {
            return new e(dVar.r.get(i3), j + 1, -1);
        }
        if (dVar.s.isEmpty()) {
            return null;
        }
        return new e(dVar.s.get(0), j + 1, 0);
    }

    @VisibleForTesting
    static List<d.e> i(com.google.android.exoplayer2.source.hls.playlist.d dVar, long j, int i) {
        int i2 = (int) (j - dVar.k);
        if (i2 < 0 || dVar.r.size() < i2) {
            return ImmutableList.of();
        }
        ArrayList arrayList = new ArrayList();
        if (i2 < dVar.r.size()) {
            if (i != -1) {
                d.C0431d c0431d = dVar.r.get(i2);
                if (i == 0) {
                    arrayList.add(c0431d);
                } else if (i < c0431d.m.size()) {
                    List<d.b> list = c0431d.m;
                    arrayList.addAll(list.subList(i, list.size()));
                }
                i2++;
            }
            List<d.C0431d> list2 = dVar.r;
            arrayList.addAll(list2.subList(i2, list2.size()));
            i = 0;
        }
        if (dVar.n != -9223372036854775807L) {
            int i3 = i != -1 ? i : 0;
            if (i3 < dVar.s.size()) {
                List<d.b> list3 = dVar.s;
                arrayList.addAll(list3.subList(i3, list3.size()));
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    @Nullable
    private qw l(@Nullable Uri uri, int i) {
        if (uri == null) {
            return null;
        }
        byte[] bArrC = this.j.c(uri);
        if (bArrC != null) {
            this.j.b(uri, bArrC);
            return null;
        }
        return new a(this.f9777c, new a.b().i(uri).b(1).a(), this.f[i], this.q.t(), this.q.k(), this.m);
    }

    private long s(long j) {
        long j2 = this.r;
        if (j2 != -9223372036854775807L) {
            return j2 - j;
        }
        return -9223372036854775807L;
    }

    private void w(com.google.android.exoplayer2.source.hls.playlist.d dVar) {
        this.r = dVar.o ? -9223372036854775807L : dVar.e() - this.g.c();
    }

    public h22[] a(@Nullable com.google.android.exoplayer2.source.hls.d dVar, long j) {
        int i;
        int iD = dVar == null ? -1 : this.h.d(dVar.d);
        int length = this.q.length();
        h22[] h22VarArr = new h22[length];
        boolean z = false;
        int i2 = 0;
        while (i2 < length) {
            int iB = this.q.b(i2);
            Uri uri = this.e[iB];
            if (this.g.g(uri)) {
                com.google.android.exoplayer2.source.hls.playlist.d dVarN = this.g.n(uri, z);
                mf.e(dVarN);
                long jC = dVarN.h - this.g.c();
                i = i2;
                Pair<Long, Integer> pairF = f(dVar, iB != iD, dVarN, jC, j);
                h22VarArr[i] = new c(dVarN.f26154a, jC, i(dVarN, ((Long) pairF.first).longValue(), ((Integer) pairF.second).intValue()));
            } else {
                h22VarArr[i2] = h22.f21725a;
                i = i2;
            }
            i2 = i + 1;
            z = false;
        }
        return h22VarArr;
    }

    public long b(long j, td3 td3Var) {
        int iF = this.q.f();
        Uri[] uriArr = this.e;
        com.google.android.exoplayer2.source.hls.playlist.d dVarN = (iF >= uriArr.length || iF == -1) ? null : this.g.n(uriArr[this.q.r()], true);
        if (dVarN == null || dVarN.r.isEmpty() || !dVarN.f26156c) {
            return j;
        }
        long jC = dVarN.h - this.g.c();
        long j2 = j - jC;
        int iG = p54.g(dVarN.r, Long.valueOf(j2), true, true);
        long j3 = dVarN.r.get(iG).e;
        return td3Var.a(j2, j3, iG != dVarN.r.size() - 1 ? dVarN.r.get(iG + 1).e : j3) + jC;
    }

    public int c(com.google.android.exoplayer2.source.hls.d dVar) {
        if (dVar.o == -1) {
            return 1;
        }
        com.google.android.exoplayer2.source.hls.playlist.d dVar2 = (com.google.android.exoplayer2.source.hls.playlist.d) mf.e(this.g.n(this.e[this.h.d(dVar.d)], false));
        int i = (int) (dVar.j - dVar2.k);
        if (i < 0) {
            return 1;
        }
        List<d.b> list = i < dVar2.r.size() ? dVar2.r.get(i).m : dVar2.s;
        if (dVar.o >= list.size()) {
            return 2;
        }
        d.b bVar = list.get(dVar.o);
        if (bVar.m) {
            return 0;
        }
        return p54.c(Uri.parse(q44.d(dVar2.f26154a, bVar.f9820a)), dVar.f25727b.f10131a) ? 1 : 2;
    }

    public void e(long j, long j2, List<com.google.android.exoplayer2.source.hls.d> list, boolean z, C0429b c0429b) {
        com.google.android.exoplayer2.source.hls.playlist.d dVar;
        long jC;
        Uri uri;
        int i;
        com.google.android.exoplayer2.source.hls.d dVar2 = list.isEmpty() ? null : (com.google.android.exoplayer2.source.hls.d) b0.g(list);
        int iD = dVar2 == null ? -1 : this.h.d(dVar2.d);
        long jMax = j2 - j;
        long jS = s(j);
        if (dVar2 != null && !this.p) {
            long jD = dVar2.d();
            jMax = Math.max(0L, jMax - jD);
            if (jS != -9223372036854775807L) {
                jS = Math.max(0L, jS - jD);
            }
        }
        this.q.m(j, jMax, jS, list, a(dVar2, j2));
        int iR = this.q.r();
        boolean z2 = iD != iR;
        Uri uri2 = this.e[iR];
        if (!this.g.g(uri2)) {
            c0429b.f9780c = uri2;
            this.s &= uri2.equals(this.o);
            this.o = uri2;
            return;
        }
        com.google.android.exoplayer2.source.hls.playlist.d dVarN = this.g.n(uri2, true);
        mf.e(dVarN);
        this.p = dVarN.f26156c;
        w(dVarN);
        long jC2 = dVarN.h - this.g.c();
        Pair<Long, Integer> pairF = f(dVar2, z2, dVarN, jC2, j2);
        long jLongValue = ((Long) pairF.first).longValue();
        int iIntValue = ((Integer) pairF.second).intValue();
        if (jLongValue >= dVarN.k || dVar2 == null || !z2) {
            dVar = dVarN;
            jC = jC2;
            uri = uri2;
            i = iR;
        } else {
            Uri uri3 = this.e[iD];
            com.google.android.exoplayer2.source.hls.playlist.d dVarN2 = this.g.n(uri3, true);
            mf.e(dVarN2);
            jC = dVarN2.h - this.g.c();
            Pair<Long, Integer> pairF2 = f(dVar2, false, dVarN2, jC, j2);
            jLongValue = ((Long) pairF2.first).longValue();
            iIntValue = ((Integer) pairF2.second).intValue();
            i = iD;
            uri = uri3;
            dVar = dVarN2;
        }
        if (jLongValue < dVar.k) {
            this.n = new BehindLiveWindowException();
            return;
        }
        e eVarG = g(dVar, jLongValue, iIntValue);
        if (eVarG == null) {
            if (!dVar.o) {
                c0429b.f9780c = uri;
                this.s &= uri.equals(this.o);
                this.o = uri;
                return;
            } else {
                if (z || dVar.r.isEmpty()) {
                    c0429b.f9779b = true;
                    return;
                }
                eVarG = new e((d.e) b0.g(dVar.r), (dVar.k + ((long) dVar.r.size())) - 1, -1);
            }
        }
        this.s = false;
        this.o = null;
        Uri uriD = d(dVar, eVarG.f9781a.f9821b);
        qw qwVarL = l(uriD, i);
        c0429b.f9778a = qwVarL;
        if (qwVarL != null) {
            return;
        }
        Uri uriD2 = d(dVar, eVarG.f9781a);
        qw qwVarL2 = l(uriD2, i);
        c0429b.f9778a = qwVarL2;
        if (qwVarL2 != null) {
            return;
        }
        boolean zW = com.google.android.exoplayer2.source.hls.d.w(dVar2, uri, dVar, eVarG, jC);
        if (zW && eVarG.d) {
            return;
        }
        c0429b.f9778a = com.google.android.exoplayer2.source.hls.d.j(this.f9775a, this.f9776b, this.f[i], jC, dVar, eVarG, uri, this.i, this.q.t(), this.q.k(), this.l, this.d, dVar2, this.j.a(uriD2), this.j.a(uriD), zW, this.k);
    }

    public int h(long j, List<? extends g22> list) {
        return (this.n != null || this.q.length() < 2) ? list.size() : this.q.p(j, list);
    }

    public xy3 j() {
        return this.h;
    }

    public bs0 k() {
        return this.q;
    }

    public boolean m(qw qwVar, long j) {
        bs0 bs0Var = this.q;
        return bs0Var.h(bs0Var.c(this.h.d(qwVar.d)), j);
    }

    public void n() throws IOException {
        IOException iOException = this.n;
        if (iOException != null) {
            throw iOException;
        }
        Uri uri = this.o;
        if (uri == null || !this.s) {
            return;
        }
        this.g.b(uri);
    }

    public boolean o(Uri uri) {
        return p54.s(this.e, uri);
    }

    public void p(qw qwVar) {
        if (qwVar instanceof a) {
            a aVar = (a) qwVar;
            this.m = aVar.h();
            this.j.b(aVar.f25727b.f10131a, (byte[]) mf.e(aVar.j()));
        }
    }

    public boolean q(Uri uri, long j) {
        int iC;
        int i = 0;
        while (true) {
            Uri[] uriArr = this.e;
            if (i >= uriArr.length) {
                i = -1;
                break;
            }
            if (uriArr[i].equals(uri)) {
                break;
            }
            i++;
        }
        if (i == -1 || (iC = this.q.c(i)) == -1) {
            return true;
        }
        this.s |= uri.equals(this.o);
        return j == -9223372036854775807L || (this.q.h(iC, j) && this.g.j(uri, j));
    }

    public void r() {
        this.n = null;
    }

    public void t(boolean z) {
        this.l = z;
    }

    public void u(bs0 bs0Var) {
        this.q = bs0Var;
    }

    public boolean v(long j, qw qwVar, List<? extends g22> list) {
        if (this.n != null) {
            return false;
        }
        return this.q.g(j, qwVar, list);
    }
}
