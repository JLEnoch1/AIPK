package com.netease.nimlib.qchat.d.b;

import android.text.TextUtils;
import com.netease.nimlib.qchat.model.QChatSystemNotificationImpl;
import com.netease.nimlib.sdk.qchat.enums.QChatSystemMessageToType;
import com.netease.nimlib.sdk.qchat.enums.QChatSystemNotificationType;
import com.netease.nimlib.sdk.qchat.param.QChatSendSystemNotificationParam;
import com.umeng.analytics.pro.ei;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes4.dex */
public class co extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.netease.nimlib.push.packet.b.c f16318b;

    public co(com.netease.nimlib.push.packet.b.c cVar) {
        this.f16318b = cVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f16318b);
        com.netease.nimlib.log.b.J("************ QChatSendSystemNotificationRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "property", this.f16318b);
        com.netease.nimlib.log.b.J("************ QChatSendSystemNotificationRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 24;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return ei.k;
    }

    public co(QChatSendSystemNotificationParam qChatSendSystemNotificationParam) {
        this.f16318b = a(qChatSendSystemNotificationParam);
    }

    public co(QChatSystemNotificationImpl qChatSystemNotificationImpl) {
        this.f16318b = a(qChatSystemNotificationImpl);
    }

    public static com.netease.nimlib.push.packet.b.c a(QChatSendSystemNotificationParam qChatSendSystemNotificationParam) {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        if (qChatSendSystemNotificationParam == null) {
            return cVar;
        }
        cVar.a(1, qChatSendSystemNotificationParam.getToType().intValue());
        cVar.a(2, qChatSendSystemNotificationParam.getServerId().longValue());
        if (qChatSendSystemNotificationParam.getChannelId() != null) {
            cVar.a(3, qChatSendSystemNotificationParam.getChannelId().longValue());
        }
        List<String> toAccids = qChatSendSystemNotificationParam.getToAccids();
        if (toAccids != null && toAccids.size() > 0) {
            cVar.a(4, new JSONArray((Collection) toAccids).toString());
        }
        cVar.a(11, qChatSendSystemNotificationParam.getType().getValue());
        cVar.a(12, qChatSendSystemNotificationParam.getUuid());
        String body = qChatSendSystemNotificationParam.getBody();
        if (!TextUtils.isEmpty(body)) {
            cVar.a(14, body);
        }
        String attach = qChatSendSystemNotificationParam.getAttach();
        if (!TextUtils.isEmpty(attach)) {
            cVar.a(15, attach);
        }
        if (qChatSendSystemNotificationParam.getExtension() != null) {
            cVar.a(16, com.netease.nimlib.session.j.a(qChatSendSystemNotificationParam.getExtension()));
        }
        Integer status = qChatSendSystemNotificationParam.getStatus();
        if (status != null) {
            cVar.a(18, status.intValue());
        }
        String strA = com.netease.nimlib.session.j.a(qChatSendSystemNotificationParam.getPushPayload());
        if (!TextUtils.isEmpty(strA)) {
            cVar.a(19, strA);
        }
        String pushContent = qChatSendSystemNotificationParam.getPushContent();
        if (!TextUtils.isEmpty(pushContent)) {
            cVar.a(20, pushContent);
        }
        if (toAccids != null && toAccids.size() > 0) {
            cVar.a(100, qChatSendSystemNotificationParam.isPersistEnable() ? 1 : 0);
        }
        cVar.a(101, qChatSendSystemNotificationParam.isPushEnable() ? 1 : 0);
        cVar.a(102, qChatSendSystemNotificationParam.isNeedBadge() ? 1 : 0);
        cVar.a(103, qChatSendSystemNotificationParam.isNeedPushNick() ? 1 : 0);
        cVar.a(104, qChatSendSystemNotificationParam.isRouteEnable() ? 1 : 0);
        if (!TextUtils.isEmpty(qChatSendSystemNotificationParam.getEnv())) {
            cVar.a(21, qChatSendSystemNotificationParam.getEnv());
        }
        return cVar;
    }

    public static com.netease.nimlib.push.packet.b.c a(QChatSystemNotificationImpl qChatSystemNotificationImpl) {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        if (qChatSystemNotificationImpl == null) {
            return cVar;
        }
        QChatSystemMessageToType toType = qChatSystemNotificationImpl.getToType();
        if (toType != null) {
            cVar.a(1, toType.getValue());
        }
        cVar.a(2, qChatSystemNotificationImpl.getServerId());
        cVar.a(3, qChatSystemNotificationImpl.getChannelId());
        List<String> toAccids = qChatSystemNotificationImpl.getToAccids();
        if (toAccids != null && toAccids.size() > 0) {
            cVar.a(4, new JSONArray((Collection) toAccids).toString());
        }
        QChatSystemNotificationType type = qChatSystemNotificationImpl.getType();
        if (type != null) {
            cVar.a(11, type.getValue());
        }
        cVar.a(12, qChatSystemNotificationImpl.getMsgIdClient());
        String body = qChatSystemNotificationImpl.getBody();
        if (!TextUtils.isEmpty(body)) {
            cVar.a(14, body);
        }
        String attach = qChatSystemNotificationImpl.getAttach();
        if (!TextUtils.isEmpty(attach)) {
            cVar.a(15, attach);
        }
        if (qChatSystemNotificationImpl.getExtension() != null) {
            cVar.a(16, qChatSystemNotificationImpl.getExtension());
        }
        cVar.a(17, qChatSystemNotificationImpl.isResend() ? 1 : 0);
        cVar.a(18, qChatSystemNotificationImpl.getStatus());
        String pushPayload = qChatSystemNotificationImpl.getPushPayload();
        if (!TextUtils.isEmpty(pushPayload)) {
            cVar.a(19, pushPayload);
        }
        String pushContent = qChatSystemNotificationImpl.getPushContent();
        if (!TextUtils.isEmpty(pushContent)) {
            cVar.a(20, pushContent);
        }
        if (toAccids != null && toAccids.size() > 0) {
            cVar.a(100, qChatSystemNotificationImpl.isPersistEnable() ? 1 : 0);
        }
        cVar.a(101, qChatSystemNotificationImpl.isPushEnable() ? 1 : 0);
        cVar.a(102, qChatSystemNotificationImpl.isNeedBadge() ? 1 : 0);
        cVar.a(103, qChatSystemNotificationImpl.isNeedPushNick() ? 1 : 0);
        cVar.a(104, qChatSystemNotificationImpl.isRouteEnable() ? 1 : 0);
        if (!TextUtils.isEmpty(qChatSystemNotificationImpl.getEnv())) {
            cVar.a(21, qChatSystemNotificationImpl.getEnv());
        }
        return cVar;
    }
}
