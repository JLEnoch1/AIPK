package com.netease.nimflutter.services;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.netease.nimflutter.ExtensionsKt;
import com.netease.nimflutter.FLTQChatConvertKt;
import com.netease.nimflutter.FLTService;
import com.netease.nimflutter.NimCore;
import com.netease.nimflutter.QChatExtensionKt;
import com.netease.nimlib.sdk.NIMClient;
import com.netease.nimlib.sdk.Observer;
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
import com.netease.nimlib.sdk.qchat.model.QChatClient;
import com.netease.nimlib.sdk.qchat.model.QChatMessage;
import com.netease.nimlib.sdk.qchat.model.QChatMsgUpdateInfo;
import com.netease.nimlib.sdk.qchat.model.QChatServerUnreadInfo;
import com.netease.nimlib.sdk.qchat.model.QChatSystemNotification;
import com.netease.nimlib.sdk.qchat.model.QChatTypingEvent;
import com.netease.nimlib.sdk.qchat.model.QChatUnreadInfo;
import defpackage.au0;
import defpackage.bu0;
import defpackage.cu0;
import defpackage.du0;
import defpackage.e31;
import defpackage.eu0;
import defpackage.fu0;
import defpackage.j90;
import defpackage.k14;
import defpackage.k34;
import defpackage.o40;
import defpackage.p83;
import defpackage.pn1;
import defpackage.s14;
import defpackage.st0;
import defpackage.tt0;
import defpackage.ut0;
import defpackage.vt0;
import defpackage.wt0;
import defpackage.xt0;
import defpackage.yt0;
import defpackage.zt0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes4.dex */
public final class FLTQChatObserverService extends FLTService {
    private final Observer<QChatMultiSpotLoginEvent> multiSpotLogin;
    private final Observer<AttachmentProgress> onAttachmentProgress;
    private final Observer<QChatKickedOutEvent> onKickedOut;
    private final Observer<QChatMessageDeleteEvent> onMessageDelete;
    private final Observer<QChatMessageRevokeEvent> onMessageRevoke;
    private final Observer<QChatMessage> onMessageStatusChange;
    private final Observer<QChatMessageUpdateEvent> onMessageUpdate;
    private final Observer<List<QChatMessage>> onReceiveMessage;
    private final Observer<List<QChatSystemNotification>> onReceiveSystemNotification;
    private final Observer<QChatTypingEvent> onReceiveTypingEvent;
    private final Observer<QChatSystemNotificationUpdateEvent> onSystemNotificationUpdate;
    private final Observer<QChatUnreadInfoChangedEvent> onUnreadInfoChanged;
    private final Observer<QChatServerUnreadInfoChangedEvent> serverUnreadInfoChanged;
    private final String serviceName;
    private final Observer<QChatStatusChangeEvent> statusChanged;

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatObserverService$1, reason: invalid class name */
    @j90(c = "com.netease.nimflutter.services.FLTQChatObserverService$1", f = "FLTQChatObserverService.kt", l = {}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements e31<o40<? super k34>, Object> {
        int label;

        AnonymousClass1(o40<? super AnonymousClass1> o40Var) {
            super(1, o40Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(o40<?> o40Var) {
            return FLTQChatObserverService.this.new AnonymousClass1(o40Var);
        }

        @Override // defpackage.e31
        public final Object invoke(o40<? super k34> o40Var) {
            return ((AnonymousClass1) create(o40Var)).invokeSuspend(k34.f23233a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.b.d();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p83.b(obj);
            Object service = NIMClient.getService(QChatServiceObserver.class);
            FLTQChatObserverService fLTQChatObserverService = FLTQChatObserverService.this;
            QChatServiceObserver qChatServiceObserver = (QChatServiceObserver) service;
            qChatServiceObserver.observeStatusChange(fLTQChatObserverService.statusChanged, true);
            qChatServiceObserver.observeMultiSpotLogin(fLTQChatObserverService.multiSpotLogin, true);
            qChatServiceObserver.observeKickedOut(fLTQChatObserverService.onKickedOut, true);
            qChatServiceObserver.observeReceiveMessage(fLTQChatObserverService.onReceiveMessage, true);
            qChatServiceObserver.observeMessageUpdate(fLTQChatObserverService.onMessageUpdate, true);
            qChatServiceObserver.observeMessageRevoke(fLTQChatObserverService.onMessageRevoke, true);
            qChatServiceObserver.observeMessageDelete(fLTQChatObserverService.onMessageDelete, true);
            qChatServiceObserver.observeUnreadInfoChanged(fLTQChatObserverService.onUnreadInfoChanged, true);
            qChatServiceObserver.observeMessageStatusChange(fLTQChatObserverService.onMessageStatusChange, true);
            qChatServiceObserver.observeAttachmentProgress(fLTQChatObserverService.onAttachmentProgress, true);
            qChatServiceObserver.observeReceiveSystemNotification(fLTQChatObserverService.onReceiveSystemNotification, true);
            qChatServiceObserver.observeSystemNotificationUpdate(fLTQChatObserverService.onSystemNotificationUpdate, true);
            qChatServiceObserver.observeServerUnreadInfoChanged(fLTQChatObserverService.serverUnreadInfoChanged, true);
            qChatServiceObserver.observeReceiveTypingEvent(fLTQChatObserverService.onReceiveTypingEvent, true);
            return k34.f23233a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FLTQChatObserverService(Context context, NimCore nimCore) {
        super(context, nimCore);
        pn1.f(context, "applicationContext");
        pn1.f(nimCore, "nimCore");
        this.serviceName = "QChatObserver";
        nimCore.onInitialized(new AnonymousClass1(null));
        this.statusChanged = new st0(this);
        this.multiSpotLogin = new bu0(this);
        this.onKickedOut = new cu0(this);
        this.onReceiveMessage = new du0(this);
        this.onMessageUpdate = new eu0(this);
        this.onMessageRevoke = new fu0(this);
        this.onMessageDelete = new tt0(this);
        this.onUnreadInfoChanged = new ut0(this);
        this.onMessageStatusChange = new vt0(this);
        this.onAttachmentProgress = new wt0(this);
        this.onReceiveSystemNotification = new xt0(this);
        this.onSystemNotificationUpdate = new yt0(this);
        this.serverUnreadInfoChanged = new zt0(this);
        this.onReceiveTypingEvent = new au0(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void multiSpotLogin$lambda$3(FLTQChatObserverService fLTQChatObserverService, QChatMultiSpotLoginEvent qChatMultiSpotLoginEvent) {
        pn1.f(fLTQChatObserverService, "this$0");
        pn1.e(qChatMultiSpotLoginEvent, NotificationCompat.CATEGORY_EVENT);
        Map<String, Object> map = fLTQChatObserverService.toMap(qChatMultiSpotLoginEvent);
        pn1.d(map, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any?>");
        FLTService.notifyEvent$default(fLTQChatObserverService, "onMultiSpotLogin", s14.c(map), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onAttachmentProgress$lambda$22(FLTQChatObserverService fLTQChatObserverService, AttachmentProgress attachmentProgress) {
        pn1.f(fLTQChatObserverService, "this$0");
        pn1.e(attachmentProgress, NotificationCompat.CATEGORY_EVENT);
        Map<String, Object> map = ExtensionsKt.toMap(attachmentProgress);
        pn1.d(map, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any?>");
        FLTService.notifyEvent$default(fLTQChatObserverService, "onAttachmentProgress", s14.c(map), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onKickedOut$lambda$5(FLTQChatObserverService fLTQChatObserverService, QChatKickedOutEvent qChatKickedOutEvent) {
        pn1.f(fLTQChatObserverService, "this$0");
        pn1.e(qChatKickedOutEvent, NotificationCompat.CATEGORY_EVENT);
        Map<String, Object> map = fLTQChatObserverService.toMap(qChatKickedOutEvent);
        pn1.d(map, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any?>");
        FLTService.notifyEvent$default(fLTQChatObserverService, "onKickedOut", s14.c(map), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onMessageDelete$lambda$14(FLTQChatObserverService fLTQChatObserverService, QChatMessageDeleteEvent qChatMessageDeleteEvent) {
        pn1.f(fLTQChatObserverService, "this$0");
        pn1.e(qChatMessageDeleteEvent, NotificationCompat.CATEGORY_EVENT);
        Map<String, Object> map = fLTQChatObserverService.toMap(qChatMessageDeleteEvent);
        pn1.d(map, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any?>");
        FLTService.notifyEvent$default(fLTQChatObserverService, "onMessageDelete", s14.c(map), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onMessageRevoke$lambda$12(FLTQChatObserverService fLTQChatObserverService, QChatMessageRevokeEvent qChatMessageRevokeEvent) {
        pn1.f(fLTQChatObserverService, "this$0");
        pn1.e(qChatMessageRevokeEvent, NotificationCompat.CATEGORY_EVENT);
        Map<String, Object> map = fLTQChatObserverService.toMap(qChatMessageRevokeEvent);
        pn1.d(map, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any?>");
        FLTService.notifyEvent$default(fLTQChatObserverService, "onMessageRevoke", s14.c(map), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onMessageStatusChange$lambda$20(FLTQChatObserverService fLTQChatObserverService, QChatMessage qChatMessage) {
        pn1.f(fLTQChatObserverService, "this$0");
        pn1.e(qChatMessage, NotificationCompat.CATEGORY_EVENT);
        Map<String, Object> map = QChatExtensionKt.toMap(qChatMessage);
        pn1.d(map, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any?>");
        FLTService.notifyEvent$default(fLTQChatObserverService, "onMessageStatusChange", s14.c(map), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onMessageUpdate$lambda$10(FLTQChatObserverService fLTQChatObserverService, QChatMessageUpdateEvent qChatMessageUpdateEvent) {
        pn1.f(fLTQChatObserverService, "this$0");
        pn1.e(qChatMessageUpdateEvent, NotificationCompat.CATEGORY_EVENT);
        Map<String, Object> map = fLTQChatObserverService.toMap(qChatMessageUpdateEvent);
        pn1.d(map, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any?>");
        FLTService.notifyEvent$default(fLTQChatObserverService, "onMessageUpdate", s14.c(map), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onReceiveMessage$lambda$8(FLTQChatObserverService fLTQChatObserverService, List list) {
        pn1.f(fLTQChatObserverService, "this$0");
        Pair[] pairArr = new Pair[1];
        pn1.e(list, NotificationCompat.CATEGORY_EVENT);
        List list2 = list;
        ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(QChatExtensionKt.toMap((QChatMessage) it.next()));
        }
        pairArr[0] = k14.a("eventList", CollectionsKt___CollectionsKt.i0(arrayList));
        FLTService.notifyEvent$default(fLTQChatObserverService, "onReceiveMessage", b0.l(pairArr), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onReceiveSystemNotification$lambda$25(FLTQChatObserverService fLTQChatObserverService, List list) {
        pn1.f(fLTQChatObserverService, "this$0");
        Pair[] pairArr = new Pair[1];
        pn1.e(list, NotificationCompat.CATEGORY_EVENT);
        List list2 = list;
        ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(QChatExtensionKt.toMap((QChatSystemNotification) it.next()));
        }
        pairArr[0] = k14.a("eventList", CollectionsKt___CollectionsKt.i0(arrayList));
        FLTService.notifyEvent$default(fLTQChatObserverService, "onReceiveSystemNotification", b0.l(pairArr), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onReceiveTypingEvent$lambda$31(FLTQChatObserverService fLTQChatObserverService, QChatTypingEvent qChatTypingEvent) {
        pn1.f(fLTQChatObserverService, "this$0");
        pn1.e(qChatTypingEvent, NotificationCompat.CATEGORY_EVENT);
        FLTService.notifyEvent$default(fLTQChatObserverService, "onReceiveTypingEvent", fLTQChatObserverService.toMap(qChatTypingEvent), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onSystemNotificationUpdate$lambda$27(FLTQChatObserverService fLTQChatObserverService, QChatSystemNotificationUpdateEvent qChatSystemNotificationUpdateEvent) {
        pn1.f(fLTQChatObserverService, "this$0");
        pn1.e(qChatSystemNotificationUpdateEvent, NotificationCompat.CATEGORY_EVENT);
        Map<String, Object> map = fLTQChatObserverService.toMap(qChatSystemNotificationUpdateEvent);
        pn1.d(map, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any?>");
        FLTService.notifyEvent$default(fLTQChatObserverService, "onSystemNotificationUpdate", s14.c(map), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onUnreadInfoChanged$lambda$16(FLTQChatObserverService fLTQChatObserverService, QChatUnreadInfoChangedEvent qChatUnreadInfoChangedEvent) {
        pn1.f(fLTQChatObserverService, "this$0");
        pn1.e(qChatUnreadInfoChangedEvent, NotificationCompat.CATEGORY_EVENT);
        Map<String, Object> map = fLTQChatObserverService.toMap(qChatUnreadInfoChangedEvent);
        pn1.d(map, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any?>");
        FLTService.notifyEvent$default(fLTQChatObserverService, "onUnreadInfoChanged", s14.c(map), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void serverUnreadInfoChanged$lambda$29(FLTQChatObserverService fLTQChatObserverService, QChatServerUnreadInfoChangedEvent qChatServerUnreadInfoChangedEvent) {
        pn1.f(fLTQChatObserverService, "this$0");
        pn1.e(qChatServerUnreadInfoChangedEvent, NotificationCompat.CATEGORY_EVENT);
        Map<String, Object> map = fLTQChatObserverService.toMap(qChatServerUnreadInfoChangedEvent);
        pn1.d(map, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any?>");
        FLTService.notifyEvent$default(fLTQChatObserverService, "serverUnreadInfoChanged", s14.c(map), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void statusChanged$lambda$1(FLTQChatObserverService fLTQChatObserverService, QChatStatusChangeEvent qChatStatusChangeEvent) {
        pn1.f(fLTQChatObserverService, "this$0");
        pn1.e(qChatStatusChangeEvent, NotificationCompat.CATEGORY_EVENT);
        Map<String, Object> map = QChatExtensionKt.toMap(qChatStatusChangeEvent);
        pn1.d(map, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any?>");
        FLTService.notifyEvent$default(fLTQChatObserverService, "onStatusChange", s14.c(map), null, 4, null);
    }

    private final Map<String, Object> toMap(QChatMultiSpotLoginEvent qChatMultiSpotLoginEvent) {
        Pair[] pairArr = new Pair[2];
        pairArr[0] = k14.a("notifyType", FLTQChatConvertKt.stringFromQChatMultiSpotNotifyType(qChatMultiSpotLoginEvent.getNotifyType()));
        QChatClient otherClient = qChatMultiSpotLoginEvent.getOtherClient();
        pairArr[1] = k14.a("otherClient", otherClient != null ? QChatExtensionKt.toMap(otherClient) : null);
        return b0.k(pairArr);
    }

    @Override // com.netease.nimflutter.FLTService
    public String getServiceName() {
        return this.serviceName;
    }

    private final Map<String, Object> toMap(QChatKickedOutEvent qChatKickedOutEvent) {
        return b0.k(k14.a("clientType", Integer.valueOf(qChatKickedOutEvent.getClientType())), k14.a("kickReason", FLTQChatConvertKt.stringFromQChatKickOutReason(qChatKickedOutEvent.getKickReason())), k14.a("extension", qChatKickedOutEvent.getExtension()), k14.a("customClientType", Integer.valueOf(qChatKickedOutEvent.getCustomClientType())));
    }

    public final Map<String, Object> toMap(QChatMessageUpdateEvent qChatMessageUpdateEvent) {
        pn1.f(qChatMessageUpdateEvent, "<this>");
        Pair[] pairArr = new Pair[2];
        QChatMsgUpdateInfo msgUpdateInfo = qChatMessageUpdateEvent.getMsgUpdateInfo();
        pairArr[0] = k14.a("msgUpdateInfo", msgUpdateInfo != null ? QChatExtensionKt.toMap(msgUpdateInfo) : null);
        QChatMessage message = qChatMessageUpdateEvent.getMessage();
        pairArr[1] = k14.a("message", message != null ? QChatExtensionKt.toMap(message) : null);
        return b0.k(pairArr);
    }

    public final Map<String, Object> toMap(QChatMessageRevokeEvent qChatMessageRevokeEvent) {
        pn1.f(qChatMessageRevokeEvent, "<this>");
        Pair[] pairArr = new Pair[2];
        QChatMsgUpdateInfo msgUpdateInfo = qChatMessageRevokeEvent.getMsgUpdateInfo();
        pairArr[0] = k14.a("msgUpdateInfo", msgUpdateInfo != null ? QChatExtensionKt.toMap(msgUpdateInfo) : null);
        QChatMessage message = qChatMessageRevokeEvent.getMessage();
        pairArr[1] = k14.a("message", message != null ? QChatExtensionKt.toMap(message) : null);
        return b0.k(pairArr);
    }

    public final Map<String, Object> toMap(QChatMessageDeleteEvent qChatMessageDeleteEvent) {
        pn1.f(qChatMessageDeleteEvent, "<this>");
        Pair[] pairArr = new Pair[2];
        QChatMsgUpdateInfo msgUpdateInfo = qChatMessageDeleteEvent.getMsgUpdateInfo();
        pairArr[0] = k14.a("msgUpdateInfo", msgUpdateInfo != null ? QChatExtensionKt.toMap(msgUpdateInfo) : null);
        QChatMessage message = qChatMessageDeleteEvent.getMessage();
        pairArr[1] = k14.a("message", message != null ? QChatExtensionKt.toMap(message) : null);
        return b0.k(pairArr);
    }

    public final Map<String, Object> toMap(QChatUnreadInfoChangedEvent qChatUnreadInfoChangedEvent) {
        List listI0;
        pn1.f(qChatUnreadInfoChangedEvent, "<this>");
        Pair[] pairArr = new Pair[2];
        List<QChatUnreadInfo> unreadInfos = qChatUnreadInfoChangedEvent.getUnreadInfos();
        List listI02 = null;
        if (unreadInfos != null) {
            List<QChatUnreadInfo> list = unreadInfos;
            ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list, 10));
            for (QChatUnreadInfo qChatUnreadInfo : list) {
                pn1.e(qChatUnreadInfo, "e");
                arrayList.add(QChatExtensionKt.toMap(qChatUnreadInfo));
            }
            listI0 = CollectionsKt___CollectionsKt.i0(arrayList);
        } else {
            listI0 = null;
        }
        pairArr[0] = k14.a("unreadInfos", listI0);
        List<QChatUnreadInfo> lastUnreadInfos = qChatUnreadInfoChangedEvent.getLastUnreadInfos();
        if (lastUnreadInfos != null) {
            List<QChatUnreadInfo> list2 = lastUnreadInfos;
            ArrayList arrayList2 = new ArrayList(kotlin.collections.p.s(list2, 10));
            for (QChatUnreadInfo qChatUnreadInfo2 : list2) {
                pn1.e(qChatUnreadInfo2, "e");
                arrayList2.add(QChatExtensionKt.toMap(qChatUnreadInfo2));
            }
            listI02 = CollectionsKt___CollectionsKt.i0(arrayList2);
        }
        pairArr[1] = k14.a("lastUnreadInfos", listI02);
        return b0.k(pairArr);
    }

    public final Map<String, Object> toMap(QChatSystemNotificationUpdateEvent qChatSystemNotificationUpdateEvent) {
        pn1.f(qChatSystemNotificationUpdateEvent, "<this>");
        Pair[] pairArr = new Pair[2];
        QChatMsgUpdateInfo msgUpdateInfo = qChatSystemNotificationUpdateEvent.getMsgUpdateInfo();
        pairArr[0] = k14.a("msgUpdateInfo", msgUpdateInfo != null ? QChatExtensionKt.toMap(msgUpdateInfo) : null);
        QChatSystemNotification systemNotification = qChatSystemNotificationUpdateEvent.getSystemNotification();
        pairArr[1] = k14.a("systemNotification", systemNotification != null ? QChatExtensionKt.toMap(systemNotification) : null);
        return b0.k(pairArr);
    }

    public final Map<String, Object> toMap(QChatServerUnreadInfoChangedEvent qChatServerUnreadInfoChangedEvent) {
        List listI0;
        pn1.f(qChatServerUnreadInfoChangedEvent, "<this>");
        List<QChatServerUnreadInfo> serverUnreadInfos = qChatServerUnreadInfoChangedEvent.getServerUnreadInfos();
        if (serverUnreadInfos != null) {
            List<QChatServerUnreadInfo> list = serverUnreadInfos;
            ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list, 10));
            for (QChatServerUnreadInfo qChatServerUnreadInfo : list) {
                pn1.e(qChatServerUnreadInfo, "it");
                arrayList.add(toMap(qChatServerUnreadInfo));
            }
            listI0 = CollectionsKt___CollectionsKt.i0(arrayList);
        } else {
            listI0 = null;
        }
        return a0.f(k14.a("serverUnreadInfos", listI0));
    }

    public final Map<String, Object> toMap(QChatServerUnreadInfo qChatServerUnreadInfo) {
        pn1.f(qChatServerUnreadInfo, "<this>");
        return b0.k(k14.a("serverId", Long.valueOf(qChatServerUnreadInfo.getServerId())), k14.a("unreadCount", Integer.valueOf(qChatServerUnreadInfo.getUnreadCount())), k14.a("mentionedCount", Integer.valueOf(qChatServerUnreadInfo.getMentionedCount())), k14.a("maxCount", Integer.valueOf(qChatServerUnreadInfo.getMaxCount())));
    }

    public final Map<String, Object> toMap(QChatTypingEvent qChatTypingEvent) {
        pn1.f(qChatTypingEvent, "<this>");
        return b0.k(k14.a("serverId", Long.valueOf(qChatTypingEvent.getServerId())), k14.a(RemoteMessageConst.Notification.CHANNEL_ID, Long.valueOf(qChatTypingEvent.getChannelId())), k14.a("fromAccount", qChatTypingEvent.getFromAccount()), k14.a("fromNick", qChatTypingEvent.getFromNick()), k14.a("time", Long.valueOf(qChatTypingEvent.getTime())), k14.a("extension", qChatTypingEvent.getExtension()));
    }
}
