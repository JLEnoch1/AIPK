package com.netease.nimlib.biz.e.l;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {8, 31}, b = {"36"})
public class e extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<com.netease.nimlib.push.packet.b.c> f14699c;
    private boolean d;
    private String e;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        int iG = fVar.g();
        this.f14699c = new ArrayList(iG);
        for (int i = 0; i < iG; i++) {
            this.f14699c.add(com.netease.nimlib.push.packet.c.d.a(fVar));
        }
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        fVar.a(cVar);
        this.d = cVar.d(1) == 1;
        this.e = cVar.c(2);
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ GetMemberListByPageResponse begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "members", this.f14699c);
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "hasMore = " + this.d);
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "nextToken = " + this.e);
        com.netease.nimlib.log.b.J("************ GetMemberListByPageResponse end ****************");
        return null;
    }

    public boolean b() {
        return this.d;
    }

    public String c() {
        return this.e;
    }

    public List<com.netease.nimlib.push.packet.b.c> a() {
        return this.f14699c;
    }
}
