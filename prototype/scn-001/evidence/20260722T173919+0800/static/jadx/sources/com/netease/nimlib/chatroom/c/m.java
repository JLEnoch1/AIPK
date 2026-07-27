package com.netease.nimlib.chatroom.c;

/* JADX INFO: loaded from: classes4.dex */
public class m extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f14916b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f14917c;

    public m(String str, String str2) {
        this.f14916b = str;
        this.f14917c = str2;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f14916b);
        bVar.a(this.f14917c);
        com.netease.nimlib.log.b.J("************ KickMemberRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "account = " + this.f14916b);
        com.netease.nimlib.log.b.a(b(), c(), "notifyExtension = " + this.f14917c);
        com.netease.nimlib.log.b.J("************ KickMemberRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 17;
    }
}
