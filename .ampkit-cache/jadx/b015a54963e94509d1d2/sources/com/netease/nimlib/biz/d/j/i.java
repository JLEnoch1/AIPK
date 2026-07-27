package com.netease.nimlib.biz.d.j;

/* JADX INFO: loaded from: classes4.dex */
public class i extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f14499b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Long f14500c;
    private final Integer d;
    private final Integer e;

    public i(long j, Long l, Integer num, Integer num2) {
        this.f14499b = j;
        this.f14500c = l;
        this.d = num;
        this.e = num2;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        cVar.a(1, this.f14499b);
        Long l = this.f14500c;
        if (l != null) {
            cVar.a(2, l.longValue());
        }
        Integer num = this.d;
        if (num != null) {
            cVar.a(3, num.intValue());
        }
        Integer num2 = this.e;
        if (num2 != null) {
            cVar.a(4, num2.intValue());
        }
        return new com.netease.nimlib.push.packet.c.b().a(cVar);
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return com.netease.nimlib.v2.l.a.a(m());
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 19;
    }
}
