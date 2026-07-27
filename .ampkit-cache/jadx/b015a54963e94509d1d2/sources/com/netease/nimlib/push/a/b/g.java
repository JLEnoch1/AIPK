package com.netease.nimlib.push.a.b;

/* JADX INFO: loaded from: classes4.dex */
public class g extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.netease.nimlib.push.packet.b.c f15917b;

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVarA = new com.netease.nimlib.push.packet.c.b().a(this.f15917b);
        com.netease.nimlib.log.b.J("************ SyncRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "Sync tags = ", this.f15917b);
        com.netease.nimlib.log.b.J("************ SyncRequest end ****************");
        return bVarA;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 5;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 1;
    }

    public com.netease.nimlib.push.packet.b.c d() {
        return this.f15917b;
    }

    public void a(com.netease.nimlib.push.packet.b.c cVar) {
        this.f15917b = cVar;
    }
}
