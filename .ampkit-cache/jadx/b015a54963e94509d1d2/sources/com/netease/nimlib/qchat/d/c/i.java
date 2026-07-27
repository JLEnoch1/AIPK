package com.netease.nimlib.qchat.d.c;

import java.util.List;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {25}, b = {AgooConstants.ACK_FLAG_NULL})
public class i extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<com.netease.nimlib.push.packet.b.c> f16465c = null;
    private List<com.netease.nimlib.push.packet.b.c> d = null;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        this.f16465c = com.netease.nimlib.push.packet.c.d.c(fVar);
        this.d = com.netease.nimlib.push.packet.c.d.c(fVar);
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ QChatAutoSubscribeNotify begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
        com.netease.nimlib.log.b.J("************ QChatAutoSubscribeNotify end ****************");
        return null;
    }

    public List<com.netease.nimlib.push.packet.b.c> b() {
        return this.d;
    }

    public List<com.netease.nimlib.push.packet.b.c> a() {
        return this.f16465c;
    }
}
