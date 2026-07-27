package com.netease.nimlib.chatroom.c;

/* JADX INFO: loaded from: classes4.dex */
public class r extends com.netease.nimlib.chatroom.o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.netease.nimlib.push.packet.b.c f14921b;

    public r(String str, q qVar, com.netease.nimlib.biz.g.a aVar) {
        super(str, qVar, aVar);
        this.f14921b = qVar.d();
    }

    @Override // com.netease.nimlib.chatroom.o, com.netease.nimlib.biz.g.d
    public boolean a() {
        this.f14921b.a(5, 1);
        this.h.i().b();
        com.netease.nimlib.chatroom.d.e().a(this, ((com.netease.nimlib.chatroom.o) this).f15011a);
        return true;
    }
}
