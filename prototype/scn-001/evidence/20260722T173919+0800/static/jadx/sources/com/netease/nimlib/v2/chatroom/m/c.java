package com.netease.nimlib.v2.chatroom.m;

/* JADX INFO: loaded from: classes4.dex */
public class c extends com.netease.nimlib.chatroom.c.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f17055b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f17056c;
    private String d;

    public c(String str, boolean z, String str2) {
        this.f17055b = str;
        this.f17056c = z;
        this.d = str2;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f17055b);
        bVar.a(this.f17056c);
        bVar.a(this.d);
        com.netease.nimlib.log.b.J("************ V2SetChatroomMemberBannedRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "targetAccount = " + this.f17055b);
        com.netease.nimlib.log.b.a(b(), c(), "isSet = " + this.f17056c);
        com.netease.nimlib.log.b.a(b(), c(), "notifyExtension = " + this.d);
        com.netease.nimlib.log.b.J("************ V2SetChatroomMemberBannedRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.chatroom.c.c, com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 36;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 40;
    }
}
