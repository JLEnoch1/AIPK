package com.netease.nimlib.biz.d.d;

/* JADX INFO: loaded from: classes4.dex */
public class h extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f14457b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f14458c;
    private long d;

    public h(int i, String str, long j) {
        this.f14457b = i;
        this.f14458c = str;
        this.d = j;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        long j = this.d;
        if (j > 0) {
            cVar.a(7, j);
        }
        cVar.a(8, this.f14458c);
        bVar.a(this.f14457b);
        bVar.a(cVar);
        com.netease.nimlib.log.b.J("************ GetNosTokenRequest begin ****************");
        com.netease.nimlib.log.b.a(i());
        com.netease.nimlib.log.b.a(b(), c(), "property", cVar);
        com.netease.nimlib.log.b.J("************ GetNosTokenRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 6;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 1;
    }

    public String d() {
        return this.f14458c;
    }
}
