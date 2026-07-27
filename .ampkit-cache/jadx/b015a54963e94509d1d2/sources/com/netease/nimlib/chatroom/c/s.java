package com.netease.nimlib.chatroom.c;

/* JADX INFO: loaded from: classes4.dex */
public class s extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f14922b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f14923c;
    private boolean d;
    private int e;
    private String f;

    public s(String str, int i, boolean z, int i2, String str2) {
        this.f14922b = str;
        this.f14923c = i;
        this.d = z;
        this.e = i2;
        this.f = str2;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f14922b);
        bVar.a(this.f14923c);
        bVar.a(this.d);
        bVar.a(this.e);
        bVar.a(this.f);
        com.netease.nimlib.log.b.J("************ SetRoomMemberRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "account = " + this.f14922b);
        com.netease.nimlib.log.b.a(b(), c(), "option = " + this.f14923c);
        com.netease.nimlib.log.b.a(b(), c(), "isSet = " + this.d);
        com.netease.nimlib.log.b.a(b(), c(), "level = " + this.e);
        com.netease.nimlib.log.b.a(b(), c(), "notifyExtension = " + this.f);
        com.netease.nimlib.log.b.J("************ SetRoomMemberRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 11;
    }
}
