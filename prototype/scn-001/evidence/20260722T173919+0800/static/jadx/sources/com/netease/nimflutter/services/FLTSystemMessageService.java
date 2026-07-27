package com.netease.nimflutter.services;

import android.content.Context;
import com.aliyun.ams.emas.push.AgooMessageReceiver;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.netease.nimflutter.ExtensionsKt;
import com.netease.nimflutter.FLTConvertKt;
import com.netease.nimflutter.FLTService;
import com.netease.nimflutter.NimCore;
import com.netease.nimflutter.NimResult;
import com.netease.nimflutter.ResultCallback;
import com.netease.nimflutter.SafeResult;
import com.netease.nimlib.sdk.NIMClient;
import com.netease.nimlib.sdk.Observer;
import com.netease.nimlib.sdk.RequestCallback;
import com.netease.nimlib.sdk.msg.MsgService;
import com.netease.nimlib.sdk.msg.MsgServiceObserve;
import com.netease.nimlib.sdk.msg.SystemMessageObserver;
import com.netease.nimlib.sdk.msg.SystemMessageService;
import com.netease.nimlib.sdk.msg.constant.SystemMessageType;
import com.netease.nimlib.sdk.msg.model.CustomNotification;
import com.netease.nimlib.sdk.msg.model.SystemMessage;
import defpackage.e31;
import defpackage.j90;
import defpackage.k14;
import defpackage.k34;
import defpackage.lu0;
import defpackage.mu0;
import defpackage.nu0;
import defpackage.o40;
import defpackage.p83;
import defpackage.pn1;
import defpackage.s14;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.b0;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes4.dex */
public final class FLTSystemMessageService extends FLTService {
    private final Observer<CustomNotification> observeCustomNotification;
    private final Observer<SystemMessage> observeReceiveSystemMsg;
    private final Observer<Integer> observeUnreadCountChange;
    private final String serviceName;

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSystemMessageService$1, reason: invalid class name */
    @j90(c = "com.netease.nimflutter.services.FLTSystemMessageService$1", f = "FLTSystemMessageService.kt", l = {}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements e31<o40<? super k34>, Object> {
        int label;

        AnonymousClass1(o40<? super AnonymousClass1> o40Var) {
            super(1, o40Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(o40<?> o40Var) {
            return FLTSystemMessageService.this.new AnonymousClass1(o40Var);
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
            ((SystemMessageObserver) NIMClient.getService(SystemMessageObserver.class)).observeReceiveSystemMsg(FLTSystemMessageService.this.observeReceiveSystemMsg, true);
            ((SystemMessageObserver) NIMClient.getService(SystemMessageObserver.class)).observeUnreadCountChange(FLTSystemMessageService.this.observeUnreadCountChange, true);
            ((MsgServiceObserve) NIMClient.getService(MsgServiceObserve.class)).observeCustomNotification(FLTSystemMessageService.this.observeCustomNotification, true);
            return k34.f23233a;
        }
    }

    public final class QueryCallback implements RequestCallback<List<? extends SystemMessage>> {
        private ResultCallback<List<SystemMessage>> callback;
        final /* synthetic */ FLTSystemMessageService this$0;

        public QueryCallback(FLTSystemMessageService fLTSystemMessageService, ResultCallback<List<SystemMessage>> resultCallback) {
            pn1.f(resultCallback, "resultCallback");
            this.this$0 = fLTSystemMessageService;
            this.callback = resultCallback;
        }

        public final ResultCallback<List<SystemMessage>> getCallback() {
            return this.callback;
        }

        @Override // com.netease.nimlib.sdk.RequestCallback
        public void onException(Throwable th) {
            this.callback.result(new NimResult<>(-1, null, "query message exception " + th, null, 10, null));
        }

        @Override // com.netease.nimlib.sdk.RequestCallback
        public void onFailed(int i) {
            this.callback.result(new NimResult<>(-1, null, "query message fail", null, 10, null));
        }

        public final void setCallback(ResultCallback<List<SystemMessage>> resultCallback) {
            pn1.f(resultCallback, "<set-?>");
            this.callback = resultCallback;
        }

        @Override // com.netease.nimlib.sdk.RequestCallback
        public void onSuccess(final List<? extends SystemMessage> list) {
            pn1.f(list, RemoteMessageConst.MessageBody.PARAM);
            this.callback.result(new NimResult<>(0, list, null, new e31<List<? extends SystemMessage>, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTSystemMessageService$QueryCallback$onSuccess$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // defpackage.e31
                public final Map<String, Object> invoke(List<? extends SystemMessage> list2) {
                    pn1.f(list2, "it");
                    Pair[] pairArr = new Pair[1];
                    List<SystemMessage> list3 = list;
                    ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list3, 10));
                    Iterator<T> it = list3.iterator();
                    while (it.hasNext()) {
                        arrayList.add(ExtensionsKt.toMap((SystemMessage) it.next()));
                    }
                    pairArr[0] = k14.a("systemMessageList", CollectionsKt___CollectionsKt.i0(arrayList));
                    return b0.l(pairArr);
                }
            }, 4, null));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FLTSystemMessageService(Context context, NimCore nimCore) {
        super(context, nimCore);
        pn1.f(context, "applicationContext");
        pn1.f(nimCore, "nimCore");
        this.serviceName = "SystemMessageService";
        this.observeReceiveSystemMsg = new lu0(this);
        this.observeUnreadCountChange = new mu0(this);
        this.observeCustomNotification = new nu0(this);
        nimCore.onInitialized(new AnonymousClass1(null));
    }

    private final void clearSystemMessages(Map<String, ?> map, ResultCallback<List<SystemMessage>> resultCallback) {
        ((SystemMessageService) NIMClient.getService(SystemMessageService.class)).clearSystemMessages();
        resultCallback.result(new NimResult<>(0, null, null, null, 14, null));
    }

    private final void clearSystemMessagesByType(Map<String, ?> map, ResultCallback<List<SystemMessage>> resultCallback) {
        Object obj = map.get("systemMessageTypeList");
        pn1.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
        List list = (List) obj;
        ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(FLTConvertKt.stringToSystemMessageType((String) it.next()));
        }
        ((SystemMessageService) NIMClient.getService(SystemMessageService.class)).clearSystemMessagesByType(CollectionsKt___CollectionsKt.i0(arrayList));
        resultCallback.result(new NimResult<>(0, null, null, null, 14, null));
    }

    private final void deleteSystemMessage(Map<String, ?> map, ResultCallback<List<SystemMessage>> resultCallback) {
        Object obj = map.get(AgooMessageReceiver.MESSAGE_ID);
        if (obj == null) {
            obj = 0L;
        }
        pn1.d(obj, "null cannot be cast to non-null type kotlin.Number");
        ((SystemMessageService) NIMClient.getService(SystemMessageService.class)).deleteSystemMessage(((Number) obj).longValue());
        resultCallback.result(new NimResult<>(0, null, null, null, 14, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeCustomNotification$lambda$5(FLTSystemMessageService fLTSystemMessageService, CustomNotification customNotification) {
        pn1.f(fLTSystemMessageService, "this$0");
        pn1.f(customNotification, RemoteMessageConst.NOTIFICATION);
        Map<String, Object> map = ExtensionsKt.toMap(customNotification);
        pn1.d(map, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any?>");
        FLTService.notifyEvent$default(fLTSystemMessageService, "onCustomNotification", s14.c(map), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeReceiveSystemMsg$lambda$1(FLTSystemMessageService fLTSystemMessageService, SystemMessage systemMessage) {
        pn1.f(fLTSystemMessageService, "this$0");
        pn1.f(systemMessage, "systemMessage");
        System.out.println((Object) ("FLTSystemMessageService onReceiveSystemMsg = " + systemMessage));
        Map<String, Object> map = ExtensionsKt.toMap(systemMessage);
        pn1.d(map, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any?>");
        FLTService.notifyEvent$default(fLTSystemMessageService, "onReceiveSystemMsg", s14.c(map), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeUnreadCountChange$lambda$3(FLTSystemMessageService fLTSystemMessageService, int i) {
        pn1.f(fLTSystemMessageService, "this$0");
        FLTService.notifyEvent$default(fLTSystemMessageService, "onUnreadCountChange", b0.l(k14.a("result", Integer.valueOf(i))), null, 4, null);
    }

    private final void querySystemMessageByTypeAndroid(Map<String, ?> map, ResultCallback<List<SystemMessage>> resultCallback) {
        Object obj = map.get("systemMessageTypeList");
        pn1.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
        List list = (List) obj;
        ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(FLTConvertKt.stringToSystemMessageType((String) it.next()));
        }
        List<SystemMessageType> listI0 = CollectionsKt___CollectionsKt.i0(arrayList);
        Object obj2 = map.get("limit");
        if (obj2 == null) {
            obj2 = 100;
        }
        pn1.d(obj2, "null cannot be cast to non-null type kotlin.Number");
        int iIntValue = ((Number) obj2).intValue();
        Object obj3 = map.get("offset");
        if (obj3 == null) {
            obj3 = 0;
        }
        pn1.d(obj3, "null cannot be cast to non-null type kotlin.Number");
        ((SystemMessageService) NIMClient.getService(SystemMessageService.class)).querySystemMessageByType(listI0, ((Number) obj3).intValue(), iIntValue).setCallback(new QueryCallback(this, resultCallback));
    }

    private final void querySystemMessageUnread(Map<String, ?> map, ResultCallback<List<SystemMessage>> resultCallback) {
        ((SystemMessageService) NIMClient.getService(SystemMessageService.class)).querySystemMessageUnread().setCallback(new QueryCallback(this, resultCallback));
    }

    private final void querySystemMessageUnreadCount(Map<String, ?> map, ResultCallback<Integer> resultCallback) {
        resultCallback.result(new NimResult<>(0, Integer.valueOf(((SystemMessageService) NIMClient.getService(SystemMessageService.class)).querySystemMessageUnreadCountBlock()), null, null, 12, null));
    }

    private final void querySystemMessageUnreadCountByType(Map<String, ?> map, ResultCallback<Integer> resultCallback) {
        Object obj = map.get("systemMessageTypeList");
        pn1.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
        List list = (List) obj;
        ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(FLTConvertKt.stringToSystemMessageType((String) it.next()));
        }
        resultCallback.result(new NimResult<>(0, Integer.valueOf(((SystemMessageService) NIMClient.getService(SystemMessageService.class)).querySystemMessageUnreadCountByType(CollectionsKt___CollectionsKt.i0(arrayList))), null, null, 12, null));
    }

    private final void querySystemMessagesAndroid(Map<String, ?> map, ResultCallback<List<SystemMessage>> resultCallback) {
        Object obj = map.get("limit");
        if (obj == null) {
            obj = 100;
        }
        pn1.d(obj, "null cannot be cast to non-null type kotlin.Number");
        int iIntValue = ((Number) obj).intValue();
        Object obj2 = map.get("offset");
        if (obj2 == null) {
            obj2 = 0;
        }
        pn1.d(obj2, "null cannot be cast to non-null type kotlin.Number");
        ((SystemMessageService) NIMClient.getService(SystemMessageService.class)).querySystemMessages(((Number) obj2).intValue(), iIntValue).setCallback(new QueryCallback(this, resultCallback));
    }

    private final void resetSystemMessageUnreadCount(Map<String, ?> map, ResultCallback<Void> resultCallback) {
        ((SystemMessageService) NIMClient.getService(SystemMessageService.class)).resetSystemMessageUnreadCount();
        resultCallback.result(new NimResult<>(0, null, null, null, 14, null));
    }

    private final void resetSystemMessageUnreadCountByType(Map<String, ?> map, ResultCallback<List<SystemMessage>> resultCallback) {
        Object obj = map.get("systemMessageTypeList");
        pn1.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
        List list = (List) obj;
        ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(FLTConvertKt.stringToSystemMessageType((String) it.next()));
        }
        ((SystemMessageService) NIMClient.getService(SystemMessageService.class)).resetSystemMessageUnreadCountByType(CollectionsKt___CollectionsKt.i0(arrayList));
        resultCallback.result(new NimResult<>(0, null, null, null, 14, null));
    }

    private final void sendCustomNotification(Map<String, ?> map, ResultCallback<List<SystemMessage>> resultCallback) {
        Object obj = map.get("customNotification");
        pn1.d(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
        ((MsgService) NIMClient.getService(MsgService.class)).sendCustomNotification(FLTConvertKt.convertToCustomNotification((Map) obj));
        resultCallback.result(new NimResult<>(0, null, null, null, 14, null));
    }

    private final void setSystemMessageRead(Map<String, ?> map, ResultCallback<List<SystemMessage>> resultCallback) {
        Object obj = map.get(AgooMessageReceiver.MESSAGE_ID);
        if (obj == null) {
            obj = 0L;
        }
        pn1.d(obj, "null cannot be cast to non-null type kotlin.Number");
        ((SystemMessageService) NIMClient.getService(SystemMessageService.class)).setSystemMessageRead(((Number) obj).longValue());
        resultCallback.result(new NimResult<>(0, null, null, null, 14, null));
    }

    private final void setSystemMessageStatus(Map<String, ?> map, ResultCallback<Void> resultCallback) {
        Object obj = map.get(AgooMessageReceiver.MESSAGE_ID);
        if (obj == null) {
            obj = 0L;
        }
        pn1.d(obj, "null cannot be cast to non-null type kotlin.Number");
        long jLongValue = ((Number) obj).longValue();
        Object obj2 = map.get("systemMessageStatus");
        pn1.d(obj2, "null cannot be cast to non-null type kotlin.String");
        ((SystemMessageService) NIMClient.getService(SystemMessageService.class)).setSystemMessageStatus(jLongValue, FLTConvertKt.stringToSystemMessageStatus((String) obj2));
        resultCallback.result(new NimResult<>(0, null, null, null, 14, null));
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
            case -2094214503:
                if (str.equals("clearSystemMessagesByType")) {
                    clearSystemMessagesByType(map, new ResultCallback<>(safeResult));
                    return;
                }
                break;
            case -1785486879:
                if (str.equals("querySystemMessageUnreadCountByType")) {
                    querySystemMessageUnreadCountByType(map, new ResultCallback<>(safeResult));
                    return;
                }
                break;
            case -1615291667:
                if (str.equals("deleteSystemMessage")) {
                    deleteSystemMessage(map, new ResultCallback<>(safeResult));
                    return;
                }
                break;
            case -1187168216:
                if (str.equals("resetSystemMessageUnreadCountByType")) {
                    resetSystemMessageUnreadCountByType(map, new ResultCallback<>(safeResult));
                    return;
                }
                break;
            case -835245377:
                if (str.equals("querySystemMessageUnread")) {
                    querySystemMessageUnread(map, new ResultCallback<>(safeResult));
                    return;
                }
                break;
            case -685639384:
                if (str.equals("setSystemMessageStatus")) {
                    setSystemMessageStatus(map, new ResultCallback<>(safeResult));
                    return;
                }
                break;
            case -165100180:
                if (str.equals("querySystemMessagesAndroid")) {
                    querySystemMessagesAndroid(map, new ResultCallback<>(safeResult));
                    return;
                }
                break;
            case 54048023:
                if (str.equals("resetSystemMessageUnreadCount")) {
                    resetSystemMessageUnreadCount(map, new ResultCallback<>(safeResult));
                    return;
                }
                break;
            case 320811080:
                if (str.equals("clearSystemMessages")) {
                    clearSystemMessages(map, new ResultCallback<>(safeResult));
                    return;
                }
                break;
            case 333647854:
                if (str.equals("querySystemMessageByTypeAndroid")) {
                    querySystemMessageByTypeAndroid(map, new ResultCallback<>(safeResult));
                    return;
                }
                break;
            case 1250001060:
                if (str.equals("sendCustomNotification")) {
                    sendCustomNotification(map, new ResultCallback<>(safeResult));
                    return;
                }
                break;
            case 1322145868:
                if (str.equals("setSystemMessageRead")) {
                    setSystemMessageRead(map, new ResultCallback<>(safeResult));
                    return;
                }
                break;
            case 1904547216:
                if (str.equals("querySystemMessageUnreadCount")) {
                    querySystemMessageUnreadCount(map, new ResultCallback<>(safeResult));
                    return;
                }
                break;
        }
        safeResult.notImplemented();
    }
}
