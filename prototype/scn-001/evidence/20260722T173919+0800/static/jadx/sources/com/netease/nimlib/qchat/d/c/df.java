package com.netease.nimlib.qchat.d.c;

import com.netease.nimlib.qchat.model.QChatSystemNotificationImpl;
import com.netease.nimlib.qchat.model.systemnotification.QChatSystemNotificationAttachmentImpl;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {24}, b = {AgooConstants.REPORT_NOT_ENCRYPT})
public class df extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<QChatSystemNotificationImpl> f16445c = new ArrayList();

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ != null) {
            com.netease.nimlib.log.b.J("************ QChatSyncUnreadSystemNotificationNotify begin ****************");
            com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
        }
        StringBuilder sb = new StringBuilder("property = [");
        int iG = fVar.g();
        for (int i = 0; i < iG; i++) {
            com.netease.nimlib.push.packet.b.c cVarA = com.netease.nimlib.push.packet.c.d.a(fVar);
            sb.append(cVarA.toString());
            if (i < iG - 1) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            QChatSystemNotificationImpl qChatSystemNotificationImplFromProperty = QChatSystemNotificationImpl.fromProperty(cVarA);
            QChatSystemNotificationAttachmentImpl.parseQChatSystemNotificationAttachment(qChatSystemNotificationImplFromProperty);
            this.f16445c.add(qChatSystemNotificationImplFromProperty);
        }
        sb.append("]");
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), sb.toString());
        com.netease.nimlib.log.b.J("************ QChatSyncUnreadSystemNotificationNotify end ****************");
        return null;
    }

    public List<QChatSystemNotificationImpl> a() {
        return this.f16445c;
    }
}
