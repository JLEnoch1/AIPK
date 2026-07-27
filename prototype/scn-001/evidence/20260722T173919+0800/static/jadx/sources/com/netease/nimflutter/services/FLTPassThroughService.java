package com.netease.nimflutter.services;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.netease.nimflutter.ExtensionsKt;
import com.netease.nimflutter.FLTService;
import com.netease.nimflutter.NimCore;
import com.netease.nimflutter.NimResult;
import com.netease.nimlib.sdk.NIMClient;
import com.netease.nimlib.sdk.RequestCallback;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import com.netease.nimlib.sdk.passthrough.PassthroughService;
import com.netease.nimlib.sdk.passthrough.PassthroughServiceObserve;
import com.netease.nimlib.sdk.passthrough.model.PassthroughNotifyData;
import com.netease.nimlib.sdk.passthrough.model.PassthroughProxyData;
import com.netease.yunxin.kit.alog.ALog;
import defpackage.bw;
import defpackage.c31;
import defpackage.e31;
import defpackage.g13;
import defpackage.j90;
import defpackage.k14;
import defpackage.k34;
import defpackage.lu;
import defpackage.m90;
import defpackage.mu;
import defpackage.o40;
import defpackage.p83;
import defpackage.pn1;
import defpackage.s31;
import defpackage.ut1;
import java.util.Map;
import kotlin.Result;
import kotlin.collections.a0;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.channels.ProduceKt;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes4.dex */
public final class FLTPassThroughService extends FLTService {
    private final ut1 passThroughService$delegate;
    private final String serviceName;
    private final String tag;

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTPassThroughService$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<PassthroughProxyData>>, Object> {
        AnonymousClass1(Object obj) {
            super(2, obj, FLTPassThroughService.class, "httpProxy", "httpProxy(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult<PassthroughProxyData>> o40Var) {
            return ((FLTPassThroughService) this.receiver).httpProxy(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTPassThroughService$2, reason: invalid class name */
    @j90(c = "com.netease.nimflutter.services.FLTPassThroughService$2", f = "FLTPassThroughService.kt", l = {}, m = "invokeSuspend")
    static final class AnonymousClass2 extends SuspendLambda implements e31<o40<? super k34>, Object> {
        int label;

        AnonymousClass2(o40<? super AnonymousClass2> o40Var) {
            super(1, o40Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(o40<?> o40Var) {
            return FLTPassThroughService.this.new AnonymousClass2(o40Var);
        }

        @Override // defpackage.e31
        public final Object invoke(o40<? super k34> o40Var) {
            return ((AnonymousClass2) create(o40Var)).invokeSuspend(k34.f23233a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.b.d();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p83.b(obj);
            FLTPassThroughService.this.observePassthroughServiceEvent();
            return k34.f23233a;
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTPassThroughService$observePassthroughServiceEvent$1, reason: invalid class name and case insensitive filesystem */
    @j90(c = "com.netease.nimflutter.services.FLTPassThroughService$observePassthroughServiceEvent$1", f = "FLTPassThroughService.kt", l = {62}, m = "invokeSuspend")
    static final class C07901 extends SuspendLambda implements s31<g13<? super PassthroughNotifyData>, o40<? super k34>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C07901(o40<? super C07901> o40Var) {
            super(2, o40Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$1(FLTPassThroughService fLTPassThroughService, g13 g13Var, PassthroughNotifyData passthroughNotifyData) {
            ALog.i(fLTPassThroughService.getServiceName(), "observePassthroughServiceEvent: " + passthroughNotifyData);
            pn1.e(passthroughNotifyData, NotificationCompat.CATEGORY_EVENT);
            Object objF = g13Var.f(passthroughNotifyData);
            if (objF instanceof bw.c) {
                Throwable thE = bw.e(objF);
                String serviceName = fLTPassThroughService.getServiceName();
                StringBuilder sb = new StringBuilder();
                sb.append("send kick out event fail: ");
                sb.append(thE != null ? thE.getMessage() : null);
                ALog.i(serviceName, sb.toString());
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(Object obj, o40<?> o40Var) {
            C07901 c07901 = FLTPassThroughService.this.new C07901(o40Var);
            c07901.L$0 = obj;
            return c07901;
        }

        @Override // defpackage.s31
        public final Object invoke(g13<? super PassthroughNotifyData> g13Var, o40<? super k34> o40Var) {
            return ((C07901) create(g13Var, o40Var)).invokeSuspend(k34.f23233a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objD = kotlin.coroutines.intrinsics.b.d();
            int i = this.label;
            if (i == 0) {
                p83.b(obj);
                g13 g13Var = (g13) this.L$0;
                final k kVar = new k(FLTPassThroughService.this, g13Var);
                Object service = NIMClient.getService(PassthroughServiceObserve.class);
                final PassthroughServiceObserve passthroughServiceObserve = (PassthroughServiceObserve) service;
                passthroughServiceObserve.observePassthroughNotify(kVar, true);
                c31<k34> c31Var = new c31<k34>() { // from class: com.netease.nimflutter.services.FLTPassThroughService$observePassthroughServiceEvent$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // defpackage.c31
                    public /* bridge */ /* synthetic */ k34 invoke() {
                        invoke2();
                        return k34.f23233a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        passthroughServiceObserve.observePassthroughNotify(kVar, false);
                    }
                };
                this.L$0 = service;
                this.label = 1;
                if (ProduceKt.a(g13Var, c31Var, this) == objD) {
                    return objD;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p83.b(obj);
            }
            return k34.f23233a;
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTPassThroughService$observePassthroughServiceEvent$2, reason: invalid class name and case insensitive filesystem */
    @j90(c = "com.netease.nimflutter.services.FLTPassThroughService$observePassthroughServiceEvent$2", f = "FLTPassThroughService.kt", l = {}, m = "invokeSuspend")
    static final class C07912 extends SuspendLambda implements s31<PassthroughNotifyData, o40<? super k34>, Object> {
        /* synthetic */ Object L$0;
        int label;

        C07912(o40<? super C07912> o40Var) {
            super(2, o40Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(Object obj, o40<?> o40Var) {
            C07912 c07912 = FLTPassThroughService.this.new C07912(o40Var);
            c07912.L$0 = obj;
            return c07912;
        }

        @Override // defpackage.s31
        public final Object invoke(PassthroughNotifyData passthroughNotifyData, o40<? super k34> o40Var) {
            return ((C07912) create(passthroughNotifyData, o40Var)).invokeSuspend(k34.f23233a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.b.d();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p83.b(obj);
            FLTService.notifyEvent$default(FLTPassThroughService.this, "onPassthrough", a0.f(k14.a("passthroughNotifyData", ExtensionsKt.toMap((PassthroughNotifyData) this.L$0))), null, 4, null);
            return k34.f23233a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FLTPassThroughService(Context context, NimCore nimCore) {
        super(context, nimCore);
        pn1.f(context, "applicationContext");
        pn1.f(nimCore, "nimCore");
        this.tag = "FLTPassThroughService";
        this.serviceName = "PassThroughService";
        this.passThroughService$delegate = kotlin.b.a(new c31<PassthroughService>() { // from class: com.netease.nimflutter.services.FLTPassThroughService$passThroughService$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // defpackage.c31
            public final PassthroughService invoke() {
                return (PassthroughService) NIMClient.getService(PassthroughService.class);
            }
        });
        registerFlutterMethodCalls(k14.a("httpProxy", new AnonymousClass1(this)));
        nimCore.onInitialized(new AnonymousClass2(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PassthroughService getPassThroughService() {
        Object value = this.passThroughService$delegate.getValue();
        pn1.e(value, "<get-passThroughService>(...)");
        return (PassthroughService) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object httpProxy(Map<String, ?> map, o40<? super NimResult<PassthroughProxyData>> o40Var) {
        Object obj = map.get("passThroughProxyData");
        Map map2 = obj instanceof Map ? (Map) obj : null;
        String str = (String) (map2 != null ? map2.get("zone") : null);
        String str2 = (String) (map2 != null ? map2.get(FileAttachment.KEY_PATH) : null);
        Integer num = (Integer) (map2 != null ? map2.get("method") : null);
        PassthroughProxyData passthroughProxyData = num != null ? new PassthroughProxyData(str, str2, num.intValue(), (String) (map2 != null ? map2.get("header") : null), (String) (map2 != null ? map2.get(AgooConstants.MESSAGE_BODY) : null)) : null;
        final mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getPassThroughService().httpProxy(passthroughProxyData).setCallback(new RequestCallback<PassthroughProxyData>() { // from class: com.netease.nimflutter.services.FLTPassThroughService$httpProxy$2$1
            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onException(Throwable th) {
                lu<NimResult<PassthroughProxyData>> luVar = muVar;
                Result.a aVar = Result.Companion;
                luVar.resumeWith(Result.m788constructorimpl(new NimResult(-1, null, th != null ? th.getMessage() : null, null, 10, null)));
            }

            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onFailed(int i) {
                lu<NimResult<PassthroughProxyData>> luVar = muVar;
                Result.a aVar = Result.Companion;
                luVar.resumeWith(Result.m788constructorimpl(new NimResult(i, null, null, null, 14, null)));
            }

            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onSuccess(PassthroughProxyData passthroughProxyData2) {
                pn1.f(passthroughProxyData2, RemoteMessageConst.MessageBody.PARAM);
                lu<NimResult<PassthroughProxyData>> luVar = muVar;
                Result.a aVar = Result.Companion;
                luVar.resumeWith(Result.m788constructorimpl(new NimResult(0, passthroughProxyData2, null, new e31<PassthroughProxyData, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTPassThroughService$httpProxy$2$1$onSuccess$1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(PassthroughProxyData passthroughProxyData3) {
                        pn1.f(passthroughProxyData3, "it");
                        return ExtensionsKt.toMap(passthroughProxyData3);
                    }
                }, 4, null)));
            }
        });
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void observePassthroughServiceEvent() {
        kotlinx.coroutines.flow.c.y(kotlinx.coroutines.flow.c.A(kotlinx.coroutines.flow.c.d(new C07901(null)), new C07912(null)), getNimCore().getLifeCycleScope());
    }

    @Override // com.netease.nimflutter.FLTService
    public String getServiceName() {
        return this.serviceName;
    }
}
