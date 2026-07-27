package com.netease.nimlib.chatroom.c;

/* JADX INFO: loaded from: classes4.dex */
public class o extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f14918b;

    public o(String str) {
        this.f14918b = str;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f14918b);
        com.netease.nimlib.log.b.J("************ PollQueueRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "key = " + this.f14918b);
        com.netease.nimlib.log.b.J("************ PollQueueRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 21;
    }
}
