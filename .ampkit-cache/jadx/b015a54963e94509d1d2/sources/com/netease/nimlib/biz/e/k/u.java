package com.netease.nimlib.biz.e.k;

import com.facebook.stetho.dumpapp.Framer;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {23, Framer.ENTER_FRAME_PREFIX}, b = {"16"})
public class u extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f14693c;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        this.f14693c = fVar.h();
        return null;
    }

    public long a() {
        return this.f14693c;
    }
}
