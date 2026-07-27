package com.netease.nimlib.biz.d.k;

/* JADX INFO: loaded from: classes4.dex */
public class g extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Long f14528b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Long f14529c;
    private final Long d;
    private final int e;
    private final boolean f;
    private final Integer g;
    private final boolean h;

    public g(Long l, Long l2, Long l3, int i, boolean z, Integer num, boolean z2) {
        this.f14528b = l;
        this.f14529c = l2;
        this.d = l3;
        this.e = i;
        this.f = z;
        this.g = num;
        this.h = z2;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        Long l = this.f14528b;
        if (l != null) {
            cVar.a(1, l.longValue());
        }
        Long l2 = this.f14529c;
        if (l2 != null) {
            cVar.a(2, l2.longValue());
        }
        Long l3 = this.d;
        if (l3 != null) {
            cVar.a(3, l3.longValue());
        }
        cVar.a(4, this.e);
        cVar.a(5, this.f ? 1 : 0);
        Integer num = this.g;
        if (num != null && num.intValue() != 0) {
            cVar.a(6, this.g.intValue());
        }
        bVar.a(cVar);
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return com.netease.nimlib.v2.l.a.d(m());
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 11;
    }

    public boolean d() {
        return this.h;
    }
}
