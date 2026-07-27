package defpackage;

import android.net.Uri;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.v0;
import com.google.common.collect.ImmutableList;
import defpackage.zd3;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class l63 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f23832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v0 f23833b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImmutableList<kl> f23834c;
    public final long d;
    public final List<rh0> e;
    public final List<rh0> f;
    public final List<rh0> g;
    private final w33 h;

    public static class b extends l63 implements i70 {

        @VisibleForTesting
        final zd3.a i;

        public b(long j, v0 v0Var, List<kl> list, zd3.a aVar, @Nullable List<rh0> list2, List<rh0> list3, List<rh0> list4) {
            super(j, v0Var, list, aVar, list2, list3, list4);
            this.i = aVar;
        }

        @Override // defpackage.l63
        @Nullable
        public String a() {
            return null;
        }

        @Override // defpackage.i70
        public long b(long j) {
            return this.i.j(j);
        }

        @Override // defpackage.i70
        public long c(long j, long j2) {
            return this.i.h(j, j2);
        }

        @Override // defpackage.i70
        public long d(long j, long j2) {
            return this.i.d(j, j2);
        }

        @Override // defpackage.i70
        public long e(long j, long j2) {
            return this.i.f(j, j2);
        }

        @Override // defpackage.i70
        public w33 f(long j) {
            return this.i.k(this, j);
        }

        @Override // defpackage.i70
        public long g(long j, long j2) {
            return this.i.i(j, j2);
        }

        @Override // defpackage.i70
        public long h(long j) {
            return this.i.g(j);
        }

        @Override // defpackage.i70
        public boolean i() {
            return this.i.l();
        }

        @Override // defpackage.i70
        public long j() {
            return this.i.e();
        }

        @Override // defpackage.i70
        public long k(long j, long j2) {
            return this.i.c(j, j2);
        }

        @Override // defpackage.l63
        public i70 l() {
            return this;
        }

        @Override // defpackage.l63
        @Nullable
        public w33 m() {
            return null;
        }
    }

    public static class c extends l63 {
        public final Uri i;
        public final long j;

        @Nullable
        private final String k;

        @Nullable
        private final w33 l;

        @Nullable
        private final gm3 m;

        public c(long j, v0 v0Var, List<kl> list, zd3.e eVar, @Nullable List<rh0> list2, List<rh0> list3, List<rh0> list4, @Nullable String str, long j2) {
            super(j, v0Var, list, eVar, list2, list3, list4);
            this.i = Uri.parse(list.get(0).f23392a);
            w33 w33VarC = eVar.c();
            this.l = w33VarC;
            this.k = str;
            this.j = j2;
            this.m = w33VarC != null ? null : new gm3(new w33(null, 0L, j2));
        }

        @Override // defpackage.l63
        @Nullable
        public String a() {
            return this.k;
        }

        @Override // defpackage.l63
        @Nullable
        public i70 l() {
            return this.m;
        }

        @Override // defpackage.l63
        @Nullable
        public w33 m() {
            return this.l;
        }
    }

    public static l63 o(long j, v0 v0Var, List<kl> list, zd3 zd3Var, @Nullable List<rh0> list2, List<rh0> list3, List<rh0> list4, @Nullable String str) {
        if (zd3Var instanceof zd3.e) {
            return new c(j, v0Var, list, (zd3.e) zd3Var, list2, list3, list4, str, -1L);
        }
        if (zd3Var instanceof zd3.a) {
            return new b(j, v0Var, list, (zd3.a) zd3Var, list2, list3, list4);
        }
        throw new IllegalArgumentException("segmentBase must be of type SingleSegmentBase or MultiSegmentBase");
    }

    @Nullable
    public abstract String a();

    @Nullable
    public abstract i70 l();

    @Nullable
    public abstract w33 m();

    @Nullable
    public w33 n() {
        return this.h;
    }

    private l63(long j, v0 v0Var, List<kl> list, zd3 zd3Var, @Nullable List<rh0> list2, List<rh0> list3, List<rh0> list4) {
        mf.a(!list.isEmpty());
        this.f23832a = j;
        this.f23833b = v0Var;
        this.f23834c = ImmutableList.copyOf((Collection) list);
        this.e = list2 == null ? Collections.emptyList() : Collections.unmodifiableList(list2);
        this.f = list3;
        this.g = list4;
        this.h = zd3Var.a(this);
        this.d = zd3Var.b();
    }
}
