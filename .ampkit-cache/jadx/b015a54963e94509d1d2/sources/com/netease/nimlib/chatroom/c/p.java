package com.netease.nimlib.chatroom.c;

/* JADX INFO: loaded from: classes4.dex */
public class p extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f14919b;

    public p(String str) {
        this.f14919b = str;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f14919b);
        com.netease.nimlib.log.b.J("************ QueryTagMemberCountRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "tag = " + this.f14919b);
        com.netease.nimlib.log.b.J("************ QueryTagMemberCountRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 32;
    }
}
