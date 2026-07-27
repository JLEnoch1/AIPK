package com.netease.nimlib.biz.e.l;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {8, 31}, b = {"34"})
public class i extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<com.netease.nimlib.push.packet.b.c> f14703c;
    private List<Long> d;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        int iG = fVar.g();
        this.f14703c = new ArrayList(iG);
        for (int i = 0; i < iG; i++) {
            this.f14703c.add(com.netease.nimlib.push.packet.c.d.a(fVar));
        }
        int iG2 = fVar.g();
        this.d = new ArrayList(iG2);
        for (int i2 = 0; i2 < iG2; i2++) {
            this.d.add(Long.valueOf(fVar.h()));
        }
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ GetTeamInfoListResponse begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "teamInfoList", this.f14703c);
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "failedTeamIdList", this.d);
        com.netease.nimlib.log.b.J("************ GetTeamInfoListResponse end ****************");
        return null;
    }

    public List<Long> b() {
        return this.d;
    }

    @Override // com.netease.nimlib.biz.e.a
    protected boolean m() {
        return q() == 34 && r() == 816;
    }

    public List<com.netease.nimlib.push.packet.b.c> a() {
        return this.f14703c;
    }
}
