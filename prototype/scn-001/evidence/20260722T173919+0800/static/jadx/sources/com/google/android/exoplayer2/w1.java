package com.google.android.exoplayer2;

import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.o;
import com.google.common.collect.ImmutableList;
import defpackage.lz3;
import defpackage.zy3;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class w1 {
    private static final o.b s = new o.b(new Object());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h2 f10251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o.b f10252b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f10253c;
    public final long d;
    public final int e;

    @Nullable
    public final ExoPlaybackException f;
    public final boolean g;
    public final zy3 h;
    public final lz3 i;
    public final List<Metadata> j;
    public final o.b k;
    public final boolean l;
    public final int m;
    public final x1 n;
    public final boolean o;
    public volatile long p;
    public volatile long q;
    public volatile long r;

    public w1(h2 h2Var, o.b bVar, long j, long j2, int i, @Nullable ExoPlaybackException exoPlaybackException, boolean z, zy3 zy3Var, lz3 lz3Var, List<Metadata> list, o.b bVar2, boolean z2, int i2, x1 x1Var, long j3, long j4, long j5, boolean z3) {
        this.f10251a = h2Var;
        this.f10252b = bVar;
        this.f10253c = j;
        this.d = j2;
        this.e = i;
        this.f = exoPlaybackException;
        this.g = z;
        this.h = zy3Var;
        this.i = lz3Var;
        this.j = list;
        this.k = bVar2;
        this.l = z2;
        this.m = i2;
        this.n = x1Var;
        this.p = j3;
        this.q = j4;
        this.r = j5;
        this.o = z3;
    }

    public static w1 j(lz3 lz3Var) {
        h2 h2Var = h2.f9455a;
        o.b bVar = s;
        return new w1(h2Var, bVar, -9223372036854775807L, 0L, 1, null, false, zy3.d, lz3Var, ImmutableList.of(), bVar, false, 0, x1.d, 0L, 0L, 0L, false);
    }

    public static o.b k() {
        return s;
    }

    @CheckResult
    public w1 a(boolean z) {
        return new w1(this.f10251a, this.f10252b, this.f10253c, this.d, this.e, this.f, z, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.p, this.q, this.r, this.o);
    }

    @CheckResult
    public w1 b(o.b bVar) {
        return new w1(this.f10251a, this.f10252b, this.f10253c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, bVar, this.l, this.m, this.n, this.p, this.q, this.r, this.o);
    }

    @CheckResult
    public w1 c(o.b bVar, long j, long j2, long j3, long j4, zy3 zy3Var, lz3 lz3Var, List<Metadata> list) {
        return new w1(this.f10251a, bVar, j2, j3, this.e, this.f, this.g, zy3Var, lz3Var, list, this.k, this.l, this.m, this.n, this.p, j4, j, this.o);
    }

    @CheckResult
    public w1 d(boolean z, int i) {
        return new w1(this.f10251a, this.f10252b, this.f10253c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, z, i, this.n, this.p, this.q, this.r, this.o);
    }

    @CheckResult
    public w1 e(@Nullable ExoPlaybackException exoPlaybackException) {
        return new w1(this.f10251a, this.f10252b, this.f10253c, this.d, this.e, exoPlaybackException, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.p, this.q, this.r, this.o);
    }

    @CheckResult
    public w1 f(x1 x1Var) {
        return new w1(this.f10251a, this.f10252b, this.f10253c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, x1Var, this.p, this.q, this.r, this.o);
    }

    @CheckResult
    public w1 g(int i) {
        return new w1(this.f10251a, this.f10252b, this.f10253c, this.d, i, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.p, this.q, this.r, this.o);
    }

    @CheckResult
    public w1 h(boolean z) {
        return new w1(this.f10251a, this.f10252b, this.f10253c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.p, this.q, this.r, z);
    }

    @CheckResult
    public w1 i(h2 h2Var) {
        return new w1(h2Var, this.f10252b, this.f10253c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.p, this.q, this.r, this.o);
    }
}
