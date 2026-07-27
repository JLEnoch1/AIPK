package com.netease.nimlib.qchat.d.b;

/* JADX INFO: loaded from: classes4.dex */
public class dl extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.netease.nimlib.push.packet.b.c f16348b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.netease.nimlib.push.packet.b.c f16349c;
    private int d;

    public dl(com.netease.nimlib.push.packet.b.c cVar, com.netease.nimlib.push.packet.b.c cVar2, int i) {
        this.f16348b = cVar;
        this.f16349c = cVar2;
        this.d = i;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f16348b);
        bVar.a(this.f16349c);
        com.netease.nimlib.log.b.J("************ QChatUpdateMessageRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "updateProperty", this.f16348b);
        com.netease.nimlib.log.b.a(b(), c(), "msgProperty", this.f16349c);
        com.netease.nimlib.log.b.J("************ QChatUpdateMessageRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 24;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 25;
    }

    public int d() {
        return this.d;
    }
}
