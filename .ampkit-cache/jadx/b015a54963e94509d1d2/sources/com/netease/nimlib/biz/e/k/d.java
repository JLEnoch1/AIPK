package com.netease.nimlib.biz.e.k;

import com.facebook.stetho.dumpapp.Framer;
import com.netease.nimlib.session.z;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {23, Framer.ENTER_FRAME_PREFIX}, b = {AgooConstants.ACK_PACK_NULL, "112", AgooConstants.ACK_PACK_NOBIND, "114"})
public class d extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private z f14676c;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        this.f14676c = new z(com.netease.nimlib.push.packet.c.d.a(fVar));
        return null;
    }

    public z a() {
        return this.f14676c;
    }
}
