package com.vivo.push.b;

/* JADX INFO: loaded from: classes5.dex */
public final class u extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f19023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f19024b;

    public u() {
        super(20);
        this.f19023a = -1L;
    }

    @Override // com.vivo.push.b.v, com.vivo.push.b.s, com.vivo.push.o
    protected final void c(com.vivo.push.a aVar) {
        super.c(aVar);
        aVar.a("undo_msg_v1", this.f19023a);
        aVar.a("undo_msg_type_v1", this.f19024b);
    }

    public final long d() {
        return this.f19023a;
    }

    public final String e() {
        long j = this.f19023a;
        if (j != -1) {
            return String.valueOf(j);
        }
        return null;
    }

    @Override // com.vivo.push.b.s, com.vivo.push.o
    public final String toString() {
        return "OnUndoMsgCommand";
    }

    @Override // com.vivo.push.b.v, com.vivo.push.b.s, com.vivo.push.o
    protected final void d(com.vivo.push.a aVar) {
        super.d(aVar);
        this.f19023a = aVar.b("undo_msg_v1", this.f19023a);
        this.f19024b = aVar.b("undo_msg_type_v1", 0);
    }
}
