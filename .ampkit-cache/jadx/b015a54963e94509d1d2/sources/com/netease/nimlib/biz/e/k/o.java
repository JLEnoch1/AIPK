package com.netease.nimlib.biz.e.k;

import com.facebook.stetho.dumpapp.Framer;
import com.qq.e.comm.managers.setting.GlobalSetting;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {23, Framer.ENTER_FRAME_PREFIX}, b = {GlobalSetting.NATIVE_UNIFIED_AD, "104"})
public class o extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.netease.nimlib.push.packet.b.c f14687c;
    private com.netease.nimlib.push.packet.b.c d;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        this.f14687c = com.netease.nimlib.push.packet.c.d.a(fVar);
        this.d = com.netease.nimlib.push.packet.c.d.a(fVar);
        return null;
    }

    public com.netease.nimlib.push.packet.b.c b() {
        return this.d;
    }

    public com.netease.nimlib.push.packet.b.c a() {
        return this.f14687c;
    }
}
