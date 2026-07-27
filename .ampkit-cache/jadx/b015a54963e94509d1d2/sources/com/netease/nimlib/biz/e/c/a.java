package com.netease.nimlib.biz.e.c;

import com.netease.nimlib.biz.e.b;
import com.netease.nimlib.push.packet.b.c;
import com.netease.nimlib.push.packet.c.f;
import com.umeng.analytics.pro.dv;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@b(a = {dv.b.g, 30}, b = {"29"})
public class a extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    List<com.netease.nimlib.g.a.a> f14617c;

    @Override // com.netease.nimlib.biz.e.a
    public f a(f fVar) throws Exception {
        int iG = fVar.g();
        this.f14617c = new ArrayList(iG);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < iG; i++) {
            c cVar = new c();
            fVar.a(cVar);
            arrayList.add(cVar);
            this.f14617c.add(com.netease.nimlib.g.a.a.a(cVar));
        }
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ AckSessionBatchRoutePassThroughResponse begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "propertyList", arrayList);
        com.netease.nimlib.log.b.J("************ AckSessionBatchRoutePassThroughResponse end ****************");
        return null;
    }

    public List<com.netease.nimlib.g.a.a> a() {
        return this.f14617c;
    }
}
