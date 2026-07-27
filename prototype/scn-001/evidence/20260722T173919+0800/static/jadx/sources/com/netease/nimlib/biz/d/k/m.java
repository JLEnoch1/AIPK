package com.netease.nimlib.biz.d.k;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class m extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.netease.nimlib.v2.i.a.a f14539b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.netease.nimlib.v2.i.b.j f14540c;
    private final long d;
    private final String e;
    private final boolean f;
    private final boolean g;
    private final String h;
    private final String i;
    private final Map<String, Object> j;
    private final String k;

    private m(com.netease.nimlib.v2.i.a.a aVar, com.netease.nimlib.v2.i.b.j jVar, long j, String str, boolean z, boolean z2, String str2, String str3, Map<String, Object> map, String str4) {
        this.f14539b = aVar;
        this.f14540c = jVar;
        this.d = j;
        this.e = str;
        this.f = z;
        this.g = z2;
        this.h = str2;
        this.i = str3;
        this.j = map;
        this.k = str4;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        com.netease.nimlib.v2.i.a.a aVar = this.f14539b;
        if (aVar != null) {
            cVar.a(0, String.valueOf(aVar.getConversationTypeV1().getValue()));
            cVar.a(2, this.f14539b.getSenderId());
            cVar.a(1, com.netease.nimlib.session.g.a(this.f14539b, this.k));
            cVar.a(7, this.f14539b.getCreateTime());
            cVar.a(12, this.f14539b.getServerIdV1());
            cVar.a(11, this.f14539b.getMessageClientId());
        } else {
            com.netease.nimlib.v2.i.b.j jVar = this.f14540c;
            if (jVar != null) {
                cVar.a(0, String.valueOf(jVar.getConversationTypeV1().getValue()));
                cVar.a(2, this.f14540c.getSenderId());
                cVar.a(1, this.f14540c.getReceiverId());
                cVar.a(7, this.f14540c.getCreateTime());
                cVar.a(12, this.f14540c.g());
                cVar.a(11, this.f14540c.getMessageClientId());
            }
        }
        bVar.a(cVar);
        com.netease.nimlib.push.packet.b.c cVar2 = new com.netease.nimlib.push.packet.b.c();
        cVar2.a(2, this.d);
        String str = this.e;
        if (str != null) {
            cVar2.a(4, str);
        }
        cVar2.a(5, this.f ? 1 : 0);
        cVar2.a(6, this.g ? 1 : 0);
        if (this.f) {
            String str2 = this.h;
            if (str2 != null) {
                cVar2.a(7, str2);
            }
            String str3 = this.i;
            if (str3 != null) {
                cVar2.a(8, str3);
            }
            Map<String, Object> map = this.j;
            if (map != null) {
                cVar2.a(9, com.netease.nimlib.session.j.a(map));
            }
        }
        bVar.a(cVar2);
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return com.netease.nimlib.v2.l.a.d(m());
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 4;
    }

    public String d() {
        com.netease.nimlib.v2.i.a.a aVar = this.f14539b;
        if (aVar != null) {
            return aVar.getMessageClientId();
        }
        com.netease.nimlib.v2.i.b.j jVar = this.f14540c;
        return jVar != null ? jVar.getMessageClientId() : "";
    }

    public long e() {
        return this.d;
    }

    public String f() {
        return this.e;
    }

    public m(com.netease.nimlib.v2.i.a.a aVar, long j, String str, boolean z, boolean z2, String str2, String str3, Map<String, Object> map, String str4) {
        this(aVar, null, j, str, z, z2, str2, str3, map, str4);
    }

    public m(long j, String str, String str2, com.netease.nimlib.v2.i.b.j jVar) {
        this(null, jVar, j, str, false, false, null, null, null, str2);
    }
}
