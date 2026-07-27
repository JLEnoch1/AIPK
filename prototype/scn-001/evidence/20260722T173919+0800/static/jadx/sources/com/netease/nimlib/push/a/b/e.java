package com.netease.nimlib.push.a.b;

/* JADX INFO: loaded from: classes4.dex */
public class e extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.netease.nimlib.push.packet.b.c f15913b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f15914c;

    public e(com.netease.nimlib.push.packet.b.c cVar, byte[] bArr) {
        this.f15913b = cVar;
        this.f15914c = bArr;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f15913b);
        bVar.a(this.f15914c);
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 1;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 5;
    }
}
