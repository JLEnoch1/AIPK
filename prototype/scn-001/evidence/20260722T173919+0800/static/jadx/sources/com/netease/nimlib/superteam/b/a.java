package com.netease.nimlib.superteam.b;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {21, 32}, b = {"32"})
public class a extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    List<com.netease.nimlib.push.packet.b.c> f16759c;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        int iG = fVar.g();
        this.f16759c = new ArrayList(iG);
        for (int i = 0; i < iG; i++) {
            com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
            fVar.a(cVar);
            this.f16759c.add(cVar);
        }
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ AckSuperTeamBatchResponse begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "sessionAckList", this.f16759c);
        com.netease.nimlib.log.b.J("************ AckSuperTeamBatchResponse end ****************");
        return null;
    }

    @Override // com.netease.nimlib.biz.e.a
    protected boolean m() {
        return q() == 32 && r() == 700;
    }

    public List<com.netease.nimlib.push.packet.b.c> a() {
        return this.f16759c;
    }
}
