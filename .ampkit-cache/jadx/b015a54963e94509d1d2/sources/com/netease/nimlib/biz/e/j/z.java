package com.netease.nimlib.biz.e.j;

import com.umeng.analytics.pro.dv;
import java.util.ArrayList;
import java.util.List;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {dv.b.g, 30}, b = {AgooConstants.ACK_PACK_ERROR})
public class z extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<com.netease.nimlib.push.packet.b.c> f14672c;
    private long d;
    private byte e;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        int iG = fVar.g();
        this.f14672c = new ArrayList(iG);
        for (int i = 0; i < iG; i++) {
            this.f14672c.add(com.netease.nimlib.push.packet.c.d.a(fVar));
        }
        this.d = fVar.h();
        this.e = fVar.c();
        return null;
    }

    public List<com.netease.nimlib.push.packet.b.c> b() {
        return this.f14672c;
    }

    public byte c() {
        return this.e;
    }

    public long a() {
        return this.d;
    }
}
