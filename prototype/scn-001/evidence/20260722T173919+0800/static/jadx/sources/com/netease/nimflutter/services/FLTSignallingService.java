package com.netease.nimflutter.services;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.netease.nimflutter.ExtensionsKt;
import com.netease.nimflutter.FLTConvertKt;
import com.netease.nimflutter.FLTService;
import com.netease.nimflutter.NimCore;
import com.netease.nimflutter.NimResult;
import com.netease.nimflutter.NimResultContinuationCallback;
import com.netease.nimflutter.NimResultContinuationCallbackOfNothing;
import com.netease.nimlib.sdk.NIMClient;
import com.netease.nimlib.sdk.Observer;
import com.netease.nimlib.sdk.avsignalling.SignallingService;
import com.netease.nimlib.sdk.avsignalling.SignallingServiceObserver;
import com.netease.nimlib.sdk.avsignalling.builder.CallParamBuilder;
import com.netease.nimlib.sdk.avsignalling.builder.InviteParamBuilder;
import com.netease.nimlib.sdk.avsignalling.constant.ChannelType;
import com.netease.nimlib.sdk.avsignalling.event.ChannelCommonEvent;
import com.netease.nimlib.sdk.avsignalling.event.InviteAckEvent;
import com.netease.nimlib.sdk.avsignalling.event.MemberUpdateEvent;
import com.netease.nimlib.sdk.avsignalling.event.SyncChannelListEvent;
import com.netease.nimlib.sdk.avsignalling.model.ChannelBaseInfo;
import com.netease.nimlib.sdk.avsignalling.model.ChannelFullInfo;
import com.netease.nimlib.sdk.avsignalling.model.SignallingPushConfig;
import defpackage.c31;
import defpackage.e31;
import defpackage.gu0;
import defpackage.hu0;
import defpackage.iu0;
import defpackage.j90;
import defpackage.ju0;
import defpackage.k14;
import defpackage.k34;
import defpackage.ku0;
import defpackage.m90;
import defpackage.mu;
import defpackage.o40;
import defpackage.p83;
import defpackage.pn1;
import defpackage.rp;
import defpackage.s14;
import defpackage.s31;
import defpackage.ut1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.b0;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes4.dex */
public final class FLTSignallingService extends FLTService {
    private final String logTag;
    private final Observer<MemberUpdateEvent> memberUpdateObserver;
    private final Observer<ArrayList<ChannelCommonEvent>> offlineMessageObserver;
    private final Observer<ChannelCommonEvent> onlineMessageObserver;
    private final Observer<InviteAckEvent> otherClientInviteAckObserver;
    private final String serviceName;
    private final ut1 signallingService$delegate;
    private final Observer<ArrayList<SyncChannelListEvent>> syncChannelListObserver;

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSignallingService$1, reason: invalid class name */
    @j90(c = "com.netease.nimflutter.services.FLTSignallingService$1", f = "FLTSignallingService.kt", l = {}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements e31<o40<? super k34>, Object> {
        int label;

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSignallingService$1$10, reason: invalid class name */
        /* synthetic */ class AnonymousClass10 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
            AnonymousClass10(Object obj) {
                super(2, obj, FLTSignallingService.class, "sendControl", "sendControl(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
                return ((FLTSignallingService) this.receiver).sendControl(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSignallingService$1$11, reason: invalid class name */
        /* synthetic */ class AnonymousClass11 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<ChannelFullInfo>>, Object> {
            AnonymousClass11(Object obj) {
                super(2, obj, FLTSignallingService.class, "queryChannelInfo", "queryChannelInfo(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<ChannelFullInfo>> o40Var) {
                return ((FLTSignallingService) this.receiver).queryChannelInfo(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSignallingService$1$12, reason: invalid class name */
        /* synthetic */ class AnonymousClass12 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<ChannelFullInfo>>, Object> {
            AnonymousClass12(Object obj) {
                super(2, obj, FLTSignallingService.class, NotificationCompat.CATEGORY_CALL, "call(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<ChannelFullInfo>> o40Var) {
                return ((FLTSignallingService) this.receiver).call(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSignallingService$1$2, reason: invalid class name */
        /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<ChannelBaseInfo>>, Object> {
            AnonymousClass2(Object obj) {
                super(2, obj, FLTSignallingService.class, "createChannel", "createChannel(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<ChannelBaseInfo>> o40Var) {
                return ((FLTSignallingService) this.receiver).createChannel(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSignallingService$1$3, reason: invalid class name */
        /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
            AnonymousClass3(Object obj) {
                super(2, obj, FLTSignallingService.class, "closeChannel", "closeChannel(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
                return ((FLTSignallingService) this.receiver).closeChannel(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSignallingService$1$4, reason: invalid class name */
        /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<ChannelFullInfo>>, Object> {
            AnonymousClass4(Object obj) {
                super(2, obj, FLTSignallingService.class, "joinChannel", "joinChannel(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<ChannelFullInfo>> o40Var) {
                return ((FLTSignallingService) this.receiver).joinChannel(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSignallingService$1$5, reason: invalid class name */
        /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
            AnonymousClass5(Object obj) {
                super(2, obj, FLTSignallingService.class, "leaveChannel", "leaveChannel(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
                return ((FLTSignallingService) this.receiver).leaveChannel(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSignallingService$1$6, reason: invalid class name */
        /* synthetic */ class AnonymousClass6 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
            AnonymousClass6(Object obj) {
                super(2, obj, FLTSignallingService.class, "invite", "invite(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
                return ((FLTSignallingService) this.receiver).invite(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSignallingService$1$7, reason: invalid class name */
        /* synthetic */ class AnonymousClass7 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
            AnonymousClass7(Object obj) {
                super(2, obj, FLTSignallingService.class, "cancelInvite", "cancelInvite(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
                return ((FLTSignallingService) this.receiver).cancelInvite(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSignallingService$1$8, reason: invalid class name */
        /* synthetic */ class AnonymousClass8 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
            AnonymousClass8(Object obj) {
                super(2, obj, FLTSignallingService.class, "rejectInvite", "rejectInvite(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
                return ((FLTSignallingService) this.receiver).rejectInvite(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSignallingService$1$9, reason: invalid class name */
        /* synthetic */ class AnonymousClass9 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
            AnonymousClass9(Object obj) {
                super(2, obj, FLTSignallingService.class, "acceptInvite", "acceptInvite(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
                return ((FLTSignallingService) this.receiver).acceptInvite(map, o40Var);
            }
        }

        AnonymousClass1(o40<? super AnonymousClass1> o40Var) {
            super(1, o40Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(o40<?> o40Var) {
            return FLTSignallingService.this.new AnonymousClass1(o40Var);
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
            Object service = NIMClient.getService(SignallingServiceObserver.class);
            FLTSignallingService fLTSignallingService = FLTSignallingService.this;
            SignallingServiceObserver signallingServiceObserver = (SignallingServiceObserver) service;
            signallingServiceObserver.observeOnlineNotification(fLTSignallingService.onlineMessageObserver, true);
            signallingServiceObserver.observeOfflineNotification(fLTSignallingService.offlineMessageObserver, true);
            signallingServiceObserver.observeMemberUpdateNotification(fLTSignallingService.memberUpdateObserver, true);
            signallingServiceObserver.observeOtherClientInviteAckNotification(fLTSignallingService.otherClientInviteAckObserver, true);
            signallingServiceObserver.observeSyncChannelListNotification(fLTSignallingService.syncChannelListObserver, true);
            FLTSignallingService.this.registerFlutterMethodCalls(k14.a("createChannel", new AnonymousClass2(FLTSignallingService.this)), k14.a("closeChannel", new AnonymousClass3(FLTSignallingService.this)), k14.a("joinChannel", new AnonymousClass4(FLTSignallingService.this)), k14.a("leaveChannel", new AnonymousClass5(FLTSignallingService.this)), k14.a("invite", new AnonymousClass6(FLTSignallingService.this)), k14.a("cancelInvite", new AnonymousClass7(FLTSignallingService.this)), k14.a("rejectInvite", new AnonymousClass8(FLTSignallingService.this)), k14.a("acceptInvite", new AnonymousClass9(FLTSignallingService.this)), k14.a("sendControl", new AnonymousClass10(FLTSignallingService.this)), k14.a("queryChannelInfo", new AnonymousClass11(FLTSignallingService.this)), k14.a(NotificationCompat.CATEGORY_CALL, new AnonymousClass12(FLTSignallingService.this)));
            return k34.f23233a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FLTSignallingService(Context context, NimCore nimCore) {
        super(context, nimCore);
        pn1.f(context, "applicationContext");
        pn1.f(nimCore, "nimCore");
        this.serviceName = "AvSignallingService";
        this.logTag = "FLTSignallingService";
        this.signallingService$delegate = kotlin.b.a(new c31<SignallingService>() { // from class: com.netease.nimflutter.services.FLTSignallingService$signallingService$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // defpackage.c31
            public final SignallingService invoke() {
                return (SignallingService) NIMClient.getService(SignallingService.class);
            }
        });
        nimCore.onInitialized(new AnonymousClass1(null));
        this.onlineMessageObserver = new gu0(this);
        this.offlineMessageObserver = new hu0(this);
        this.memberUpdateObserver = new iu0(this);
        this.otherClientInviteAckObserver = new ju0(this);
        this.syncChannelListObserver = new ku0(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object acceptInvite(Map<String, ?> map, o40<? super NimResult> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getSignallingService().acceptInvite(getInviteParamFromMap(map)).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object call(Map<String, ?> map, o40<? super NimResult<ChannelFullInfo>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getSignallingService().call(getCallParamFromMap(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<ChannelFullInfo, NimResult<ChannelFullInfo>>() { // from class: com.netease.nimflutter.services.FLTSignallingService$call$2$1
            @Override // defpackage.e31
            public final NimResult<ChannelFullInfo> invoke(ChannelFullInfo channelFullInfo) {
                return new NimResult<>(0, channelFullInfo, null, new e31<ChannelFullInfo, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTSignallingService$call$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(ChannelFullInfo channelFullInfo2) {
                        pn1.f(channelFullInfo2, "it");
                        return ExtensionsKt.toMap(channelFullInfo2);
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
    public final Object cancelInvite(Map<String, ?> map, o40<? super NimResult> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getSignallingService().cancelInvite(getInviteParamFromMap(map)).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object closeChannel(Map<String, ?> map, o40<? super NimResult> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        Object obj = map.get(RemoteMessageConst.Notification.CHANNEL_ID);
        pn1.d(obj, "null cannot be cast to non-null type kotlin.String");
        String str = (String) map.get("customInfo");
        Object obj2 = map.get("offlineEnabled");
        pn1.d(obj2, "null cannot be cast to non-null type kotlin.Boolean");
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        getSignallingService().close((String) obj, zBooleanValue, str).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object createChannel(Map<String, ?> map, o40<? super NimResult<ChannelBaseInfo>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        Object obj = map.get("type");
        pn1.d(obj, "null cannot be cast to non-null type kotlin.String");
        getSignallingService().create(FLTConvertKt.stringToChannelTypeEnum((String) obj), (String) map.get("channelName"), (String) map.get("channelExt")).setCallback(new NimResultContinuationCallback(muVar, new e31<ChannelBaseInfo, NimResult<ChannelBaseInfo>>() { // from class: com.netease.nimflutter.services.FLTSignallingService$createChannel$2$1
            @Override // defpackage.e31
            public final NimResult<ChannelBaseInfo> invoke(ChannelBaseInfo channelBaseInfo) {
                return new NimResult<>(0, channelBaseInfo, null, new e31<ChannelBaseInfo, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTSignallingService$createChannel$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(ChannelBaseInfo channelBaseInfo2) {
                        pn1.f(channelBaseInfo2, "it");
                        return ExtensionsKt.toMap(channelBaseInfo2);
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
    public final CallParamBuilder getCallParamFromMap(Map<String, ?> map) {
        Object obj = map.get("channelType");
        pn1.d(obj, "null cannot be cast to non-null type kotlin.String");
        ChannelType channelTypeStringToChannelTypeEnum = FLTConvertKt.stringToChannelTypeEnum((String) obj);
        Object obj2 = map.get("accountId");
        pn1.d(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = map.get("requestId");
        pn1.d(obj3, "null cannot be cast to non-null type kotlin.String");
        CallParamBuilder callParamBuilder = new CallParamBuilder(channelTypeStringToChannelTypeEnum, (String) obj2, (String) obj3);
        callParamBuilder.channelName((String) map.get("channelName"));
        callParamBuilder.channelExt((String) map.get("channelExt"));
        Number number = (Number) map.get("selfUid");
        Long lValueOf = number != null ? Long.valueOf(number.longValue()) : null;
        if (lValueOf != null) {
            callParamBuilder.selfUid(lValueOf.longValue());
        }
        Boolean bool = (Boolean) map.get("offlineEnable");
        callParamBuilder.offlineEnabled(bool != null ? bool.booleanValue() : false);
        callParamBuilder.customInfo((String) map.get("customInfo"));
        Map<String, ?> map2 = (Map) map.get("pushConfig");
        if (map2 != null) {
            callParamBuilder.pushConfig(getPushConfigFromMap(map2));
        }
        return callParamBuilder;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InviteParamBuilder getInviteParamFromMap(Map<String, ?> map) {
        Object obj = map.get(RemoteMessageConst.Notification.CHANNEL_ID);
        pn1.d(obj, "null cannot be cast to non-null type kotlin.String");
        Object obj2 = map.get("accountId");
        pn1.d(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = map.get("requestId");
        pn1.d(obj3, "null cannot be cast to non-null type kotlin.String");
        InviteParamBuilder inviteParamBuilder = new InviteParamBuilder((String) obj, (String) obj2, (String) obj3);
        inviteParamBuilder.customInfo((String) map.get("customInfo"));
        Boolean bool = (Boolean) map.get("offlineEnabled");
        inviteParamBuilder.offlineEnabled(bool != null ? bool.booleanValue() : false);
        Map<String, ?> map2 = (Map) map.get("pushConfig");
        if (map2 != null) {
            inviteParamBuilder.pushConfig(getPushConfigFromMap(map2));
        }
        return inviteParamBuilder;
    }

    private final SignallingPushConfig getPushConfigFromMap(Map<String, ?> map) {
        Object obj = map.get("needPush");
        pn1.d(obj, "null cannot be cast to non-null type kotlin.Boolean");
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Object obj2 = map.get("pushTitle");
        pn1.d(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = map.get("pushContent");
        pn1.d(obj3, "null cannot be cast to non-null type kotlin.String");
        return new SignallingPushConfig(zBooleanValue, (String) obj2, (String) obj3, (Map) map.get("pushPayload"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SignallingService getSignallingService() {
        Object value = this.signallingService$delegate.getValue();
        pn1.e(value, "<get-signallingService>(...)");
        return (SignallingService) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object invite(Map<String, ?> map, o40<? super NimResult> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getSignallingService().invite(getInviteParamFromMap(map)).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object joinChannel(Map<String, ?> map, o40<? super NimResult<ChannelFullInfo>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        Object obj = map.get(RemoteMessageConst.Notification.CHANNEL_ID);
        pn1.d(obj, "null cannot be cast to non-null type kotlin.String");
        String str = (String) obj;
        String str2 = (String) map.get("customInfo");
        Object obj2 = map.get("offlineEnabled");
        pn1.d(obj2, "null cannot be cast to non-null type kotlin.Boolean");
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Number number = (Number) map.get("selfUid");
        Long lC = number != null ? rp.c(number.longValue()) : null;
        getSignallingService().join(str, lC != null ? lC.longValue() : 0L, str2, zBooleanValue).setCallback(new NimResultContinuationCallback(muVar, new e31<ChannelFullInfo, NimResult<ChannelFullInfo>>() { // from class: com.netease.nimflutter.services.FLTSignallingService$joinChannel$2$1
            @Override // defpackage.e31
            public final NimResult<ChannelFullInfo> invoke(ChannelFullInfo channelFullInfo) {
                return new NimResult<>(0, channelFullInfo, null, new e31<ChannelFullInfo, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTSignallingService$joinChannel$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(ChannelFullInfo channelFullInfo2) {
                        pn1.f(channelFullInfo2, "it");
                        return ExtensionsKt.toMap(channelFullInfo2);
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
    public final Object leaveChannel(Map<String, ?> map, o40<? super NimResult> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        Object obj = map.get(RemoteMessageConst.Notification.CHANNEL_ID);
        pn1.d(obj, "null cannot be cast to non-null type kotlin.String");
        String str = (String) map.get("customInfo");
        Object obj2 = map.get("offlineEnabled");
        pn1.d(obj2, "null cannot be cast to non-null type kotlin.Boolean");
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        getSignallingService().leave((String) obj, zBooleanValue, str).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void memberUpdateObserver$lambda$6(FLTSignallingService fLTSignallingService, MemberUpdateEvent memberUpdateEvent) {
        pn1.f(fLTSignallingService, "this$0");
        pn1.e(memberUpdateEvent, NotificationCompat.CATEGORY_EVENT);
        Map<String, Object> map = ExtensionsKt.toMap(memberUpdateEvent);
        pn1.d(map, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any?>");
        FLTService.notifyEvent$default(fLTSignallingService, "onMemberUpdateNotification", s14.c(map), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void offlineMessageObserver$lambda$4(FLTSignallingService fLTSignallingService, ArrayList arrayList) {
        pn1.f(fLTSignallingService, "this$0");
        Pair[] pairArr = new Pair[1];
        pn1.e(arrayList, NotificationCompat.CATEGORY_EVENT);
        ArrayList arrayList2 = new ArrayList(kotlin.collections.p.s(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(ExtensionsKt.toMap((ChannelCommonEvent) it.next()));
        }
        pairArr[0] = k14.a("eventList", CollectionsKt___CollectionsKt.i0(arrayList2));
        FLTService.notifyEvent$default(fLTSignallingService, "offlineNotification", b0.l(pairArr), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onlineMessageObserver$lambda$1(FLTSignallingService fLTSignallingService, ChannelCommonEvent channelCommonEvent) {
        pn1.f(fLTSignallingService, "this$0");
        pn1.e(channelCommonEvent, NotificationCompat.CATEGORY_EVENT);
        Map<String, Object> map = ExtensionsKt.toMap(channelCommonEvent);
        pn1.d(map, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any?>");
        FLTService.notifyEvent$default(fLTSignallingService, "onlineNotification", s14.c(map), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void otherClientInviteAckObserver$lambda$8(FLTSignallingService fLTSignallingService, InviteAckEvent inviteAckEvent) {
        pn1.f(fLTSignallingService, "this$0");
        pn1.e(inviteAckEvent, NotificationCompat.CATEGORY_EVENT);
        Map<String, Object> map = ExtensionsKt.toMap(inviteAckEvent);
        pn1.d(map, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any?>");
        FLTService.notifyEvent$default(fLTSignallingService, "otherClientInviteAckNotification", s14.c(map), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object queryChannelInfo(Map<String, ?> map, o40<? super NimResult<ChannelFullInfo>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        Object obj = map.get("channelName");
        pn1.d(obj, "null cannot be cast to non-null type kotlin.String");
        getSignallingService().queryChannelFullInfo((String) obj).setCallback(new NimResultContinuationCallback(muVar, new e31<ChannelFullInfo, NimResult<ChannelFullInfo>>() { // from class: com.netease.nimflutter.services.FLTSignallingService$queryChannelInfo$2$1
            @Override // defpackage.e31
            public final NimResult<ChannelFullInfo> invoke(ChannelFullInfo channelFullInfo) {
                return new NimResult<>(0, channelFullInfo, null, new e31<ChannelFullInfo, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTSignallingService$queryChannelInfo$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(ChannelFullInfo channelFullInfo2) {
                        pn1.f(channelFullInfo2, "it");
                        return ExtensionsKt.toMap(channelFullInfo2);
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
    public final Object rejectInvite(Map<String, ?> map, o40<? super NimResult> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getSignallingService().rejectInvite(getInviteParamFromMap(map)).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object sendControl(Map<String, ?> map, o40<? super NimResult> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        Object obj = map.get(RemoteMessageConst.Notification.CHANNEL_ID);
        pn1.d(obj, "null cannot be cast to non-null type kotlin.String");
        Object obj2 = map.get("accountId");
        pn1.d(obj2, "null cannot be cast to non-null type kotlin.String");
        String str = (String) map.get("customInfo");
        getSignallingService().sendControl((String) obj, (String) obj2, str).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void syncChannelListObserver$lambda$11(FLTSignallingService fLTSignallingService, ArrayList arrayList) {
        pn1.f(fLTSignallingService, "this$0");
        Pair[] pairArr = new Pair[1];
        pn1.e(arrayList, NotificationCompat.CATEGORY_EVENT);
        ArrayList arrayList2 = new ArrayList(kotlin.collections.p.s(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(ExtensionsKt.toMap((SyncChannelListEvent) it.next()));
        }
        pairArr[0] = k14.a("eventList", CollectionsKt___CollectionsKt.i0(arrayList2));
        FLTService.notifyEvent$default(fLTSignallingService, "syncChannelListNotification", b0.l(pairArr), null, 4, null);
    }

    @Override // com.netease.nimflutter.FLTService
    public String getServiceName() {
        return this.serviceName;
    }
}
