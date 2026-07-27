package com.netease.nimflutter.services;

import android.content.Context;
import com.netease.nimflutter.FLTService;
import com.netease.nimflutter.NimCore;
import com.netease.nimflutter.NimResult;
import com.netease.nimflutter.NimResultContinuationCallbackOfNothing;
import com.netease.nimflutter.QChatExtensionKt;
import com.netease.nimlib.sdk.NIMClient;
import com.netease.nimlib.sdk.mixpush.QChatPushService;
import com.netease.nimlib.sdk.qchat.enums.QChatPushMsgType;
import com.netease.nimlib.sdk.qchat.model.QChatPushConfig;
import com.netease.nimlib.sdk.qchat.param.QChatPushConfigParam;
import com.umeng.analytics.pro.cj;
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
import java.util.Map;
import kotlin.collections.b0;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes4.dex */
public final class FLTQChatPushService extends FLTService {
    private final ut1 qChatPushService$delegate;
    private final String serviceName;

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatPushService$1, reason: invalid class name */
    @j90(c = "com.netease.nimflutter.services.FLTQChatPushService$1", f = "FLTQChatPushService.kt", l = {}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements e31<o40<? super k34>, Object> {
        int label;

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatPushService$1$1, reason: invalid class name and collision with other inner class name */
        /* synthetic */ class C05331 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
            C05331(Object obj) {
                super(2, obj, FLTQChatPushService.class, cj.q, "enable(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
                return ((FLTQChatPushService) this.receiver).enable(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatPushService$1$2, reason: invalid class name */
        /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<Boolean>>, Object> {
            AnonymousClass2(Object obj) {
                super(2, obj, FLTQChatPushService.class, "isEnable", "isEnable(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<Boolean>> o40Var) {
                return ((FLTQChatPushService) this.receiver).isEnable(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatPushService$1$3, reason: invalid class name */
        /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatPushConfig>>, Object> {
            AnonymousClass3(Object obj) {
                super(2, obj, FLTQChatPushService.class, "getPushConfig", "getPushConfig(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatPushConfig>> o40Var) {
                return ((FLTQChatPushService) this.receiver).getPushConfig(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatPushService$1$4, reason: invalid class name */
        /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
            AnonymousClass4(Object obj) {
                super(2, obj, FLTQChatPushService.class, "setPushConfig", "setPushConfig(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
                return ((FLTQChatPushService) this.receiver).setPushConfig(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatPushService$1$5, reason: invalid class name */
        /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<Boolean>>, Object> {
            AnonymousClass5(Object obj) {
                super(2, obj, FLTQChatPushService.class, "isPushConfigExist", "isPushConfigExist(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<Boolean>> o40Var) {
                return ((FLTQChatPushService) this.receiver).isPushConfigExist(map, o40Var);
            }
        }

        AnonymousClass1(o40<? super AnonymousClass1> o40Var) {
            super(1, o40Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(o40<?> o40Var) {
            return FLTQChatPushService.this.new AnonymousClass1(o40Var);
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
            FLTQChatPushService.this.registerFlutterMethodCalls(k14.a("enableAndroid", new C05331(FLTQChatPushService.this)), k14.a("isEnableAndroid", new AnonymousClass2(FLTQChatPushService.this)), k14.a("getPushConfig", new AnonymousClass3(FLTQChatPushService.this)), k14.a("setPushConfig", new AnonymousClass4(FLTQChatPushService.this)), k14.a("isPushConfigExistAndroid", new AnonymousClass5(FLTQChatPushService.this)));
            return k34.f23233a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FLTQChatPushService(Context context, NimCore nimCore) {
        super(context, nimCore);
        pn1.f(context, "applicationContext");
        pn1.f(nimCore, "nimCore");
        this.serviceName = "QChatPushService";
        this.qChatPushService$delegate = kotlin.b.a(new c31<QChatPushService>() { // from class: com.netease.nimflutter.services.FLTQChatPushService$qChatPushService$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // defpackage.c31
            public final QChatPushService invoke() {
                return (QChatPushService) NIMClient.getService(QChatPushService.class);
            }
        });
        nimCore.onInitialized(new AnonymousClass1(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object enable(Map<String, ?> map, o40<? super NimResult> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        QChatPushService qChatPushService = getQChatPushService();
        Object obj = map.get(cj.q);
        pn1.d(obj, "null cannot be cast to non-null type kotlin.Boolean");
        qChatPushService.enable(((Boolean) obj).booleanValue()).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getPushConfig(Map<String, ?> map, o40<? super NimResult<QChatPushConfig>> o40Var) {
        return new NimResult(0, getQChatPushService().getPushConfig(), null, new e31<QChatPushConfig, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatPushService.getPushConfig.2
            {
                super(1);
            }

            @Override // defpackage.e31
            public final Map<String, Object> invoke(QChatPushConfig qChatPushConfig) {
                pn1.f(qChatPushConfig, "it");
                return FLTQChatPushService.this.toMap(qChatPushConfig);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final QChatPushService getQChatPushService() {
        Object value = this.qChatPushService$delegate.getValue();
        pn1.e(value, "<get-qChatPushService>(...)");
        return (QChatPushService) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object isEnable(Map<String, ?> map, o40<? super NimResult<Boolean>> o40Var) {
        return new NimResult(0, rp.a(getQChatPushService().isEnable()), null, null, 12, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object isPushConfigExist(Map<String, ?> map, o40<? super NimResult<Boolean>> o40Var) {
        return new NimResult(0, rp.a(getQChatPushService().isPushConfigExist()), null, null, 12, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object setPushConfig(Map<String, ?> map, o40<? super NimResult> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatPushService().setPushConfig(toQChatPushConfigParam(map)).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final QChatPushConfigParam toQChatPushConfigParam(Map<String, ?> map) {
        Object obj = map.get("isPushShowNoDetail");
        pn1.d(obj, "null cannot be cast to non-null type kotlin.Boolean");
        QChatPushConfigParam qChatPushConfigParam = new QChatPushConfigParam(Boolean.valueOf(((Boolean) obj).booleanValue()));
        qChatPushConfigParam.setNoDisturbOpen((Boolean) map.get("isNoDisturbOpen"));
        qChatPushConfigParam.setStartNoDisturbTime((String) map.get("startNoDisturbTime"));
        qChatPushConfigParam.setStopNoDisturbTime((String) map.get("stopNoDisturbTime"));
        String str = (String) map.get("pushMsgType");
        qChatPushConfigParam.setPushMsgType(str != null ? QChatExtensionKt.toQChatPushMsgType(str) : null);
        return qChatPushConfigParam;
    }

    @Override // com.netease.nimflutter.FLTService
    public String getServiceName() {
        return this.serviceName;
    }

    public final Map<String, Object> toMap(QChatPushConfig qChatPushConfig) {
        pn1.f(qChatPushConfig, "<this>");
        QChatPushMsgType pushMsgType = qChatPushConfig.getPushMsgType();
        pn1.e(pushMsgType, "pushMsgType");
        return b0.k(k14.a("isPushShowNoDetail", Boolean.valueOf(qChatPushConfig.isPushShowNoDetail())), k14.a("isNoDisturbOpen", Boolean.valueOf(qChatPushConfig.isNoDisturbOpen())), k14.a("startNoDisturbTime", qChatPushConfig.getStartTimeString()), k14.a("stopNoDisturbTime", qChatPushConfig.getStopTimeString()), k14.a("pushMsgType", QChatExtensionKt.toStr(pushMsgType)));
    }
}
