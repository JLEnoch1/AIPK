package com.netease.nimlib.v2.m;

import com.netease.nimlib.i.l;
import com.netease.nimlib.sdk.v2.V2NIMErrorCode;
import com.netease.nimlib.sdk.v2.V2NIMFailureCallback;
import com.netease.nimlib.sdk.v2.V2NIMSuccessCallback;
import com.netease.nimlib.sdk.v2.conversation.enums.V2NIMConversationType;
import com.netease.nimlib.sdk.v2.notification.V2NIMNotificationListener;
import com.netease.nimlib.sdk.v2.notification.V2NIMNotificationService;
import com.netease.nimlib.sdk.v2.notification.params.V2NIMSendCustomNotificationParams;
import com.netease.nimlib.sdk.v2.utils.V2NIMConversationIdUtil;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class f extends j implements V2NIMNotificationService {
    @Override // com.netease.nimlib.sdk.v2.notification.V2NIMNotificationService
    public void addNotificationListener(V2NIMNotificationListener v2NIMNotificationListener) {
    }

    @Override // com.netease.nimlib.sdk.v2.notification.V2NIMNotificationService
    public void removeNotificationListener(V2NIMNotificationListener v2NIMNotificationListener) {
    }

    @Override // com.netease.nimlib.sdk.v2.notification.V2NIMNotificationService
    public void sendCustomNotification(String str, String str2, V2NIMSendCustomNotificationParams v2NIMSendCustomNotificationParams, V2NIMSuccessCallback<Void> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (b("sendCustomNotification")) {
            final l lVarB = b();
            if (v2NIMSendCustomNotificationParams == null) {
                lVarB.a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), "params is null").o();
                return;
            }
            if (a.a(lVarB, str)) {
                String strConversationTargetId = V2NIMConversationIdUtil.conversationTargetId(str);
                V2NIMConversationType v2NIMConversationTypeConversationType = V2NIMConversationIdUtil.conversationType(str);
                com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
                cVar.a(2, strConversationTargetId);
                int i = v2NIMConversationTypeConversationType == V2NIMConversationType.V2NIM_CONVERSATION_TYPE_P2P ? 100 : v2NIMConversationTypeConversationType == V2NIMConversationType.V2NIM_CONVERSATION_TYPE_TEAM ? 101 : v2NIMConversationTypeConversationType == V2NIMConversationType.V2NIM_CONVERSATION_TYPE_SUPER_TEAM ? 103 : 0;
                if (i != V2NIMConversationType.V2NIM_CONVERSATION_TYPE_UNKNOWN.getValue()) {
                    cVar.a(1, i);
                }
                cVar.a(5, str2);
                if (v2NIMSendCustomNotificationParams.getAntispamConfig() != null) {
                    cVar.a(12, v2NIMSendCustomNotificationParams.getAntispamConfig().isAntispamEnabled() ? 1 : 0);
                    cVar.a(13, v2NIMSendCustomNotificationParams.getAntispamConfig().getAntispamCustomNotification());
                }
                if (v2NIMSendCustomNotificationParams.getNotificationConfig() != null) {
                    cVar.a(7, v2NIMSendCustomNotificationParams.getNotificationConfig().isOfflineEnabled() ? 1 : 0);
                    cVar.a(109, v2NIMSendCustomNotificationParams.getNotificationConfig().isUnreadEnabled() ? 1 : 0);
                } else {
                    cVar.a(7, 1);
                }
                if (v2NIMSendCustomNotificationParams.getPushConfig() != null) {
                    cVar.a(107, v2NIMSendCustomNotificationParams.getPushConfig().isPushEnabled() ? 1 : 0);
                    cVar.a(110, v2NIMSendCustomNotificationParams.getPushConfig().isPushNickEnabled() ? 1 : 0);
                    cVar.a(8, v2NIMSendCustomNotificationParams.getPushConfig().getPushContent());
                    cVar.a(9, v2NIMSendCustomNotificationParams.getPushConfig().getPushPayload());
                    List<String> forcePushAccountIds = v2NIMSendCustomNotificationParams.getPushConfig().getForcePushAccountIds();
                    cVar.a(18, forcePushAccountIds == null ? "#%@all@%#" : com.netease.nimlib.session.j.e(forcePushAccountIds));
                    cVar.a(19, v2NIMSendCustomNotificationParams.getPushConfig().getForcePushContent());
                    cVar.a(20, v2NIMSendCustomNotificationParams.getPushConfig().isForcePush() ? 1 : 0);
                } else {
                    cVar.a(110, 1);
                }
                if (v2NIMSendCustomNotificationParams.getRouteConfig() != null) {
                    cVar.a(105, v2NIMSendCustomNotificationParams.getRouteConfig().isRouteEnabled() ? 1 : 0);
                    cVar.a(21, v2NIMSendCustomNotificationParams.getRouteConfig().getRouteEnvironment());
                }
                com.netease.nimlib.biz.d.j.d dVar = new com.netease.nimlib.biz.d.j.d(i);
                dVar.b(true);
                dVar.a(cVar);
                com.netease.nimlib.biz.i.a().a(new com.netease.nimlib.biz.g.c(dVar, com.netease.nimlib.biz.g.a.f14839a) { // from class: com.netease.nimlib.v2.m.f.1
                    @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
                    public void a(com.netease.nimlib.biz.e.a aVar) {
                        lVarB.a(aVar.r()).o();
                    }
                });
            }
        }
    }
}
