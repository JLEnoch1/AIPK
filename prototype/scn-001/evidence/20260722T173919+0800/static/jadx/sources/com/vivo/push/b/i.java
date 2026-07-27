package com.vivo.push.b;

/* JADX INFO: loaded from: classes5.dex */
public final class i extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f19002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f19003b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f19004c;

    public i(int i) {
        super(i);
    }

    @Override // com.vivo.push.b.s, com.vivo.push.o
    protected final void c(com.vivo.push.a aVar) {
        super.c(aVar);
        aVar.a("app_id", this.f19002a);
        aVar.a("client_id", this.f19003b);
        aVar.a("client_token", this.f19004c);
    }

    public final String d() {
        return this.f19002a;
    }

    public final String e() {
        return this.f19004c;
    }

    @Override // com.vivo.push.b.s, com.vivo.push.o
    public final String toString() {
        return "OnBindCommand";
    }

    @Override // com.vivo.push.b.s, com.vivo.push.o
    protected final void d(com.vivo.push.a aVar) {
        super.d(aVar);
        this.f19002a = aVar.a("app_id");
        this.f19003b = aVar.a("client_id");
        this.f19004c = aVar.a("client_token");
    }
}
