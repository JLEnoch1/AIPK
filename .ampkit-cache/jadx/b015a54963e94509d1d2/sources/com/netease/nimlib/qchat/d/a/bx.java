package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.qchat.model.QChatSystemNotificationImpl;
import com.netease.nimlib.sdk.qchat.enums.QChatSystemNotificationType;
import com.netease.nimlib.sdk.qchat.model.systemnotification.QChatAddServerRoleMembersAttachment;
import com.netease.nimlib.sdk.qchat.model.systemnotification.QChatDeleteServerRoleMembersAttachment;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class bx extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar instanceof com.netease.nimlib.qchat.d.c.ch) {
            com.netease.nimlib.qchat.d.c.ch chVar = (com.netease.nimlib.qchat.d.c.ch) aVar;
            QChatSystemNotificationImpl qChatSystemNotificationImplA = chVar.a();
            if (qChatSystemNotificationImplA.getRawType() == 101) {
                com.netease.nimlib.qchat.k.a(com.netease.nimlib.qchat.model.ad.a(qChatSystemNotificationImplA));
                return;
            }
            if (chVar.a().getType() == QChatSystemNotificationType.SERVER_ROLE_MEMBER_ADD) {
                com.netease.nimlib.qchat.d.a().a((QChatAddServerRoleMembersAttachment) chVar.a().getAttachment(), chVar.a().getTime());
            } else if (chVar.a().getType() == QChatSystemNotificationType.SERVER_ROLE_MEMBER_DELETE) {
                com.netease.nimlib.qchat.d.a().a((QChatDeleteServerRoleMembersAttachment) chVar.a().getAttachment(), chVar.a().getTime());
            }
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(qChatSystemNotificationImplA);
            com.netease.nimlib.qchat.k.b(arrayList);
        }
    }
}
