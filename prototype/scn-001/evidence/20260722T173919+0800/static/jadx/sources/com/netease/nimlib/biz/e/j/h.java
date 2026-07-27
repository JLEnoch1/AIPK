package com.netease.nimlib.biz.e.j;

import com.umeng.analytics.pro.dv;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {dv.b.g, 30}, b = {AgooConstants.REPORT_DUPLICATE_FAIL})
public class h extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f14657c;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        this.f14657c = fVar.h();
        return null;
    }

    public long a() {
        return this.f14657c;
    }
}
