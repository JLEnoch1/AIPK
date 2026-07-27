package com.google.common.cache;

import androidx.core.location.LocationRequestCompat;
import defpackage.es;
import defpackage.p;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f11093a = LongAddables.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f11094b = LongAddables.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f11095c = LongAddables.a();
    private final c d = LongAddables.a();
    private final c e = LongAddables.a();
    private final c f = LongAddables.a();

    private static long h(long j) {
        return j >= 0 ? j : LocationRequestCompat.PASSIVE_INTERVAL;
    }

    @Override // defpackage.p
    public void a(int i) {
        this.f11093a.add(i);
    }

    @Override // defpackage.p
    public void b(int i) {
        this.f11094b.add(i);
    }

    @Override // defpackage.p
    public void c() {
        this.f.increment();
    }

    @Override // defpackage.p
    public void d(long j) {
        this.d.increment();
        this.e.add(j);
    }

    @Override // defpackage.p
    public void e(long j) {
        this.f11095c.increment();
        this.e.add(j);
    }

    @Override // defpackage.p
    public es f() {
        return new es(h(this.f11093a.sum()), h(this.f11094b.sum()), h(this.f11095c.sum()), h(this.d.sum()), h(this.e.sum()), h(this.f.sum()));
    }

    public void g(p pVar) {
        es esVarF = pVar.f();
        this.f11093a.add(esVarF.b());
        this.f11094b.add(esVarF.e());
        this.f11095c.add(esVarF.d());
        this.d.add(esVarF.c());
        this.e.add(esVarF.f());
        this.f.add(esVarF.a());
    }
}
