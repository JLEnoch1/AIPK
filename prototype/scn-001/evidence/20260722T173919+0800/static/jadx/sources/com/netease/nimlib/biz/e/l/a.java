package com.netease.nimlib.biz.e.l;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {8, 31}, b = {"28"})
public class a extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Set<String> f14694c;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        int iG = fVar.g();
        this.f14694c = new HashSet(iG);
        for (int i = 0; i < iG; i++) {
            this.f14694c.add(com.netease.nimlib.push.packet.c.d.a(fVar).c(1));
        }
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ AckTeamMsgResponse begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "messages", this.f14694c);
        com.netease.nimlib.log.b.J("************ AckTeamMsgResponse end ****************");
        return null;
    }

    public Set<String> a() {
        return this.f14694c;
    }
}
