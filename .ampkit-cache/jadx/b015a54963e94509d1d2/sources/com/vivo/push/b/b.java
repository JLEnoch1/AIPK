package com.vivo.push.b;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f18994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f18995b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f18996c;
    private String d;
    private boolean e;

    public b(boolean z, String str) {
        super(z ? 2006 : 2007, str);
        this.e = false;
    }

    @Override // com.vivo.push.b.c, com.vivo.push.o
    public final void c(com.vivo.push.a aVar) {
        super.c(aVar);
        aVar.a("sdk_clients", this.f18994a);
        aVar.a("sdk_version", 323L);
        aVar.a("BaseAppCommand.EXTRA_APPID", this.f18996c);
        aVar.a("BaseAppCommand.EXTRA_APPKEY", this.f18995b);
        aVar.a("PUSH_REGID", this.d);
    }

    public final void d() {
        this.f18996c = null;
    }

    public final void e() {
        this.f18995b = null;
    }

    @Override // com.vivo.push.b.c, com.vivo.push.o
    public final String toString() {
        return "AppCommand:" + b();
    }

    @Override // com.vivo.push.b.c, com.vivo.push.o
    public final void d(com.vivo.push.a aVar) {
        super.d(aVar);
        this.f18994a = aVar.a("sdk_clients");
        this.f18996c = aVar.a("BaseAppCommand.EXTRA_APPID");
        this.f18995b = aVar.a("BaseAppCommand.EXTRA_APPKEY");
        this.d = aVar.a("PUSH_REGID");
    }
}
