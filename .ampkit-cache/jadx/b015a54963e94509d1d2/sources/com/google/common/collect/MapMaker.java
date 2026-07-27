package com.google.common.collect;

import com.google.common.base.Equivalence;
import com.google.common.base.d;
import com.google.common.collect.MapMakerInternalMap;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import defpackage.lf;
import defpackage.nz2;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class MapMaker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f11269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f11270b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f11271c = -1;

    @CheckForNull
    MapMakerInternalMap.Strength d;

    @CheckForNull
    MapMakerInternalMap.Strength e;

    @CheckForNull
    Equivalence<Object> f;

    enum Dummy {
        VALUE
    }

    @CanIgnoreReturnValue
    public MapMaker a(int i) {
        int i2 = this.f11271c;
        nz2.x(i2 == -1, "concurrency level was already set to %s", i2);
        nz2.d(i > 0);
        this.f11271c = i;
        return this;
    }

    int b() {
        int i = this.f11271c;
        if (i == -1) {
            return 4;
        }
        return i;
    }

    int c() {
        int i = this.f11270b;
        if (i == -1) {
            return 16;
        }
        return i;
    }

    Equivalence<Object> d() {
        return (Equivalence) com.google.common.base.d.a(this.f, e().defaultEquivalence());
    }

    MapMakerInternalMap.Strength e() {
        return (MapMakerInternalMap.Strength) com.google.common.base.d.a(this.d, MapMakerInternalMap.Strength.STRONG);
    }

    MapMakerInternalMap.Strength f() {
        return (MapMakerInternalMap.Strength) com.google.common.base.d.a(this.e, MapMakerInternalMap.Strength.STRONG);
    }

    @CanIgnoreReturnValue
    public MapMaker g(int i) {
        int i2 = this.f11270b;
        nz2.x(i2 == -1, "initial capacity was already set to %s", i2);
        nz2.d(i >= 0);
        this.f11270b = i;
        return this;
    }

    @CanIgnoreReturnValue
    MapMaker h(Equivalence<Object> equivalence) {
        Equivalence<Object> equivalence2 = this.f;
        nz2.z(equivalence2 == null, "key equivalence was already set to %s", equivalence2);
        this.f = (Equivalence) nz2.p(equivalence);
        this.f11269a = true;
        return this;
    }

    public <K, V> ConcurrentMap<K, V> i() {
        return !this.f11269a ? new ConcurrentHashMap(c(), 0.75f, b()) : MapMakerInternalMap.create(this);
    }

    MapMaker j(MapMakerInternalMap.Strength strength) {
        MapMakerInternalMap.Strength strength2 = this.d;
        nz2.z(strength2 == null, "Key strength was already set to %s", strength2);
        this.d = (MapMakerInternalMap.Strength) nz2.p(strength);
        if (strength != MapMakerInternalMap.Strength.STRONG) {
            this.f11269a = true;
        }
        return this;
    }

    MapMaker k(MapMakerInternalMap.Strength strength) {
        MapMakerInternalMap.Strength strength2 = this.e;
        nz2.z(strength2 == null, "Value strength was already set to %s", strength2);
        this.e = (MapMakerInternalMap.Strength) nz2.p(strength);
        if (strength != MapMakerInternalMap.Strength.STRONG) {
            this.f11269a = true;
        }
        return this;
    }

    @CanIgnoreReturnValue
    public MapMaker l() {
        return j(MapMakerInternalMap.Strength.WEAK);
    }

    public String toString() {
        d.b bVarB = com.google.common.base.d.b(this);
        int i = this.f11270b;
        if (i != -1) {
            bVarB.b("initialCapacity", i);
        }
        int i2 = this.f11271c;
        if (i2 != -1) {
            bVarB.b("concurrencyLevel", i2);
        }
        MapMakerInternalMap.Strength strength = this.d;
        if (strength != null) {
            bVarB.d("keyStrength", lf.e(strength.toString()));
        }
        MapMakerInternalMap.Strength strength2 = this.e;
        if (strength2 != null) {
            bVarB.d("valueStrength", lf.e(strength2.toString()));
        }
        if (this.f != null) {
            bVarB.j("keyEquivalence");
        }
        return bVarB.toString();
    }
}
