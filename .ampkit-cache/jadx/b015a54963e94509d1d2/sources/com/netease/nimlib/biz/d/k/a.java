package com.netease.nimlib.biz.d.k;

/* JADX INFO: loaded from: classes4.dex */
public class a extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f14518b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f14519c;
    private final String d;
    private final String e;

    public a(int i, String str, String str2, String str3) {
        this.f14518b = i;
        this.f14519c = str;
        this.d = str2;
        this.e = str3;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        cVar.a(2, this.f14518b);
        cVar.a(3, this.f14519c);
        cVar.a(4, this.d);
        cVar.a(5, this.e);
        bVar.a(cVar);
        com.netease.nimlib.log.b.J("************ AddCollectRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "property", cVar);
        com.netease.nimlib.log.b.J("************ AddCollectRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return com.netease.nimlib.v2.l.a.d(m());
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 8;
    }
}
