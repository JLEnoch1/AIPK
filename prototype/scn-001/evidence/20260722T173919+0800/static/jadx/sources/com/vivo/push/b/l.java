package com.vivo.push.b;

/* JADX INFO: loaded from: classes5.dex */
public final class l extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f19007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f19008b;

    public l() {
        super(2016);
        this.f19007a = -1;
        this.f19008b = -1;
    }

    @Override // com.vivo.push.b.s, com.vivo.push.o
    protected final void c(com.vivo.push.a aVar) {
        super.c(aVar);
        aVar.a("key_dispatch_environment", this.f19007a);
        aVar.a("key_dispatch_area", this.f19008b);
    }

    @Override // com.vivo.push.b.s, com.vivo.push.o
    protected final void d(com.vivo.push.a aVar) {
        super.d(aVar);
        this.f19007a = aVar.b("key_dispatch_environment", 1);
        this.f19008b = aVar.b("key_dispatch_area", 1);
    }

    public final int e() {
        return this.f19008b;
    }

    public final int d() {
        return this.f19007a;
    }
}
