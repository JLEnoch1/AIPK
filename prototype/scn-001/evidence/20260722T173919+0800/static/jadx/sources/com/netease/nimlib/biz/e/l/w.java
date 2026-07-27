package com.netease.nimlib.biz.e.l;

import com.netease.nimlib.sdk.msg.model.TeamMsgAckInfo;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {8, 31}, b = {"29"})
public class w extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<TeamMsgAckInfo> f14713c;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        int iG = fVar.g();
        this.f14713c = new ArrayList(iG);
        ArrayList arrayList = new ArrayList(iG);
        for (int i = 0; i < iG; i++) {
            com.netease.nimlib.push.packet.b.c cVarA = com.netease.nimlib.push.packet.c.d.a(fVar);
            arrayList.add(cVarA);
            this.f14713c.add(new TeamMsgAckInfo(String.valueOf(cVarA.e(0)), cVarA.c(102), cVarA.c(1), cVarA.d(100), cVarA.d(101), cVarA.c(103)));
        }
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ TeamMsgAckCountResponse begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "propertyList", arrayList);
        com.netease.nimlib.log.b.J("************ TeamMsgAckCountResponse end ****************");
        return null;
    }

    public List<TeamMsgAckInfo> a() {
        return this.f14713c;
    }
}
