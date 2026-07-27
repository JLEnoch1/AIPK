package com.efs.sdk.memleaksdk.monitor.internal;

import com.efs.sdk.memleaksdk.monitor.internal.av;
import com.efs.sdk.memleaksdk.monitor.internal.cb;
import defpackage.pn1;

/* JADX INFO: loaded from: classes3.dex */
public final class aw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final cb f8533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final au f8534b;

    public aw(au auVar, cb cbVar) {
        pn1.f(auVar, "graph");
        pn1.f(cbVar, "holder");
        this.f8534b = auVar;
        this.f8533a = cbVar;
    }

    public final Boolean a() {
        cb cbVar = this.f8533a;
        if (cbVar instanceof cb.a) {
            return Boolean.valueOf(((cb.a) cbVar).f8676b);
        }
        return null;
    }

    public final Integer b() {
        cb cbVar = this.f8533a;
        if (cbVar instanceof cb.g) {
            return Integer.valueOf(((cb.g) cbVar).f8681b);
        }
        return null;
    }

    public final Long c() {
        cb cbVar = this.f8533a;
        if (cbVar instanceof cb.h) {
            return Long.valueOf(((cb.h) cbVar).f8682b);
        }
        return null;
    }

    public final Long d() {
        cb cbVar = this.f8533a;
        if (!(cbVar instanceof cb.i) || ((cb.i) cbVar).a()) {
            return null;
        }
        return Long.valueOf(((cb.i) this.f8533a).f8683b);
    }

    public final boolean e() {
        cb cbVar = this.f8533a;
        return (cbVar instanceof cb.i) && !((cb.i) cbVar).a();
    }

    public final av f() {
        cb cbVar = this.f8533a;
        if (!(cbVar instanceof cb.i) || ((cb.i) cbVar).a()) {
            return null;
        }
        return this.f8534b.a(((cb.i) this.f8533a).f8683b);
    }

    public final String g() {
        av avVarB;
        av.c cVarE;
        cb cbVar = this.f8533a;
        if (!(cbVar instanceof cb.i) || ((cb.i) cbVar).a() || (avVarB = this.f8534b.b(((cb.i) this.f8533a).f8683b)) == null || (cVarE = avVarB.e()) == null) {
            return null;
        }
        return cVarE.m();
    }
}
