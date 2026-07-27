package com.netease.nimlib.biz.e.j;

import com.umeng.analytics.pro.dv;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {dv.b.g, 30}, b = {AgooConstants.ACK_PACK_NULL})
public class p extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f14663c;
    private String d;
    private long e;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        com.netease.nimlib.push.packet.b.c cVarA = com.netease.nimlib.push.packet.c.d.a(fVar);
        this.f14663c = cVarA.c(2);
        this.d = cVarA.c(11);
        this.e = cVarA.e(7);
        return null;
    }

    public String b() {
        return this.d;
    }

    public long c() {
        return this.e;
    }

    public String a() {
        return this.f14663c;
    }
}
