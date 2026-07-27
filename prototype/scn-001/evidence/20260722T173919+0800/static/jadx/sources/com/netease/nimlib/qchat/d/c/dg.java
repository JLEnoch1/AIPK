package com.netease.nimlib.qchat.d.c;

import com.netease.nimlib.qchat.model.QChatMsgUpdateInfoImpl;
import com.netease.nimlib.qchat.model.QChatSystemNotificationImpl;
import com.netease.nimlib.sdk.qchat.model.QChatMsgUpdateInfo;
import com.netease.nimlib.sdk.qchat.model.QChatSystemNotification;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {24}, b = {AgooConstants.REPORT_DUPLICATE_FAIL})
public class dg extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private QChatMsgUpdateInfo f16446c;
    private QChatSystemNotification d;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        com.netease.nimlib.push.packet.b.c cVarA = com.netease.nimlib.push.packet.c.d.a(fVar);
        com.netease.nimlib.push.packet.b.c cVarA2 = com.netease.nimlib.push.packet.c.d.a(fVar);
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ != null) {
            com.netease.nimlib.log.b.J("************ QChatSystemNotificationUpdateNotify begin ****************");
            com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
            com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "updateInfoProperty", cVarA);
            com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "notificationProperty", cVarA2);
            com.netease.nimlib.log.b.J("************ QChatSystemNotificationUpdateNotify end ****************");
        }
        this.f16446c = QChatMsgUpdateInfoImpl.fromProperty(cVarA);
        this.d = QChatSystemNotificationImpl.fromProperty(cVarA2);
        return null;
    }

    public QChatSystemNotification b() {
        return this.d;
    }

    public QChatMsgUpdateInfo a() {
        return this.f16446c;
    }
}
