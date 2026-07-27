package com.vivo.push.b;

/* JADX INFO: loaded from: classes5.dex */
public abstract class v extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f19025a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f19026b;

    public v(int i) {
        super(i);
    }

    @Override // com.vivo.push.b.s, com.vivo.push.o
    protected void c(com.vivo.push.a aVar) {
        super.c(aVar);
        aVar.a("OnVerifyCallBackCommand.EXTRA_SECURITY_CONTENT", this.f19025a);
        aVar.a("notify_id", this.f19026b);
    }

    @Override // com.vivo.push.b.s, com.vivo.push.o
    protected void d(com.vivo.push.a aVar) {
        super.d(aVar);
        this.f19025a = aVar.a("OnVerifyCallBackCommand.EXTRA_SECURITY_CONTENT");
        this.f19026b = aVar.b("notify_id", -1L);
    }

    public final long f() {
        return this.f19026b;
    }

    public final String i() {
        return this.f19025a;
    }
}
