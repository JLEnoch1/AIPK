package com.netease.nimflutter.initialize;

import android.content.Context;
import android.graphics.Bitmap;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.netease.nimflutter.FLTService;
import com.netease.nimflutter.NimCore;
import com.netease.nimflutter.NimResult;
import com.netease.nimflutter.ResultCallback;
import com.netease.nimflutter.SafeResult;
import com.netease.nimflutter.net.AccountRequest;
import com.netease.nimflutter.net.IMService;
import com.netease.nimflutter.net.Result;
import com.netease.nimflutter.net.RetrofitClient;
import com.netease.nimflutter.net.ZcyAccEntity;
import com.netease.nimflutter.services.LoginInfoFactory;
import com.netease.nimlib.sdk.NIMClient;
import com.netease.nimlib.sdk.Observer;
import com.netease.nimlib.sdk.SDKOptions;
import com.netease.nimlib.sdk.auth.LoginInfo;
import com.netease.nimlib.sdk.lifecycle.SdkLifecycleObserver;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import com.netease.nimlib.sdk.uinfo.UserInfoProvider;
import com.netease.nimlib.sdk.uinfo.model.UserInfo;
import com.netease.yunxin.kit.alog.ALog;
import com.sun.jna.Callback;
import com.umeng.analytics.pro.f;
import defpackage.cd2;
import defpackage.e31;
import defpackage.j90;
import defpackage.k34;
import defpackage.kq;
import defpackage.ly0;
import defpackage.my0;
import defpackage.o40;
import defpackage.p83;
import defpackage.pn1;
import defpackage.s31;
import defpackage.t31;
import defpackage.wp1;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.intrinsics.b;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.flow.c;
import kotlinx.coroutines.flow.s;
import retrofit2.Response;

/* JADX INFO: loaded from: classes4.dex */
public final class FLTInitializeService extends FLTService {
    private final int initial;
    private final int initialized;
    private final int initializing;
    private final FLTInitializeService$innerUserInfoProvider$1 innerUserInfoProvider;
    public SDKOptions sdkOptions;
    private final String serviceName;
    private final cd2<Integer> state;

    /* JADX INFO: renamed from: com.netease.nimflutter.initialize.FLTInitializeService$onInitialized$2, reason: invalid class name */
    @j90(c = "com.netease.nimflutter.initialize.FLTInitializeService$onInitialized$2", f = "Initializer.kt", l = {183}, m = "invokeSuspend")
    static final class AnonymousClass2 extends SuspendLambda implements s31<Integer, o40<? super k34>, Object> {
        final /* synthetic */ e31<o40<? super k34>, Object> $callback;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(e31<? super o40<? super k34>, ? extends Object> e31Var, o40<? super AnonymousClass2> o40Var) {
            super(2, o40Var);
            this.$callback = e31Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(Object obj, o40<?> o40Var) {
            return new AnonymousClass2(this.$callback, o40Var);
        }

        public final Object invoke(int i, o40<? super k34> o40Var) {
            return ((AnonymousClass2) create(Integer.valueOf(i), o40Var)).invokeSuspend(k34.f23233a);
        }

        @Override // defpackage.s31
        public /* bridge */ /* synthetic */ Object invoke(Integer num, o40<? super k34> o40Var) {
            return invoke(num.intValue(), o40Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objD = b.d();
            int i = this.label;
            if (i == 0) {
                p83.b(obj);
                e31<o40<? super k34>, Object> e31Var = this.$callback;
                this.label = 1;
                if (e31Var.invoke(this) == objD) {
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

    /* JADX INFO: renamed from: com.netease.nimflutter.initialize.FLTInitializeService$onInitialized$3, reason: invalid class name */
    @j90(c = "com.netease.nimflutter.initialize.FLTInitializeService$onInitialized$3", f = "Initializer.kt", l = {}, m = "invokeSuspend")
    static final class AnonymousClass3 extends SuspendLambda implements t31<my0<? super Integer>, Throwable, o40<? super k34>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass3(o40<? super AnonymousClass3> o40Var) {
            super(3, o40Var);
        }

        @Override // defpackage.t31
        public final Object invoke(my0<? super Integer> my0Var, Throwable th, o40<? super k34> o40Var) {
            AnonymousClass3 anonymousClass3 = FLTInitializeService.this.new AnonymousClass3(o40Var);
            anonymousClass3.L$0 = th;
            return anonymousClass3.invokeSuspend(k34.f23233a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            b.d();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p83.b(obj);
            Throwable th = (Throwable) this.L$0;
            ALog.i(FLTInitializeService.this.getServiceName(), "onInitialized callback exception: " + th.getMessage());
            return k34.f23233a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v8, types: [com.netease.nimflutter.initialize.FLTInitializeService$innerUserInfoProvider$1] */
    public FLTInitializeService(final Context context, final NimCore nimCore) {
        super(context, nimCore);
        pn1.f(context, "applicationContext");
        pn1.f(nimCore, "nimCore");
        this.initializing = 1;
        this.initialized = 2;
        this.serviceName = "InitializeService";
        this.state = s.a(Integer.valueOf(this.initial));
        this.innerUserInfoProvider = new UserInfoProvider() { // from class: com.netease.nimflutter.initialize.FLTInitializeService$innerUserInfoProvider$1
            private final ConcurrentHashMap<String, String> nameCache = new ConcurrentHashMap<>();

            @Override // com.netease.nimlib.sdk.uinfo.UserInfoProvider
            public Bitmap getAvatarForMessageNotifier(SessionTypeEnum sessionTypeEnum, String str) {
                return (Bitmap) kq.b(null, new FLTInitializeService$innerUserInfoProvider$1$getAvatarForMessageNotifier$1(this.this$0, nimCore, context, str, sessionTypeEnum, null), 1, null);
            }

            @Override // com.netease.nimlib.sdk.uinfo.UserInfoProvider
            public String getDisplayNameForMessageNotifier(String str, String str2, SessionTypeEnum sessionTypeEnum) throws IOException {
                Result<List<ZcyAccEntity>> resultBody;
                if (str == null) {
                    return "";
                }
                String str3 = this.nameCache.get(str);
                if (str3 != null) {
                    return str3;
                }
                Response<Result<List<ZcyAccEntity>>> responseExecute = ((IMService) RetrofitClient.getService(IMService.class)).queryZcyAccounts(new AccountRequest(this.this$0.getImAppCode(context), new String[]{str})).execute();
                if (!responseExecute.isSuccessful() || (resultBody = responseExecute.body()) == null || !resultBody.success) {
                    return str3;
                }
                List<ZcyAccEntity> data = resultBody.getData();
                ZcyAccEntity zcyAccEntity = data != null ? (ZcyAccEntity) CollectionsKt___CollectionsKt.P(data, 0) : null;
                if (zcyAccEntity == null) {
                    return str3;
                }
                String str4 = zcyAccEntity.getOrgName() + ':' + zcyAccEntity.getNickName();
                this.nameCache.put(str, str4);
                return str4;
            }

            @Override // com.netease.nimlib.sdk.uinfo.UserInfoProvider
            public String getDisplayTitleForMessageNotifier(IMMessage iMMessage) {
                return (String) kq.b(null, new FLTInitializeService$innerUserInfoProvider$1$getDisplayTitleForMessageNotifier$1(this.this$0, iMMessage, null), 1, null);
            }

            public final ConcurrentHashMap<String, String> getNameCache() {
                return this.nameCache;
            }

            @Override // com.netease.nimlib.sdk.uinfo.UserInfoProvider
            public UserInfo getUserInfo(final String str) {
                return new UserInfo() { // from class: com.netease.nimflutter.initialize.FLTInitializeService$innerUserInfoProvider$1$getUserInfo$1
                    @Override // com.netease.nimlib.sdk.uinfo.model.UserInfo
                    public String getAccount() {
                        return str;
                    }

                    @Override // com.netease.nimlib.sdk.uinfo.model.UserInfo
                    public String getAvatar() {
                        return "";
                    }

                    @Override // com.netease.nimlib.sdk.uinfo.model.UserInfo
                    public String getName() {
                        return "";
                    }
                };
            }
        };
    }

    public final String getImAppCode(Context context) {
        pn1.f(context, f.X);
        String string = context.getSharedPreferences("FlutterSharedPreferences", 0).getString("flutter.sp_native_im_app_code", "");
        return string == null ? "" : string;
    }

    public final SDKOptions getSdkOptions() {
        SDKOptions sDKOptions = this.sdkOptions;
        if (sDKOptions != null) {
            return sDKOptions;
        }
        pn1.x("sdkOptions");
        return null;
    }

    @Override // com.netease.nimflutter.FLTService
    public String getServiceName() {
        return this.serviceName;
    }

    public final boolean isInitialized() {
        if (this.state.getValue().intValue() == this.initialized) {
            return true;
        }
        try {
            Result.a aVar = kotlin.Result.Companion;
            NIMClient.getService(SdkLifecycleObserver.class);
            this.state.setValue(Integer.valueOf(this.initialized));
            return true;
        } catch (Throwable th) {
            Result.a aVar2 = kotlin.Result.Companion;
            kotlin.Result.m788constructorimpl(p83.a(th));
            return false;
        }
    }

    public final wp1 onInitialized(e31<? super o40<? super k34>, ? extends Object> e31Var) {
        pn1.f(e31Var, Callback.METHOD_NAME);
        final cd2<Integer> cd2Var = this.state;
        return c.y(c.e(c.A(c.E(new ly0<Integer>() { // from class: com.netease.nimflutter.initialize.FLTInitializeService$onInitialized$$inlined$filter$1

            /* JADX INFO: renamed from: com.netease.nimflutter.initialize.FLTInitializeService$onInitialized$$inlined$filter$1$2, reason: invalid class name */
            public static final class AnonymousClass2 implements my0<Integer> {
                final /* synthetic */ my0 $this_unsafeFlow$inlined;
                final /* synthetic */ FLTInitializeService this$0;

                /* JADX INFO: renamed from: com.netease.nimflutter.initialize.FLTInitializeService$onInitialized$$inlined$filter$1$2$1, reason: invalid class name */
                @j90(c = "com.netease.nimflutter.initialize.FLTInitializeService$onInitialized$$inlined$filter$1$2", f = "Initializer.kt", l = {MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_DECLARE_LENGTH}, m = "emit")
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(o40 o40Var) {
                        super(o40Var);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(my0 my0Var, FLTInitializeService fLTInitializeService) {
                    this.$this_unsafeFlow$inlined = my0Var;
                    this.this$0 = fLTInitializeService;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // defpackage.my0
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public java.lang.Object emit(java.lang.Integer r6, defpackage.o40 r7) {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof com.netease.nimflutter.initialize.FLTInitializeService$onInitialized$$inlined$filter$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r7
                        com.netease.nimflutter.initialize.FLTInitializeService$onInitialized$$inlined$filter$1$2$1 r0 = (com.netease.nimflutter.initialize.FLTInitializeService$onInitialized$$inlined$filter$1.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.netease.nimflutter.initialize.FLTInitializeService$onInitialized$$inlined$filter$1$2$1 r0 = new com.netease.nimflutter.initialize.FLTInitializeService$onInitialized$$inlined$filter$1$2$1
                        r0.<init>(r7)
                    L18:
                        java.lang.Object r7 = r0.result
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.a.d()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        defpackage.p83.b(r7)
                        goto L53
                    L29:
                        java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                        java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                        r6.<init>(r7)
                        throw r6
                    L31:
                        defpackage.p83.b(r7)
                        my0 r7 = r5.$this_unsafeFlow$inlined
                        r2 = r6
                        java.lang.Number r2 = (java.lang.Number) r2
                        int r2 = r2.intValue()
                        com.netease.nimflutter.initialize.FLTInitializeService r4 = r5.this$0
                        int r4 = com.netease.nimflutter.initialize.FLTInitializeService.access$getInitialized$p(r4)
                        if (r2 != r4) goto L47
                        r2 = 1
                        goto L48
                    L47:
                        r2 = 0
                    L48:
                        if (r2 == 0) goto L53
                        r0.label = r3
                        java.lang.Object r6 = r7.emit(r6, r0)
                        if (r6 != r1) goto L53
                        return r1
                    L53:
                        k34 r6 = defpackage.k34.f23233a
                        return r6
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.netease.nimflutter.initialize.FLTInitializeService$onInitialized$$inlined$filter$1.AnonymousClass2.emit(java.lang.Object, o40):java.lang.Object");
                }
            }

            @Override // defpackage.ly0
            public Object collect(my0<? super Integer> my0Var, o40 o40Var) {
                Object objCollect = cd2Var.collect(new AnonymousClass2(my0Var, this), o40Var);
                return objCollect == b.d() ? objCollect : k34.f23233a;
            }
        }, 1), new AnonymousClass2(e31Var, null)), new AnonymousClass3(null)), getNimCore().getLifeCycleScope());
    }

    @Override // com.netease.nimflutter.FLTService
    public void onMethodCalled(String str, Map<String, ?> map, SafeResult safeResult) {
        NimResult failure;
        Object objM788constructorimpl;
        LoginInfo loginInfoFromMap;
        pn1.f(str, "method");
        pn1.f(map, "arguments");
        pn1.f(safeResult, "safeResult");
        final ResultCallback resultCallback = new ResultCallback(safeResult);
        if (!pn1.a(str, "initialize") || this.state.getValue().intValue() != this.initial) {
            if (isInitialized()) {
                ALog.e(getServiceName(), "duplicated initialize");
                failure = NimResult.Companion.getSUCCESS();
            } else {
                failure = NimResult.Companion.getFAILURE();
            }
            resultCallback.result(failure);
            return;
        }
        this.state.setValue(Integer.valueOf(this.initializing));
        try {
            Result.a aVar = kotlin.Result.Companion;
            Context applicationContext = getApplicationContext();
            Object obj = map.get("autoLoginInfo");
            if (obj != null) {
                LoginInfoFactory loginInfoFactory = LoginInfoFactory.INSTANCE;
                pn1.d(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, *>");
                loginInfoFromMap = loginInfoFactory.fromMap((Map) obj);
            } else {
                loginInfoFromMap = null;
            }
            SDKOptions sDKOptionsConfigureWithMap = InitializerKt.configureWithMap(new SDKOptions(), map);
            sDKOptionsConfigureWithMap.userInfoProvider = this.innerUserInfoProvider;
            k34 k34Var = k34.f23233a;
            setSdkOptions(sDKOptionsConfigureWithMap);
            NIMClient.config(applicationContext, loginInfoFromMap, sDKOptionsConfigureWithMap);
            NIMClient.initV2(getApplicationContext(), getSdkOptions());
            ((SdkLifecycleObserver) NIMClient.getService(SdkLifecycleObserver.class)).observeMainProcessInitCompleteResult(new Observer<Boolean>() { // from class: com.netease.nimflutter.initialize.FLTInitializeService$onMethodCalled$1$4
                @Override // com.netease.nimlib.sdk.Observer
                public /* bridge */ /* synthetic */ void onEvent(Boolean bool) {
                    onEvent(bool.booleanValue());
                }

                public void onEvent(boolean z) {
                    if (((Number) this.$this_runCatching.state.getValue()).intValue() == this.$this_runCatching.initializing) {
                        ALog.i(this.$this_runCatching.getServiceName(), "sdk initialize result: " + z);
                        cd2 cd2Var = this.$this_runCatching.state;
                        FLTInitializeService fLTInitializeService = this.$this_runCatching;
                        cd2Var.setValue(Integer.valueOf(z ? fLTInitializeService.initialized : fLTInitializeService.initial));
                        resultCallback.result(z ? NimResult.Companion.getSUCCESS() : NimResult.Companion.getFAILURE());
                        ((SdkLifecycleObserver) NIMClient.getService(SdkLifecycleObserver.class)).observeMainProcessInitCompleteResult(this, false);
                    }
                }
            }, true);
            objM788constructorimpl = kotlin.Result.m788constructorimpl(k34.f23233a);
        } catch (Throwable th) {
            Result.a aVar2 = kotlin.Result.Companion;
            objM788constructorimpl = kotlin.Result.m788constructorimpl(p83.a(th));
        }
        Throwable thM791exceptionOrNullimpl = kotlin.Result.m791exceptionOrNullimpl(objM788constructorimpl);
        if (thM791exceptionOrNullimpl != null) {
            ALog.e(getServiceName(), "sdk initialize exception", thM791exceptionOrNullimpl);
            this.state.setValue(Integer.valueOf(this.initial));
            resultCallback.result(NimResult.copy$default(NimResult.Companion.getFAILURE(), 0, null, thM791exceptionOrNullimpl.getMessage(), null, 11, null));
        }
    }

    public final void setSdkOptions(SDKOptions sDKOptions) {
        pn1.f(sDKOptions, "<set-?>");
        this.sdkOptions = sDKOptions;
    }
}
