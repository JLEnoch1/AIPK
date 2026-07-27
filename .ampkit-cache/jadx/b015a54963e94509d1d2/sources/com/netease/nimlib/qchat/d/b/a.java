package com.netease.nimlib.qchat.d.b;

/* JADX INFO: loaded from: classes4.dex */
public class a extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f16237b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f16238c;
    private com.netease.nimlib.push.packet.b.c d;

    public a(long j, String str, com.netease.nimlib.push.packet.b.c cVar) {
        this.f16237b = j;
        this.f16238c = str;
        this.d = cVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f16237b);
        bVar.a(this.f16238c);
        com.netease.nimlib.push.packet.b.c cVar = this.d;
        if (cVar != null) {
            bVar.a(cVar);
        }
        com.netease.nimlib.log.b.J("************ QChatAcceptServerApplyRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "serverId = " + this.f16237b);
        com.netease.nimlib.log.b.a(b(), c(), "accid = " + this.f16238c);
        com.netease.nimlib.log.b.a(b(), c(), "property = " + this.d);
        com.netease.nimlib.log.b.J("************ QChatAcceptServerApplyRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 24;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 40;
    }
}
