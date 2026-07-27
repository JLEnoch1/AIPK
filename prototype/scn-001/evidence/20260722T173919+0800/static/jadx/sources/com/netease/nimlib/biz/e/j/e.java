package com.netease.nimlib.biz.e.j;

import com.umeng.analytics.pro.dv;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {dv.b.g, 30}, b = {"124"})
public class e extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<com.netease.nimlib.push.packet.b.c> f14655c;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        int iG = fVar.g();
        this.f14655c = new ArrayList(iG);
        for (int i = 0; i < iG; i++) {
            com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
            fVar.a(cVar);
            this.f14655c.add(cVar);
        }
        return null;
    }

    public List<com.netease.nimlib.push.packet.b.c> a() {
        return this.f14655c;
    }
}
