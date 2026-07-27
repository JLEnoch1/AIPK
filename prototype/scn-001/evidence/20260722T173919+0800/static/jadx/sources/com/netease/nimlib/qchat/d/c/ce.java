package com.netease.nimlib.qchat.d.c;

import com.netease.nimlib.qchat.model.QChatMessageImpl;
import com.netease.nimlib.qchat.model.QChatMsgUpdateInfoImpl;
import com.netease.nimlib.sdk.qchat.model.QChatMsgUpdateInfo;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {24}, b = {"26"})
public class ce extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private QChatMsgUpdateInfo f16427c;
    private QChatMessageImpl d;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        com.netease.nimlib.push.packet.b.c cVarA = com.netease.nimlib.push.packet.c.d.a(fVar);
        com.netease.nimlib.push.packet.b.c cVarA2 = com.netease.nimlib.push.packet.c.d.a(fVar);
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ != null) {
            com.netease.nimlib.log.b.J("************ QChatMessageUpdateNotify begin ****************");
            com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
            com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "updateInfoProperty", cVarA);
            com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "msgProperty", cVarA2);
            com.netease.nimlib.log.b.J("************ QChatMessageUpdateNotify end ****************");
        }
        this.f16427c = QChatMsgUpdateInfoImpl.fromProperty(cVarA);
        QChatMessageImpl qChatMessageImplFromProperty = QChatMessageImpl.fromProperty(cVarA2);
        this.d = qChatMessageImplFromProperty;
        QChatMsgUpdateInfo qChatMsgUpdateInfo = this.f16427c;
        if (qChatMsgUpdateInfo != null) {
            qChatMessageImplFromProperty.setPushContent(qChatMsgUpdateInfo.getPushContent());
        }
        com.netease.nimlib.qchat.cache.c.a().a(cVarA2);
        return null;
    }

    public QChatMsgUpdateInfo b() {
        return this.f16427c;
    }

    public QChatMessageImpl a() {
        return this.d;
    }
}
