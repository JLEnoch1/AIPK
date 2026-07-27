package com.netease.nimlib.biz.d.d;

/* JADX INFO: loaded from: classes4.dex */
public class q extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f14466b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f14467c;
    private String d;

    public q(String str) {
        this(str, false, "");
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f14466b);
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        cVar.a(1, this.f14467c ? 1 : 0);
        cVar.a(2, this.d);
        bVar.a(cVar);
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 6;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 4;
    }

    public q(String str, boolean z, String str2) {
        this.f14466b = str;
        this.f14467c = z;
        this.d = str2 == null ? "" : str2;
    }
}
