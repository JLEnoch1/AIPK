package com.netease.nimlib.biz.e.j;

import java.util.ArrayList;
import java.util.List;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {4}, b = {AgooConstants.ACK_PACK_NULL})
public class y extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<com.netease.nimlib.session.f> f14671c;
    private long d;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        int iG = fVar.g();
        this.f14671c = new ArrayList(iG);
        for (int i = 0; i < iG; i++) {
            com.netease.nimlib.push.packet.b.c cVarA = com.netease.nimlib.push.packet.c.d.a(fVar);
            this.f14671c.add(new com.netease.nimlib.session.f(cVarA.c(2), 0L, cVarA.e(7)));
        }
        this.d = fVar.h();
        return null;
    }

    public long b() {
        return this.d;
    }

    public List<com.netease.nimlib.session.f> a() {
        return this.f14671c;
    }
}
