package com.netease.nimlib.qchat.d.b;

/* JADX INFO: loaded from: classes4.dex */
public class i extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f16367b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f16368c;
    private com.netease.nimlib.push.packet.b.c d;

    public i(long j, String str, com.netease.nimlib.push.packet.b.c cVar) {
        this.f16367b = j;
        this.f16368c = str;
        this.d = cVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f16367b);
        String str = this.f16368c;
        if (str == null) {
            bVar.a("");
        } else {
            bVar.a(str);
        }
        com.netease.nimlib.push.packet.b.c cVar = this.d;
        if (cVar != null) {
            bVar.a(cVar);
        }
        com.netease.nimlib.log.b.J("************ QChatApplyServerJoinRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "serverId = " + this.f16367b);
        com.netease.nimlib.log.b.a(b(), c(), "postscript = " + this.f16368c);
        com.netease.nimlib.log.b.a(b(), c(), "property = " + this.d);
        com.netease.nimlib.log.b.J("************ QChatApplyServerJoinRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 24;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 39;
    }
}
