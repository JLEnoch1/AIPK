package com.netease.nimlib.qchat.d.c;

/* JADX INFO: loaded from: classes4.dex */
public class z extends y {
    protected String e;

    @Override // com.netease.nimlib.qchat.d.c.y, com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        fVar.a(cVar);
        ((y) this).f16476c = cVar.d(1) == 1;
        ((y) this).d = cVar.e(2);
        if (cVar.g(3)) {
            this.e = cVar.c(3);
        }
        com.netease.nimlib.log.b.J("************ QChatGetByPageWithCursorResponse begin ****************");
        com.netease.nimlib.log.b.a(this.f14601a.j(), this.f14601a.k(), "hasMore = " + ((y) this).f16476c);
        com.netease.nimlib.log.b.a(this.f14601a.j(), this.f14601a.k(), "nextTimeTag = " + ((y) this).d);
        com.netease.nimlib.log.b.a(this.f14601a.j(), this.f14601a.k(), "cursor = " + this.e);
        com.netease.nimlib.log.b.J("************ QChatGetByPageWithCursorResponse end ****************");
        return fVar;
    }

    public String a() {
        return this.e;
    }
}
