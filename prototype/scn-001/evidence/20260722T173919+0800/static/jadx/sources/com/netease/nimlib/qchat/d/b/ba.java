package com.netease.nimlib.qchat.d.b;

/* JADX INFO: loaded from: classes4.dex */
public class ba extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.netease.nimlib.push.packet.b.c f16267b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Boolean f16268c;

    public ba(com.netease.nimlib.push.packet.b.c cVar, Boolean bool) {
        this.f16267b = cVar;
        this.f16268c = bool;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f16267b);
        com.netease.nimlib.log.b.J("************ QChatGetMessageHistoryRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "property", this.f16267b);
        com.netease.nimlib.log.b.J("************ QChatGetMessageHistoryRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 24;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 16;
    }

    public com.netease.nimlib.push.packet.b.c d() {
        return this.f16267b;
    }

    public Boolean e() {
        return this.f16268c;
    }
}
