package com.netease.nimlib.biz.e.j;

import com.umeng.analytics.pro.dv;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {dv.b.g, 30}, b = {"25"})
public class a extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    List<com.netease.nimlib.push.packet.b.c> f14648c;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        int iG = fVar.g();
        this.f14648c = new ArrayList(iG);
        for (int i = 0; i < iG; i++) {
            com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
            fVar.a(cVar);
            this.f14648c.add(cVar);
        }
        return null;
    }

    @Override // com.netease.nimlib.biz.e.a
    protected boolean m() {
        return q() == 25 && r() == 700;
    }

    public List<com.netease.nimlib.push.packet.b.c> a() {
        return this.f14648c;
    }
}
