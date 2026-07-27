package com.netease.nimflutter.services;

import android.content.Context;
import com.litepal_n.parser.LitePalParser;
import com.netease.nimflutter.ExtensionsKt;
import com.netease.nimflutter.FLTConvertKt;
import com.netease.nimflutter.FLTService;
import com.netease.nimflutter.NimCore;
import com.netease.nimflutter.NimResult;
import com.netease.nimflutter.ResultCallback;
import com.netease.nimflutter.SafeResult;
import com.netease.nimlib.sdk.NIMClient;
import com.netease.nimlib.sdk.Observer;
import com.netease.nimlib.sdk.RequestCallbackWrapper;
import com.netease.nimlib.sdk.event.EventSubscribeService;
import com.netease.nimlib.sdk.event.EventSubscribeServiceObserver;
import com.netease.nimlib.sdk.event.model.Event;
import com.netease.nimlib.sdk.event.model.EventSubscribeRequest;
import com.netease.nimlib.sdk.event.model.EventSubscribeResult;
import defpackage.dt0;
import defpackage.e31;
import defpackage.j90;
import defpackage.k14;
import defpackage.k34;
import defpackage.o40;
import defpackage.p83;
import defpackage.pn1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.b0;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes4.dex */
public final class FLTEventSubscribeService extends FLTService {
    private final Observer<List<Event>> onEventObserver;
    private final String serviceName;

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTEventSubscribeService$1, reason: invalid class name */
    @j90(c = "com.netease.nimflutter.services.FLTEventSubscribeService$1", f = "FLTEventSubscribeService.kt", l = {}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements e31<o40<? super k34>, Object> {
        int label;

        AnonymousClass1(o40<? super AnonymousClass1> o40Var) {
            super(1, o40Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(o40<?> o40Var) {
            return FLTEventSubscribeService.this.new AnonymousClass1(o40Var);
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
            ((EventSubscribeServiceObserver) NIMClient.getService(EventSubscribeServiceObserver.class)).observeEventChanged(FLTEventSubscribeService.this.onEventObserver, true);
            return k34.f23233a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FLTEventSubscribeService(Context context, NimCore nimCore) {
        super(context, nimCore);
        pn1.f(context, "applicationContext");
        pn1.f(nimCore, "nimCore");
        this.onEventObserver = new dt0(this);
        nimCore.onInitialized(new AnonymousClass1(null));
        this.serviceName = "EventSubscribeService";
    }

    private final void batchUnSubscribeEvent(Map<String, ?> map, ResultCallback<Void> resultCallback) {
        EventSubscribeRequest eventSubscribeRequestConvertToEventSubscribeRequest = convertToEventSubscribeRequest(map);
        if (eventSubscribeRequestConvertToEventSubscribeRequest.getEventType() <= 0) {
            resultCallback.result(new NimResult<>(-1, null, "eventType must be greater than 0", null, 10, null));
        } else {
            ((EventSubscribeService) NIMClient.getService(EventSubscribeService.class)).batchUnSubscribeEvent(eventSubscribeRequestConvertToEventSubscribeRequest);
            resultCallback.result(new NimResult<>(0, null, null, null, 14, null));
        }
    }

    private final EventSubscribeRequest convertToEventSubscribeRequest(Map<String, ?> map) {
        EventSubscribeRequest eventSubscribeRequest = new EventSubscribeRequest();
        if (map != null) {
            Object obj = map.get("eventType");
            pn1.d(obj, "null cannot be cast to non-null type kotlin.Number");
            eventSubscribeRequest.setEventType(((Number) obj).intValue());
            Object obj2 = map.get("expiry");
            if (obj2 == null) {
                obj2 = 0L;
            }
            pn1.d(obj2, "null cannot be cast to non-null type kotlin.Number");
            eventSubscribeRequest.setExpiry(((Number) obj2).longValue());
            Object obj3 = map.get("syncCurrentValue");
            if (obj3 == null) {
                obj3 = Boolean.FALSE;
            }
            pn1.d(obj3, "null cannot be cast to non-null type kotlin.Boolean");
            eventSubscribeRequest.setSyncCurrentValue(((Boolean) obj3).booleanValue());
            Object obj4 = map.get("publishers");
            pn1.d(obj4, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
            eventSubscribeRequest.setPublishers((List) obj4);
        }
        return eventSubscribeRequest;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onEventObserver$lambda$2(FLTEventSubscribeService fLTEventSubscribeService, List list) {
        pn1.f(fLTEventSubscribeService, "this$0");
        pn1.f(list, "eventList");
        Pair[] pairArr = new Pair[1];
        List list2 = list;
        ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(ExtensionsKt.toMap((Event) it.next()));
        }
        pairArr[0] = k14.a("eventList", CollectionsKt___CollectionsKt.i0(arrayList));
        FLTService.notifyEvent$default(fLTEventSubscribeService, "observeEventChanged", b0.l(pairArr), null, 4, null);
    }

    private final void publishEvent(Map<String, ?> map, ResultCallback<Void> resultCallback) {
        Event eventConvertToEvent = FLTConvertKt.convertToEvent(map);
        if (eventConvertToEvent.getEventType() <= 0) {
            resultCallback.result(new NimResult<>(-1, null, "eventType must be greater than 0", null, 10, null));
        } else {
            ((EventSubscribeService) NIMClient.getService(EventSubscribeService.class)).publishEvent(eventConvertToEvent);
            resultCallback.result(new NimResult<>(0, null, null, null, 14, null));
        }
    }

    private final void querySubscribeEvent(Map<String, ?> map, final ResultCallback<List<EventSubscribeResult>> resultCallback) {
        EventSubscribeRequest eventSubscribeRequestConvertToEventSubscribeRequest = convertToEventSubscribeRequest(map);
        if (eventSubscribeRequestConvertToEventSubscribeRequest.getEventType() > 0) {
            ((EventSubscribeService) NIMClient.getService(EventSubscribeService.class)).querySubscribeEvent(eventSubscribeRequestConvertToEventSubscribeRequest).setCallback(new RequestCallbackWrapper<List<? extends EventSubscribeResult>>() { // from class: com.netease.nimflutter.services.FLTEventSubscribeService.querySubscribeEvent.1
                @Override // com.netease.nimlib.sdk.RequestCallbackWrapper
                public void onResult(int i, List<? extends EventSubscribeResult> list, Throwable th) {
                    if (i == 200) {
                        resultCallback.result(new NimResult<>(0, list, null, new e31<List<? extends EventSubscribeResult>, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTEventSubscribeService$querySubscribeEvent$1$onResult$1
                            @Override // defpackage.e31
                            public final Map<String, Object> invoke(List<? extends EventSubscribeResult> list2) {
                                pn1.f(list2, LitePalParser.NODE_LIST);
                                Pair[] pairArr = new Pair[1];
                                List<? extends EventSubscribeResult> list3 = list2;
                                ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list3, 10));
                                Iterator<T> it = list3.iterator();
                                while (it.hasNext()) {
                                    arrayList.add(ExtensionsKt.toMap((EventSubscribeResult) it.next()));
                                }
                                pairArr[0] = k14.a("eventSubscribeResultList", CollectionsKt___CollectionsKt.i0(arrayList));
                                return b0.l(pairArr);
                            }
                        }, 4, null));
                    } else {
                        resultCallback.result(new NimResult<>(-1, null, "query error", null, 10, null));
                    }
                }
            });
        }
    }

    private final void registerEventSubscribe(Map<String, ?> map, final ResultCallback<List<String>> resultCallback) {
        EventSubscribeRequest eventSubscribeRequestConvertToEventSubscribeRequest = convertToEventSubscribeRequest(map);
        if (eventSubscribeRequestConvertToEventSubscribeRequest.getEventType() > 0) {
            ((EventSubscribeService) NIMClient.getService(EventSubscribeService.class)).subscribeEvent(eventSubscribeRequestConvertToEventSubscribeRequest).setCallback(new RequestCallbackWrapper<List<? extends String>>() { // from class: com.netease.nimflutter.services.FLTEventSubscribeService.registerEventSubscribe.1
                @Override // com.netease.nimlib.sdk.RequestCallbackWrapper
                public /* bridge */ /* synthetic */ void onResult(int i, List<? extends String> list, Throwable th) {
                    onResult2(i, (List<String>) list, th);
                }

                /* JADX INFO: renamed from: onResult, reason: avoid collision after fix types in other method */
                public void onResult2(int i, List<String> list, Throwable th) {
                    resultCallback.result(new NimResult<>(0, list, null, new e31<List<? extends String>, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTEventSubscribeService$registerEventSubscribe$1$onResult$1
                        @Override // defpackage.e31
                        public /* bridge */ /* synthetic */ Map<String, ? extends Object> invoke(List<? extends String> list2) {
                            return invoke2((List<String>) list2);
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final Map<String, Object> invoke2(List<String> list2) {
                            pn1.f(list2, "it");
                            return b0.l(k14.a("resultList", list2));
                        }
                    }, 4, null));
                }
            });
        } else {
            resultCallback.result(new NimResult<>(-1, null, "eventType must be greater than 0", null, 10, null));
        }
    }

    private final void unregisterEventSubscribe(Map<String, ?> map, ResultCallback<Void> resultCallback) {
        EventSubscribeRequest eventSubscribeRequestConvertToEventSubscribeRequest = convertToEventSubscribeRequest(map);
        if (eventSubscribeRequestConvertToEventSubscribeRequest.getEventType() <= 0) {
            resultCallback.result(new NimResult<>(-1, null, "eventType must be greater than 0", null, 10, null));
        } else {
            ((EventSubscribeService) NIMClient.getService(EventSubscribeService.class)).unSubscribeEvent(eventSubscribeRequestConvertToEventSubscribeRequest);
            resultCallback.result(new NimResult<>(0, null, null, null, 14, null));
        }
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
            case -1887586613:
                if (str.equals("publishEvent")) {
                    publishEvent(map, new ResultCallback<>(safeResult));
                    return;
                }
                break;
            case 796566979:
                if (str.equals("batchUnSubscribeEvent")) {
                    batchUnSubscribeEvent(map, new ResultCallback<>(safeResult));
                    return;
                }
                break;
            case 1704524115:
                if (str.equals("registerEventSubscribe")) {
                    registerEventSubscribe(map, new ResultCallback<>(safeResult));
                    return;
                }
                break;
            case 1939808044:
                if (str.equals("unregisterEventSubscribe")) {
                    unregisterEventSubscribe(map, new ResultCallback<>(safeResult));
                    return;
                }
                break;
            case 2043890264:
                if (str.equals("querySubscribeEvent")) {
                    querySubscribeEvent(map, new ResultCallback<>(safeResult));
                    return;
                }
                break;
        }
        safeResult.notImplemented();
    }
}
