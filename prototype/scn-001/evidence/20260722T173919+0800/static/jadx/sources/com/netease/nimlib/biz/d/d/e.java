package com.netease.nimlib.biz.d.d;

/* JADX INFO: loaded from: classes4.dex */
public class e extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f14454b;

    public e(byte[] bArr) {
        this.f14454b = bArr;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f14454b);
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 6;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 29;
    }
}
