package com.netease.nimlib.biz.e.d;

import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {6}, b = {AgooConstants.REPORT_NOT_ENCRYPT})
public class f extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f14623c;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        this.f14623c = com.netease.nimlib.push.packet.c.d.a(fVar).c(0);
        return null;
    }

    public String a() {
        return this.f14623c;
    }
}
