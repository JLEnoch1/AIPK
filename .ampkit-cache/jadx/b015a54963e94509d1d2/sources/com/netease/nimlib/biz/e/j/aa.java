package com.netease.nimlib.biz.e.j;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {4}, b = {"25"})
public class aa extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    com.netease.nimlib.push.packet.b.c f14649c;
    private List<com.netease.nimlib.push.packet.b.c> d;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        this.f14649c = com.netease.nimlib.push.packet.c.d.a(fVar);
        int iG = fVar.g();
        this.d = new ArrayList(iG);
        for (int i = 0; i < iG; i++) {
            com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
            fVar.a(cVar);
            this.d.add(cVar);
        }
        return null;
    }

    public List<com.netease.nimlib.push.packet.b.c> b() {
        return this.d;
    }

    public com.netease.nimlib.push.packet.b.c a() {
        return this.f14649c;
    }
}
