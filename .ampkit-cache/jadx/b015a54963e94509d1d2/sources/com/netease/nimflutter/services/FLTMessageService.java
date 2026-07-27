package com.netease.nimflutter.services;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.litepal_n.parser.LitePalParser;
import com.netease.nimflutter.ExtensionsKt;
import com.netease.nimflutter.FLTService;
import com.netease.nimflutter.NimCore;
import com.netease.nimflutter.NimResult;
import com.netease.nimflutter.ResultCallback;
import com.netease.nimflutter.SafeResult;
import com.netease.nimflutter.services.FLTMessageService;
import com.netease.nimlib.sdk.NIMClient;
import com.netease.nimlib.sdk.v2.V2NIMError;
import com.netease.nimlib.sdk.v2.V2NIMFailureCallback;
import com.netease.nimlib.sdk.v2.V2NIMProgressCallback;
import com.netease.nimlib.sdk.v2.V2NIMSuccessCallback;
import com.netease.nimlib.sdk.v2.message.V2NIMClearHistoryNotification;
import com.netease.nimlib.sdk.v2.message.V2NIMMessage;
import com.netease.nimlib.sdk.v2.message.V2NIMMessageDeletedNotification;
import com.netease.nimlib.sdk.v2.message.V2NIMMessageListener;
import com.netease.nimlib.sdk.v2.message.V2NIMMessagePinNotification;
import com.netease.nimlib.sdk.v2.message.V2NIMMessageQuickCommentNotification;
import com.netease.nimlib.sdk.v2.message.V2NIMMessageRevokeNotification;
import com.netease.nimlib.sdk.v2.message.V2NIMMessageService;
import com.netease.nimlib.sdk.v2.message.V2NIMP2PMessageReadReceipt;
import com.netease.nimlib.sdk.v2.message.V2NIMTeamMessageReadReceipt;
import com.netease.nimlib.sdk.v2.message.config.V2NIMMessageAntispamConfig;
import com.netease.nimlib.sdk.v2.message.config.V2NIMMessageConfig;
import com.netease.nimlib.sdk.v2.message.config.V2NIMMessagePushConfig;
import com.netease.nimlib.sdk.v2.message.config.V2NIMMessageRouteConfig;
import com.netease.nimlib.sdk.v2.message.params.V2NIMSendMessageParams;
import com.netease.nimlib.sdk.v2.message.result.V2NIMSendMessageResult;
import com.netease.nimlib.sdk.v2.utils.V2NIMConversationIdUtil;
import com.taobao.accs.utl.BaseMonitor;
import defpackage.c31;
import defpackage.e31;
import defpackage.j90;
import defpackage.k14;
import defpackage.k34;
import defpackage.o40;
import defpackage.p83;
import defpackage.pn1;
import defpackage.s14;
import defpackage.ut1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class FLTMessageService extends FLTService {
    private final ut1 msgService$delegate;
    private final FLTMessageService$onMessage$1 onMessage;
    private final String serviceName;
    private final String tag;

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTMessageService$1, reason: invalid class name */
    @j90(c = "com.netease.nimflutter.services.FLTMessageService$1", f = "FLTMessageService.kt", l = {}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements e31<o40<? super k34>, Object> {
        int label;

        AnonymousClass1(o40<? super AnonymousClass1> o40Var) {
            super(1, o40Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(o40<?> o40Var) {
            return FLTMessageService.this.new AnonymousClass1(o40Var);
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
            ((V2NIMMessageService) NIMClient.getService(V2NIMMessageService.class)).addMessageListener(FLTMessageService.this.onMessage);
            return k34.f23233a;
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTMessageService$cancelUploadAttachment$1, reason: invalid class name and case insensitive filesystem */
    static final class C07851 extends Lambda implements e31<V2NIMMessage, k34> {
        final /* synthetic */ ResultCallback<Void> $resultCallback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07851(ResultCallback<Void> resultCallback) {
            super(1);
            this.$resultCallback = resultCallback;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(ResultCallback resultCallback, Void r8) {
            pn1.f(resultCallback, "$resultCallback");
            resultCallback.result(new NimResult(0, null, null, null, 14, null));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$1(ResultCallback resultCallback, V2NIMError v2NIMError) {
            pn1.f(resultCallback, "$resultCallback");
            resultCallback.result(new NimResult(v2NIMError.getCode(), null, v2NIMError.getDesc(), null, 8, null));
        }

        @Override // defpackage.e31
        public /* bridge */ /* synthetic */ k34 invoke(V2NIMMessage v2NIMMessage) {
            invoke2(v2NIMMessage);
            return k34.f23233a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(V2NIMMessage v2NIMMessage) {
            pn1.f(v2NIMMessage, "it");
            V2NIMMessageService msgService = FLTMessageService.this.getMsgService();
            final ResultCallback<Void> resultCallback = this.$resultCallback;
            V2NIMSuccessCallback<Void> v2NIMSuccessCallback = new V2NIMSuccessCallback() { // from class: com.netease.nimflutter.services.g
                @Override // com.netease.nimlib.sdk.v2.V2NIMSuccessCallback
                public final void onSuccess(Object obj) {
                    FLTMessageService.C07851.invoke$lambda$0(resultCallback, (Void) obj);
                }
            };
            final ResultCallback<Void> resultCallback2 = this.$resultCallback;
            msgService.cancelMessageAttachmentUpload(v2NIMMessage, v2NIMSuccessCallback, new V2NIMFailureCallback() { // from class: com.netease.nimflutter.services.h
                @Override // com.netease.nimlib.sdk.v2.V2NIMFailureCallback
                public final void onFailure(V2NIMError v2NIMError) {
                    FLTMessageService.C07851.invoke$lambda$1(resultCallback2, v2NIMError);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTMessageService$sendMessageReceipt$1, reason: invalid class name and case insensitive filesystem */
    static final class C07871 extends Lambda implements e31<V2NIMMessage, k34> {
        final /* synthetic */ ResultCallback<Void> $resultCallback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07871(ResultCallback<Void> resultCallback) {
            super(1);
            this.$resultCallback = resultCallback;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(ResultCallback resultCallback, Void r8) {
            pn1.f(resultCallback, "$resultCallback");
            resultCallback.result(new NimResult(0, null, null, null, 14, null));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$1(ResultCallback resultCallback, V2NIMError v2NIMError) {
            pn1.f(resultCallback, "$resultCallback");
            resultCallback.result(new NimResult(v2NIMError.getCode(), null, v2NIMError.getDesc(), null, 8, null));
        }

        @Override // defpackage.e31
        public /* bridge */ /* synthetic */ k34 invoke(V2NIMMessage v2NIMMessage) {
            invoke2(v2NIMMessage);
            return k34.f23233a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(V2NIMMessage v2NIMMessage) {
            pn1.f(v2NIMMessage, "it");
            V2NIMMessageService msgService = FLTMessageService.this.getMsgService();
            final ResultCallback<Void> resultCallback = this.$resultCallback;
            V2NIMSuccessCallback<Void> v2NIMSuccessCallback = new V2NIMSuccessCallback() { // from class: com.netease.nimflutter.services.i
                @Override // com.netease.nimlib.sdk.v2.V2NIMSuccessCallback
                public final void onSuccess(Object obj) {
                    FLTMessageService.C07871.invoke$lambda$0(resultCallback, (Void) obj);
                }
            };
            final ResultCallback<Void> resultCallback2 = this.$resultCallback;
            msgService.sendP2PMessageReceipt(v2NIMMessage, v2NIMSuccessCallback, new V2NIMFailureCallback() { // from class: com.netease.nimflutter.services.j
                @Override // com.netease.nimlib.sdk.v2.V2NIMFailureCallback
                public final void onFailure(V2NIMError v2NIMError) {
                    FLTMessageService.C07871.invoke$lambda$1(resultCallback2, v2NIMError);
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.netease.nimflutter.services.FLTMessageService$onMessage$1] */
    public FLTMessageService(Context context, NimCore nimCore) {
        super(context, nimCore);
        pn1.f(context, "applicationContext");
        pn1.f(nimCore, "nimCore");
        this.tag = "FLTMessageService";
        this.serviceName = "MessageService";
        this.onMessage = new V2NIMMessageListener() { // from class: com.netease.nimflutter.services.FLTMessageService$onMessage$1
            @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageListener
            public void onClearHistoryNotifications(List<? extends V2NIMClearHistoryNotification> list) {
                pn1.f(list, LitePalParser.NODE_LIST);
            }

            @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageListener
            public void onMessageDeletedNotifications(List<? extends V2NIMMessageDeletedNotification> list) {
                pn1.f(list, LitePalParser.NODE_LIST);
            }

            @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageListener
            public void onMessagePinNotification(V2NIMMessagePinNotification v2NIMMessagePinNotification) {
                pn1.f(v2NIMMessagePinNotification, "v2NIMMessagePinNotification");
            }

            @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageListener
            public void onMessageQuickCommentNotification(V2NIMMessageQuickCommentNotification v2NIMMessageQuickCommentNotification) {
                pn1.f(v2NIMMessageQuickCommentNotification, "v2NIMMessageQuickCommentNotification");
            }

            @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageListener
            public void onMessageRevokeNotifications(List<? extends V2NIMMessageRevokeNotification> list) {
                pn1.f(list, LitePalParser.NODE_LIST);
                if (!list.isEmpty()) {
                    List<? extends V2NIMMessageRevokeNotification> list2 = list;
                    FLTMessageService fLTMessageService = this.this$0;
                    ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list2, 10));
                    Iterator<T> it = list2.iterator();
                    while (it.hasNext()) {
                        FLTService.notifyEvent$default(fLTMessageService, "onMessageRevoked", ExtensionsKt.toMap((V2NIMMessageRevokeNotification) it.next()), null, 4, null);
                        arrayList.add(k34.f23233a);
                    }
                }
            }

            @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageListener
            public void onReceiveMessages(List<? extends V2NIMMessage> list) {
                pn1.f(list, "messageList");
                FLTMessageService fLTMessageService = this.this$0;
                System.out.println((Object) ("onMessage messageList = " + list));
                Pair[] pairArr = new Pair[1];
                List<? extends V2NIMMessage> list2 = list;
                ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list2, 10));
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(ExtensionsKt.toMap((V2NIMMessage) it.next(), false));
                }
                pairArr[0] = k14.a("messageList", CollectionsKt___CollectionsKt.i0(arrayList));
                FLTService.notifyEvent$default(fLTMessageService, "onReceiveMessages", b0.l(pairArr), null, 4, null);
            }

            @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageListener
            public void onReceiveP2PMessageReadReceipts(List<? extends V2NIMP2PMessageReadReceipt> list) {
                pn1.f(list, LitePalParser.NODE_LIST);
            }

            @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageListener
            public void onReceiveTeamMessageReadReceipts(List<? extends V2NIMTeamMessageReadReceipt> list) {
                pn1.f(list, LitePalParser.NODE_LIST);
            }

            @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageListener
            public void onSendMessage(V2NIMMessage v2NIMMessage) {
                FLTMessageService fLTMessageService = this.this$0;
                pn1.c(v2NIMMessage);
                FLTService.notifyEvent$default(fLTMessageService, "onMessageStatus", ExtensionsKt.toMap(v2NIMMessage, false), null, 4, null);
            }
        };
        this.msgService$delegate = kotlin.b.a(new c31<V2NIMMessageService>() { // from class: com.netease.nimflutter.services.FLTMessageService$msgService$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // defpackage.c31
            public final V2NIMMessageService invoke() {
                return (V2NIMMessageService) NIMClient.getService(V2NIMMessageService.class);
            }
        });
        nimCore.onInitialized(new AnonymousClass1(null));
    }

    private final void cancelUploadAttachment(Map<String, ?> map, ResultCallback<Void> resultCallback) {
        getMessageList(map, new C07851(resultCallback), resultCallback);
    }

    private final void createMessage(Map<String, ?> map, ResultCallback<V2NIMMessage> resultCallback) {
        MessageHelper messageHelper = MessageHelper.INSTANCE;
        V2NIMMessage v2NIMMessageCreateMessage = messageHelper.createMessage(map);
        if (v2NIMMessageCreateMessage == null) {
            resultCallback.result(new NimResult<>(-1, null, "create message error!", null, 10, null));
        } else {
            messageHelper.addCacheMessage(v2NIMMessageCreateMessage);
            resultCallback.result(new NimResult<>(0, v2NIMMessageCreateMessage, null, new e31<V2NIMMessage, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTMessageService.createMessage.1
                @Override // defpackage.e31
                public final Map<String, Object> invoke(V2NIMMessage v2NIMMessage) {
                    pn1.f(v2NIMMessage, "it");
                    return ExtensionsKt.toMap(v2NIMMessage, true);
                }
            }, 4, null));
        }
    }

    private final void getMessageList(Map<String, ?> map, final e31<? super V2NIMMessage, k34> e31Var, final ResultCallback<Void> resultCallback) {
        Object obj = map.get("messageClientId");
        if (obj == null) {
            resultCallback.result(new NimResult<>(-1, null, "messageClientId为空", null, 10, null));
        } else {
            getMsgService().getMessageListByIds(kotlin.collections.o.f((String) obj), new V2NIMSuccessCallback() { // from class: lt0
                @Override // com.netease.nimlib.sdk.v2.V2NIMSuccessCallback
                public final void onSuccess(Object obj2) {
                    FLTMessageService.getMessageList$lambda$8(e31Var, resultCallback, (List) obj2);
                }
            }, new V2NIMFailureCallback() { // from class: mt0
                @Override // com.netease.nimlib.sdk.v2.V2NIMFailureCallback
                public final void onFailure(V2NIMError v2NIMError) {
                    FLTMessageService.getMessageList$lambda$9(resultCallback, v2NIMError);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getMessageList$lambda$8(e31 e31Var, ResultCallback resultCallback, List list) {
        pn1.f(e31Var, "$callback");
        pn1.f(resultCallback, "$resultCallback");
        if (list.size() <= 0) {
            resultCallback.result(new NimResult(-1, null, "消息内容没有查询到", null, 8, null));
            return;
        }
        Object obj = list.get(0);
        pn1.e(obj, "it[0]");
        e31Var.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getMessageList$lambda$9(ResultCallback resultCallback, V2NIMError v2NIMError) {
        pn1.f(resultCallback, "$resultCallback");
        resultCallback.result(new NimResult(v2NIMError.getCode(), null, v2NIMError.getDesc(), null, 8, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final V2NIMMessageService getMsgService() {
        return (V2NIMMessageService) this.msgService$delegate.getValue();
    }

    private final void queryMessageListByUuid(Map<String, ?> map, final ResultCallback<Map<String, List<Map<String, Object>>>> resultCallback) {
        Object obj = map.get("uuidList");
        pn1.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
        getMsgService().getMessageListByIds((List) obj, new V2NIMSuccessCallback() { // from class: ft0
            @Override // com.netease.nimlib.sdk.v2.V2NIMSuccessCallback
            public final void onSuccess(Object obj2) {
                FLTMessageService.queryMessageListByUuid$lambda$11(resultCallback, (List) obj2);
            }
        }, new V2NIMFailureCallback() { // from class: gt0
            @Override // com.netease.nimlib.sdk.v2.V2NIMFailureCallback
            public final void onFailure(V2NIMError v2NIMError) {
                FLTMessageService.queryMessageListByUuid$lambda$12(resultCallback, v2NIMError);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void queryMessageListByUuid$lambda$11(ResultCallback resultCallback, List list) {
        pn1.f(resultCallback, "$resultCallback");
        pn1.e(list, "it");
        List<V2NIMMessage> list2 = list;
        ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list2, 10));
        for (V2NIMMessage v2NIMMessage : list2) {
            pn1.e(v2NIMMessage, "it");
            arrayList.add(ExtensionsKt.toMap(v2NIMMessage, false));
        }
        resultCallback.result(new NimResult(0, a0.f(k14.a("messageList", CollectionsKt___CollectionsKt.i0(arrayList))), null, null, 12, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void queryMessageListByUuid$lambda$12(ResultCallback resultCallback, V2NIMError v2NIMError) {
        pn1.f(resultCallback, "$resultCallback");
        resultCallback.result(new NimResult(v2NIMError.getCode(), null, v2NIMError.getDesc(), null, 8, null));
    }

    private final void sendMessage(final Map<String, ?> map, final ResultCallback<V2NIMMessage> resultCallback) {
        Boolean bool = (Boolean) map.get(BaseMonitor.COUNT_POINT_RESEND);
        if (bool != null ? bool.booleanValue() : false) {
            String str = (String) map.get("messageClientId");
            if (str == null) {
                str = "";
            }
            getMsgService().getMessageListByIds(kotlin.collections.o.f(str), new V2NIMSuccessCallback() { // from class: et0
                @Override // com.netease.nimlib.sdk.v2.V2NIMSuccessCallback
                public final void onSuccess(Object obj) {
                    FLTMessageService.sendMessage$lambda$3(map, this, resultCallback, (List) obj);
                }
            }, new V2NIMFailureCallback() { // from class: ht0
                @Override // com.netease.nimlib.sdk.v2.V2NIMFailureCallback
                public final void onFailure(V2NIMError v2NIMError) {
                    FLTMessageService.sendMessage$lambda$4(resultCallback, v2NIMError);
                }
            });
            return;
        }
        MessageHelper messageHelper = MessageHelper.INSTANCE;
        final V2NIMMessage v2NIMMessageConvertV2IMMessage = messageHelper.convertV2IMMessage(map);
        if (v2NIMMessageConvertV2IMMessage == null) {
            resultCallback.result(new NimResult<>(-1, null, "create message error!", null, 10, null));
            return;
        }
        Object obj = map.get("conversationId");
        pn1.d(obj, "null cannot be cast to non-null type kotlin.String");
        String strP2pConversationId = V2NIMConversationIdUtil.p2pConversationId((String) obj);
        messageHelper.removeCacheMessage(map);
        V2NIMSendMessageParams.V2NIMSendMessageParamsBuilder v2NIMSendMessageParamsBuilderBuilder = V2NIMSendMessageParams.V2NIMSendMessageParamsBuilder.builder();
        v2NIMSendMessageParamsBuilderBuilder.withMessageConfig((V2NIMMessageConfig) new MapModelConvertUtils().toModel(s14.c(map.get("messageConfig")), V2NIMMessageConfig.class));
        v2NIMSendMessageParamsBuilderBuilder.withAntispamConfig((V2NIMMessageAntispamConfig) new MapModelConvertUtils().toModel(s14.c(map.get("antispamConfig")), V2NIMMessageAntispamConfig.class));
        v2NIMSendMessageParamsBuilderBuilder.withPushConfig((V2NIMMessagePushConfig) new MapModelConvertUtils().toModel(s14.c(map.get("pushConfig")), V2NIMMessagePushConfig.class));
        v2NIMSendMessageParamsBuilderBuilder.withRouteConfig((V2NIMMessageRouteConfig) new MapModelConvertUtils().toModel(s14.c(map.get("routeConfig")), V2NIMMessageRouteConfig.class));
        Object obj2 = map.get("localExtension");
        v2NIMMessageConvertV2IMMessage.setLocalExtension(obj2 instanceof String ? (String) obj2 : null);
        Object obj3 = map.get("serverExtension");
        v2NIMMessageConvertV2IMMessage.setServerExtension(obj3 instanceof String ? (String) obj3 : null);
        getMsgService().sendMessage(v2NIMMessageConvertV2IMMessage, strP2pConversationId, v2NIMSendMessageParamsBuilderBuilder.build(), new V2NIMSuccessCallback() { // from class: it0
            @Override // com.netease.nimlib.sdk.v2.V2NIMSuccessCallback
            public final void onSuccess(Object obj4) {
                FLTMessageService.sendMessage$lambda$5(resultCallback, (V2NIMSendMessageResult) obj4);
            }
        }, new V2NIMFailureCallback() { // from class: jt0
            @Override // com.netease.nimlib.sdk.v2.V2NIMFailureCallback
            public final void onFailure(V2NIMError v2NIMError) {
                FLTMessageService.sendMessage$lambda$6(resultCallback, v2NIMError);
            }
        }, new V2NIMProgressCallback() { // from class: kt0
            @Override // com.netease.nimlib.sdk.v2.V2NIMProgressCallback
            public final void onProgress(int i) {
                FLTMessageService.sendMessage$lambda$7(this.f23711a, v2NIMMessageConvertV2IMMessage, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sendMessage$lambda$3(Map map, final FLTMessageService fLTMessageService, final ResultCallback resultCallback, List list) {
        pn1.f(map, "$arguments");
        pn1.f(fLTMessageService, "this$0");
        pn1.f(resultCallback, "$resultCallback");
        if (list.size() <= 0) {
            resultCallback.result(new NimResult(-1, null, "消息内容没有查询到", null, 8, null));
            return;
        }
        Object obj = list.get(0);
        pn1.e(obj, "it[0]");
        final V2NIMMessage v2NIMMessage = (V2NIMMessage) obj;
        Object obj2 = map.get("conversationId");
        pn1.d(obj2, "null cannot be cast to non-null type kotlin.String");
        String strP2pConversationId = V2NIMConversationIdUtil.p2pConversationId((String) obj2);
        V2NIMSendMessageParams.V2NIMSendMessageParamsBuilder v2NIMSendMessageParamsBuilderBuilder = V2NIMSendMessageParams.V2NIMSendMessageParamsBuilder.builder();
        v2NIMSendMessageParamsBuilderBuilder.withMessageConfig((V2NIMMessageConfig) new MapModelConvertUtils().toModel(s14.c(map.get("messageConfig")), V2NIMMessageConfig.class));
        v2NIMSendMessageParamsBuilderBuilder.withAntispamConfig((V2NIMMessageAntispamConfig) new MapModelConvertUtils().toModel(s14.c(map.get("antispamConfig")), V2NIMMessageAntispamConfig.class));
        v2NIMSendMessageParamsBuilderBuilder.withPushConfig((V2NIMMessagePushConfig) new MapModelConvertUtils().toModel(s14.c(map.get("pushConfig")), V2NIMMessagePushConfig.class));
        v2NIMSendMessageParamsBuilderBuilder.withRouteConfig((V2NIMMessageRouteConfig) new MapModelConvertUtils().toModel(s14.c(map.get("routeConfig")), V2NIMMessageRouteConfig.class));
        fLTMessageService.getMsgService().sendMessage(v2NIMMessage, strP2pConversationId, v2NIMSendMessageParamsBuilderBuilder.build(), new V2NIMSuccessCallback() { // from class: nt0
            @Override // com.netease.nimlib.sdk.v2.V2NIMSuccessCallback
            public final void onSuccess(Object obj3) {
                FLTMessageService.sendMessage$lambda$3$lambda$0(resultCallback, (V2NIMSendMessageResult) obj3);
            }
        }, new V2NIMFailureCallback() { // from class: ot0
            @Override // com.netease.nimlib.sdk.v2.V2NIMFailureCallback
            public final void onFailure(V2NIMError v2NIMError) {
                FLTMessageService.sendMessage$lambda$3$lambda$1(resultCallback, v2NIMError);
            }
        }, new V2NIMProgressCallback() { // from class: pt0
            @Override // com.netease.nimlib.sdk.v2.V2NIMProgressCallback
            public final void onProgress(int i) {
                FLTMessageService.sendMessage$lambda$3$lambda$2(this.f25313a, v2NIMMessage, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sendMessage$lambda$3$lambda$0(ResultCallback resultCallback, V2NIMSendMessageResult v2NIMSendMessageResult) {
        pn1.f(resultCallback, "$resultCallback");
        resultCallback.result(new NimResult(0, v2NIMSendMessageResult.getMessage(), null, new e31<V2NIMMessage, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTMessageService$sendMessage$1$1$1
            @Override // defpackage.e31
            public final Map<String, Object> invoke(V2NIMMessage v2NIMMessage) {
                pn1.f(v2NIMMessage, "it");
                return a0.f(k14.a("message", ExtensionsKt.toMap(v2NIMMessage, false)));
            }
        }, 4, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sendMessage$lambda$3$lambda$1(ResultCallback resultCallback, V2NIMError v2NIMError) {
        pn1.f(resultCallback, "$resultCallback");
        resultCallback.result(new NimResult(v2NIMError.getCode(), null, "send message failed!", null, 10, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sendMessage$lambda$3$lambda$2(FLTMessageService fLTMessageService, V2NIMMessage v2NIMMessage, int i) {
        pn1.f(fLTMessageService, "this$0");
        pn1.f(v2NIMMessage, "$message");
        FLTService.notifyEvent$default(fLTMessageService, "onAttachmentProgress", b0.k(k14.a("id", v2NIMMessage.getMessageClientId()), k14.a(NotificationCompat.CATEGORY_PROGRESS, Double.valueOf(((double) i) / 100.0d))), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sendMessage$lambda$4(ResultCallback resultCallback, V2NIMError v2NIMError) {
        pn1.f(resultCallback, "$resultCallback");
        resultCallback.result(new NimResult(v2NIMError.getCode(), null, v2NIMError.getDesc(), null, 8, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sendMessage$lambda$5(ResultCallback resultCallback, V2NIMSendMessageResult v2NIMSendMessageResult) {
        pn1.f(resultCallback, "$resultCallback");
        resultCallback.result(new NimResult(0, v2NIMSendMessageResult.getMessage(), null, new e31<V2NIMMessage, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTMessageService$sendMessage$3$1
            @Override // defpackage.e31
            public final Map<String, Object> invoke(V2NIMMessage v2NIMMessage) {
                pn1.f(v2NIMMessage, "it");
                return a0.f(k14.a("message", ExtensionsKt.toMap(v2NIMMessage, false)));
            }
        }, 4, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sendMessage$lambda$6(ResultCallback resultCallback, V2NIMError v2NIMError) {
        pn1.f(resultCallback, "$resultCallback");
        resultCallback.result(new NimResult(v2NIMError.getCode(), null, "send message failed!", null, 10, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sendMessage$lambda$7(FLTMessageService fLTMessageService, V2NIMMessage v2NIMMessage, int i) {
        pn1.f(fLTMessageService, "this$0");
        FLTService.notifyEvent$default(fLTMessageService, "onAttachmentProgress", b0.k(k14.a("id", v2NIMMessage.getMessageClientId()), k14.a(NotificationCompat.CATEGORY_PROGRESS, Double.valueOf(((double) i) / 100.0d))), null, 4, null);
    }

    private final void sendMessageReceipt(Map<String, ?> map, ResultCallback<Void> resultCallback) {
        getMessageList(map, new C07871(resultCallback), resultCallback);
    }

    @Override // com.netease.nimflutter.FLTService
    public String getServiceName() {
        return this.serviceName;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.netease.nimflutter.FLTService
    public void onMethodCalled(String str, Map<String, ?> map, SafeResult safeResult) {
        pn1.f(str, "method");
        pn1.f(map, "arguments");
        pn1.f(safeResult, "safeResult");
        switch (str.hashCode()) {
            case -1093524629:
                if (str.equals("createMessage")) {
                    createMessage(map, new ResultCallback<>(safeResult));
                    return;
                }
                break;
            case -1063834001:
                if (str.equals("queryMessageListByUuid")) {
                    queryMessageListByUuid(map, new ResultCallback<>(safeResult));
                    return;
                }
                break;
            case 691453791:
                if (str.equals("sendMessage")) {
                    sendMessage(map, new ResultCallback<>(safeResult));
                    return;
                }
                break;
            case 1590628825:
                if (str.equals("sendMessageReceipt")) {
                    sendMessageReceipt(map, new ResultCallback<>(safeResult));
                    return;
                }
                break;
            case 1888400542:
                if (str.equals("cancelUploadAttachment")) {
                    cancelUploadAttachment(map, new ResultCallback<>(safeResult));
                    return;
                }
                break;
        }
        safeResult.notImplemented();
    }
}
