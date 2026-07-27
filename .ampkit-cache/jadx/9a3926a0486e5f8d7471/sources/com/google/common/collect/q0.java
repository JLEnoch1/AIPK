package com.google.common.collect;

import com.google.common.base.g;
import com.google.common.collect.r0;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes.dex */
public final class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f5810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f5811b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f5812c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    r0.p f5813d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    r0.p f5814e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    com.google.common.base.c f5815f;

    enum a {
        VALUE
    }

    public q0 a(int i6) {
        int i7 = this.f5812c;
        com.google.common.base.j.p(i7 == -1, "concurrency level was already set to %s", i7);
        com.google.common.base.j.d(i6 > 0);
        this.f5812c = i6;
        return this;
    }

    int b() {
        int i6 = this.f5812c;
        if (i6 == -1) {
            return 4;
        }
        return i6;
    }

    int c() {
        int i6 = this.f5811b;
        if (i6 == -1) {
            return 16;
        }
        return i6;
    }

    com.google.common.base.c d() {
        return (com.google.common.base.c) com.google.common.base.g.a(this.f5815f, e().defaultEquivalence());
    }

    r0.p e() {
        return (r0.p) com.google.common.base.g.a(this.f5813d, r0.p.STRONG);
    }

    r0.p f() {
        return (r0.p) com.google.common.base.g.a(this.f5814e, r0.p.STRONG);
    }

    public q0 g(int i6) {
        int i7 = this.f5811b;
        com.google.common.base.j.p(i7 == -1, "initial capacity was already set to %s", i7);
        com.google.common.base.j.d(i6 >= 0);
        this.f5811b = i6;
        return this;
    }

    q0 h(com.google.common.base.c cVar) {
        com.google.common.base.c cVar2 = this.f5815f;
        com.google.common.base.j.q(cVar2 == null, "key equivalence was already set to %s", cVar2);
        this.f5815f = (com.google.common.base.c) com.google.common.base.j.j(cVar);
        this.f5810a = true;
        return this;
    }

    public ConcurrentMap i() {
        return !this.f5810a ? new ConcurrentHashMap(c(), 0.75f, b()) : r0.create(this);
    }

    q0 j(r0.p pVar) {
        r0.p pVar2 = this.f5813d;
        com.google.common.base.j.q(pVar2 == null, "Key strength was already set to %s", pVar2);
        this.f5813d = (r0.p) com.google.common.base.j.j(pVar);
        if (pVar != r0.p.STRONG) {
            this.f5810a = true;
        }
        return this;
    }

    q0 k(r0.p pVar) {
        r0.p pVar2 = this.f5814e;
        com.google.common.base.j.q(pVar2 == null, "Value strength was already set to %s", pVar2);
        this.f5814e = (r0.p) com.google.common.base.j.j(pVar);
        if (pVar != r0.p.STRONG) {
            this.f5810a = true;
        }
        return this;
    }

    public q0 l() {
        return j(r0.p.WEAK);
    }

    public String toString() {
        g.b bVarB = com.google.common.base.g.b(this);
        int i6 = this.f5811b;
        if (i6 != -1) {
            bVarB.a("initialCapacity", i6);
        }
        int i7 = this.f5812c;
        if (i7 != -1) {
            bVarB.a("concurrencyLevel", i7);
        }
        r0.p pVar = this.f5813d;
        if (pVar != null) {
            bVarB.b("keyStrength", com.google.common.base.a.b(pVar.toString()));
        }
        r0.p pVar2 = this.f5814e;
        if (pVar2 != null) {
            bVarB.b("valueStrength", com.google.common.base.a.b(pVar2.toString()));
        }
        if (this.f5815f != null) {
            bVarB.f("keyEquivalence");
        }
        return bVarB.toString();
    }
}
