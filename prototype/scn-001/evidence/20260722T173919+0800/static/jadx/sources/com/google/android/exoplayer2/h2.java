package com.google.android.exoplayer2;

import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.g;
import com.google.android.exoplayer2.h2;
import com.google.android.exoplayer2.z0;
import com.google.common.collect.ImmutableList;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import defpackage.c5;
import defpackage.mf;
import defpackage.nq;
import defpackage.oq;
import defpackage.p54;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public abstract class h2 implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h2 f9455a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f9456b = p54.t0(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f9457c = p54.t0(1);
    private static final String d = p54.t0(2);
    public static final g.a<h2> e = new g.a() { // from class: tx3
        @Override // com.google.android.exoplayer2.g.a
        public final g a(Bundle bundle) {
            return h2.b(bundle);
        }
    };

    class a extends h2 {
        a() {
        }

        @Override // com.google.android.exoplayer2.h2
        public int f(Object obj) {
            return -1;
        }

        @Override // com.google.android.exoplayer2.h2
        public b k(int i, b bVar, boolean z) {
            throw new IndexOutOfBoundsException();
        }

        @Override // com.google.android.exoplayer2.h2
        public int m() {
            return 0;
        }

        @Override // com.google.android.exoplayer2.h2
        public Object q(int i) {
            throw new IndexOutOfBoundsException();
        }

        @Override // com.google.android.exoplayer2.h2
        public d s(int i, d dVar, long j) {
            throw new IndexOutOfBoundsException();
        }

        @Override // com.google.android.exoplayer2.h2
        public int t() {
            return 0;
        }
    }

    public static final class b implements g {
        private static final String h = p54.t0(0);
        private static final String i = p54.t0(1);
        private static final String j = p54.t0(2);
        private static final String k = p54.t0(3);
        private static final String l = p54.t0(4);
        public static final g.a<b> m = new g.a() { // from class: ux3
            @Override // com.google.android.exoplayer2.g.a
            public final g a(Bundle bundle) {
                return h2.b.c(bundle);
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public Object f9458a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public Object f9459b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f9460c;
        public long d;
        public long e;
        public boolean f;
        private c5 g = c5.g;

        /* JADX INFO: Access modifiers changed from: private */
        public static b c(Bundle bundle) {
            int i2 = bundle.getInt(h, 0);
            long j2 = bundle.getLong(i, -9223372036854775807L);
            long j3 = bundle.getLong(j, 0L);
            boolean z = bundle.getBoolean(k, false);
            Bundle bundle2 = bundle.getBundle(l);
            c5 c5Var = bundle2 != null ? (c5) c5.m.a(bundle2) : c5.g;
            b bVar = new b();
            bVar.v(null, null, i2, j2, j3, c5Var, z);
            return bVar;
        }

        public int d(int i2) {
            return this.g.c(i2).f2406b;
        }

        public long e(int i2, int i3) {
            c5.a aVarC = this.g.c(i2);
            if (aVarC.f2406b != -1) {
                return aVarC.f[i3];
            }
            return -9223372036854775807L;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !b.class.equals(obj.getClass())) {
                return false;
            }
            b bVar = (b) obj;
            return p54.c(this.f9458a, bVar.f9458a) && p54.c(this.f9459b, bVar.f9459b) && this.f9460c == bVar.f9460c && this.d == bVar.d && this.e == bVar.e && this.f == bVar.f && p54.c(this.g, bVar.g);
        }

        public int f() {
            return this.g.f2403b;
        }

        public int g(long j2) {
            return this.g.d(j2, this.d);
        }

        public int h(long j2) {
            return this.g.e(j2, this.d);
        }

        public int hashCode() {
            Object obj = this.f9458a;
            int iHashCode = (217 + (obj == null ? 0 : obj.hashCode())) * 31;
            Object obj2 = this.f9459b;
            int iHashCode2 = (((iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.f9460c) * 31;
            long j2 = this.d;
            int i2 = (iHashCode2 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
            long j3 = this.e;
            return ((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.f ? 1 : 0)) * 31) + this.g.hashCode();
        }

        public long i(int i2) {
            return this.g.c(i2).f2405a;
        }

        public long j() {
            return this.g.f2404c;
        }

        public int k(int i2, int i3) {
            c5.a aVarC = this.g.c(i2);
            if (aVarC.f2406b != -1) {
                return aVarC.e[i3];
            }
            return 0;
        }

        public long l(int i2) {
            return this.g.c(i2).g;
        }

        public long m() {
            return this.d;
        }

        public int n(int i2) {
            return this.g.c(i2).e();
        }

        public int o(int i2, int i3) {
            return this.g.c(i2).f(i3);
        }

        public long p() {
            return p54.i1(this.e);
        }

        public long q() {
            return this.e;
        }

        public int r() {
            return this.g.e;
        }

        public boolean s(int i2) {
            return !this.g.c(i2).g();
        }

        public boolean t(int i2) {
            return this.g.c(i2).h;
        }

        @Override // com.google.android.exoplayer2.g
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            int i2 = this.f9460c;
            if (i2 != 0) {
                bundle.putInt(h, i2);
            }
            long j2 = this.d;
            if (j2 != -9223372036854775807L) {
                bundle.putLong(i, j2);
            }
            long j3 = this.e;
            if (j3 != 0) {
                bundle.putLong(j, j3);
            }
            boolean z = this.f;
            if (z) {
                bundle.putBoolean(k, z);
            }
            if (!this.g.equals(c5.g)) {
                bundle.putBundle(l, this.g.toBundle());
            }
            return bundle;
        }

        @CanIgnoreReturnValue
        public b u(@Nullable Object obj, @Nullable Object obj2, int i2, long j2, long j3) {
            return v(obj, obj2, i2, j2, j3, c5.g, false);
        }

        @CanIgnoreReturnValue
        public b v(@Nullable Object obj, @Nullable Object obj2, int i2, long j2, long j3, c5 c5Var, boolean z) {
            this.f9458a = obj;
            this.f9459b = obj2;
            this.f9460c = i2;
            this.d = j2;
            this.e = j3;
            this.g = c5Var;
            this.f = z;
            return this;
        }
    }

    public static final class c extends h2 {
        private final ImmutableList<d> f;
        private final ImmutableList<b> g;
        private final int[] h;
        private final int[] i;

        public c(ImmutableList<d> immutableList, ImmutableList<b> immutableList2, int[] iArr) {
            mf.a(immutableList.size() == iArr.length);
            this.f = immutableList;
            this.g = immutableList2;
            this.h = iArr;
            this.i = new int[iArr.length];
            for (int i = 0; i < iArr.length; i++) {
                this.i[iArr[i]] = i;
            }
        }

        @Override // com.google.android.exoplayer2.h2
        public int e(boolean z) {
            if (u()) {
                return -1;
            }
            if (z) {
                return this.h[0];
            }
            return 0;
        }

        @Override // com.google.android.exoplayer2.h2
        public int f(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.android.exoplayer2.h2
        public int g(boolean z) {
            if (u()) {
                return -1;
            }
            return z ? this.h[t() - 1] : t() - 1;
        }

        @Override // com.google.android.exoplayer2.h2
        public int i(int i, int i2, boolean z) {
            if (i2 == 1) {
                return i;
            }
            if (i != g(z)) {
                return z ? this.h[this.i[i] + 1] : i + 1;
            }
            if (i2 == 2) {
                return e(z);
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.h2
        public b k(int i, b bVar, boolean z) {
            b bVar2 = this.g.get(i);
            bVar.v(bVar2.f9458a, bVar2.f9459b, bVar2.f9460c, bVar2.d, bVar2.e, bVar2.g, bVar2.f);
            return bVar;
        }

        @Override // com.google.android.exoplayer2.h2
        public int m() {
            return this.g.size();
        }

        @Override // com.google.android.exoplayer2.h2
        public int p(int i, int i2, boolean z) {
            if (i2 == 1) {
                return i;
            }
            if (i != e(z)) {
                return z ? this.h[this.i[i] - 1] : i - 1;
            }
            if (i2 == 2) {
                return g(z);
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.h2
        public Object q(int i) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.android.exoplayer2.h2
        public d s(int i, d dVar, long j) {
            d dVar2 = this.f.get(i);
            dVar.i(dVar2.f9461a, dVar2.f9463c, dVar2.d, dVar2.e, dVar2.f, dVar2.g, dVar2.h, dVar2.i, dVar2.k, dVar2.m, dVar2.n, dVar2.o, dVar2.p, dVar2.q);
            dVar.l = dVar2.l;
            return dVar;
        }

        @Override // com.google.android.exoplayer2.h2
        public int t() {
            return this.f.size();
        }
    }

    public static final class d implements g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        @Deprecated
        public Object f9462b;

        @Nullable
        public Object d;
        public long e;
        public long f;
        public long g;
        public boolean h;
        public boolean i;

        @Deprecated
        public boolean j;

        @Nullable
        public z0.g k;
        public boolean l;
        public long m;
        public long n;
        public int o;
        public int p;
        public long q;
        public static final Object r = new Object();
        private static final Object s = new Object();
        private static final z0 t = new z0.c().d("com.google.android.exoplayer2.Timeline").g(Uri.EMPTY).a();
        private static final String u = p54.t0(1);
        private static final String v = p54.t0(2);
        private static final String w = p54.t0(3);
        private static final String x = p54.t0(4);
        private static final String y = p54.t0(5);
        private static final String z = p54.t0(6);
        private static final String A = p54.t0(7);
        private static final String B = p54.t0(8);
        private static final String C = p54.t0(9);
        private static final String D = p54.t0(10);
        private static final String E = p54.t0(11);
        private static final String F = p54.t0(12);
        private static final String G = p54.t0(13);
        public static final g.a<d> H = new g.a() { // from class: vx3
            @Override // com.google.android.exoplayer2.g.a
            public final g a(Bundle bundle) {
                return h2.d.b(bundle);
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f9461a = r;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public z0 f9463c = t;

        /* JADX INFO: Access modifiers changed from: private */
        public static d b(Bundle bundle) {
            Bundle bundle2 = bundle.getBundle(u);
            z0 z0Var = bundle2 != null ? (z0) z0.o.a(bundle2) : z0.i;
            long j = bundle.getLong(v, -9223372036854775807L);
            long j2 = bundle.getLong(w, -9223372036854775807L);
            long j3 = bundle.getLong(x, -9223372036854775807L);
            boolean z2 = bundle.getBoolean(y, false);
            boolean z3 = bundle.getBoolean(z, false);
            Bundle bundle3 = bundle.getBundle(A);
            z0.g gVar = bundle3 != null ? (z0.g) z0.g.l.a(bundle3) : null;
            boolean z4 = bundle.getBoolean(B, false);
            long j4 = bundle.getLong(C, 0L);
            long j5 = bundle.getLong(D, -9223372036854775807L);
            int i = bundle.getInt(E, 0);
            int i2 = bundle.getInt(F, 0);
            long j6 = bundle.getLong(G, 0L);
            d dVar = new d();
            dVar.i(s, z0Var, null, j, j2, j3, z2, z3, gVar, j4, j5, i, i2, j6);
            dVar.l = z4;
            return dVar;
        }

        public long c() {
            return p54.b0(this.g);
        }

        public long d() {
            return p54.i1(this.m);
        }

        public long e() {
            return this.m;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !d.class.equals(obj.getClass())) {
                return false;
            }
            d dVar = (d) obj;
            return p54.c(this.f9461a, dVar.f9461a) && p54.c(this.f9463c, dVar.f9463c) && p54.c(this.d, dVar.d) && p54.c(this.k, dVar.k) && this.e == dVar.e && this.f == dVar.f && this.g == dVar.g && this.h == dVar.h && this.i == dVar.i && this.l == dVar.l && this.m == dVar.m && this.n == dVar.n && this.o == dVar.o && this.p == dVar.p && this.q == dVar.q;
        }

        public long f() {
            return p54.i1(this.n);
        }

        public long g() {
            return this.q;
        }

        public boolean h() {
            mf.g(this.j == (this.k != null));
            return this.k != null;
        }

        public int hashCode() {
            int iHashCode = (((217 + this.f9461a.hashCode()) * 31) + this.f9463c.hashCode()) * 31;
            Object obj = this.d;
            int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
            z0.g gVar = this.k;
            int iHashCode3 = (iHashCode2 + (gVar != null ? gVar.hashCode() : 0)) * 31;
            long j = this.e;
            int i = (iHashCode3 + ((int) (j ^ (j >>> 32)))) * 31;
            long j2 = this.f;
            int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
            long j3 = this.g;
            int i3 = (((((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.h ? 1 : 0)) * 31) + (this.i ? 1 : 0)) * 31) + (this.l ? 1 : 0)) * 31;
            long j4 = this.m;
            int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
            long j5 = this.n;
            int i5 = (((((i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31) + this.o) * 31) + this.p) * 31;
            long j6 = this.q;
            return i5 + ((int) (j6 ^ (j6 >>> 32)));
        }

        @CanIgnoreReturnValue
        public d i(Object obj, @Nullable z0 z0Var, @Nullable Object obj2, long j, long j2, long j3, boolean z2, boolean z3, @Nullable z0.g gVar, long j4, long j5, int i, int i2, long j6) {
            z0.h hVar;
            this.f9461a = obj;
            this.f9463c = z0Var != null ? z0Var : t;
            this.f9462b = (z0Var == null || (hVar = z0Var.f10272b) == null) ? null : hVar.h;
            this.d = obj2;
            this.e = j;
            this.f = j2;
            this.g = j3;
            this.h = z2;
            this.i = z3;
            this.j = gVar != null;
            this.k = gVar;
            this.m = j4;
            this.n = j5;
            this.o = i;
            this.p = i2;
            this.q = j6;
            this.l = false;
            return this;
        }

        @Override // com.google.android.exoplayer2.g
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            if (!z0.i.equals(this.f9463c)) {
                bundle.putBundle(u, this.f9463c.toBundle());
            }
            long j = this.e;
            if (j != -9223372036854775807L) {
                bundle.putLong(v, j);
            }
            long j2 = this.f;
            if (j2 != -9223372036854775807L) {
                bundle.putLong(w, j2);
            }
            long j3 = this.g;
            if (j3 != -9223372036854775807L) {
                bundle.putLong(x, j3);
            }
            boolean z2 = this.h;
            if (z2) {
                bundle.putBoolean(y, z2);
            }
            boolean z3 = this.i;
            if (z3) {
                bundle.putBoolean(z, z3);
            }
            z0.g gVar = this.k;
            if (gVar != null) {
                bundle.putBundle(A, gVar.toBundle());
            }
            boolean z4 = this.l;
            if (z4) {
                bundle.putBoolean(B, z4);
            }
            long j4 = this.m;
            if (j4 != 0) {
                bundle.putLong(C, j4);
            }
            long j5 = this.n;
            if (j5 != -9223372036854775807L) {
                bundle.putLong(D, j5);
            }
            int i = this.o;
            if (i != 0) {
                bundle.putInt(E, i);
            }
            int i2 = this.p;
            if (i2 != 0) {
                bundle.putInt(F, i2);
            }
            long j6 = this.q;
            if (j6 != 0) {
                bundle.putLong(G, j6);
            }
            return bundle;
        }
    }

    protected h2() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static h2 b(Bundle bundle) {
        ImmutableList immutableListC = c(d.H, oq.a(bundle, f9456b));
        ImmutableList immutableListC2 = c(b.m, oq.a(bundle, f9457c));
        int[] intArray = bundle.getIntArray(d);
        if (intArray == null) {
            intArray = d(immutableListC.size());
        }
        return new c(immutableListC, immutableListC2, intArray);
    }

    private static <T extends g> ImmutableList<T> c(g.a<T> aVar, @Nullable IBinder iBinder) {
        if (iBinder == null) {
            return ImmutableList.of();
        }
        ImmutableList.a aVar2 = new ImmutableList.a();
        ImmutableList<Bundle> immutableListA = nq.a(iBinder);
        for (int i = 0; i < immutableListA.size(); i++) {
            aVar2.a(aVar.a(immutableListA.get(i)));
        }
        return aVar2.l();
    }

    private static int[] d(int i) {
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            iArr[i2] = i2;
        }
        return iArr;
    }

    public int e(boolean z) {
        return u() ? -1 : 0;
    }

    public boolean equals(@Nullable Object obj) {
        int iG;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h2)) {
            return false;
        }
        h2 h2Var = (h2) obj;
        if (h2Var.t() != t() || h2Var.m() != m()) {
            return false;
        }
        d dVar = new d();
        b bVar = new b();
        d dVar2 = new d();
        b bVar2 = new b();
        for (int i = 0; i < t(); i++) {
            if (!r(i, dVar).equals(h2Var.r(i, dVar2))) {
                return false;
            }
        }
        for (int i2 = 0; i2 < m(); i2++) {
            if (!k(i2, bVar, true).equals(h2Var.k(i2, bVar2, true))) {
                return false;
            }
        }
        int iE = e(true);
        if (iE != h2Var.e(true) || (iG = g(true)) != h2Var.g(true)) {
            return false;
        }
        while (iE != iG) {
            int i3 = i(iE, 0, true);
            if (i3 != h2Var.i(iE, 0, true)) {
                return false;
            }
            iE = i3;
        }
        return true;
    }

    public abstract int f(Object obj);

    public int g(boolean z) {
        if (u()) {
            return -1;
        }
        return t() - 1;
    }

    public final int h(int i, b bVar, d dVar, int i2, boolean z) {
        int i3 = j(i, bVar).f9460c;
        if (r(i3, dVar).p != i) {
            return i + 1;
        }
        int i4 = i(i3, i2, z);
        if (i4 == -1) {
            return -1;
        }
        return r(i4, dVar).o;
    }

    public int hashCode() {
        d dVar = new d();
        b bVar = new b();
        int iT = 217 + t();
        for (int i = 0; i < t(); i++) {
            iT = (iT * 31) + r(i, dVar).hashCode();
        }
        int iM = (iT * 31) + m();
        for (int i2 = 0; i2 < m(); i2++) {
            iM = (iM * 31) + k(i2, bVar, true).hashCode();
        }
        int iE = e(true);
        while (iE != -1) {
            iM = (iM * 31) + iE;
            iE = i(iE, 0, true);
        }
        return iM;
    }

    public int i(int i, int i2, boolean z) {
        if (i2 == 0) {
            if (i == g(z)) {
                return -1;
            }
            return i + 1;
        }
        if (i2 == 1) {
            return i;
        }
        if (i2 == 2) {
            return i == g(z) ? e(z) : i + 1;
        }
        throw new IllegalStateException();
    }

    public final b j(int i, b bVar) {
        return k(i, bVar, false);
    }

    public abstract b k(int i, b bVar, boolean z);

    public b l(Object obj, b bVar) {
        return k(f(obj), bVar, true);
    }

    public abstract int m();

    public final Pair<Object, Long> n(d dVar, b bVar, int i, long j) {
        return (Pair) mf.e(o(dVar, bVar, i, j, 0L));
    }

    @Nullable
    public final Pair<Object, Long> o(d dVar, b bVar, int i, long j, long j2) {
        mf.c(i, 0, t());
        s(i, dVar, j2);
        if (j == -9223372036854775807L) {
            j = dVar.e();
            if (j == -9223372036854775807L) {
                return null;
            }
        }
        int i2 = dVar.o;
        j(i2, bVar);
        while (i2 < dVar.p && bVar.e != j) {
            int i3 = i2 + 1;
            if (j(i3, bVar).e > j) {
                break;
            }
            i2 = i3;
        }
        k(i2, bVar, true);
        long jMin = j - bVar.e;
        long j3 = bVar.d;
        if (j3 != -9223372036854775807L) {
            jMin = Math.min(jMin, j3 - 1);
        }
        return Pair.create(mf.e(bVar.f9459b), Long.valueOf(Math.max(0L, jMin)));
    }

    public int p(int i, int i2, boolean z) {
        if (i2 == 0) {
            if (i == e(z)) {
                return -1;
            }
            return i - 1;
        }
        if (i2 == 1) {
            return i;
        }
        if (i2 == 2) {
            return i == e(z) ? g(z) : i - 1;
        }
        throw new IllegalStateException();
    }

    public abstract Object q(int i);

    public final d r(int i, d dVar) {
        return s(i, dVar, 0L);
    }

    public abstract d s(int i, d dVar, long j);

    public abstract int t();

    @Override // com.google.android.exoplayer2.g
    public final Bundle toBundle() {
        ArrayList arrayList = new ArrayList();
        int iT = t();
        d dVar = new d();
        for (int i = 0; i < iT; i++) {
            arrayList.add(s(i, dVar, 0L).toBundle());
        }
        ArrayList arrayList2 = new ArrayList();
        int iM = m();
        b bVar = new b();
        for (int i2 = 0; i2 < iM; i2++) {
            arrayList2.add(k(i2, bVar, false).toBundle());
        }
        int[] iArr = new int[iT];
        if (iT > 0) {
            iArr[0] = e(true);
        }
        for (int i3 = 1; i3 < iT; i3++) {
            iArr[i3] = i(iArr[i3 - 1], 0, true);
        }
        Bundle bundle = new Bundle();
        oq.c(bundle, f9456b, new nq(arrayList));
        oq.c(bundle, f9457c, new nq(arrayList2));
        bundle.putIntArray(d, iArr);
        return bundle;
    }

    public final boolean u() {
        return t() == 0;
    }

    public final boolean v(int i, b bVar, d dVar, int i2, boolean z) {
        return h(i, bVar, dVar, i2, z) == -1;
    }
}
