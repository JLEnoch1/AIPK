package com.netease.nimlib.biz.e.j;

import com.umeng.analytics.pro.dv;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {dv.b.g, 30}, b = {AgooConstants.ACK_BODY_NULL})
public class w extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f14669c;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        this.f14669c = com.netease.nimlib.push.packet.c.d.a(fVar).e(7);
        return null;
    }

    public long a() {
        return this.f14669c;
    }
}
