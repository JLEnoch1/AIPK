package com.netease.nimlib.biz.d.d;

/* JADX INFO: loaded from: classes4.dex */
public class i extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f14459b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f14460c;

    public i(String str) {
        this.f14459b = str;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        byte[] bArr = this.f14460c;
        if (bArr == null) {
            com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
            cVar.a(0, this.f14459b);
            bVar.a(cVar);
            com.netease.nimlib.log.b.J("************ GetOriginalUrlRequest begin ****************");
            com.netease.nimlib.log.b.a(b(), c(), "property", cVar);
            com.netease.nimlib.log.b.J("************ GetOriginalUrlRequest end ****************");
        } else {
            bVar.a(bArr);
        }
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return com.netease.nimlib.v2.l.a.e(m());
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 22;
    }

    public i(byte[] bArr) {
        this.f14460c = bArr;
    }
}
