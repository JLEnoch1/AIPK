package com.netease.nimlib.biz.e.f;

import java.util.Map;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {4}, b = {AgooConstants.ACK_PACK_NOBIND})
public class g extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<String, Long> f14639c;
    private Map<String, Long> d;
    private long e;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        com.netease.nimlib.push.packet.b.d dVar = new com.netease.nimlib.push.packet.b.d();
        fVar.a(dVar);
        this.f14639c = dVar.f16153a;
        com.netease.nimlib.push.packet.b.a aVar = new com.netease.nimlib.push.packet.b.a();
        fVar.a(aVar);
        this.d = aVar.a();
        this.e = fVar.h();
        return null;
    }

    public Map<String, Long> b() {
        return this.d;
    }

    public long c() {
        return this.e;
    }

    public Map<String, Long> a() {
        return this.f14639c;
    }
}
