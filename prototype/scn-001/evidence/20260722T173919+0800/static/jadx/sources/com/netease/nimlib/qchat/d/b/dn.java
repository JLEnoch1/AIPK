package com.netease.nimlib.qchat.d.b;

/* JADX INFO: loaded from: classes4.dex */
public class dn extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f16351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f16352c;

    public dn(String str, String str2) {
        this.f16351b = str;
        this.f16352c = str2;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        cVar.a(20, this.f16351b);
        cVar.a(21, this.f16352c);
        bVar.a(cVar);
        com.netease.nimlib.log.b.J("************ QChatUpdatePushTokenRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "property", cVar);
        com.netease.nimlib.log.b.J("************ QChatUpdatePushTokenRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 24;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 20;
    }
}
