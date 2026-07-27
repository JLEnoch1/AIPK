package com.netease.nimflutter.services;

import android.content.Context;
import com.netease.nimflutter.FLTService;
import com.netease.nimflutter.NimCore;
import com.netease.nimflutter.NimResult;
import com.netease.nimflutter.NimResultContinuationCallback;
import com.netease.nimflutter.NimResultContinuationCallbackOfNothing;
import com.netease.nimflutter.QChatExtensionKt;
import com.netease.nimlib.sdk.NIMClient;
import com.netease.nimlib.sdk.qchat.QChatService;
import com.netease.nimlib.sdk.qchat.result.QChatKickOtherClientsResult;
import com.netease.nimlib.sdk.qchat.result.QChatLoginResult;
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
import defpackage.s31;
import defpackage.ut1;
import java.util.Map;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes4.dex */
public final class FLTQChatService extends FLTService {
    private final ut1 qChatService$delegate;
    private final String serviceName;

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatService$1, reason: invalid class name */
    @j90(c = "com.netease.nimflutter.services.FLTQChatService$1", f = "FLTQChatService.kt", l = {}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements e31<o40<? super k34>, Object> {
        int label;

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatService$1$1, reason: invalid class name and collision with other inner class name */
        /* synthetic */ class C05361 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatLoginResult>>, Object> {
            C05361(Object obj) {
                super(2, obj, FLTQChatService.class, "login", "login(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatLoginResult>> o40Var) {
                return ((FLTQChatService) this.receiver).login(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatService$1$2, reason: invalid class name */
        /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
            AnonymousClass2(Object obj) {
                super(2, obj, FLTQChatService.class, "logout", "logout(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
                return ((FLTQChatService) this.receiver).logout(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatService$1$3, reason: invalid class name */
        /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatKickOtherClientsResult>>, Object> {
            AnonymousClass3(Object obj) {
                super(2, obj, FLTQChatService.class, "kickOtherClients", "kickOtherClients(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatKickOtherClientsResult>> o40Var) {
                return ((FLTQChatService) this.receiver).kickOtherClients(map, o40Var);
            }
        }

        AnonymousClass1(o40<? super AnonymousClass1> o40Var) {
            super(1, o40Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(o40<?> o40Var) {
            return FLTQChatService.this.new AnonymousClass1(o40Var);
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
            FLTQChatService.this.registerFlutterMethodCalls(k14.a("login", new C05361(FLTQChatService.this)), k14.a("logout", new AnonymousClass2(FLTQChatService.this)), k14.a("kickOtherClients", new AnonymousClass3(FLTQChatService.this)));
            return k34.f23233a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FLTQChatService(Context context, NimCore nimCore) {
        super(context, nimCore);
        pn1.f(context, "applicationContext");
        pn1.f(nimCore, "nimCore");
        this.serviceName = "QChatService";
        this.qChatService$delegate = kotlin.b.a(new c31<QChatService>() { // from class: com.netease.nimflutter.services.FLTQChatService$qChatService$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // defpackage.c31
            public final QChatService invoke() {
                return (QChatService) NIMClient.getService(QChatService.class);
            }
        });
        nimCore.onInitialized(new AnonymousClass1(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final QChatService getQChatService() {
        Object value = this.qChatService$delegate.getValue();
        pn1.e(value, "<get-qChatService>(...)");
        return (QChatService) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object kickOtherClients(Map<String, ?> map, o40<? super NimResult<QChatKickOtherClientsResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatService().kickOtherClients(QChatExtensionKt.toQChatKickOtherClientsParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatKickOtherClientsResult, NimResult<QChatKickOtherClientsResult>>() { // from class: com.netease.nimflutter.services.FLTQChatService$kickOtherClients$2$1
            @Override // defpackage.e31
            public final NimResult<QChatKickOtherClientsResult> invoke(QChatKickOtherClientsResult qChatKickOtherClientsResult) {
                return new NimResult<>(0, qChatKickOtherClientsResult, null, new e31<QChatKickOtherClientsResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatService$kickOtherClients$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatKickOtherClientsResult qChatKickOtherClientsResult2) {
                        pn1.f(qChatKickOtherClientsResult2, "it");
                        return QChatExtensionKt.toMap(qChatKickOtherClientsResult2);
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
    public final Object login(Map<String, ?> map, o40<? super NimResult<QChatLoginResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatService().login(QChatExtensionKt.toQChatLoginParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatLoginResult, NimResult<QChatLoginResult>>() { // from class: com.netease.nimflutter.services.FLTQChatService$login$2$1
            @Override // defpackage.e31
            public final NimResult<QChatLoginResult> invoke(QChatLoginResult qChatLoginResult) {
                return new NimResult<>(0, qChatLoginResult, null, new e31<QChatLoginResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatService$login$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatLoginResult qChatLoginResult2) {
                        pn1.f(qChatLoginResult2, "it");
                        return QChatExtensionKt.toMap(qChatLoginResult2);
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
    public final Object logout(Map<String, ?> map, o40<? super NimResult> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatService().logout().setCallback(new NimResultContinuationCallbackOfNothing(muVar));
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
}
