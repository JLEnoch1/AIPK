package com.netease.nimflutter.services;

import android.content.Context;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.netease.nimflutter.FLTConvertKt;
import com.netease.nimflutter.FLTQChatConvertKt;
import com.netease.nimflutter.FLTService;
import com.netease.nimflutter.NimCore;
import com.netease.nimflutter.NimResult;
import com.netease.nimflutter.NimResultContinuationCallback;
import com.netease.nimflutter.NimResultContinuationCallbackOfNothing;
import com.netease.nimflutter.QChatExtensionKt;
import com.netease.nimlib.sdk.NIMClient;
import com.netease.nimlib.sdk.qchat.QChatMessageService;
import com.netease.nimlib.sdk.qchat.model.QChatMessage;
import com.netease.nimlib.sdk.qchat.model.QChatMessageCache;
import com.netease.nimlib.sdk.qchat.model.QChatMessageQueryOption;
import com.netease.nimlib.sdk.qchat.model.QChatMessageQuickCommentDetail;
import com.netease.nimlib.sdk.qchat.model.QChatMessageThreadInfo;
import com.netease.nimlib.sdk.qchat.model.QChatQuickCommentDetail;
import com.netease.nimlib.sdk.qchat.model.QChatTypingEvent;
import com.netease.nimlib.sdk.qchat.param.QChatAddQuickCommentParam;
import com.netease.nimlib.sdk.qchat.param.QChatAreMentionedMeMessagesParam;
import com.netease.nimlib.sdk.qchat.param.QChatGetLastMessageOfChannelsParam;
import com.netease.nimlib.sdk.qchat.param.QChatGetMentionedMeMessagesParam;
import com.netease.nimlib.sdk.qchat.param.QChatGetMessageThreadInfosParam;
import com.netease.nimlib.sdk.qchat.param.QChatGetQuickCommentsParam;
import com.netease.nimlib.sdk.qchat.param.QChatGetReferMessagesParam;
import com.netease.nimlib.sdk.qchat.param.QChatGetThreadMessagesParam;
import com.netease.nimlib.sdk.qchat.param.QChatRemoveQuickCommentParam;
import com.netease.nimlib.sdk.qchat.param.QChatReplyMessageParam;
import com.netease.nimlib.sdk.qchat.param.QChatSearchMsgByPageParam;
import com.netease.nimlib.sdk.qchat.param.QChatSendMessageParam;
import com.netease.nimlib.sdk.qchat.param.QChatSendTypingEventParam;
import com.netease.nimlib.sdk.qchat.result.QChatAreMentionedMeMessagesResult;
import com.netease.nimlib.sdk.qchat.result.QChatDeleteMessageResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetLastMessageOfChannelsResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetMentionedMeMessagesResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetMessageHistoryResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetMessageThreadInfosResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetQuickCommentsResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetReferMessagesResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetThreadMessagesResult;
import com.netease.nimlib.sdk.qchat.result.QChatRevokeMessageResult;
import com.netease.nimlib.sdk.qchat.result.QChatSearchMsgByPageResult;
import com.netease.nimlib.sdk.qchat.result.QChatSendMessageResult;
import com.netease.nimlib.sdk.qchat.result.QChatSendSystemNotificationResult;
import com.netease.nimlib.sdk.qchat.result.QChatSendTypingEventResult;
import com.netease.nimlib.sdk.qchat.result.QChatUpdateMessageResult;
import com.netease.nimlib.sdk.qchat.result.QChatUpdateSystemNotificationResult;
import defpackage.c31;
import defpackage.e31;
import defpackage.j90;
import defpackage.k14;
import defpackage.k34;
import defpackage.m90;
import defpackage.mu;
import defpackage.o40;
import defpackage.p83;
import defpackage.pn1;
import defpackage.rp;
import defpackage.s31;
import defpackage.ut1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes4.dex */
public final class FLTQChatMessageService extends FLTService {
    private final ut1 qChatMessageService$delegate;
    private final String serviceName;

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatMessageService$1, reason: invalid class name */
    @j90(c = "com.netease.nimflutter.services.FLTQChatMessageService$1", f = "FLTQChatMessageService.kt", l = {}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements e31<o40<? super k34>, Object> {
        int label;

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatMessageService$1$1, reason: invalid class name and collision with other inner class name */
        /* synthetic */ class C05321 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatDeleteMessageResult>>, Object> {
            C05321(Object obj) {
                super(2, obj, FLTQChatMessageService.class, "deleteMessage", "deleteMessage(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatDeleteMessageResult>> o40Var) {
                return ((FLTQChatMessageService) this.receiver).deleteMessage(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatMessageService$1$10, reason: invalid class name */
        /* synthetic */ class AnonymousClass10 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatUpdateSystemNotificationResult>>, Object> {
            AnonymousClass10(Object obj) {
                super(2, obj, FLTQChatMessageService.class, "updateSystemNotification", "updateSystemNotification(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatUpdateSystemNotificationResult>> o40Var) {
                return ((FLTQChatMessageService) this.receiver).updateSystemNotification(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatMessageService$1$11, reason: invalid class name */
        /* synthetic */ class AnonymousClass11 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
            AnonymousClass11(Object obj) {
                super(2, obj, FLTQChatMessageService.class, "downloadAttachment", "downloadAttachment(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
                return ((FLTQChatMessageService) this.receiver).downloadAttachment(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatMessageService$1$12, reason: invalid class name */
        /* synthetic */ class AnonymousClass12 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatSendMessageResult>>, Object> {
            AnonymousClass12(Object obj) {
                super(2, obj, FLTQChatMessageService.class, "resendMessage", "resendMessage(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatSendMessageResult>> o40Var) {
                return ((FLTQChatMessageService) this.receiver).resendMessage(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatMessageService$1$13, reason: invalid class name */
        /* synthetic */ class AnonymousClass13 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatSendSystemNotificationResult>>, Object> {
            AnonymousClass13(Object obj) {
                super(2, obj, FLTQChatMessageService.class, "resendSystemNotification", "resendSystemNotification(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatSendSystemNotificationResult>> o40Var) {
                return ((FLTQChatMessageService) this.receiver).resendSystemNotification(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatMessageService$1$14, reason: invalid class name */
        /* synthetic */ class AnonymousClass14 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatSendMessageResult>>, Object> {
            AnonymousClass14(Object obj) {
                super(2, obj, FLTQChatMessageService.class, "replyMessage", "replyMessage(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatSendMessageResult>> o40Var) {
                return ((FLTQChatMessageService) this.receiver).replyMessage(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatMessageService$1$15, reason: invalid class name */
        /* synthetic */ class AnonymousClass15 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
            AnonymousClass15(Object obj) {
                super(2, obj, FLTQChatMessageService.class, "clearMsgNotifyAndroid", "clearMsgNotifyAndroid(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
                return ((FLTQChatMessageService) this.receiver).clearMsgNotifyAndroid(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatMessageService$1$16, reason: invalid class name */
        /* synthetic */ class AnonymousClass16 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatGetReferMessagesResult>>, Object> {
            AnonymousClass16(Object obj) {
                super(2, obj, FLTQChatMessageService.class, "getReferMessages", "getReferMessages(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatGetReferMessagesResult>> o40Var) {
                return ((FLTQChatMessageService) this.receiver).getReferMessages(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatMessageService$1$17, reason: invalid class name */
        /* synthetic */ class AnonymousClass17 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatGetThreadMessagesResult>>, Object> {
            AnonymousClass17(Object obj) {
                super(2, obj, FLTQChatMessageService.class, "getThreadMessages", "getThreadMessages(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatGetThreadMessagesResult>> o40Var) {
                return ((FLTQChatMessageService) this.receiver).getThreadMessages(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatMessageService$1$18, reason: invalid class name */
        /* synthetic */ class AnonymousClass18 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatGetMessageThreadInfosResult>>, Object> {
            AnonymousClass18(Object obj) {
                super(2, obj, FLTQChatMessageService.class, "getMessageThreadInfos", "getMessageThreadInfos(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatGetMessageThreadInfosResult>> o40Var) {
                return ((FLTQChatMessageService) this.receiver).getMessageThreadInfos(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatMessageService$1$19, reason: invalid class name */
        /* synthetic */ class AnonymousClass19 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
            AnonymousClass19(Object obj) {
                super(2, obj, FLTQChatMessageService.class, "addQuickComment", "addQuickComment(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
                return ((FLTQChatMessageService) this.receiver).addQuickComment(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatMessageService$1$2, reason: invalid class name */
        /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatGetMessageHistoryResult>>, Object> {
            AnonymousClass2(Object obj) {
                super(2, obj, FLTQChatMessageService.class, "getMessageHistory", "getMessageHistory(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatGetMessageHistoryResult>> o40Var) {
                return ((FLTQChatMessageService) this.receiver).getMessageHistory(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatMessageService$1$20, reason: invalid class name */
        /* synthetic */ class AnonymousClass20 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
            AnonymousClass20(Object obj) {
                super(2, obj, FLTQChatMessageService.class, "removeQuickComment", "removeQuickComment(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
                return ((FLTQChatMessageService) this.receiver).removeQuickComment(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatMessageService$1$21, reason: invalid class name */
        /* synthetic */ class AnonymousClass21 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatGetQuickCommentsResult>>, Object> {
            AnonymousClass21(Object obj) {
                super(2, obj, FLTQChatMessageService.class, "getQuickComments", "getQuickComments(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatGetQuickCommentsResult>> o40Var) {
                return ((FLTQChatMessageService) this.receiver).getQuickComments(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatMessageService$1$22, reason: invalid class name */
        /* synthetic */ class AnonymousClass22 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<List<? extends QChatMessageCache>>>, Object> {
            AnonymousClass22(Object obj) {
                super(2, obj, FLTQChatMessageService.class, "getMessageCache", "getMessageCache(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public /* bridge */ /* synthetic */ Object invoke(Map<String, ?> map, o40<? super NimResult<List<? extends QChatMessageCache>>> o40Var) {
                return invoke2(map, (o40<? super NimResult<List<QChatMessageCache>>>) o40Var);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(Map<String, ?> map, o40<? super NimResult<List<QChatMessageCache>>> o40Var) {
                return ((FLTQChatMessageService) this.receiver).getMessageCache(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatMessageService$1$23, reason: invalid class name */
        /* synthetic */ class AnonymousClass23 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
            AnonymousClass23(Object obj) {
                super(2, obj, FLTQChatMessageService.class, "clearMessageCache", "clearMessageCache(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
                return ((FLTQChatMessageService) this.receiver).clearMessageCache(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatMessageService$1$24, reason: invalid class name */
        /* synthetic */ class AnonymousClass24 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatGetLastMessageOfChannelsResult>>, Object> {
            AnonymousClass24(Object obj) {
                super(2, obj, FLTQChatMessageService.class, "getLastMessageOfChannels", "getLastMessageOfChannels(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatGetLastMessageOfChannelsResult>> o40Var) {
                return ((FLTQChatMessageService) this.receiver).getLastMessageOfChannels(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatMessageService$1$25, reason: invalid class name */
        /* synthetic */ class AnonymousClass25 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatSearchMsgByPageResult>>, Object> {
            AnonymousClass25(Object obj) {
                super(2, obj, FLTQChatMessageService.class, "searchMsgByPage", "searchMsgByPage(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatSearchMsgByPageResult>> o40Var) {
                return ((FLTQChatMessageService) this.receiver).searchMsgByPage(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatMessageService$1$26, reason: invalid class name */
        /* synthetic */ class AnonymousClass26 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatSendTypingEventResult>>, Object> {
            AnonymousClass26(Object obj) {
                super(2, obj, FLTQChatMessageService.class, "sendTypingEvent", "sendTypingEvent(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatSendTypingEventResult>> o40Var) {
                return ((FLTQChatMessageService) this.receiver).sendTypingEvent(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatMessageService$1$27, reason: invalid class name */
        /* synthetic */ class AnonymousClass27 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatGetMentionedMeMessagesResult>>, Object> {
            AnonymousClass27(Object obj) {
                super(2, obj, FLTQChatMessageService.class, "getMentionedMeMessages", "getMentionedMeMessages(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatGetMentionedMeMessagesResult>> o40Var) {
                return ((FLTQChatMessageService) this.receiver).getMentionedMeMessages(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatMessageService$1$28, reason: invalid class name */
        /* synthetic */ class AnonymousClass28 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatAreMentionedMeMessagesResult>>, Object> {
            AnonymousClass28(Object obj) {
                super(2, obj, FLTQChatMessageService.class, "areMentionedMeMessages", "areMentionedMeMessages(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatAreMentionedMeMessagesResult>> o40Var) {
                return ((FLTQChatMessageService) this.receiver).areMentionedMeMessages(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatMessageService$1$3, reason: invalid class name */
        /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatGetMessageHistoryResult>>, Object> {
            AnonymousClass3(Object obj) {
                super(2, obj, FLTQChatMessageService.class, "getMessageHistoryByIds", "getMessageHistoryByIds(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatGetMessageHistoryResult>> o40Var) {
                return ((FLTQChatMessageService) this.receiver).getMessageHistoryByIds(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatMessageService$1$4, reason: invalid class name */
        /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
            AnonymousClass4(Object obj) {
                super(2, obj, FLTQChatMessageService.class, "markMessageRead", "markMessageRead(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
                return ((FLTQChatMessageService) this.receiver).markMessageRead(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatMessageService$1$5, reason: invalid class name */
        /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
            AnonymousClass5(Object obj) {
                super(2, obj, FLTQChatMessageService.class, "markSystemNotificationsRead", "markSystemNotificationsRead(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
                return ((FLTQChatMessageService) this.receiver).markSystemNotificationsRead(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatMessageService$1$6, reason: invalid class name */
        /* synthetic */ class AnonymousClass6 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatRevokeMessageResult>>, Object> {
            AnonymousClass6(Object obj) {
                super(2, obj, FLTQChatMessageService.class, "revokeMessage", "revokeMessage(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatRevokeMessageResult>> o40Var) {
                return ((FLTQChatMessageService) this.receiver).revokeMessage(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatMessageService$1$7, reason: invalid class name */
        /* synthetic */ class AnonymousClass7 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatSendMessageResult>>, Object> {
            AnonymousClass7(Object obj) {
                super(2, obj, FLTQChatMessageService.class, "sendMessage", "sendMessage(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatSendMessageResult>> o40Var) {
                return ((FLTQChatMessageService) this.receiver).sendMessage(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatMessageService$1$8, reason: invalid class name */
        /* synthetic */ class AnonymousClass8 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatSendSystemNotificationResult>>, Object> {
            AnonymousClass8(Object obj) {
                super(2, obj, FLTQChatMessageService.class, "sendSystemNotification", "sendSystemNotification(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatSendSystemNotificationResult>> o40Var) {
                return ((FLTQChatMessageService) this.receiver).sendSystemNotification(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatMessageService$1$9, reason: invalid class name */
        /* synthetic */ class AnonymousClass9 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatUpdateMessageResult>>, Object> {
            AnonymousClass9(Object obj) {
                super(2, obj, FLTQChatMessageService.class, "updateMessage", "updateMessage(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatUpdateMessageResult>> o40Var) {
                return ((FLTQChatMessageService) this.receiver).updateMessage(map, o40Var);
            }
        }

        AnonymousClass1(o40<? super AnonymousClass1> o40Var) {
            super(1, o40Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(o40<?> o40Var) {
            return FLTQChatMessageService.this.new AnonymousClass1(o40Var);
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
            FLTQChatMessageService.this.registerFlutterMethodCalls(k14.a("deleteMessage", new C05321(FLTQChatMessageService.this)), k14.a("getMessageHistory", new AnonymousClass2(FLTQChatMessageService.this)), k14.a("getMessageHistoryByIds", new AnonymousClass3(FLTQChatMessageService.this)), k14.a("markMessageRead", new AnonymousClass4(FLTQChatMessageService.this)), k14.a("markSystemNotificationsRead", new AnonymousClass5(FLTQChatMessageService.this)), k14.a("revokeMessage", new AnonymousClass6(FLTQChatMessageService.this)), k14.a("sendMessage", new AnonymousClass7(FLTQChatMessageService.this)), k14.a("sendSystemNotification", new AnonymousClass8(FLTQChatMessageService.this)), k14.a("updateMessage", new AnonymousClass9(FLTQChatMessageService.this)), k14.a("updateSystemNotification", new AnonymousClass10(FLTQChatMessageService.this)), k14.a("downloadAttachment", new AnonymousClass11(FLTQChatMessageService.this)), k14.a("resendMessage", new AnonymousClass12(FLTQChatMessageService.this)), k14.a("resendSystemNotification", new AnonymousClass13(FLTQChatMessageService.this)), k14.a("replyMessage", new AnonymousClass14(FLTQChatMessageService.this)), k14.a("clearMsgNotifyAndroid", new AnonymousClass15(FLTQChatMessageService.this)), k14.a("getReferMessages", new AnonymousClass16(FLTQChatMessageService.this)), k14.a("getThreadMessages", new AnonymousClass17(FLTQChatMessageService.this)), k14.a("getMessageThreadInfos", new AnonymousClass18(FLTQChatMessageService.this)), k14.a("addQuickComment", new AnonymousClass19(FLTQChatMessageService.this)), k14.a("removeQuickComment", new AnonymousClass20(FLTQChatMessageService.this)), k14.a("getQuickComments", new AnonymousClass21(FLTQChatMessageService.this)), k14.a("getMessageCache", new AnonymousClass22(FLTQChatMessageService.this)), k14.a("clearMessageCache", new AnonymousClass23(FLTQChatMessageService.this)), k14.a("getLastMessageOfChannels", new AnonymousClass24(FLTQChatMessageService.this)), k14.a("searchMsgByPage", new AnonymousClass25(FLTQChatMessageService.this)), k14.a("sendTypingEvent", new AnonymousClass26(FLTQChatMessageService.this)), k14.a("getMentionedMeMessages", new AnonymousClass27(FLTQChatMessageService.this)), k14.a("areMentionedMeMessages", new AnonymousClass28(FLTQChatMessageService.this)));
            return k34.f23233a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FLTQChatMessageService(Context context, NimCore nimCore) {
        super(context, nimCore);
        pn1.f(context, "applicationContext");
        pn1.f(nimCore, "nimCore");
        this.serviceName = "QChatMessageService";
        this.qChatMessageService$delegate = kotlin.b.a(new c31<QChatMessageService>() { // from class: com.netease.nimflutter.services.FLTQChatMessageService$qChatMessageService$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // defpackage.c31
            public final QChatMessageService invoke() {
                return (QChatMessageService) NIMClient.getService(QChatMessageService.class);
            }
        });
        nimCore.onInitialized(new AnonymousClass1(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object addQuickComment(Map<String, ?> map, o40<? super NimResult> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatMessageService().addQuickComment(toQChatAddQuickCommentParam(map)).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object areMentionedMeMessages(Map<String, ?> map, o40<? super NimResult<QChatAreMentionedMeMessagesResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatMessageService().areMentionedMeMessages(toQChatAreMentionedMeMessagesParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatAreMentionedMeMessagesResult, NimResult<QChatAreMentionedMeMessagesResult>>() { // from class: com.netease.nimflutter.services.FLTQChatMessageService$areMentionedMeMessages$2$1
            {
                super(1);
            }

            @Override // defpackage.e31
            public final NimResult<QChatAreMentionedMeMessagesResult> invoke(QChatAreMentionedMeMessagesResult qChatAreMentionedMeMessagesResult) {
                final FLTQChatMessageService fLTQChatMessageService = this.this$0;
                return new NimResult<>(0, qChatAreMentionedMeMessagesResult, null, new e31<QChatAreMentionedMeMessagesResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatMessageService$areMentionedMeMessages$2$1.1
                    {
                        super(1);
                    }

                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatAreMentionedMeMessagesResult qChatAreMentionedMeMessagesResult2) {
                        pn1.f(qChatAreMentionedMeMessagesResult2, "it");
                        return fLTQChatMessageService.toMap(qChatAreMentionedMeMessagesResult2);
                    }
                }, 4, null);
            }
        }));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object clearMessageCache(Map<String, ?> map, o40<? super NimResult> o40Var) {
        getQChatMessageService().clearMessageCache();
        return NimResult.Companion.getSUCCESS();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object clearMsgNotifyAndroid(Map<String, ?> map, o40<? super NimResult> o40Var) {
        getQChatMessageService().clearMsgNotify();
        return NimResult.Companion.getSUCCESS();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object deleteMessage(Map<String, ?> map, o40<? super NimResult<QChatDeleteMessageResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatMessageService().deleteMessage(QChatExtensionKt.toQChatDeleteMessageParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatDeleteMessageResult, NimResult<QChatDeleteMessageResult>>() { // from class: com.netease.nimflutter.services.FLTQChatMessageService$deleteMessage$2$1
            @Override // defpackage.e31
            public final NimResult<QChatDeleteMessageResult> invoke(QChatDeleteMessageResult qChatDeleteMessageResult) {
                return new NimResult<>(0, qChatDeleteMessageResult, null, new e31<QChatDeleteMessageResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatMessageService$deleteMessage$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatDeleteMessageResult qChatDeleteMessageResult2) {
                        pn1.f(qChatDeleteMessageResult2, "it");
                        return QChatExtensionKt.toMap(qChatDeleteMessageResult2);
                    }
                }, 4, null);
            }
        }));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object downloadAttachment(Map<String, ?> map, o40<? super NimResult> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatMessageService().downloadAttachment(QChatExtensionKt.toQChatDownloadAttachmentParam(map)).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getLastMessageOfChannels(Map<String, ?> map, o40<? super NimResult<QChatGetLastMessageOfChannelsResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatMessageService().getLastMessageOfChannels(toQChatGetLastMessageOfChannelsParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatGetLastMessageOfChannelsResult, NimResult<QChatGetLastMessageOfChannelsResult>>() { // from class: com.netease.nimflutter.services.FLTQChatMessageService$getLastMessageOfChannels$2$1
            {
                super(1);
            }

            @Override // defpackage.e31
            public final NimResult<QChatGetLastMessageOfChannelsResult> invoke(QChatGetLastMessageOfChannelsResult qChatGetLastMessageOfChannelsResult) {
                final FLTQChatMessageService fLTQChatMessageService = this.this$0;
                return new NimResult<>(0, qChatGetLastMessageOfChannelsResult, null, new e31<QChatGetLastMessageOfChannelsResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatMessageService$getLastMessageOfChannels$2$1.1
                    {
                        super(1);
                    }

                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatGetLastMessageOfChannelsResult qChatGetLastMessageOfChannelsResult2) {
                        pn1.f(qChatGetLastMessageOfChannelsResult2, "it");
                        return fLTQChatMessageService.toMap(qChatGetLastMessageOfChannelsResult2);
                    }
                }, 4, null);
            }
        }));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getMentionedMeMessages(Map<String, ?> map, o40<? super NimResult<QChatGetMentionedMeMessagesResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatMessageService().getMentionedMeMessages(toQChatGetMentionedMeMessagesParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatGetMentionedMeMessagesResult, NimResult<QChatGetMentionedMeMessagesResult>>() { // from class: com.netease.nimflutter.services.FLTQChatMessageService$getMentionedMeMessages$2$1
            {
                super(1);
            }

            @Override // defpackage.e31
            public final NimResult<QChatGetMentionedMeMessagesResult> invoke(QChatGetMentionedMeMessagesResult qChatGetMentionedMeMessagesResult) {
                final FLTQChatMessageService fLTQChatMessageService = this.this$0;
                return new NimResult<>(0, qChatGetMentionedMeMessagesResult, null, new e31<QChatGetMentionedMeMessagesResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatMessageService$getMentionedMeMessages$2$1.1
                    {
                        super(1);
                    }

                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatGetMentionedMeMessagesResult qChatGetMentionedMeMessagesResult2) {
                        pn1.f(qChatGetMentionedMeMessagesResult2, "it");
                        return fLTQChatMessageService.toMap(qChatGetMentionedMeMessagesResult2);
                    }
                }, 4, null);
            }
        }));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getMessageCache(Map<String, ?> map, o40<? super NimResult<List<QChatMessageCache>>> o40Var) {
        Number number = (Number) map.get("qchatServerId");
        Long lC = number != null ? rp.c(number.longValue()) : null;
        Number number2 = (Number) map.get("qchatChannelId");
        Long lC2 = number2 != null ? rp.c(number2.longValue()) : null;
        if (lC == null || lC2 == null) {
            return new NimResult(414, null, "param error", null, 10, null);
        }
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatMessageService().getMessageCache(lC.longValue(), lC2.longValue()).setCallback(new NimResultContinuationCallback(muVar, new e31<List<? extends QChatMessageCache>, NimResult<List<? extends QChatMessageCache>>>() { // from class: com.netease.nimflutter.services.FLTQChatMessageService$getMessageCache$2$1
            {
                super(1);
            }

            @Override // defpackage.e31
            public final NimResult<List<QChatMessageCache>> invoke(List<? extends QChatMessageCache> list) {
                final FLTQChatMessageService fLTQChatMessageService = this.this$0;
                return new NimResult<>(0, list, null, new e31<List<? extends QChatMessageCache>, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatMessageService$getMessageCache$2$1.1
                    {
                        super(1);
                    }

                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(List<? extends QChatMessageCache> list2) {
                        pn1.f(list2, "it");
                        List<? extends QChatMessageCache> list3 = list2;
                        FLTQChatMessageService fLTQChatMessageService2 = fLTQChatMessageService;
                        ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list3, 10));
                        Iterator<T> it = list3.iterator();
                        while (it.hasNext()) {
                            arrayList.add(fLTQChatMessageService2.toMap((QChatMessageCache) it.next()));
                        }
                        return a0.f(k14.a("messageCacheList", arrayList));
                    }
                }, 4, null);
            }
        }));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getMessageHistory(Map<String, ?> map, o40<? super NimResult<QChatGetMessageHistoryResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatMessageService().getMessageHistory(QChatExtensionKt.toQChatGetMessageHistoryParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatGetMessageHistoryResult, NimResult<QChatGetMessageHistoryResult>>() { // from class: com.netease.nimflutter.services.FLTQChatMessageService$getMessageHistory$2$1
            @Override // defpackage.e31
            public final NimResult<QChatGetMessageHistoryResult> invoke(QChatGetMessageHistoryResult qChatGetMessageHistoryResult) {
                return new NimResult<>(0, qChatGetMessageHistoryResult, null, new e31<QChatGetMessageHistoryResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatMessageService$getMessageHistory$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatGetMessageHistoryResult qChatGetMessageHistoryResult2) {
                        pn1.f(qChatGetMessageHistoryResult2, "it");
                        return QChatExtensionKt.toMap(qChatGetMessageHistoryResult2);
                    }
                }, 4, null);
            }
        }));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getMessageHistoryByIds(Map<String, ?> map, o40<? super NimResult<QChatGetMessageHistoryResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatMessageService().getMessageHistoryByIds(QChatExtensionKt.toQChatGetMessageHistoryByIdsParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatGetMessageHistoryResult, NimResult<QChatGetMessageHistoryResult>>() { // from class: com.netease.nimflutter.services.FLTQChatMessageService$getMessageHistoryByIds$2$1
            @Override // defpackage.e31
            public final NimResult<QChatGetMessageHistoryResult> invoke(QChatGetMessageHistoryResult qChatGetMessageHistoryResult) {
                return new NimResult<>(0, qChatGetMessageHistoryResult, null, new e31<QChatGetMessageHistoryResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatMessageService$getMessageHistoryByIds$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatGetMessageHistoryResult qChatGetMessageHistoryResult2) {
                        pn1.f(qChatGetMessageHistoryResult2, "it");
                        return QChatExtensionKt.toMap(qChatGetMessageHistoryResult2);
                    }
                }, 4, null);
            }
        }));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getMessageThreadInfos(Map<String, ?> map, o40<? super NimResult<QChatGetMessageThreadInfosResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatMessageService().getMessageThreadInfos(toQChatGetMessageThreadInfosParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatGetMessageThreadInfosResult, NimResult<QChatGetMessageThreadInfosResult>>() { // from class: com.netease.nimflutter.services.FLTQChatMessageService$getMessageThreadInfos$2$1
            {
                super(1);
            }

            @Override // defpackage.e31
            public final NimResult<QChatGetMessageThreadInfosResult> invoke(QChatGetMessageThreadInfosResult qChatGetMessageThreadInfosResult) {
                final FLTQChatMessageService fLTQChatMessageService = this.this$0;
                return new NimResult<>(0, qChatGetMessageThreadInfosResult, null, new e31<QChatGetMessageThreadInfosResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatMessageService$getMessageThreadInfos$2$1.1
                    {
                        super(1);
                    }

                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatGetMessageThreadInfosResult qChatGetMessageThreadInfosResult2) {
                        pn1.f(qChatGetMessageThreadInfosResult2, "it");
                        return fLTQChatMessageService.toMap(qChatGetMessageThreadInfosResult2);
                    }
                }, 4, null);
            }
        }));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final QChatMessageService getQChatMessageService() {
        Object value = this.qChatMessageService$delegate.getValue();
        pn1.e(value, "<get-qChatMessageService>(...)");
        return (QChatMessageService) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getQuickComments(Map<String, ?> map, o40<? super NimResult<QChatGetQuickCommentsResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatMessageService().getQuickComments(toQChatGetQuickCommentsParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatGetQuickCommentsResult, NimResult<QChatGetQuickCommentsResult>>() { // from class: com.netease.nimflutter.services.FLTQChatMessageService$getQuickComments$2$1
            {
                super(1);
            }

            @Override // defpackage.e31
            public final NimResult<QChatGetQuickCommentsResult> invoke(QChatGetQuickCommentsResult qChatGetQuickCommentsResult) {
                final FLTQChatMessageService fLTQChatMessageService = this.this$0;
                return new NimResult<>(0, qChatGetQuickCommentsResult, null, new e31<QChatGetQuickCommentsResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatMessageService$getQuickComments$2$1.1
                    {
                        super(1);
                    }

                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatGetQuickCommentsResult qChatGetQuickCommentsResult2) {
                        pn1.f(qChatGetQuickCommentsResult2, "it");
                        return fLTQChatMessageService.toMap(qChatGetQuickCommentsResult2);
                    }
                }, 4, null);
            }
        }));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getReferMessages(Map<String, ?> map, o40<? super NimResult<QChatGetReferMessagesResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatMessageService().getReferMessages(toQChatGetReferMessagesParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatGetReferMessagesResult, NimResult<QChatGetReferMessagesResult>>() { // from class: com.netease.nimflutter.services.FLTQChatMessageService$getReferMessages$2$1
            {
                super(1);
            }

            @Override // defpackage.e31
            public final NimResult<QChatGetReferMessagesResult> invoke(QChatGetReferMessagesResult qChatGetReferMessagesResult) {
                final FLTQChatMessageService fLTQChatMessageService = this.this$0;
                return new NimResult<>(0, qChatGetReferMessagesResult, null, new e31<QChatGetReferMessagesResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatMessageService$getReferMessages$2$1.1
                    {
                        super(1);
                    }

                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatGetReferMessagesResult qChatGetReferMessagesResult2) {
                        pn1.f(qChatGetReferMessagesResult2, "it");
                        return fLTQChatMessageService.toMap(qChatGetReferMessagesResult2);
                    }
                }, 4, null);
            }
        }));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getThreadMessages(Map<String, ?> map, o40<? super NimResult<QChatGetThreadMessagesResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatMessageService().getThreadMessages(toQChatGetThreadMessagesParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatGetThreadMessagesResult, NimResult<QChatGetThreadMessagesResult>>() { // from class: com.netease.nimflutter.services.FLTQChatMessageService$getThreadMessages$2$1
            {
                super(1);
            }

            @Override // defpackage.e31
            public final NimResult<QChatGetThreadMessagesResult> invoke(QChatGetThreadMessagesResult qChatGetThreadMessagesResult) {
                final FLTQChatMessageService fLTQChatMessageService = this.this$0;
                return new NimResult<>(0, qChatGetThreadMessagesResult, null, new e31<QChatGetThreadMessagesResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatMessageService$getThreadMessages$2$1.1
                    {
                        super(1);
                    }

                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatGetThreadMessagesResult qChatGetThreadMessagesResult2) {
                        pn1.f(qChatGetThreadMessagesResult2, "it");
                        return fLTQChatMessageService.toMap(qChatGetThreadMessagesResult2);
                    }
                }, 4, null);
            }
        }));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object markMessageRead(Map<String, ?> map, o40<? super NimResult> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatMessageService().markMessageRead(QChatExtensionKt.toQChatMarkMessageReadParam(map)).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object markSystemNotificationsRead(Map<String, ?> map, o40<? super NimResult> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatMessageService().markSystemNotificationsRead(QChatExtensionKt.toQChatMarkSystemNotificationsReadParam(map)).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object removeQuickComment(Map<String, ?> map, o40<? super NimResult> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatMessageService().removeQuickComment(toQChatRemoveQuickCommentParam(map)).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object replyMessage(Map<String, ?> map, o40<? super NimResult<QChatSendMessageResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatMessageService().replyMessage(toQChatReplyMessageParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatSendMessageResult, NimResult<QChatSendMessageResult>>() { // from class: com.netease.nimflutter.services.FLTQChatMessageService$replyMessage$2$1
            @Override // defpackage.e31
            public final NimResult<QChatSendMessageResult> invoke(QChatSendMessageResult qChatSendMessageResult) {
                return new NimResult<>(0, qChatSendMessageResult, null, new e31<QChatSendMessageResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatMessageService$replyMessage$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatSendMessageResult qChatSendMessageResult2) {
                        pn1.f(qChatSendMessageResult2, "it");
                        return QChatExtensionKt.toMap(qChatSendMessageResult2);
                    }
                }, 4, null);
            }
        }));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object resendMessage(Map<String, ?> map, o40<? super NimResult<QChatSendMessageResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatMessageService().resendMessage(QChatExtensionKt.toQChatResendMessageParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatSendMessageResult, NimResult<QChatSendMessageResult>>() { // from class: com.netease.nimflutter.services.FLTQChatMessageService$resendMessage$2$1
            @Override // defpackage.e31
            public final NimResult<QChatSendMessageResult> invoke(QChatSendMessageResult qChatSendMessageResult) {
                return new NimResult<>(0, qChatSendMessageResult, null, new e31<QChatSendMessageResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatMessageService$resendMessage$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatSendMessageResult qChatSendMessageResult2) {
                        pn1.f(qChatSendMessageResult2, "it");
                        return QChatExtensionKt.toMap(qChatSendMessageResult2);
                    }
                }, 4, null);
            }
        }));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object resendSystemNotification(Map<String, ?> map, o40<? super NimResult<QChatSendSystemNotificationResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatMessageService().resendSystemNotification(QChatExtensionKt.toQChatResendSystemNotificationParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatSendSystemNotificationResult, NimResult<QChatSendSystemNotificationResult>>() { // from class: com.netease.nimflutter.services.FLTQChatMessageService$resendSystemNotification$2$1
            @Override // defpackage.e31
            public final NimResult<QChatSendSystemNotificationResult> invoke(QChatSendSystemNotificationResult qChatSendSystemNotificationResult) {
                return new NimResult<>(0, qChatSendSystemNotificationResult, null, new e31<QChatSendSystemNotificationResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatMessageService$resendSystemNotification$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatSendSystemNotificationResult qChatSendSystemNotificationResult2) {
                        pn1.f(qChatSendSystemNotificationResult2, "it");
                        return QChatExtensionKt.toMap(qChatSendSystemNotificationResult2);
                    }
                }, 4, null);
            }
        }));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object revokeMessage(Map<String, ?> map, o40<? super NimResult<QChatRevokeMessageResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatMessageService().revokeMessage(QChatExtensionKt.toQChatRevokeMessageParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatRevokeMessageResult, NimResult<QChatRevokeMessageResult>>() { // from class: com.netease.nimflutter.services.FLTQChatMessageService$revokeMessage$2$1
            @Override // defpackage.e31
            public final NimResult<QChatRevokeMessageResult> invoke(QChatRevokeMessageResult qChatRevokeMessageResult) {
                return new NimResult<>(0, qChatRevokeMessageResult, null, new e31<QChatRevokeMessageResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatMessageService$revokeMessage$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatRevokeMessageResult qChatRevokeMessageResult2) {
                        pn1.f(qChatRevokeMessageResult2, "it");
                        return QChatExtensionKt.toMap(qChatRevokeMessageResult2);
                    }
                }, 4, null);
            }
        }));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object searchMsgByPage(Map<String, ?> map, o40<? super NimResult<QChatSearchMsgByPageResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatMessageService().searchMsgByPage(toQChatSearchMsgByPageParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatSearchMsgByPageResult, NimResult<QChatSearchMsgByPageResult>>() { // from class: com.netease.nimflutter.services.FLTQChatMessageService$searchMsgByPage$2$1
            {
                super(1);
            }

            @Override // defpackage.e31
            public final NimResult<QChatSearchMsgByPageResult> invoke(QChatSearchMsgByPageResult qChatSearchMsgByPageResult) {
                final FLTQChatMessageService fLTQChatMessageService = this.this$0;
                return new NimResult<>(0, qChatSearchMsgByPageResult, null, new e31<QChatSearchMsgByPageResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatMessageService$searchMsgByPage$2$1.1
                    {
                        super(1);
                    }

                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatSearchMsgByPageResult qChatSearchMsgByPageResult2) {
                        pn1.f(qChatSearchMsgByPageResult2, "it");
                        return fLTQChatMessageService.toMap(qChatSearchMsgByPageResult2);
                    }
                }, 4, null);
            }
        }));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object sendMessage(Map<String, ?> map, o40<? super NimResult<QChatSendMessageResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatMessageService().sendMessage(QChatExtensionKt.toQChatSendMessageParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatSendMessageResult, NimResult<QChatSendMessageResult>>() { // from class: com.netease.nimflutter.services.FLTQChatMessageService$sendMessage$2$1
            @Override // defpackage.e31
            public final NimResult<QChatSendMessageResult> invoke(QChatSendMessageResult qChatSendMessageResult) {
                return new NimResult<>(0, qChatSendMessageResult, null, new e31<QChatSendMessageResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatMessageService$sendMessage$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatSendMessageResult qChatSendMessageResult2) {
                        pn1.f(qChatSendMessageResult2, "it");
                        return QChatExtensionKt.toMap(qChatSendMessageResult2);
                    }
                }, 4, null);
            }
        }));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object sendSystemNotification(Map<String, ?> map, o40<? super NimResult<QChatSendSystemNotificationResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatMessageService().sendSystemNotification(QChatExtensionKt.toQChatSendSystemNotificationParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatSendSystemNotificationResult, NimResult<QChatSendSystemNotificationResult>>() { // from class: com.netease.nimflutter.services.FLTQChatMessageService$sendSystemNotification$2$1
            @Override // defpackage.e31
            public final NimResult<QChatSendSystemNotificationResult> invoke(QChatSendSystemNotificationResult qChatSendSystemNotificationResult) {
                return new NimResult<>(0, qChatSendSystemNotificationResult, null, new e31<QChatSendSystemNotificationResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatMessageService$sendSystemNotification$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatSendSystemNotificationResult qChatSendSystemNotificationResult2) {
                        pn1.f(qChatSendSystemNotificationResult2, "it");
                        return QChatExtensionKt.toMap(qChatSendSystemNotificationResult2);
                    }
                }, 4, null);
            }
        }));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object sendTypingEvent(Map<String, ?> map, o40<? super NimResult<QChatSendTypingEventResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatMessageService().sendTypingEvent(toQChatSendTypingEventParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatSendTypingEventResult, NimResult<QChatSendTypingEventResult>>() { // from class: com.netease.nimflutter.services.FLTQChatMessageService$sendTypingEvent$2$1
            {
                super(1);
            }

            @Override // defpackage.e31
            public final NimResult<QChatSendTypingEventResult> invoke(QChatSendTypingEventResult qChatSendTypingEventResult) {
                final FLTQChatMessageService fLTQChatMessageService = this.this$0;
                return new NimResult<>(0, qChatSendTypingEventResult, null, new e31<QChatSendTypingEventResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatMessageService$sendTypingEvent$2$1.1
                    {
                        super(1);
                    }

                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatSendTypingEventResult qChatSendTypingEventResult2) {
                        pn1.f(qChatSendTypingEventResult2, "it");
                        return fLTQChatMessageService.toMap(qChatSendTypingEventResult2);
                    }
                }, 4, null);
            }
        }));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final QChatAddQuickCommentParam toQChatAddQuickCommentParam(Map<String, ?> map) {
        Object obj = map.get("commentMessage");
        pn1.d(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, *>");
        QChatMessage qChatMessage = QChatExtensionKt.toQChatMessage((Map) obj);
        Object obj2 = map.get("type");
        pn1.d(obj2, "null cannot be cast to non-null type kotlin.Number");
        return new QChatAddQuickCommentParam(qChatMessage, ((Number) obj2).intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final QChatAreMentionedMeMessagesParam toQChatAreMentionedMeMessagesParam(Map<String, ?> map) {
        Object obj = map.get("messages");
        pn1.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.collections.Map<kotlin.String, *>?>");
        List<Map> list = (List) obj;
        ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list, 10));
        for (Map map2 : list) {
            arrayList.add(map2 != null ? QChatExtensionKt.toQChatMessage(map2) : null);
        }
        return new QChatAreMentionedMeMessagesParam(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final QChatGetLastMessageOfChannelsParam toQChatGetLastMessageOfChannelsParam(Map<String, ?> map) {
        Object obj = map.get("serverId");
        pn1.d(obj, "null cannot be cast to non-null type kotlin.Number");
        long jLongValue = ((Number) obj).longValue();
        Object obj2 = map.get("channelIds");
        pn1.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<*>");
        List list = (List) obj2;
        ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list, 10));
        for (Object obj3 : list) {
            pn1.d(obj3, "null cannot be cast to non-null type kotlin.Number");
            arrayList.add(Long.valueOf(((Number) obj3).longValue()));
        }
        return new QChatGetLastMessageOfChannelsParam(Long.valueOf(jLongValue), CollectionsKt___CollectionsKt.i0(arrayList));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final QChatGetMentionedMeMessagesParam toQChatGetMentionedMeMessagesParam(Map<String, ?> map) {
        Object obj = map.get("serverId");
        pn1.d(obj, "null cannot be cast to non-null type kotlin.Number");
        long jLongValue = ((Number) obj).longValue();
        Object obj2 = map.get(RemoteMessageConst.Notification.CHANNEL_ID);
        pn1.d(obj2, "null cannot be cast to non-null type kotlin.Number");
        QChatGetMentionedMeMessagesParam qChatGetMentionedMeMessagesParam = new QChatGetMentionedMeMessagesParam(jLongValue, ((Number) obj2).longValue());
        Number number = (Number) map.get("limit");
        qChatGetMentionedMeMessagesParam.setLimit(number != null ? Integer.valueOf(number.intValue()) : null);
        Number number2 = (Number) map.get("timetag");
        qChatGetMentionedMeMessagesParam.setTimetag(number2 != null ? Long.valueOf(number2.longValue()) : null);
        return qChatGetMentionedMeMessagesParam;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final QChatGetMessageThreadInfosParam toQChatGetMessageThreadInfosParam(Map<String, ?> map) {
        List listI0;
        Object obj = map.get("serverId");
        pn1.d(obj, "null cannot be cast to non-null type kotlin.Number");
        long jLongValue = ((Number) obj).longValue();
        Object obj2 = map.get(RemoteMessageConst.Notification.CHANNEL_ID);
        pn1.d(obj2, "null cannot be cast to non-null type kotlin.Number");
        long jLongValue2 = ((Number) obj2).longValue();
        List list = (List) map.get("msgList");
        if (list != null) {
            List list2 = list;
            ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list2, 10));
            for (Object obj3 : list2) {
                pn1.d(obj3, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, *>");
                arrayList.add(QChatExtensionKt.toQChatMessage((Map) obj3));
            }
            listI0 = CollectionsKt___CollectionsKt.i0(arrayList);
        } else {
            listI0 = null;
        }
        return new QChatGetMessageThreadInfosParam(jLongValue, jLongValue2, listI0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final QChatGetQuickCommentsParam toQChatGetQuickCommentsParam(Map<String, ?> map) {
        List listI0;
        Object obj = map.get("serverId");
        pn1.d(obj, "null cannot be cast to non-null type kotlin.Number");
        long jLongValue = ((Number) obj).longValue();
        Object obj2 = map.get(RemoteMessageConst.Notification.CHANNEL_ID);
        pn1.d(obj2, "null cannot be cast to non-null type kotlin.Number");
        long jLongValue2 = ((Number) obj2).longValue();
        List list = (List) map.get("msgList");
        if (list != null) {
            List list2 = list;
            ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list2, 10));
            for (Object obj3 : list2) {
                pn1.d(obj3, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, *>");
                arrayList.add(QChatExtensionKt.toQChatMessage((Map) obj3));
            }
            listI0 = CollectionsKt___CollectionsKt.i0(arrayList);
        } else {
            listI0 = null;
        }
        return new QChatGetQuickCommentsParam(jLongValue, jLongValue2, listI0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final QChatGetReferMessagesParam toQChatGetReferMessagesParam(Map<String, ?> map) {
        Object obj = map.get("message");
        pn1.d(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, *>");
        QChatMessage qChatMessage = QChatExtensionKt.toQChatMessage((Map) obj);
        Object obj2 = map.get("referType");
        pn1.d(obj2, "null cannot be cast to non-null type kotlin.String");
        return new QChatGetReferMessagesParam(qChatMessage, FLTQChatConvertKt.stringToQChatMessageReferType((String) obj2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final QChatGetThreadMessagesParam toQChatGetThreadMessagesParam(Map<String, ?> map) {
        Object obj = map.get("message");
        pn1.d(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, *>");
        QChatMessage qChatMessage = QChatExtensionKt.toQChatMessage((Map) obj);
        Map<String, ?> map2 = (Map) map.get("messageQueryOption");
        return new QChatGetThreadMessagesParam(qChatMessage, map2 != null ? toQChatMessageQueryOption(map2) : null);
    }

    private final QChatMessageQueryOption toQChatMessageQueryOption(Map<String, ?> map) {
        QChatMessageQueryOption qChatMessageQueryOption = new QChatMessageQueryOption();
        Number number = (Number) map.get("fromTime");
        if (number != null) {
            qChatMessageQueryOption.setFromTime(Long.valueOf(number.longValue()));
        }
        Number number2 = (Number) map.get("toTime");
        if (number2 != null) {
            qChatMessageQueryOption.setToTime(Long.valueOf(number2.longValue()));
        }
        Number number3 = (Number) map.get("excludeMessageId");
        if (number3 != null) {
            qChatMessageQueryOption.setExcludeMessageId(Long.valueOf(number3.longValue()));
        }
        Number number4 = (Number) map.get("limit");
        if (number4 != null) {
            qChatMessageQueryOption.setLimit(Integer.valueOf(number4.intValue()));
        }
        Boolean bool = (Boolean) map.get("reverse");
        if (bool != null) {
            qChatMessageQueryOption.setReverse(Boolean.valueOf(bool.booleanValue()));
        }
        return qChatMessageQueryOption;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final QChatRemoveQuickCommentParam toQChatRemoveQuickCommentParam(Map<String, ?> map) {
        Object obj = map.get("commentMessage");
        pn1.d(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, *>");
        QChatMessage qChatMessage = QChatExtensionKt.toQChatMessage((Map) obj);
        Object obj2 = map.get("type");
        pn1.d(obj2, "null cannot be cast to non-null type kotlin.Number");
        return new QChatRemoveQuickCommentParam(qChatMessage, ((Number) obj2).intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final QChatReplyMessageParam toQChatReplyMessageParam(Map<String, ?> map) {
        Object obj = map.get("message");
        pn1.d(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, *>");
        QChatSendMessageParam qChatSendMessageParam = QChatExtensionKt.toQChatSendMessageParam((Map) obj);
        Object obj2 = map.get("replyMessage");
        pn1.d(obj2, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, *>");
        return new QChatReplyMessageParam(qChatSendMessageParam, QChatExtensionKt.toQChatMessage((Map) obj2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final QChatSearchMsgByPageParam toQChatSearchMsgByPageParam(Map<String, ?> map) {
        ArrayList arrayList;
        Object obj = map.get("serverId");
        pn1.d(obj, "null cannot be cast to non-null type kotlin.Number");
        long jLongValue = ((Number) obj).longValue();
        Object obj2 = map.get("msgTypes");
        pn1.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<*>");
        List list = (List) obj2;
        ArrayList arrayList2 = new ArrayList(kotlin.collections.p.s(list, 10));
        for (Object obj3 : list) {
            pn1.d(obj3, "null cannot be cast to non-null type kotlin.String");
            arrayList2.add(FLTConvertKt.stringToMsgTypeEnum((String) obj3));
        }
        QChatSearchMsgByPageParam qChatSearchMsgByPageParam = new QChatSearchMsgByPageParam(jLongValue, CollectionsKt___CollectionsKt.i0(arrayList2));
        qChatSearchMsgByPageParam.setKeyword((String) map.get("keyword"));
        qChatSearchMsgByPageParam.setFromAccount((String) map.get("fromAccount"));
        Number number = (Number) map.get(RemoteMessageConst.Notification.CHANNEL_ID);
        qChatSearchMsgByPageParam.setChannelId(number != null ? Long.valueOf(number.longValue()) : null);
        Number number2 = (Number) map.get("fromTime");
        qChatSearchMsgByPageParam.setFromTime(number2 != null ? Long.valueOf(number2.longValue()) : null);
        Number number3 = (Number) map.get("toTime");
        qChatSearchMsgByPageParam.setToTime(number3 != null ? Long.valueOf(number3.longValue()) : null);
        List list2 = (List) map.get("subTypes");
        if (list2 != null) {
            List list3 = list2;
            arrayList = new ArrayList(kotlin.collections.p.s(list3, 10));
            for (Object obj4 : list3) {
                pn1.d(obj4, "null cannot be cast to non-null type kotlin.Number");
                arrayList.add(Integer.valueOf(((Number) obj4).intValue()));
            }
        } else {
            arrayList = null;
        }
        qChatSearchMsgByPageParam.setSubTypes(arrayList);
        qChatSearchMsgByPageParam.setIncludeSelf((Boolean) map.get("isIncludeSelf"));
        qChatSearchMsgByPageParam.setOrder((Boolean) map.get("order"));
        Number number4 = (Number) map.get("limit");
        qChatSearchMsgByPageParam.setLimit(number4 != null ? Integer.valueOf(number4.intValue()) : null);
        qChatSearchMsgByPageParam.setCursor((String) map.get("cursor"));
        qChatSearchMsgByPageParam.setSort(FLTQChatConvertKt.stringToQChatMessageSearchSortEnum((String) map.get("sort")));
        return qChatSearchMsgByPageParam;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final QChatSendTypingEventParam toQChatSendTypingEventParam(Map<String, ?> map) {
        Object obj = map.get("serverId");
        pn1.d(obj, "null cannot be cast to non-null type kotlin.Number");
        long jLongValue = ((Number) obj).longValue();
        Object obj2 = map.get(RemoteMessageConst.Notification.CHANNEL_ID);
        pn1.d(obj2, "null cannot be cast to non-null type kotlin.Number");
        QChatSendTypingEventParam qChatSendTypingEventParam = new QChatSendTypingEventParam(jLongValue, ((Number) obj2).longValue());
        qChatSendTypingEventParam.setExtension((Map) map.get("extension"));
        return qChatSendTypingEventParam;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object updateMessage(Map<String, ?> map, o40<? super NimResult<QChatUpdateMessageResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatMessageService().updateMessage(QChatExtensionKt.toQChatUpdateMessageParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatUpdateMessageResult, NimResult<QChatUpdateMessageResult>>() { // from class: com.netease.nimflutter.services.FLTQChatMessageService$updateMessage$2$1
            @Override // defpackage.e31
            public final NimResult<QChatUpdateMessageResult> invoke(QChatUpdateMessageResult qChatUpdateMessageResult) {
                return new NimResult<>(0, qChatUpdateMessageResult, null, new e31<QChatUpdateMessageResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatMessageService$updateMessage$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatUpdateMessageResult qChatUpdateMessageResult2) {
                        pn1.f(qChatUpdateMessageResult2, "it");
                        return QChatExtensionKt.toMap(qChatUpdateMessageResult2);
                    }
                }, 4, null);
            }
        }));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object updateSystemNotification(Map<String, ?> map, o40<? super NimResult<QChatUpdateSystemNotificationResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatMessageService().updateSystemNotification(QChatExtensionKt.toQChatUpdateSystemNotificationParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatUpdateSystemNotificationResult, NimResult<QChatUpdateSystemNotificationResult>>() { // from class: com.netease.nimflutter.services.FLTQChatMessageService$updateSystemNotification$2$1
            @Override // defpackage.e31
            public final NimResult<QChatUpdateSystemNotificationResult> invoke(QChatUpdateSystemNotificationResult qChatUpdateSystemNotificationResult) {
                return new NimResult<>(0, qChatUpdateSystemNotificationResult, null, new e31<QChatUpdateSystemNotificationResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatMessageService$updateSystemNotification$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatUpdateSystemNotificationResult qChatUpdateSystemNotificationResult2) {
                        pn1.f(qChatUpdateSystemNotificationResult2, "it");
                        return QChatExtensionKt.toMap(qChatUpdateSystemNotificationResult2);
                    }
                }, 4, null);
            }
        }));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    @Override // com.netease.nimflutter.FLTService
    public String getServiceName() {
        return this.serviceName;
    }

    public final Map<String, Object> toMap(QChatGetReferMessagesResult qChatGetReferMessagesResult) {
        pn1.f(qChatGetReferMessagesResult, "<this>");
        Pair[] pairArr = new Pair[2];
        QChatMessage replyMessage = qChatGetReferMessagesResult.getReplyMessage();
        pairArr[0] = k14.a("replyMessage", replyMessage != null ? QChatExtensionKt.toMap(replyMessage) : null);
        QChatMessage threadMessage = qChatGetReferMessagesResult.getThreadMessage();
        pairArr[1] = k14.a("threadMessage", threadMessage != null ? QChatExtensionKt.toMap(threadMessage) : null);
        return b0.k(pairArr);
    }

    public final Map<String, Object> toMap(QChatGetThreadMessagesResult qChatGetThreadMessagesResult) {
        pn1.f(qChatGetThreadMessagesResult, "<this>");
        Pair[] pairArr = new Pair[3];
        QChatMessage threadMessage = qChatGetThreadMessagesResult.getThreadMessage();
        List listI0 = null;
        pairArr[0] = k14.a("threadMessage", threadMessage != null ? QChatExtensionKt.toMap(threadMessage) : null);
        QChatMessageThreadInfo threadInfo = qChatGetThreadMessagesResult.getThreadInfo();
        pairArr[1] = k14.a("threadInfo", threadInfo != null ? toMap(threadInfo) : null);
        List<QChatMessage> messages = qChatGetThreadMessagesResult.getMessages();
        if (messages != null) {
            List<QChatMessage> list = messages;
            ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list, 10));
            for (QChatMessage qChatMessage : list) {
                pn1.e(qChatMessage, "it");
                arrayList.add(QChatExtensionKt.toMap(qChatMessage));
            }
            listI0 = CollectionsKt___CollectionsKt.i0(arrayList);
        }
        pairArr[2] = k14.a("messages", listI0);
        return b0.k(pairArr);
    }

    public final Map<String, Object> toMap(QChatMessageThreadInfo qChatMessageThreadInfo) {
        pn1.f(qChatMessageThreadInfo, "<this>");
        return b0.k(k14.a("total", Integer.valueOf(qChatMessageThreadInfo.getTotal())), k14.a("lastMsgTime", Long.valueOf(qChatMessageThreadInfo.getLastMsgTime())));
    }

    public final Map<String, Object> toMap(QChatGetMessageThreadInfosResult qChatGetMessageThreadInfosResult) {
        LinkedHashMap linkedHashMap;
        pn1.f(qChatGetMessageThreadInfosResult, "<this>");
        Map<String, QChatMessageThreadInfo> messageThreadInfoMap = qChatGetMessageThreadInfosResult.getMessageThreadInfoMap();
        if (messageThreadInfoMap != null) {
            linkedHashMap = new LinkedHashMap(a0.e(messageThreadInfoMap.size()));
            Iterator<T> it = messageThreadInfoMap.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                Object value = entry.getValue();
                pn1.e(value, "it.value");
                linkedHashMap.put(key, toMap((QChatMessageThreadInfo) value));
            }
        } else {
            linkedHashMap = null;
        }
        return a0.f(k14.a("messageThreadInfoMap", linkedHashMap));
    }

    public final Map<String, Object> toMap(QChatGetQuickCommentsResult qChatGetQuickCommentsResult) {
        LinkedHashMap linkedHashMap;
        pn1.f(qChatGetQuickCommentsResult, "<this>");
        Map<Long, QChatMessageQuickCommentDetail> messageQuickCommentDetailMap = qChatGetQuickCommentsResult.getMessageQuickCommentDetailMap();
        if (messageQuickCommentDetailMap != null) {
            linkedHashMap = new LinkedHashMap(a0.e(messageQuickCommentDetailMap.size()));
            Iterator<T> it = messageQuickCommentDetailMap.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                Object value = entry.getValue();
                pn1.e(value, "it.value");
                linkedHashMap.put(key, toMap((QChatMessageQuickCommentDetail) value));
            }
        } else {
            linkedHashMap = null;
        }
        return a0.f(k14.a("messageQuickCommentDetailMap", linkedHashMap));
    }

    public final Map<String, Object> toMap(QChatMessageQuickCommentDetail qChatMessageQuickCommentDetail) {
        List listI0;
        pn1.f(qChatMessageQuickCommentDetail, "<this>");
        Pair[] pairArr = new Pair[6];
        pairArr[0] = k14.a("serverId", qChatMessageQuickCommentDetail.getServerId());
        pairArr[1] = k14.a(RemoteMessageConst.Notification.CHANNEL_ID, qChatMessageQuickCommentDetail.getChannelId());
        pairArr[2] = k14.a("msgIdServer", qChatMessageQuickCommentDetail.getMsgIdServer());
        pairArr[3] = k14.a("totalCount", Integer.valueOf(qChatMessageQuickCommentDetail.getTotalCount()));
        pairArr[4] = k14.a("lastUpdateTime", Long.valueOf(qChatMessageQuickCommentDetail.getLastUpdateTime()));
        List<QChatQuickCommentDetail> details = qChatMessageQuickCommentDetail.getDetails();
        if (details != null) {
            List<QChatQuickCommentDetail> list = details;
            ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list, 10));
            for (QChatQuickCommentDetail qChatQuickCommentDetail : list) {
                pn1.e(qChatQuickCommentDetail, "it");
                arrayList.add(toMap(qChatQuickCommentDetail));
            }
            listI0 = CollectionsKt___CollectionsKt.i0(arrayList);
        } else {
            listI0 = null;
        }
        pairArr[5] = k14.a("details", listI0);
        return b0.k(pairArr);
    }

    public final Map<String, Object> toMap(QChatQuickCommentDetail qChatQuickCommentDetail) {
        pn1.f(qChatQuickCommentDetail, "<this>");
        return b0.k(k14.a("type", Integer.valueOf(qChatQuickCommentDetail.getType())), k14.a("count", Integer.valueOf(qChatQuickCommentDetail.getCount())), k14.a("hasSelf", Boolean.valueOf(qChatQuickCommentDetail.hasSelf())), k14.a("severalAccids", qChatQuickCommentDetail.getSeveralAccids()));
    }

    public final Map<String, Object> toMap(QChatMessageCache qChatMessageCache) {
        pn1.f(qChatMessageCache, "<this>");
        Pair[] pairArr = new Pair[4];
        QChatMessage message = qChatMessageCache.getMessage();
        pairArr[0] = k14.a("message", message != null ? QChatExtensionKt.toMap(message) : null);
        QChatMessage replyMessage = qChatMessageCache.getReplyMessage();
        pairArr[1] = k14.a("replyMessage", replyMessage != null ? QChatExtensionKt.toMap(replyMessage) : null);
        QChatMessage threadMessage = qChatMessageCache.getThreadMessage();
        pairArr[2] = k14.a("threadMessage", threadMessage != null ? QChatExtensionKt.toMap(threadMessage) : null);
        QChatMessageQuickCommentDetail messageQuickCommentDetail = qChatMessageCache.getMessageQuickCommentDetail();
        pairArr[3] = k14.a("messageQuickCommentDetail", messageQuickCommentDetail != null ? toMap(messageQuickCommentDetail) : null);
        return b0.k(pairArr);
    }

    public final Map<String, Object> toMap(QChatGetLastMessageOfChannelsResult qChatGetLastMessageOfChannelsResult) {
        LinkedHashMap linkedHashMap;
        pn1.f(qChatGetLastMessageOfChannelsResult, "<this>");
        Map<Long, QChatMessage> channelMsgMap = qChatGetLastMessageOfChannelsResult.getChannelMsgMap();
        if (channelMsgMap != null) {
            linkedHashMap = new LinkedHashMap(a0.e(channelMsgMap.size()));
            Iterator<T> it = channelMsgMap.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                Object value = entry.getValue();
                pn1.e(value, "it.value");
                linkedHashMap.put(key, QChatExtensionKt.toMap((QChatMessage) value));
            }
        } else {
            linkedHashMap = null;
        }
        return a0.f(k14.a("channelMsgMap", linkedHashMap));
    }

    public final Map<String, Object> toMap(QChatSearchMsgByPageResult qChatSearchMsgByPageResult) {
        List listI0;
        pn1.f(qChatSearchMsgByPageResult, "<this>");
        Pair[] pairArr = new Pair[3];
        List<QChatMessage> messages = qChatSearchMsgByPageResult.getMessages();
        if (messages != null) {
            List<QChatMessage> list = messages;
            ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list, 10));
            for (QChatMessage qChatMessage : list) {
                pn1.e(qChatMessage, "it");
                arrayList.add(QChatExtensionKt.toMap(qChatMessage));
            }
            listI0 = CollectionsKt___CollectionsKt.i0(arrayList);
        } else {
            listI0 = null;
        }
        pairArr[0] = k14.a("messages", listI0);
        pairArr[1] = k14.a("hasMore", Boolean.valueOf(qChatSearchMsgByPageResult.isHasMore()));
        pairArr[2] = k14.a("nextTimeTag", Long.valueOf(qChatSearchMsgByPageResult.getNextTimeTag()));
        return b0.k(pairArr);
    }

    public final Map<String, Object> toMap(QChatGetMentionedMeMessagesResult qChatGetMentionedMeMessagesResult) {
        List listI0;
        pn1.f(qChatGetMentionedMeMessagesResult, "<this>");
        Pair[] pairArr = new Pair[3];
        List<QChatMessage> messages = qChatGetMentionedMeMessagesResult.getMessages();
        if (messages != null) {
            List<QChatMessage> list = messages;
            ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list, 10));
            for (QChatMessage qChatMessage : list) {
                pn1.e(qChatMessage, "it");
                arrayList.add(QChatExtensionKt.toMap(qChatMessage));
            }
            listI0 = CollectionsKt___CollectionsKt.i0(arrayList);
        } else {
            listI0 = null;
        }
        pairArr[0] = k14.a("messages", listI0);
        pairArr[1] = k14.a("hasMore", Boolean.valueOf(qChatGetMentionedMeMessagesResult.isHasMore()));
        pairArr[2] = k14.a("nextTimeTag", Long.valueOf(qChatGetMentionedMeMessagesResult.getNextTimeTag()));
        return b0.k(pairArr);
    }

    public final Map<String, Object> toMap(QChatAreMentionedMeMessagesResult qChatAreMentionedMeMessagesResult) {
        pn1.f(qChatAreMentionedMeMessagesResult, "<this>");
        return a0.f(k14.a("result", qChatAreMentionedMeMessagesResult.getResult()));
    }

    public final Map<String, Object> toMap(QChatSendTypingEventResult qChatSendTypingEventResult) {
        pn1.f(qChatSendTypingEventResult, "<this>");
        QChatTypingEvent typingEvent = qChatSendTypingEventResult.getTypingEvent();
        pn1.e(typingEvent, "typingEvent");
        return a0.f(k14.a("typingEvent", toMap(typingEvent)));
    }

    public final Map<String, Object> toMap(QChatTypingEvent qChatTypingEvent) {
        pn1.f(qChatTypingEvent, "<this>");
        return b0.k(k14.a("serverId", Long.valueOf(qChatTypingEvent.getServerId())), k14.a(RemoteMessageConst.Notification.CHANNEL_ID, Long.valueOf(qChatTypingEvent.getChannelId())), k14.a("fromAccount", qChatTypingEvent.getFromAccount()), k14.a("fromNick", qChatTypingEvent.getFromNick()), k14.a("time", Long.valueOf(qChatTypingEvent.getTime())), k14.a("extension", qChatTypingEvent.getExtension()));
    }
}
