package com.netease.nimflutter;

import android.app.Activity;
import android.content.Context;
import com.netease.nimflutter.initialize.FLTInitializeService;
import com.netease.nimflutter.services.FLTAudioRecorderService;
import com.netease.nimflutter.services.FLTAuthService;
import com.netease.nimflutter.services.FLTChatroomService;
import com.netease.nimflutter.services.FLTEventSubscribeService;
import com.netease.nimflutter.services.FLTMessageService;
import com.netease.nimflutter.services.FLTNOSService;
import com.netease.nimflutter.services.FLTPassThroughService;
import com.netease.nimflutter.services.FLTQChatChannelService;
import com.netease.nimflutter.services.FLTQChatMessageService;
import com.netease.nimflutter.services.FLTQChatObserverService;
import com.netease.nimflutter.services.FLTQChatPushService;
import com.netease.nimflutter.services.FLTQChatRoleService;
import com.netease.nimflutter.services.FLTQChatServerService;
import com.netease.nimflutter.services.FLTQChatService;
import com.netease.nimflutter.services.FLTSettingsService;
import com.netease.nimflutter.services.FLTSignallingService;
import com.netease.nimflutter.services.FLTSuperTeamService;
import com.netease.nimflutter.services.FLTSystemMessageService;
import com.netease.nimflutter.services.FLTTeamService;
import com.netease.nimflutter.services.FLTUserService;
import com.netease.nimlib.sdk.SDKOptions;
import com.netease.yunxin.kit.alog.ALog;
import com.sun.jna.Callback;
import defpackage.a50;
import defpackage.ce0;
import defpackage.cr3;
import defpackage.e31;
import defpackage.e50;
import defpackage.f50;
import defpackage.jj0;
import defpackage.k34;
import defpackage.o40;
import defpackage.pn1;
import defpackage.s31;
import defpackage.wp1;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes4.dex */
public final class NimCore {
    public static final Companion Companion = new Companion(null);
    private Activity activity;
    private final Context context;
    private final FlutterPlugin.FlutterAssets flutterAssets;
    private FLTInitializeService initializer;
    private final e50 lifeCycleScope;
    private ArrayList<SafeMethodChannel> methodChannel;
    private final Map<String, FLTService> services;
    private final String tag;

    /* JADX INFO: renamed from: com.netease.nimflutter.NimCore$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements s31<Context, NimCore, FLTInitializeService> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(2, FLTInitializeService.class, "<init>", "<init>(Landroid/content/Context;Lcom/netease/nimflutter/NimCore;)V", 0);
        }

        @Override // defpackage.s31
        public final FLTInitializeService invoke(Context context, NimCore nimCore) {
            pn1.f(context, "p0");
            pn1.f(nimCore, "p1");
            return new FLTInitializeService(context, nimCore);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.NimCore$10, reason: invalid class name */
    /* synthetic */ class AnonymousClass10 extends FunctionReferenceImpl implements s31<Context, NimCore, FLTSuperTeamService> {
        public static final AnonymousClass10 INSTANCE = new AnonymousClass10();

        AnonymousClass10() {
            super(2, FLTSuperTeamService.class, "<init>", "<init>(Landroid/content/Context;Lcom/netease/nimflutter/NimCore;)V", 0);
        }

        @Override // defpackage.s31
        public final FLTSuperTeamService invoke(Context context, NimCore nimCore) {
            pn1.f(context, "p0");
            pn1.f(nimCore, "p1");
            return new FLTSuperTeamService(context, nimCore);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.NimCore$11, reason: invalid class name */
    /* synthetic */ class AnonymousClass11 extends FunctionReferenceImpl implements s31<Context, NimCore, FLTNOSService> {
        public static final AnonymousClass11 INSTANCE = new AnonymousClass11();

        AnonymousClass11() {
            super(2, FLTNOSService.class, "<init>", "<init>(Landroid/content/Context;Lcom/netease/nimflutter/NimCore;)V", 0);
        }

        @Override // defpackage.s31
        public final FLTNOSService invoke(Context context, NimCore nimCore) {
            pn1.f(context, "p0");
            pn1.f(nimCore, "p1");
            return new FLTNOSService(context, nimCore);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.NimCore$12, reason: invalid class name */
    /* synthetic */ class AnonymousClass12 extends FunctionReferenceImpl implements s31<Context, NimCore, FLTSettingsService> {
        public static final AnonymousClass12 INSTANCE = new AnonymousClass12();

        AnonymousClass12() {
            super(2, FLTSettingsService.class, "<init>", "<init>(Landroid/content/Context;Lcom/netease/nimflutter/NimCore;)V", 0);
        }

        @Override // defpackage.s31
        public final FLTSettingsService invoke(Context context, NimCore nimCore) {
            pn1.f(context, "p0");
            pn1.f(nimCore, "p1");
            return new FLTSettingsService(context, nimCore);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.NimCore$13, reason: invalid class name */
    /* synthetic */ class AnonymousClass13 extends FunctionReferenceImpl implements s31<Context, NimCore, FLTPassThroughService> {
        public static final AnonymousClass13 INSTANCE = new AnonymousClass13();

        AnonymousClass13() {
            super(2, FLTPassThroughService.class, "<init>", "<init>(Landroid/content/Context;Lcom/netease/nimflutter/NimCore;)V", 0);
        }

        @Override // defpackage.s31
        public final FLTPassThroughService invoke(Context context, NimCore nimCore) {
            pn1.f(context, "p0");
            pn1.f(nimCore, "p1");
            return new FLTPassThroughService(context, nimCore);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.NimCore$14, reason: invalid class name */
    /* synthetic */ class AnonymousClass14 extends FunctionReferenceImpl implements s31<Context, NimCore, FLTSignallingService> {
        public static final AnonymousClass14 INSTANCE = new AnonymousClass14();

        AnonymousClass14() {
            super(2, FLTSignallingService.class, "<init>", "<init>(Landroid/content/Context;Lcom/netease/nimflutter/NimCore;)V", 0);
        }

        @Override // defpackage.s31
        public final FLTSignallingService invoke(Context context, NimCore nimCore) {
            pn1.f(context, "p0");
            pn1.f(nimCore, "p1");
            return new FLTSignallingService(context, nimCore);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.NimCore$15, reason: invalid class name */
    /* synthetic */ class AnonymousClass15 extends FunctionReferenceImpl implements s31<Context, NimCore, FLTQChatServerService> {
        public static final AnonymousClass15 INSTANCE = new AnonymousClass15();

        AnonymousClass15() {
            super(2, FLTQChatServerService.class, "<init>", "<init>(Landroid/content/Context;Lcom/netease/nimflutter/NimCore;)V", 0);
        }

        @Override // defpackage.s31
        public final FLTQChatServerService invoke(Context context, NimCore nimCore) {
            pn1.f(context, "p0");
            pn1.f(nimCore, "p1");
            return new FLTQChatServerService(context, nimCore);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.NimCore$16, reason: invalid class name */
    /* synthetic */ class AnonymousClass16 extends FunctionReferenceImpl implements s31<Context, NimCore, FLTQChatService> {
        public static final AnonymousClass16 INSTANCE = new AnonymousClass16();

        AnonymousClass16() {
            super(2, FLTQChatService.class, "<init>", "<init>(Landroid/content/Context;Lcom/netease/nimflutter/NimCore;)V", 0);
        }

        @Override // defpackage.s31
        public final FLTQChatService invoke(Context context, NimCore nimCore) {
            pn1.f(context, "p0");
            pn1.f(nimCore, "p1");
            return new FLTQChatService(context, nimCore);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.NimCore$17, reason: invalid class name */
    /* synthetic */ class AnonymousClass17 extends FunctionReferenceImpl implements s31<Context, NimCore, FLTQChatChannelService> {
        public static final AnonymousClass17 INSTANCE = new AnonymousClass17();

        AnonymousClass17() {
            super(2, FLTQChatChannelService.class, "<init>", "<init>(Landroid/content/Context;Lcom/netease/nimflutter/NimCore;)V", 0);
        }

        @Override // defpackage.s31
        public final FLTQChatChannelService invoke(Context context, NimCore nimCore) {
            pn1.f(context, "p0");
            pn1.f(nimCore, "p1");
            return new FLTQChatChannelService(context, nimCore);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.NimCore$18, reason: invalid class name */
    /* synthetic */ class AnonymousClass18 extends FunctionReferenceImpl implements s31<Context, NimCore, FLTQChatMessageService> {
        public static final AnonymousClass18 INSTANCE = new AnonymousClass18();

        AnonymousClass18() {
            super(2, FLTQChatMessageService.class, "<init>", "<init>(Landroid/content/Context;Lcom/netease/nimflutter/NimCore;)V", 0);
        }

        @Override // defpackage.s31
        public final FLTQChatMessageService invoke(Context context, NimCore nimCore) {
            pn1.f(context, "p0");
            pn1.f(nimCore, "p1");
            return new FLTQChatMessageService(context, nimCore);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.NimCore$19, reason: invalid class name */
    /* synthetic */ class AnonymousClass19 extends FunctionReferenceImpl implements s31<Context, NimCore, FLTQChatObserverService> {
        public static final AnonymousClass19 INSTANCE = new AnonymousClass19();

        AnonymousClass19() {
            super(2, FLTQChatObserverService.class, "<init>", "<init>(Landroid/content/Context;Lcom/netease/nimflutter/NimCore;)V", 0);
        }

        @Override // defpackage.s31
        public final FLTQChatObserverService invoke(Context context, NimCore nimCore) {
            pn1.f(context, "p0");
            pn1.f(nimCore, "p1");
            return new FLTQChatObserverService(context, nimCore);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.NimCore$2, reason: invalid class name */
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements s31<Context, NimCore, FLTAuthService> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        AnonymousClass2() {
            super(2, FLTAuthService.class, "<init>", "<init>(Landroid/content/Context;Lcom/netease/nimflutter/NimCore;)V", 0);
        }

        @Override // defpackage.s31
        public final FLTAuthService invoke(Context context, NimCore nimCore) {
            pn1.f(context, "p0");
            pn1.f(nimCore, "p1");
            return new FLTAuthService(context, nimCore);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.NimCore$20, reason: invalid class name */
    /* synthetic */ class AnonymousClass20 extends FunctionReferenceImpl implements s31<Context, NimCore, FLTQChatRoleService> {
        public static final AnonymousClass20 INSTANCE = new AnonymousClass20();

        AnonymousClass20() {
            super(2, FLTQChatRoleService.class, "<init>", "<init>(Landroid/content/Context;Lcom/netease/nimflutter/NimCore;)V", 0);
        }

        @Override // defpackage.s31
        public final FLTQChatRoleService invoke(Context context, NimCore nimCore) {
            pn1.f(context, "p0");
            pn1.f(nimCore, "p1");
            return new FLTQChatRoleService(context, nimCore);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.NimCore$21, reason: invalid class name */
    /* synthetic */ class AnonymousClass21 extends FunctionReferenceImpl implements s31<Context, NimCore, FLTQChatPushService> {
        public static final AnonymousClass21 INSTANCE = new AnonymousClass21();

        AnonymousClass21() {
            super(2, FLTQChatPushService.class, "<init>", "<init>(Landroid/content/Context;Lcom/netease/nimflutter/NimCore;)V", 0);
        }

        @Override // defpackage.s31
        public final FLTQChatPushService invoke(Context context, NimCore nimCore) {
            pn1.f(context, "p0");
            pn1.f(nimCore, "p1");
            return new FLTQChatPushService(context, nimCore);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.NimCore$3, reason: invalid class name */
    /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements s31<Context, NimCore, FLTMessageService> {
        public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

        AnonymousClass3() {
            super(2, FLTMessageService.class, "<init>", "<init>(Landroid/content/Context;Lcom/netease/nimflutter/NimCore;)V", 0);
        }

        @Override // defpackage.s31
        public final FLTMessageService invoke(Context context, NimCore nimCore) {
            pn1.f(context, "p0");
            pn1.f(nimCore, "p1");
            return new FLTMessageService(context, nimCore);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.NimCore$4, reason: invalid class name */
    /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements s31<Context, NimCore, FLTAudioRecorderService> {
        public static final AnonymousClass4 INSTANCE = new AnonymousClass4();

        AnonymousClass4() {
            super(2, FLTAudioRecorderService.class, "<init>", "<init>(Landroid/content/Context;Lcom/netease/nimflutter/NimCore;)V", 0);
        }

        @Override // defpackage.s31
        public final FLTAudioRecorderService invoke(Context context, NimCore nimCore) {
            pn1.f(context, "p0");
            pn1.f(nimCore, "p1");
            return new FLTAudioRecorderService(context, nimCore);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.NimCore$5, reason: invalid class name */
    /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements s31<Context, NimCore, FLTUserService> {
        public static final AnonymousClass5 INSTANCE = new AnonymousClass5();

        AnonymousClass5() {
            super(2, FLTUserService.class, "<init>", "<init>(Landroid/content/Context;Lcom/netease/nimflutter/NimCore;)V", 0);
        }

        @Override // defpackage.s31
        public final FLTUserService invoke(Context context, NimCore nimCore) {
            pn1.f(context, "p0");
            pn1.f(nimCore, "p1");
            return new FLTUserService(context, nimCore);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.NimCore$6, reason: invalid class name */
    /* synthetic */ class AnonymousClass6 extends FunctionReferenceImpl implements s31<Context, NimCore, FLTEventSubscribeService> {
        public static final AnonymousClass6 INSTANCE = new AnonymousClass6();

        AnonymousClass6() {
            super(2, FLTEventSubscribeService.class, "<init>", "<init>(Landroid/content/Context;Lcom/netease/nimflutter/NimCore;)V", 0);
        }

        @Override // defpackage.s31
        public final FLTEventSubscribeService invoke(Context context, NimCore nimCore) {
            pn1.f(context, "p0");
            pn1.f(nimCore, "p1");
            return new FLTEventSubscribeService(context, nimCore);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.NimCore$7, reason: invalid class name */
    /* synthetic */ class AnonymousClass7 extends FunctionReferenceImpl implements s31<Context, NimCore, FLTSystemMessageService> {
        public static final AnonymousClass7 INSTANCE = new AnonymousClass7();

        AnonymousClass7() {
            super(2, FLTSystemMessageService.class, "<init>", "<init>(Landroid/content/Context;Lcom/netease/nimflutter/NimCore;)V", 0);
        }

        @Override // defpackage.s31
        public final FLTSystemMessageService invoke(Context context, NimCore nimCore) {
            pn1.f(context, "p0");
            pn1.f(nimCore, "p1");
            return new FLTSystemMessageService(context, nimCore);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.NimCore$8, reason: invalid class name */
    /* synthetic */ class AnonymousClass8 extends FunctionReferenceImpl implements s31<Context, NimCore, FLTChatroomService> {
        public static final AnonymousClass8 INSTANCE = new AnonymousClass8();

        AnonymousClass8() {
            super(2, FLTChatroomService.class, "<init>", "<init>(Landroid/content/Context;Lcom/netease/nimflutter/NimCore;)V", 0);
        }

        @Override // defpackage.s31
        public final FLTChatroomService invoke(Context context, NimCore nimCore) {
            pn1.f(context, "p0");
            pn1.f(nimCore, "p1");
            return new FLTChatroomService(context, nimCore);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.NimCore$9, reason: invalid class name */
    /* synthetic */ class AnonymousClass9 extends FunctionReferenceImpl implements s31<Context, NimCore, FLTTeamService> {
        public static final AnonymousClass9 INSTANCE = new AnonymousClass9();

        AnonymousClass9() {
            super(2, FLTTeamService.class, "<init>", "<init>(Landroid/content/Context;Lcom/netease/nimflutter/NimCore;)V", 0);
        }

        @Override // defpackage.s31
        public final FLTTeamService invoke(Context context, NimCore nimCore) {
            pn1.f(context, "p0");
            pn1.f(nimCore, "p1");
            return new FLTTeamService(context, nimCore);
        }
    }

    public static final class Companion extends SingletonHolder<NimCore, Context, FlutterPlugin.FlutterAssets> {

        /* JADX INFO: renamed from: com.netease.nimflutter.NimCore$Companion$1, reason: invalid class name */
        /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements s31<Context, FlutterPlugin.FlutterAssets, NimCore> {
            public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

            AnonymousClass1() {
                super(2, NimCore.class, "<init>", "<init>(Landroid/content/Context;Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterAssets;)V", 0);
            }

            @Override // defpackage.s31
            public final NimCore invoke(Context context, FlutterPlugin.FlutterAssets flutterAssets) {
                pn1.f(context, "p0");
                pn1.f(flutterAssets, "p1");
                return new NimCore(context, flutterAssets, null);
            }
        }

        private Companion() {
            super(AnonymousClass1.INSTANCE);
        }

        public /* synthetic */ Companion(ce0 ce0Var) {
            this();
        }
    }

    private NimCore(Context context, FlutterPlugin.FlutterAssets flutterAssets) {
        this.context = context;
        this.flutterAssets = flutterAssets;
        this.lifeCycleScope = f50.a(cr3.b(null, 1, null).plus(jj0.c().J()).plus(new NimCore$special$$inlined$CoroutineExceptionHandler$1(a50.c0, this)));
        this.methodChannel = new ArrayList<>();
        this.services = new LinkedHashMap();
        registerService(AnonymousClass1.INSTANCE);
        registerService(AnonymousClass2.INSTANCE);
        registerService(AnonymousClass3.INSTANCE);
        registerService(AnonymousClass4.INSTANCE);
        registerService(AnonymousClass5.INSTANCE);
        registerService(AnonymousClass6.INSTANCE);
        registerService(AnonymousClass7.INSTANCE);
        registerService(AnonymousClass8.INSTANCE);
        registerService(AnonymousClass9.INSTANCE);
        registerService(AnonymousClass10.INSTANCE);
        registerService(AnonymousClass11.INSTANCE);
        registerService(AnonymousClass12.INSTANCE);
        registerService(AnonymousClass13.INSTANCE);
        registerService(AnonymousClass14.INSTANCE);
        registerService(AnonymousClass15.INSTANCE);
        registerService(AnonymousClass16.INSTANCE);
        registerService(AnonymousClass17.INSTANCE);
        registerService(AnonymousClass18.INSTANCE);
        registerService(AnonymousClass19.INSTANCE);
        registerService(AnonymousClass20.INSTANCE);
        registerService(AnonymousClass21.INSTANCE);
        this.tag = "FLTNimCore_K";
    }

    public /* synthetic */ NimCore(Context context, FlutterPlugin.FlutterAssets flutterAssets, ce0 ce0Var) {
        this(context, flutterAssets);
    }

    private final FLTService registerService(s31<? super Context, ? super NimCore, ? extends FLTService> s31Var) {
        FLTService fLTServiceInvoke = s31Var.invoke(this.context, this);
        this.services.put(fLTServiceInvoke.getServiceName(), fLTServiceInvoke);
        if (fLTServiceInvoke instanceof FLTInitializeService) {
            this.initializer = (FLTInitializeService) fLTServiceInvoke;
        }
        return fLTServiceInvoke;
    }

    public final Activity getActivity() {
        return this.activity;
    }

    public final FlutterPlugin.FlutterAssets getFlutterAssets() {
        return this.flutterAssets;
    }

    public final e50 getLifeCycleScope() {
        return this.lifeCycleScope;
    }

    public final ArrayList<SafeMethodChannel> getMethodChannel() {
        return this.methodChannel;
    }

    public final SDKOptions getSdkOptions() {
        FLTInitializeService fLTInitializeService = this.initializer;
        if (fLTInitializeService == null) {
            pn1.x("initializer");
            fLTInitializeService = null;
        }
        return fLTInitializeService.getSdkOptions();
    }

    public final boolean isInitialized() {
        FLTInitializeService fLTInitializeService = this.initializer;
        if (fLTInitializeService == null) {
            pn1.x("initializer");
            fLTInitializeService = null;
        }
        return fLTInitializeService.isInitialized();
    }

    public final wp1 onInitialized(e31<? super o40<? super k34>, ? extends Object> e31Var) {
        pn1.f(e31Var, Callback.METHOD_NAME);
        FLTInitializeService fLTInitializeService = this.initializer;
        if (fLTInitializeService == null) {
            pn1.x("initializer");
            fLTInitializeService = null;
        }
        return fLTInitializeService.onInitialized(e31Var);
    }

    public final void onMethodCall(String str, Map<String, ?> map, SafeResult safeResult) {
        pn1.f(str, "method");
        pn1.f(safeResult, "safeResult");
        if (map == null) {
            ALog.e(this.tag, str + " has not been implemented,arguments is null");
            safeResult.notImplemented();
            return;
        }
        Object obj = map.get("serviceName");
        FLTInitializeService fLTInitializeService = null;
        String str2 = obj instanceof String ? (String) obj : null;
        ALog.i(this.tag, "onMethodCall: " + str2 + '#' + str);
        if (!this.services.containsKey(str2)) {
            ALog.e(this.tag, str2 + '#' + str + " has not been implemented");
            safeResult.notImplemented();
            return;
        }
        FLTService fLTService = this.services.get(str2);
        pn1.d(fLTService, "null cannot be cast to non-null type com.netease.nimflutter.FLTService");
        FLTService fLTService2 = fLTService;
        if (!isInitialized()) {
            FLTInitializeService fLTInitializeService2 = this.initializer;
            if (fLTInitializeService2 == null) {
                pn1.x("initializer");
            } else {
                fLTInitializeService = fLTInitializeService2;
            }
            if (fLTService2 != fLTInitializeService) {
                safeResult.success(new NimResult(-1, null, "SDK Uninitialized", null, 10, null).toMap());
                return;
            }
        }
        fLTService2.dispatchFlutterMethodCall(str, map, safeResult);
    }

    public final void setActivity(Activity activity) {
        this.activity = activity;
    }

    public final void setMethodChannel(ArrayList<SafeMethodChannel> arrayList) {
        pn1.f(arrayList, "<set-?>");
        this.methodChannel = arrayList;
    }
}
