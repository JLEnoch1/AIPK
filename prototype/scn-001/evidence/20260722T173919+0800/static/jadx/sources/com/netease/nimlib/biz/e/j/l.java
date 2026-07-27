package com.netease.nimlib.biz.e.j;

import com.umeng.analytics.pro.dv;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {dv.b.g, 30}, b = {"19"})
public class l extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ArrayList<com.netease.nimlib.push.packet.b.c> f14659c;
    private com.netease.nimlib.push.packet.b.c d;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        fVar.a(cVar);
        this.d = cVar;
        int iG = fVar.g();
        this.f14659c = new ArrayList<>(iG);
        for (int i = 0; i < iG; i++) {
            com.netease.nimlib.push.packet.b.c cVar2 = new com.netease.nimlib.push.packet.b.c();
            fVar.a(cVar2);
            this.f14659c.add(cVar2);
        }
        return null;
    }

    public ArrayList<com.netease.nimlib.push.packet.b.c> b() {
        return this.f14659c;
    }

    public com.netease.nimlib.push.packet.b.c a() {
        return this.d;
    }
}
