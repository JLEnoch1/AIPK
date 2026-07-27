package com.netease.nimlib.biz.d.d;

/* JADX INFO: loaded from: classes4.dex */
public class b extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f14449b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.netease.nimlib.push.packet.b.c f14450c;
    private byte[] d;

    public b(String str, long j) {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        this.f14450c = cVar;
        cVar.a(1, str);
        if (j > 0) {
            this.f14450c.a(3, j);
        }
        this.f14449b = str;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        return this.d == null ? new com.netease.nimlib.push.packet.c.b().a(this.f14450c) : new com.netease.nimlib.push.packet.c.b().a(this.d);
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 6;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 18;
    }

    public String d() {
        return this.f14449b;
    }

    public b(byte[] bArr) {
        this.d = bArr;
    }
}
