package com.vivo.push.b;

/* JADX INFO: loaded from: classes5.dex */
public final class j extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f19005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f19006b;

    public j() {
        super(12);
        this.f19005a = -1;
        this.f19006b = -1;
    }

    @Override // com.vivo.push.b.s, com.vivo.push.o
    protected final void c(com.vivo.push.a aVar) {
        super.c(aVar);
        aVar.a("OnChangePushStatus.EXTRA_REQ_SERVICE_STATUS", this.f19005a);
        aVar.a("OnChangePushStatus.EXTRA_REQ_RECEIVER_STATUS", this.f19006b);
    }

    public final int d() {
        return this.f19005a;
    }

    public final int e() {
        return this.f19006b;
    }

    @Override // com.vivo.push.b.s, com.vivo.push.o
    public final String toString() {
        return "OnChangePushStatusCommand";
    }

    @Override // com.vivo.push.b.s, com.vivo.push.o
    protected final void d(com.vivo.push.a aVar) {
        super.d(aVar);
        this.f19005a = aVar.b("OnChangePushStatus.EXTRA_REQ_SERVICE_STATUS", this.f19005a);
        this.f19006b = aVar.b("OnChangePushStatus.EXTRA_REQ_RECEIVER_STATUS", this.f19006b);
    }
}
