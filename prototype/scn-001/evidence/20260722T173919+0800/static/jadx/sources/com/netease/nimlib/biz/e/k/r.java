package com.netease.nimlib.biz.e.k;

import com.facebook.stetho.dumpapp.Framer;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {23, Framer.ENTER_FRAME_PREFIX}, b = {AgooConstants.ACK_FLAG_NULL})
public class r extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f14690c;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        this.f14690c = fVar.h();
        return null;
    }

    public long a() {
        return this.f14690c;
    }
}
