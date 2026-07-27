package com.netease.nimlib.qchat.d.c;

import com.netease.nimlib.qchat.model.QChatSystemNotificationImpl;
import com.netease.nimlib.qchat.model.systemnotification.QChatSystemNotificationAttachmentImpl;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {24}, b = {AgooConstants.ACK_PACK_NOBIND})
public class ch extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private QChatSystemNotificationImpl f16430c;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        com.netease.nimlib.push.packet.b.c cVarA = com.netease.nimlib.push.packet.c.d.a(fVar);
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ != null) {
            com.netease.nimlib.log.b.J("************ QChatNewSystemNotificationNotify begin ****************");
            com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
            com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "property", cVarA);
            com.netease.nimlib.log.b.J("************ QChatNewSystemNotificationNotify end ****************");
        }
        QChatSystemNotificationImpl qChatSystemNotificationImplFromProperty = QChatSystemNotificationImpl.fromProperty(cVarA);
        this.f16430c = qChatSystemNotificationImplFromProperty;
        QChatSystemNotificationAttachmentImpl.parseQChatSystemNotificationAttachment(qChatSystemNotificationImplFromProperty);
        return null;
    }

    public QChatSystemNotificationImpl a() {
        return this.f16430c;
    }
}
