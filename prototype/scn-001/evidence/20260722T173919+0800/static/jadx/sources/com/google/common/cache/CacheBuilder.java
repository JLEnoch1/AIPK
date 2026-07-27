package com.google.common.cache;

import com.google.common.base.Equivalence;
import com.google.common.base.Suppliers;
import com.google.common.base.d;
import com.google.common.base.k;
import com.google.common.cache.LocalCache;
import com.google.errorprone.annotations.CheckReturnValue;
import defpackage.dr3;
import defpackage.es;
import defpackage.lf;
import defpackage.nz2;
import defpackage.p;
import defpackage.pd4;
import defpackage.s53;
import defpackage.vr;
import defpackage.vv1;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public final class CacheBuilder<K, V> {
    static final dr3<? extends p> q = Suppliers.a(new a());
    static final es r = new es(0, 0, 0, 0, 0, 0);
    static final dr3<p> s = new b();
    static final k t = new c();
    private static final Logger u = Logger.getLogger(CacheBuilder.class.getName());
    pd4<? super K, ? super V> f;
    LocalCache.Strength g;
    LocalCache.Strength h;
    Equivalence<Object> l;
    Equivalence<Object> m;
    s53<? super K, ? super V> n;
    k o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f11040a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f11041b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f11042c = -1;
    long d = -1;
    long e = -1;
    long i = -1;
    long j = -1;
    long k = -1;
    dr3<? extends p> p = q;

    enum NullListener implements s53<Object, Object> {
        INSTANCE;

        @Override // defpackage.s53
        public void onRemoval(RemovalNotification<Object, Object> removalNotification) {
        }
    }

    enum OneWeigher implements pd4<Object, Object> {
        INSTANCE;

        @Override // defpackage.pd4
        public int weigh(Object obj, Object obj2) {
            return 1;
        }
    }

    class a implements p {
        a() {
        }

        @Override // defpackage.p
        public void a(int i) {
        }

        @Override // defpackage.p
        public void b(int i) {
        }

        @Override // defpackage.p
        public void c() {
        }

        @Override // defpackage.p
        public void d(long j) {
        }

        @Override // defpackage.p
        public void e(long j) {
        }

        @Override // defpackage.p
        public es f() {
            return CacheBuilder.r;
        }
    }

    class b implements dr3<p> {
        b() {
        }

        @Override // defpackage.dr3
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public p get() {
            return new com.google.common.cache.a();
        }
    }

    class c extends k {
        c() {
        }

        @Override // com.google.common.base.k
        public long a() {
            return 0L;
        }
    }

    private CacheBuilder() {
    }

    private void c() {
        nz2.w(this.k == -1, "refreshAfterWrite requires a LoadingCache");
    }

    private void d() {
        if (this.f == null) {
            nz2.w(this.e == -1, "maximumWeight requires weigher");
        } else if (this.f11040a) {
            nz2.w(this.e != -1, "weigher requires maximumWeight");
        } else if (this.e == -1) {
            u.log(Level.WARNING, "ignoring weigher specified without maximumWeight");
        }
    }

    @CheckReturnValue
    public static CacheBuilder<Object, Object> y() {
        return new CacheBuilder<>();
    }

    CacheBuilder<K, V> A(LocalCache.Strength strength) {
        LocalCache.Strength strength2 = this.g;
        nz2.z(strength2 == null, "Key strength was already set to %s", strength2);
        this.g = (LocalCache.Strength) nz2.p(strength);
        return this;
    }

    CacheBuilder<K, V> B(LocalCache.Strength strength) {
        LocalCache.Strength strength2 = this.h;
        nz2.z(strength2 == null, "Value strength was already set to %s", strength2);
        this.h = (LocalCache.Strength) nz2.p(strength);
        return this;
    }

    public CacheBuilder<K, V> C(k kVar) {
        nz2.v(this.o == null);
        this.o = (k) nz2.p(kVar);
        return this;
    }

    CacheBuilder<K, V> D(Equivalence<Object> equivalence) {
        Equivalence<Object> equivalence2 = this.m;
        nz2.z(equivalence2 == null, "value equivalence was already set to %s", equivalence2);
        this.m = (Equivalence) nz2.p(equivalence);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <K1 extends K, V1 extends V> CacheBuilder<K1, V1> E(pd4<? super K1, ? super V1> pd4Var) {
        nz2.v(this.f == null);
        if (this.f11040a) {
            long j = this.d;
            nz2.y(j == -1, "weigher can not be combined with maximum size", j);
        }
        this.f = (pd4) nz2.p(pd4Var);
        return this;
    }

    @CheckReturnValue
    public <K1 extends K, V1 extends V> vr<K1, V1> a() {
        d();
        c();
        return new LocalCache.LocalManualCache(this);
    }

    @CheckReturnValue
    public <K1 extends K, V1 extends V> vv1<K1, V1> b(CacheLoader<? super K1, V1> cacheLoader) {
        d();
        return new LocalCache.LocalLoadingCache(this, cacheLoader);
    }

    public CacheBuilder<K, V> e(int i) {
        int i2 = this.f11042c;
        nz2.x(i2 == -1, "concurrency level was already set to %s", i2);
        nz2.d(i > 0);
        this.f11042c = i;
        return this;
    }

    public CacheBuilder<K, V> f(long j, TimeUnit timeUnit) {
        long j2 = this.j;
        nz2.y(j2 == -1, "expireAfterAccess was already set to %s ns", j2);
        nz2.j(j >= 0, "duration cannot be negative: %s %s", j, timeUnit);
        this.j = timeUnit.toNanos(j);
        return this;
    }

    public CacheBuilder<K, V> g(long j, TimeUnit timeUnit) {
        long j2 = this.i;
        nz2.y(j2 == -1, "expireAfterWrite was already set to %s ns", j2);
        nz2.j(j >= 0, "duration cannot be negative: %s %s", j, timeUnit);
        this.i = timeUnit.toNanos(j);
        return this;
    }

    int h() {
        int i = this.f11042c;
        if (i == -1) {
            return 4;
        }
        return i;
    }

    long i() {
        long j = this.j;
        if (j == -1) {
            return 0L;
        }
        return j;
    }

    long j() {
        long j = this.i;
        if (j == -1) {
            return 0L;
        }
        return j;
    }

    int k() {
        int i = this.f11041b;
        if (i == -1) {
            return 16;
        }
        return i;
    }

    Equivalence<Object> l() {
        return (Equivalence) com.google.common.base.d.a(this.l, m().defaultEquivalence());
    }

    LocalCache.Strength m() {
        return (LocalCache.Strength) com.google.common.base.d.a(this.g, LocalCache.Strength.STRONG);
    }

    long n() {
        if (this.i == 0 || this.j == 0) {
            return 0L;
        }
        return this.f == null ? this.d : this.e;
    }

    long o() {
        long j = this.k;
        if (j == -1) {
            return 0L;
        }
        return j;
    }

    <K1 extends K, V1 extends V> s53<K1, V1> p() {
        return (s53) com.google.common.base.d.a(this.n, NullListener.INSTANCE);
    }

    dr3<? extends p> q() {
        return this.p;
    }

    k r(boolean z) {
        k kVar = this.o;
        return kVar != null ? kVar : z ? k.b() : t;
    }

    Equivalence<Object> s() {
        return (Equivalence) com.google.common.base.d.a(this.m, t().defaultEquivalence());
    }

    LocalCache.Strength t() {
        return (LocalCache.Strength) com.google.common.base.d.a(this.h, LocalCache.Strength.STRONG);
    }

    public String toString() {
        d.b bVarB = com.google.common.base.d.b(this);
        int i = this.f11041b;
        if (i != -1) {
            bVarB.b("initialCapacity", i);
        }
        int i2 = this.f11042c;
        if (i2 != -1) {
            bVarB.b("concurrencyLevel", i2);
        }
        long j = this.d;
        if (j != -1) {
            bVarB.c("maximumSize", j);
        }
        long j2 = this.e;
        if (j2 != -1) {
            bVarB.c("maximumWeight", j2);
        }
        long j3 = this.i;
        if (j3 != -1) {
            StringBuilder sb = new StringBuilder(22);
            sb.append(j3);
            sb.append("ns");
            bVarB.d("expireAfterWrite", sb.toString());
        }
        long j4 = this.j;
        if (j4 != -1) {
            StringBuilder sb2 = new StringBuilder(22);
            sb2.append(j4);
            sb2.append("ns");
            bVarB.d("expireAfterAccess", sb2.toString());
        }
        LocalCache.Strength strength = this.g;
        if (strength != null) {
            bVarB.d("keyStrength", lf.e(strength.toString()));
        }
        LocalCache.Strength strength2 = this.h;
        if (strength2 != null) {
            bVarB.d("valueStrength", lf.e(strength2.toString()));
        }
        if (this.l != null) {
            bVarB.j("keyEquivalence");
        }
        if (this.m != null) {
            bVarB.j("valueEquivalence");
        }
        if (this.n != null) {
            bVarB.j("removalListener");
        }
        return bVarB.toString();
    }

    <K1 extends K, V1 extends V> pd4<K1, V1> u() {
        return (pd4) com.google.common.base.d.a(this.f, OneWeigher.INSTANCE);
    }

    CacheBuilder<K, V> v(Equivalence<Object> equivalence) {
        Equivalence<Object> equivalence2 = this.l;
        nz2.z(equivalence2 == null, "key equivalence was already set to %s", equivalence2);
        this.l = (Equivalence) nz2.p(equivalence);
        return this;
    }

    public CacheBuilder<K, V> w(long j) {
        long j2 = this.d;
        nz2.y(j2 == -1, "maximum size was already set to %s", j2);
        long j3 = this.e;
        nz2.y(j3 == -1, "maximum weight was already set to %s", j3);
        nz2.w(this.f == null, "maximum size can not be combined with weigher");
        nz2.e(j >= 0, "maximum size must not be negative");
        this.d = j;
        return this;
    }

    public CacheBuilder<K, V> x(long j) {
        long j2 = this.e;
        nz2.y(j2 == -1, "maximum weight was already set to %s", j2);
        long j3 = this.d;
        nz2.y(j3 == -1, "maximum size was already set to %s", j3);
        nz2.e(j >= 0, "maximum weight must not be negative");
        this.e = j;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @CheckReturnValue
    public <K1 extends K, V1 extends V> CacheBuilder<K1, V1> z(s53<? super K1, ? super V1> s53Var) {
        nz2.v(this.n == null);
        this.n = (s53) nz2.p(s53Var);
        return this;
    }
}
