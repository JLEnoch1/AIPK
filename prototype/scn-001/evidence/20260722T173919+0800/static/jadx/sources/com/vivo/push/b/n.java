package com.vivo.push.b;

/* JADX INFO: loaded from: classes5.dex */
public final class n extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f19010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f19011b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f19012c;

    public n() {
        super(7);
        this.f19011b = 0;
        this.f19012c = false;
    }

    public final void a(int i) {
        this.f19011b = i;
    }

    public final void b(String str) {
        this.f19010a = str;
    }

    @Override // com.vivo.push.b.s, com.vivo.push.o
    protected final void c(com.vivo.push.a aVar) {
        super.c(aVar);
        aVar.a("content", this.f19010a);
        aVar.a("log_level", this.f19011b);
        aVar.a("is_server_log", this.f19012c);
    }

    public final String d() {
        return this.f19010a;
    }

    public final int e() {
        return this.f19011b;
    }

    public final boolean f() {
        return this.f19012c;
    }

    @Override // com.vivo.push.b.s, com.vivo.push.o
    public final String toString() {
        return "OnLogCommand";
    }

    public final void a(boolean z) {
        this.f19012c = z;
    }

    @Override // com.vivo.push.b.s, com.vivo.push.o
    protected final void d(com.vivo.push.a aVar) {
        super.d(aVar);
        this.f19010a = aVar.a("content");
        this.f19011b = aVar.b("log_level", 0);
        this.f19012c = aVar.e("is_server_log");
    }
}
