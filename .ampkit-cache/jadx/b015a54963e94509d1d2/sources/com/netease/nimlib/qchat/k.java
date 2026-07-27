package com.netease.nimlib.qchat;

import com.netease.nimlib.sdk.msg.model.AttachmentProgress;
import com.netease.nimlib.sdk.qchat.QChatServiceObserver;
import com.netease.nimlib.sdk.qchat.event.QChatKickedOutEvent;
import com.netease.nimlib.sdk.qchat.event.QChatMessageDeleteEvent;
import com.netease.nimlib.sdk.qchat.event.QChatMessageRevokeEvent;
import com.netease.nimlib.sdk.qchat.event.QChatMessageUpdateEvent;
import com.netease.nimlib.sdk.qchat.event.QChatMultiSpotLoginEvent;
import com.netease.nimlib.sdk.qchat.event.QChatServerUnreadInfoChangedEvent;
import com.netease.nimlib.sdk.qchat.event.QChatStatusChangeEvent;
import com.netease.nimlib.sdk.qchat.event.QChatSystemNotificationUpdateEvent;
import com.netease.nimlib.sdk.qchat.event.QChatUnreadInfoChangedEvent;
import com.netease.nimlib.sdk.qchat.model.QChatMessage;
import com.netease.nimlib.sdk.qchat.model.QChatPushConfig;
import com.netease.nimlib.sdk.qchat.model.QChatSystemNotification;
import com.netease.nimlib.sdk.qchat.model.QChatTypingEvent;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class k {
    public static void a(QChatStatusChangeEvent qChatStatusChangeEvent) {
        com.netease.nimlib.i.b.a(QChatServiceObserver.class.getSimpleName() + "/observeStatusChange", qChatStatusChangeEvent);
    }

    public static void b(List<QChatSystemNotification> list) {
        com.netease.nimlib.i.b.a(QChatServiceObserver.class.getSimpleName() + "/observeReceiveSystemNotification", list);
    }

    public static void a(QChatMultiSpotLoginEvent qChatMultiSpotLoginEvent) {
        com.netease.nimlib.i.b.a(QChatServiceObserver.class.getSimpleName() + "/observeMultiSpotLogin", qChatMultiSpotLoginEvent);
    }

    public static void a(QChatKickedOutEvent qChatKickedOutEvent) {
        com.netease.nimlib.i.b.a(QChatServiceObserver.class.getSimpleName() + "/observeKickedOut", qChatKickedOutEvent);
    }

    public static void a(List<QChatMessage> list) {
        com.netease.nimlib.i.b.a(QChatServiceObserver.class.getSimpleName() + "/observeReceiveMessage", list);
    }

    public static void a(QChatMessageUpdateEvent qChatMessageUpdateEvent) {
        com.netease.nimlib.i.b.a(QChatServiceObserver.class.getSimpleName() + "/observeMessageUpdate", qChatMessageUpdateEvent);
    }

    public static void a(QChatMessageRevokeEvent qChatMessageRevokeEvent) {
        com.netease.nimlib.i.b.a(QChatServiceObserver.class.getSimpleName() + "/observeMessageRevoke", qChatMessageRevokeEvent);
    }

    public static void a(QChatMessageDeleteEvent qChatMessageDeleteEvent) {
        com.netease.nimlib.i.b.a(QChatServiceObserver.class.getSimpleName() + "/observeMessageDelete", qChatMessageDeleteEvent);
    }

    public static void a(QChatSystemNotificationUpdateEvent qChatSystemNotificationUpdateEvent) {
        com.netease.nimlib.i.b.a(QChatServiceObserver.class.getSimpleName() + "/observeSystemNotificationUpdate", qChatSystemNotificationUpdateEvent);
    }

    public static void a(QChatUnreadInfoChangedEvent qChatUnreadInfoChangedEvent) {
        com.netease.nimlib.i.b.a(QChatServiceObserver.class.getSimpleName() + "/observeUnreadInfoChanged", qChatUnreadInfoChangedEvent);
    }

    public static void a(QChatServerUnreadInfoChangedEvent qChatServerUnreadInfoChangedEvent) {
        com.netease.nimlib.i.b.a(QChatServiceObserver.class.getSimpleName() + "/observeServerUnreadInfoChanged", qChatServerUnreadInfoChangedEvent);
    }

    public static void a(QChatMessage qChatMessage) {
        com.netease.nimlib.i.b.a(QChatServiceObserver.class.getSimpleName() + "/observeMessageStatusChange", qChatMessage);
    }

    public static void a(String str, long j, long j2) {
        com.netease.nimlib.i.b.a(QChatServiceObserver.class.getSimpleName() + "/observeAttachmentProgress", new AttachmentProgress(str, j, j2));
    }

    public static void a(QChatPushConfig qChatPushConfig) {
        com.netease.nimlib.i.b.a(QChatServiceObserver.class.getSimpleName() + "/observePushNoDisturbConfigUpdate", qChatPushConfig);
    }

    public static void a(QChatTypingEvent qChatTypingEvent) {
        com.netease.nimlib.i.b.a(QChatServiceObserver.class.getSimpleName() + "/observeReceiveTypingEvent", qChatTypingEvent);
    }
}
