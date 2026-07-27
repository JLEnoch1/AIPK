package com.netease.nimlib.biz.e.b;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {12, 35}, b = {"4"})
public class b extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<com.netease.nimlib.push.packet.b.c> f14612c;
    private long d;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        int iG = fVar.g();
        this.f14612c = new ArrayList(iG);
        for (int i = 0; i < iG; i++) {
            this.f14612c.add(com.netease.nimlib.push.packet.c.d.a(fVar));
        }
        this.d = fVar.h();
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ GetFriendsResponse begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.p(), aVarJ.j(), aVarJ.k(), "properties", this.f14612c);
        com.netease.nimlib.log.b.a(aVarJ.p(), aVarJ.j(), aVarJ.k(), "timetag = " + this.d);
        com.netease.nimlib.log.b.J("************ GetFriendsResponse end ****************");
        return null;
    }

    public long b() {
        return this.d;
    }

    public List<com.netease.nimlib.push.packet.b.c> a() {
        return this.f14612c;
    }
}
