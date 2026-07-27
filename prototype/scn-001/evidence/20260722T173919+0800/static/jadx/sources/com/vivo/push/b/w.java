package com.vivo.push.b;

/* JADX INFO: loaded from: classes5.dex */
public final class w extends com.vivo.push.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f19027a;

    public w() {
        super(2011);
        this.f19027a = 0;
    }

    @Override // com.vivo.push.o
    protected final void c(com.vivo.push.a aVar) {
        aVar.a("com.bbk.push.ikey.MODE_TYPE", this.f19027a);
    }

    @Override // com.vivo.push.o
    public final boolean c() {
        return true;
    }

    public final int d() {
        return this.f19027a;
    }

    @Override // com.vivo.push.o
    public final String toString() {
        return "PushModeCommand";
    }

    @Override // com.vivo.push.o
    protected final void d(com.vivo.push.a aVar) {
        this.f19027a = aVar.b("com.bbk.push.ikey.MODE_TYPE", 0);
    }
}
