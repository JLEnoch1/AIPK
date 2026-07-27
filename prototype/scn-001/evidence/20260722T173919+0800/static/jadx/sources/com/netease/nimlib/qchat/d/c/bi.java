package com.netease.nimlib.qchat.d.c;

import com.netease.nimlib.sdk.qchat.model.QChatRTCChannelInfo;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {25}, b = {"3"})
public class bi extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private QChatRTCChannelInfo f16411c;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        com.netease.nimlib.push.packet.b.c cVarA = com.netease.nimlib.push.packet.c.d.a(fVar);
        this.f16411c = new QChatRTCChannelInfo(cVarA.g(1) ? Integer.valueOf(cVarA.d(1)) : null, cVarA.c(2), cVarA.c(3));
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ != null) {
            com.netease.nimlib.log.b.J("************ QChatGetRTCChannelRoomInfoResponse begin ****************");
            com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
            com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "property = " + cVarA);
            com.netease.nimlib.log.b.J("************ QChatGetRTCChannelRoomInfoResponse end ****************");
        }
        return null;
    }

    public QChatRTCChannelInfo a() {
        return this.f16411c;
    }
}
