package com.netease.nimlib.qchat.d.c;

import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {24}, b = {AgooConstants.ACK_REMOVE_PACKAGE})
public class cw extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.netease.nimlib.push.packet.b.c f16435c;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        this.f16435c = com.netease.nimlib.push.packet.c.d.a(fVar);
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ != null) {
            com.netease.nimlib.log.b.J("************ QChatSendMessageResponse begin ****************");
            com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
            com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "property", this.f16435c);
            com.netease.nimlib.log.b.J("************ QChatSendMessageResponse end ****************");
        }
        com.netease.nimlib.qchat.cache.c.a().b(this.f16435c);
        return null;
    }

    public com.netease.nimlib.push.packet.b.c a() {
        return this.f16435c;
    }
}
