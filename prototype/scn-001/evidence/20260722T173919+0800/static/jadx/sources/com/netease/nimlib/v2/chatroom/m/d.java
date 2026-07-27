package com.netease.nimlib.v2.chatroom.m;

/* JADX INFO: loaded from: classes4.dex */
public class d extends com.netease.nimlib.chatroom.c.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f17057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f17058c;
    private String d;

    public d(String str, boolean z, String str2) {
        this.f17057b = str;
        this.f17058c = z;
        this.d = str2;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f17057b);
        bVar.a(this.f17058c);
        bVar.a(this.d);
        com.netease.nimlib.log.b.J("************ V2SetChatroomMemberBlockedRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "targetAccount = " + this.f17057b);
        com.netease.nimlib.log.b.a(b(), c(), "isSet = " + this.f17058c);
        com.netease.nimlib.log.b.a(b(), c(), "notifyExtension = " + this.d);
        com.netease.nimlib.log.b.J("************ V2SetChatroomMemberBlockedRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.chatroom.c.c, com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 36;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 39;
    }
}
