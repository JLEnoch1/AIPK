package com.netease.nimlib.biz.e.k;

import com.facebook.stetho.dumpapp.Framer;
import com.netease.nimlib.session.z;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {23, Framer.ENTER_FRAME_PREFIX}, b = {"113"})
public class q extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f14689c;
    private z d;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        this.f14689c = fVar.h();
        this.d = new z(com.netease.nimlib.push.packet.c.d.a(fVar));
        return null;
    }

    public z b() {
        return this.d;
    }

    public long a() {
        return this.f14689c;
    }
}
