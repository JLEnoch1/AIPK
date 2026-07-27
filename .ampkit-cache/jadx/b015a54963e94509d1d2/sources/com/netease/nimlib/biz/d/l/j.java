package com.netease.nimlib.biz.d.l;

import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class j extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<Long> f14559b;

    public j(List<Long> list) {
        this.f14559b = list;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        com.netease.nimlib.push.packet.c.d.a(bVar, (Collection<?>) this.f14559b);
        com.netease.nimlib.log.b.J("************GetTeamInfoListRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "tidList", this.f14559b);
        com.netease.nimlib.log.b.J("************ GetTeamInfoListRequest end ******************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return com.netease.nimlib.v2.l.a.b(m());
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 34;
    }
}
