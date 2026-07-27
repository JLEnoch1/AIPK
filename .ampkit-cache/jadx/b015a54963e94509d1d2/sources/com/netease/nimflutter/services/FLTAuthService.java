package com.netease.nimflutter.services;

import android.content.Context;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.netease.nimflutter.FLTConvertKt;
import com.netease.nimflutter.FLTService;
import com.netease.nimflutter.MethodChannelSuspendResult;
import com.netease.nimflutter.NimCore;
import com.netease.nimflutter.NimResult;
import com.netease.nimflutter.ResultCallback;
import com.netease.nimflutter.SafeResult;
import com.netease.nimflutter.services.FLTAuthService;
import com.netease.nimlib.sdk.NIMClient;
import com.netease.nimlib.sdk.SDKOptions;
import com.netease.nimlib.sdk.StatusCode;
import com.netease.nimlib.sdk.auth.AuthProvider;
import com.netease.nimlib.sdk.auth.AuthService;
import com.netease.nimlib.sdk.auth.AuthServiceObserver;
import com.netease.nimlib.sdk.v2.V2NIMError;
import com.netease.nimlib.sdk.v2.V2NIMFailureCallback;
import com.netease.nimlib.sdk.v2.V2NIMSuccessCallback;
import com.netease.nimlib.sdk.v2.auth.V2NIMLoginDetailListener;
import com.netease.nimlib.sdk.v2.auth.V2NIMLoginExtensionProvider;
import com.netease.nimlib.sdk.v2.auth.V2NIMLoginListener;
import com.netease.nimlib.sdk.v2.auth.V2NIMLoginService;
import com.netease.nimlib.sdk.v2.auth.V2NIMTokenProvider;
import com.netease.nimlib.sdk.v2.auth.enums.V2NIMConnectStatus;
import com.netease.nimlib.sdk.v2.auth.enums.V2NIMDataSyncState;
import com.netease.nimlib.sdk.v2.auth.enums.V2NIMDataSyncType;
import com.netease.nimlib.sdk.v2.auth.enums.V2NIMLoginAuthType;
import com.netease.nimlib.sdk.v2.auth.enums.V2NIMLoginClientChange;
import com.netease.nimlib.sdk.v2.auth.enums.V2NIMLoginStatus;
import com.netease.nimlib.sdk.v2.auth.model.V2NIMKickedOfflineDetail;
import com.netease.nimlib.sdk.v2.auth.model.V2NIMLoginClient;
import com.netease.nimlib.sdk.v2.auth.option.V2NIMLoginOption;
import com.netease.yunxin.kit.alog.ALog;
import defpackage.bw;
import defpackage.c31;
import defpackage.e31;
import defpackage.e50;
import defpackage.g13;
import defpackage.j90;
import defpackage.k14;
import defpackage.k34;
import defpackage.kq;
import defpackage.m90;
import defpackage.mu;
import defpackage.o40;
import defpackage.p83;
import defpackage.pn1;
import defpackage.rp;
import defpackage.s31;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.channels.ProduceKt;

/* JADX INFO: loaded from: classes4.dex */
public final class FLTAuthService extends FLTService implements AuthProvider {
    private List<? extends V2NIMLoginClient> onlineClients;
    private final String serviceName;

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTAuthService$1, reason: invalid class name */
    @j90(c = "com.netease.nimflutter.services.FLTAuthService$1", f = "FLTAuthService.kt", l = {}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements e31<o40<? super k34>, Object> {
        final /* synthetic */ NimCore $nimCore;
        int label;
        final /* synthetic */ FLTAuthService this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(NimCore nimCore, FLTAuthService fLTAuthService, o40<? super AnonymousClass1> o40Var) {
            super(1, o40Var);
            this.$nimCore = nimCore;
            this.this$0 = fLTAuthService;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(o40<?> o40Var) {
            return new AnonymousClass1(this.$nimCore, this.this$0, o40Var);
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
            SDKOptions sdkOptions = this.$nimCore.getSdkOptions();
            FLTAuthService fLTAuthService = this.this$0;
            sdkOptions.authProvider = fLTAuthService;
            fLTAuthService.observeOnlineStatus();
            this.this$0.observeOnlineClients();
            this.this$0.observeLoginSyncDataStatus();
            return k34.f23233a;
        }
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[V2NIMDataSyncState.values().length];
            try {
                iArr[V2NIMDataSyncState.V2NIM_DATA_SYNC_STATE_SYNCING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[V2NIMDataSyncState.V2NIM_DATA_SYNC_STATE_COMPLETED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTAuthService$getToken$1, reason: invalid class name and case insensitive filesystem */
    @j90(c = "com.netease.nimflutter.services.FLTAuthService$getToken$1", f = "FLTAuthService.kt", l = {MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEO_DEVICE_WAIT_START_TIME}, m = "invokeSuspend")
    static final class C07631 extends SuspendLambda implements s31<e50, o40<? super String>, Object> {
        final /* synthetic */ String $account;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07631(String str, o40<? super C07631> o40Var) {
            super(2, o40Var);
            this.$account = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(Object obj, o40<?> o40Var) {
            return FLTAuthService.this.new C07631(this.$account, o40Var);
        }

        @Override // defpackage.s31
        public final Object invoke(e50 e50Var, o40<? super String> o40Var) {
            return ((C07631) create(e50Var, o40Var)).invokeSuspend(k34.f23233a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objD = kotlin.coroutines.intrinsics.b.d();
            int i = this.label;
            if (i == 0) {
                p83.b(obj);
                FLTAuthService fLTAuthService = FLTAuthService.this;
                String str = this.$account;
                this.L$0 = fLTAuthService;
                this.L$1 = str;
                this.label = 1;
                mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(this), 1);
                muVar.A();
                fLTAuthService.notifyEvent("getDynamicToken", a0.f(k14.a("account", str)), new MethodChannelSuspendResult(muVar));
                obj = muVar.x();
                if (obj == kotlin.coroutines.intrinsics.b.d()) {
                    m90.c(this);
                }
                if (obj == objD) {
                    return objD;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p83.b(obj);
            }
            if (obj instanceof String) {
                return (String) obj;
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTAuthService$observeLoginSyncDataStatus$1, reason: invalid class name and case insensitive filesystem */
    @j90(c = "com.netease.nimflutter.services.FLTAuthService$observeLoginSyncDataStatus$1", f = "FLTAuthService.kt", l = {MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_ERROR}, m = "invokeSuspend")
    static final class C07641 extends SuspendLambda implements s31<g13<? super V2NIMDataSyncState>, o40<? super k34>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C07641(o40<? super C07641> o40Var) {
            super(2, o40Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(Object obj, o40<?> o40Var) {
            C07641 c07641 = FLTAuthService.this.new C07641(o40Var);
            c07641.L$0 = obj;
            return c07641;
        }

        @Override // defpackage.s31
        public final Object invoke(g13<? super V2NIMDataSyncState> g13Var, o40<? super k34> o40Var) {
            return ((C07641) create(g13Var, o40Var)).invokeSuspend(k34.f23233a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v1, types: [com.netease.nimflutter.services.FLTAuthService$observeLoginSyncDataStatus$1$observer$1, com.netease.nimlib.sdk.v2.auth.V2NIMLoginDetailListener] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objD = kotlin.coroutines.intrinsics.b.d();
            int i = this.label;
            if (i == 0) {
                p83.b(obj);
                final g13 g13Var = (g13) this.L$0;
                final FLTAuthService fLTAuthService = FLTAuthService.this;
                final ?? r1 = new V2NIMLoginDetailListener() { // from class: com.netease.nimflutter.services.FLTAuthService$observeLoginSyncDataStatus$1$observer$1
                    @Override // com.netease.nimlib.sdk.v2.auth.V2NIMLoginDetailListener
                    public void onConnectFailed(V2NIMError v2NIMError) {
                    }

                    @Override // com.netease.nimlib.sdk.v2.auth.V2NIMLoginDetailListener
                    public void onConnectStatus(V2NIMConnectStatus v2NIMConnectStatus) {
                    }

                    @Override // com.netease.nimlib.sdk.v2.auth.V2NIMLoginDetailListener
                    public void onDataSync(V2NIMDataSyncType v2NIMDataSyncType, V2NIMDataSyncState v2NIMDataSyncState, V2NIMError v2NIMError) {
                        if (v2NIMDataSyncState != V2NIMDataSyncState.V2NIM_DATA_SYNC_STATE_WAITING) {
                            g13<V2NIMDataSyncState> g13Var2 = g13Var;
                            pn1.c(v2NIMDataSyncState);
                            Object objF = g13Var2.f(v2NIMDataSyncState);
                            FLTAuthService fLTAuthService2 = fLTAuthService;
                            if (objF instanceof bw.c) {
                                Throwable thE = bw.e(objF);
                                String serviceName = fLTAuthService2.getServiceName();
                                StringBuilder sb = new StringBuilder();
                                sb.append("send data sync status fail: ");
                                sb.append(thE != null ? thE.getMessage() : null);
                                ALog.i(serviceName, sb.toString());
                            }
                        }
                    }

                    @Override // com.netease.nimlib.sdk.v2.auth.V2NIMLoginDetailListener
                    public void onDisconnected(V2NIMError v2NIMError) {
                    }
                };
                Object service = NIMClient.getService(V2NIMLoginService.class);
                final V2NIMLoginService v2NIMLoginService = (V2NIMLoginService) service;
                v2NIMLoginService.addLoginDetailListener(r1);
                c31<k34> c31Var = new c31<k34>() { // from class: com.netease.nimflutter.services.FLTAuthService$observeLoginSyncDataStatus$1$1$1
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
                        v2NIMLoginService.removeLoginDetailListener(r1);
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

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTAuthService$observeLoginSyncDataStatus$2, reason: invalid class name */
    @j90(c = "com.netease.nimflutter.services.FLTAuthService$observeLoginSyncDataStatus$2", f = "FLTAuthService.kt", l = {}, m = "invokeSuspend")
    static final class AnonymousClass2 extends SuspendLambda implements s31<V2NIMDataSyncState, o40<? super k34>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass2(o40<? super AnonymousClass2> o40Var) {
            super(2, o40Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(Object obj, o40<?> o40Var) {
            AnonymousClass2 anonymousClass2 = FLTAuthService.this.new AnonymousClass2(o40Var);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // defpackage.s31
        public final Object invoke(V2NIMDataSyncState v2NIMDataSyncState, o40<? super k34> o40Var) {
            return ((AnonymousClass2) create(v2NIMDataSyncState, o40Var)).invokeSuspend(k34.f23233a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.b.d();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p83.b(obj);
            V2NIMDataSyncState v2NIMDataSyncState = (V2NIMDataSyncState) this.L$0;
            FLTAuthService fLTAuthService = FLTAuthService.this;
            FLTService.notifyEvent$default(fLTAuthService, "onAuthStatusChanged", b0.j(k14.a("status", fLTAuthService.dartNameOfDataSyncStatus(v2NIMDataSyncState))), null, 4, null);
            return k34.f23233a;
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTAuthService$observeOnlineClients$1, reason: invalid class name and case insensitive filesystem */
    @j90(c = "com.netease.nimflutter.services.FLTAuthService$observeOnlineClients$1", f = "FLTAuthService.kt", l = {MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_FIRST_PACKET_TIME}, m = "invokeSuspend")
    static final class C07651 extends SuspendLambda implements s31<g13<? super List<? extends V2NIMLoginClient>>, o40<? super k34>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C07651(o40<? super C07651> o40Var) {
            super(2, o40Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(Object obj, o40<?> o40Var) {
            C07651 c07651 = FLTAuthService.this.new C07651(o40Var);
            c07651.L$0 = obj;
            return c07651;
        }

        @Override // defpackage.s31
        public final Object invoke(g13<? super List<? extends V2NIMLoginClient>> g13Var, o40<? super k34> o40Var) {
            return ((C07651) create(g13Var, o40Var)).invokeSuspend(k34.f23233a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objD = kotlin.coroutines.intrinsics.b.d();
            int i = this.label;
            if (i == 0) {
                p83.b(obj);
                final g13 g13Var = (g13) this.L$0;
                final FLTAuthService fLTAuthService = FLTAuthService.this;
                final V2NIMLoginListener v2NIMLoginListener = new V2NIMLoginListener() { // from class: com.netease.nimflutter.services.FLTAuthService$observeOnlineClients$1$observer$1
                    @Override // com.netease.nimlib.sdk.v2.auth.V2NIMLoginListener
                    public void onKickedOffline(V2NIMKickedOfflineDetail v2NIMKickedOfflineDetail) {
                    }

                    @Override // com.netease.nimlib.sdk.v2.auth.V2NIMLoginListener
                    public void onLoginClientChanged(V2NIMLoginClientChange v2NIMLoginClientChange, List<? extends V2NIMLoginClient> list) {
                        pn1.f(list, "clients");
                        Object objF = g13Var.f(list);
                        FLTAuthService fLTAuthService2 = fLTAuthService;
                        if (objF instanceof bw.c) {
                            Throwable thE = bw.e(objF);
                            String serviceName = fLTAuthService2.getServiceName();
                            StringBuilder sb = new StringBuilder();
                            sb.append("send online clients fail: ");
                            sb.append(thE != null ? thE.getMessage() : null);
                            ALog.i(serviceName, sb.toString());
                        }
                    }

                    @Override // com.netease.nimlib.sdk.v2.auth.V2NIMLoginListener
                    public void onLoginFailed(V2NIMError v2NIMError) {
                    }

                    @Override // com.netease.nimlib.sdk.v2.auth.V2NIMLoginListener
                    public void onLoginStatus(V2NIMLoginStatus v2NIMLoginStatus) {
                    }
                };
                Object service = NIMClient.getService(V2NIMLoginService.class);
                final V2NIMLoginService v2NIMLoginService = (V2NIMLoginService) service;
                v2NIMLoginService.addLoginListener(v2NIMLoginListener);
                c31<k34> c31Var = new c31<k34>() { // from class: com.netease.nimflutter.services.FLTAuthService$observeOnlineClients$1$1$1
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
                        v2NIMLoginService.removeLoginListener(v2NIMLoginListener);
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

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTAuthService$observeOnlineClients$2, reason: invalid class name and case insensitive filesystem */
    @j90(c = "com.netease.nimflutter.services.FLTAuthService$observeOnlineClients$2", f = "FLTAuthService.kt", l = {}, m = "invokeSuspend")
    static final class C07662 extends SuspendLambda implements s31<List<? extends V2NIMLoginClient>, o40<? super k34>, Object> {
        /* synthetic */ Object L$0;
        int label;

        C07662(o40<? super C07662> o40Var) {
            super(2, o40Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(Object obj, o40<?> o40Var) {
            C07662 c07662 = FLTAuthService.this.new C07662(o40Var);
            c07662.L$0 = obj;
            return c07662;
        }

        @Override // defpackage.s31
        public final Object invoke(List<? extends V2NIMLoginClient> list, o40<? super k34> o40Var) {
            return ((C07662) create(list, o40Var)).invokeSuspend(k34.f23233a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.b.d();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p83.b(obj);
            List list = (List) this.L$0;
            FLTAuthService.this.onlineClients = list;
            FLTAuthService fLTAuthService = FLTAuthService.this;
            Pair[] pairArr = new Pair[1];
            List list2 = list;
            ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(FLTAuthServiceKt.toMap((V2NIMLoginClient) it.next()));
            }
            pairArr[0] = k14.a("clients", CollectionsKt___CollectionsKt.i0(arrayList));
            FLTService.notifyEvent$default(fLTAuthService, "onOnlineClientsUpdated", b0.j(pairArr), null, 4, null);
            return k34.f23233a;
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTAuthService$observeOnlineStatus$1, reason: invalid class name and case insensitive filesystem */
    @j90(c = "com.netease.nimflutter.services.FLTAuthService$observeOnlineStatus$1", f = "FLTAuthService.kt", l = {MediaPlayer.MEDIA_PLAYER_OPTION_BIT_RATE}, m = "invokeSuspend")
    static final class C07671 extends SuspendLambda implements s31<g13<? super StatusCode>, o40<? super k34>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C07671(o40<? super C07671> o40Var) {
            super(2, o40Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$1(FLTAuthService fLTAuthService, g13 g13Var, StatusCode statusCode) {
            ALog.i(fLTAuthService.getServiceName(), "onAuthStatusChanged: " + statusCode);
            pn1.e(statusCode, "status");
            Object objF = g13Var.f(statusCode);
            if (objF instanceof bw.c) {
                Throwable thE = bw.e(objF);
                String serviceName = fLTAuthService.getServiceName();
                StringBuilder sb = new StringBuilder();
                sb.append("send online status fail: ");
                sb.append(thE != null ? thE.getMessage() : null);
                ALog.i(serviceName, sb.toString());
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(Object obj, o40<?> o40Var) {
            C07671 c07671 = FLTAuthService.this.new C07671(o40Var);
            c07671.L$0 = obj;
            return c07671;
        }

        @Override // defpackage.s31
        public final Object invoke(g13<? super StatusCode> g13Var, o40<? super k34> o40Var) {
            return ((C07671) create(g13Var, o40Var)).invokeSuspend(k34.f23233a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objD = kotlin.coroutines.intrinsics.b.d();
            int i = this.label;
            if (i == 0) {
                p83.b(obj);
                g13 g13Var = (g13) this.L$0;
                final a aVar = new a(FLTAuthService.this, g13Var);
                Object service = NIMClient.getService(AuthServiceObserver.class);
                final AuthServiceObserver authServiceObserver = (AuthServiceObserver) service;
                authServiceObserver.observeOnlineStatus(aVar, true);
                c31<k34> c31Var = new c31<k34>() { // from class: com.netease.nimflutter.services.FLTAuthService$observeOnlineStatus$1$1$1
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
                        authServiceObserver.observeOnlineStatus(aVar, false);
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

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTAuthService$observeOnlineStatus$2, reason: invalid class name and case insensitive filesystem */
    @j90(c = "com.netease.nimflutter.services.FLTAuthService$observeOnlineStatus$2", f = "FLTAuthService.kt", l = {}, m = "invokeSuspend")
    static final class C07682 extends SuspendLambda implements s31<StatusCode, o40<? super k34>, Object> {
        /* synthetic */ Object L$0;
        int label;

        C07682(o40<? super C07682> o40Var) {
            super(2, o40Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(Object obj, o40<?> o40Var) {
            C07682 c07682 = FLTAuthService.this.new C07682(o40Var);
            c07682.L$0 = obj;
            return c07682;
        }

        @Override // defpackage.s31
        public final Object invoke(StatusCode statusCode, o40<? super k34> o40Var) {
            return ((C07682) create(statusCode, o40Var)).invokeSuspend(k34.f23233a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.b.d();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p83.b(obj);
            StatusCode statusCode = (StatusCode) this.L$0;
            AuthService authService = (AuthService) NIMClient.getService(AuthService.class);
            FLTService.notifyEvent$default(FLTAuthService.this, "onAuthStatusChanged", b0.j(k14.a("status", FLTConvertKt.dartNameOfStatusCode(statusCode)), k14.a("clientType", rp.b(authService.getKickedClientType())), k14.a("customClientType", rp.b(authService.getKickedCustomClientType()))), null, 4, null);
            return k34.f23233a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FLTAuthService(Context context, NimCore nimCore) {
        super(context, nimCore);
        pn1.f(context, "applicationContext");
        pn1.f(nimCore, "nimCore");
        this.onlineClients = kotlin.collections.o.j();
        this.serviceName = "AuthService";
        nimCore.onInitialized(new AnonymousClass1(nimCore, this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String dartNameOfDataSyncStatus(V2NIMDataSyncState v2NIMDataSyncState) {
        int i = WhenMappings.$EnumSwitchMapping$0[v2NIMDataSyncState.ordinal()];
        if (i == 1) {
            return "dataSyncStart";
        }
        if (i == 2) {
            return "dataSyncFinish";
        }
        throw new IllegalStateException();
    }

    private final void kickOutOtherOnlineClient(Map<String, ?> map, final SafeResult safeResult) {
        k34 k34Var;
        Object next;
        Iterator<T> it = this.onlineClients.iterator();
        while (true) {
            k34Var = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            V2NIMLoginClient v2NIMLoginClient = (V2NIMLoginClient) next;
            if (pn1.a(map.get("clientType"), v2NIMLoginClient.getType().toString()) && pn1.a(map.get("customTag"), v2NIMLoginClient.getCustomTag()) && pn1.a(map.get("loginTime"), Long.valueOf(v2NIMLoginClient.getTimestamp())) && pn1.a(map.get("os"), v2NIMLoginClient.getOs())) {
                break;
            }
        }
        V2NIMLoginClient v2NIMLoginClient2 = (V2NIMLoginClient) next;
        if (v2NIMLoginClient2 != null) {
            ((V2NIMLoginService) NIMClient.getService(V2NIMLoginService.class)).kickOffline(v2NIMLoginClient2, new V2NIMSuccessCallback() { // from class: us0
                @Override // com.netease.nimlib.sdk.v2.V2NIMSuccessCallback
                public final void onSuccess(Object obj) {
                    FLTAuthService.kickOutOtherOnlineClient$lambda$9$lambda$7(safeResult, (Void) obj);
                }
            }, new V2NIMFailureCallback() { // from class: vs0
                @Override // com.netease.nimlib.sdk.v2.V2NIMFailureCallback
                public final void onFailure(V2NIMError v2NIMError) {
                    FLTAuthService.kickOutOtherOnlineClient$lambda$9$lambda$8(safeResult, v2NIMError);
                }
            });
            k34Var = k34.f23233a;
        }
        if (k34Var == null) {
            safeResult.success(NimResult.Companion.getFAILURE().toMap());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void kickOutOtherOnlineClient$lambda$9$lambda$7(SafeResult safeResult, Void r1) {
        pn1.f(safeResult, "$safeResult");
        safeResult.success(NimResult.Companion.getSUCCESS());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void kickOutOtherOnlineClient$lambda$9$lambda$8(SafeResult safeResult, V2NIMError v2NIMError) {
        pn1.f(safeResult, "$safeResult");
        safeResult.success(NimResult.Companion.getFAILURE());
    }

    private final void login(Map<String, ?> map, final SafeResult safeResult) {
        String str = (String) map.get("account");
        final String str2 = (String) map.get("token");
        final String str3 = (String) map.get("loginExt");
        Integer num = (Integer) map.get("authType");
        V2NIMLoginOption v2NIMLoginOption = new V2NIMLoginOption();
        v2NIMLoginOption.setAuthType((num != null && num.intValue() == 1) ? V2NIMLoginAuthType.V2NIM_LOGIN_AUTH_TYPE_DYNAMIC_TOKEN : V2NIMLoginAuthType.V2NIM_LOGIN_AUTH_TYPE_DEFAULT);
        v2NIMLoginOption.setTokenProvider(new V2NIMTokenProvider() { // from class: ys0
            @Override // com.netease.nimlib.sdk.v2.auth.V2NIMTokenProvider
            public final String getToken(String str4) {
                return FLTAuthService.login$lambda$2(str2, str4);
            }
        });
        v2NIMLoginOption.setLoginExtensionProvider(new V2NIMLoginExtensionProvider() { // from class: zs0
            @Override // com.netease.nimlib.sdk.v2.auth.V2NIMLoginExtensionProvider
            public final String getLoginExtension(String str4) {
                return FLTAuthService.login$lambda$3(str3, str4);
            }
        });
        ((V2NIMLoginService) NIMClient.getService(V2NIMLoginService.class)).login(str, str2, v2NIMLoginOption, new V2NIMSuccessCallback() { // from class: at0
            @Override // com.netease.nimlib.sdk.v2.V2NIMSuccessCallback
            public final void onSuccess(Object obj) {
                FLTAuthService.login$lambda$4(safeResult, (Void) obj);
            }
        }, new V2NIMFailureCallback() { // from class: bt0
            @Override // com.netease.nimlib.sdk.v2.V2NIMFailureCallback
            public final void onFailure(V2NIMError v2NIMError) {
                FLTAuthService.login$lambda$5(safeResult, v2NIMError);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String login$lambda$2(String str, String str2) {
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String login$lambda$3(String str, String str2) {
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void login$lambda$4(SafeResult safeResult, Void r8) {
        pn1.f(safeResult, "$safeResult");
        safeResult.success(new NimResult(0, null, null, null, 12, null).toMap());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void login$lambda$5(SafeResult safeResult, V2NIMError v2NIMError) {
        pn1.f(safeResult, "$safeResult");
        int code = v2NIMError.getCode();
        String desc = v2NIMError.getDesc();
        pn1.e(desc, "error.desc");
        safeResult.error(String.valueOf(code), desc, "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void observeLoginSyncDataStatus() {
        kotlinx.coroutines.flow.c.y(kotlinx.coroutines.flow.c.A(kotlinx.coroutines.flow.c.d(new C07641(null)), new AnonymousClass2(null)), getNimCore().getLifeCycleScope());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void observeOnlineClients() {
        kotlinx.coroutines.flow.c.y(kotlinx.coroutines.flow.c.A(kotlinx.coroutines.flow.c.d(new C07651(null)), new C07662(null)), getNimCore().getLifeCycleScope());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void observeOnlineStatus() {
        kotlinx.coroutines.flow.c.y(kotlinx.coroutines.flow.c.A(kotlinx.coroutines.flow.c.d(new C07671(null)), new C07682(null)), getNimCore().getLifeCycleScope());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onMethodCalled$lambda$0(SafeResult safeResult, Void r1) {
        pn1.f(safeResult, "$safeResult");
        new ResultCallback(safeResult).result(NimResult.Companion.getSUCCESS());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onMethodCalled$lambda$1(SafeResult safeResult, V2NIMError v2NIMError) {
        pn1.f(safeResult, "$safeResult");
        new ResultCallback(safeResult).result(NimResult.Companion.getFAILURE());
    }

    @Override // com.netease.nimflutter.FLTService
    public String getServiceName() {
        return this.serviceName;
    }

    @Override // com.netease.nimlib.sdk.auth.AuthProvider
    public String getToken(String str) {
        if (str != null) {
            return (String) kq.b(null, new C07631(str, null), 1, null);
        }
        return null;
    }

    @Override // com.netease.nimflutter.FLTService
    public void onMethodCalled(String str, Map<String, ?> map, final SafeResult safeResult) {
        pn1.f(str, "method");
        pn1.f(map, "arguments");
        pn1.f(safeResult, "safeResult");
        int iHashCode = str.hashCode();
        if (iHashCode == -1170084634) {
            if (str.equals("kickOutOtherOnlineClient")) {
                kickOutOtherOnlineClient(map, safeResult);
            }
        } else if (iHashCode == -1097329270) {
            if (str.equals("logout")) {
                ((V2NIMLoginService) NIMClient.getService(V2NIMLoginService.class)).logout(new V2NIMSuccessCallback() { // from class: ws0
                    @Override // com.netease.nimlib.sdk.v2.V2NIMSuccessCallback
                    public final void onSuccess(Object obj) {
                        FLTAuthService.onMethodCalled$lambda$0(safeResult, (Void) obj);
                    }
                }, new V2NIMFailureCallback() { // from class: xs0
                    @Override // com.netease.nimlib.sdk.v2.V2NIMFailureCallback
                    public final void onFailure(V2NIMError v2NIMError) {
                        FLTAuthService.onMethodCalled$lambda$1(safeResult, v2NIMError);
                    }
                });
            }
        } else if (iHashCode == 103149417 && str.equals("login")) {
            login(map, safeResult);
        }
    }
}
