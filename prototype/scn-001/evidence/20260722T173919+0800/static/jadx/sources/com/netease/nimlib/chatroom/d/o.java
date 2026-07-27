package com.netease.nimlib.chatroom.d;

import com.umeng.analytics.pro.ei;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {36, ei.k}, b = {"36"})
public class o extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<com.netease.nimlib.push.packet.b.c> f14969c;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        int iG = fVar.g();
        this.f14969c = new ArrayList(iG);
        for (int i = 0; i < iG; i++) {
            this.f14969c.add(com.netease.nimlib.push.packet.c.d.a(fVar));
        }
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ GetMessagesByTagsResponse begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.p(), aVarJ.j(), aVarJ.k(), "propertyList", this.f14969c);
        com.netease.nimlib.log.b.J("************ GetMessagesByTagsResponse end ****************");
        return null;
    }

    public List<com.netease.nimlib.push.packet.b.c> a() {
        return this.f14969c;
    }
}
