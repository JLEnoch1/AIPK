package com.netease.nimlib.qchat.d.b;

/* JADX INFO: loaded from: classes4.dex */
public class b extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f16265b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f16266c;
    private com.netease.nimlib.push.packet.b.c d;

    public b(long j, String str, com.netease.nimlib.push.packet.b.c cVar) {
        this.f16265b = j;
        this.f16266c = str;
        this.d = cVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f16265b);
        bVar.a(this.f16266c);
        com.netease.nimlib.push.packet.b.c cVar = this.d;
        if (cVar != null) {
            bVar.a(cVar);
        }
        com.netease.nimlib.log.b.J("************ QChatAcceptServerInviteRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "serverId = " + this.f16265b);
        com.netease.nimlib.log.b.a(b(), c(), "accid = " + this.f16266c);
        com.netease.nimlib.log.b.a(b(), c(), "property = " + this.d);
        com.netease.nimlib.log.b.J("************ QChatAcceptServerInviteRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 24;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 37;
    }
}
