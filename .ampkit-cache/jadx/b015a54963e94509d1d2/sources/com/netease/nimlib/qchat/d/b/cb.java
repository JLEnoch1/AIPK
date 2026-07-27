package com.netease.nimlib.qchat.d.b;

/* JADX INFO: loaded from: classes4.dex */
public class cb extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f16299b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f16300c;
    private String d;
    private com.netease.nimlib.push.packet.b.c e;

    public cb(long j, String str, String str2, com.netease.nimlib.push.packet.b.c cVar) {
        this.f16299b = j;
        this.f16300c = str;
        this.d = str2;
        this.e = cVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f16299b);
        bVar.a(this.f16300c);
        String str = this.d;
        if (str == null) {
            bVar.a("");
        } else {
            bVar.a(str);
        }
        com.netease.nimlib.push.packet.b.c cVar = this.e;
        if (cVar != null) {
            bVar.a(cVar);
        }
        com.netease.nimlib.log.b.J("************ QChatRejectServerApplyRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "serverId = " + this.f16299b);
        com.netease.nimlib.log.b.a(b(), c(), "accid = " + this.f16300c);
        com.netease.nimlib.log.b.a(b(), c(), "postscript = " + this.d);
        com.netease.nimlib.log.b.a(b(), c(), "property = " + this.e);
        com.netease.nimlib.log.b.J("************ QChatRejectServerApplyRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 24;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 41;
    }
}
