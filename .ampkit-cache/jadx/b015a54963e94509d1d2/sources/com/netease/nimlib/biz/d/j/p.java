package com.netease.nimlib.biz.d.j;

/* JADX INFO: loaded from: classes4.dex */
public class p extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f14512b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f14513c;
    private long d;
    private String e;
    private int f;
    private boolean g;

    public p(String str, long j, long j2, String str2, int i, boolean z) {
        this.f14512b = str;
        this.f14513c = j;
        this.d = j2;
        this.e = str2;
        this.f = i;
        this.g = z;
        int iMax = Math.max(0, i);
        this.f = iMax;
        this.f = Math.min(100, iMax);
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f14512b);
        bVar.a(this.f14513c);
        bVar.a(this.d);
        bVar.a(this.e);
        bVar.a(this.f);
        bVar.a(this.g);
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return com.netease.nimlib.v2.l.a.a(m());
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 8;
    }
}
