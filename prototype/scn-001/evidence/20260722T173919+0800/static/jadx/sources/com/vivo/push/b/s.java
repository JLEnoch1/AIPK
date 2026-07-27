package com.vivo.push.b;

/* JADX INFO: loaded from: classes5.dex */
public class s extends com.vivo.push.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f19019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f19020b;

    public s(int i) {
        super(i);
        this.f19019a = null;
        this.f19020b = 0;
    }

    @Override // com.vivo.push.o
    protected void c(com.vivo.push.a aVar) {
        aVar.a("req_id", this.f19019a);
        aVar.a("status_msg_code", this.f19020b);
    }

    @Override // com.vivo.push.o
    protected void d(com.vivo.push.a aVar) {
        this.f19019a = aVar.a("req_id");
        this.f19020b = aVar.b("status_msg_code", this.f19020b);
    }

    public final String g() {
        return this.f19019a;
    }

    public final int h() {
        return this.f19020b;
    }

    @Override // com.vivo.push.o
    public String toString() {
        return "OnReceiveCommand";
    }
}
