package com.netease.nimflutter.services;

import android.content.Context;
import com.netease.nimflutter.EnumTypeMappingRegistry;
import com.netease.nimflutter.FLTConvertKt;
import com.netease.nimflutter.FLTService;
import com.netease.nimflutter.NimCore;
import com.netease.nimflutter.NimResult;
import com.netease.nimflutter.NimResultContinuationCallback;
import com.netease.nimflutter.NimResultContinuationCallbackOfNothing;
import com.netease.nimlib.sdk.NIMClient;
import com.netease.nimlib.sdk.misc.DirCacheFileType;
import com.netease.nimlib.sdk.misc.MiscService;
import com.netease.nimlib.sdk.mixpush.MixPushService;
import com.netease.nimlib.sdk.settings.SettingsService;
import com.netease.nimlib.sdk.settings.model.NoDisturbConfig;
import com.umeng.analytics.AnalyticsConfig;
import com.umeng.analytics.pro.cj;
import defpackage.e31;
import defpackage.k14;
import defpackage.m90;
import defpackage.mu;
import defpackage.o40;
import defpackage.pn1;
import defpackage.rp;
import defpackage.s31;
import defpackage.t43;
import defpackage.ws1;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.b0;
import kotlin.collections.z;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.PropertyReference0Impl;

/* JADX INFO: loaded from: classes4.dex */
public final class FLTSettingsService extends FLTService {
    static final /* synthetic */ ws1<Object>[] $$delegatedProperties = {t43.g(new PropertyReference0Impl(FLTSettingsService.class, cj.q, "<v#0>", 0)), t43.g(new PropertyReference0Impl(FLTSettingsService.class, "enableRegularNotification", "<v#1>", 0)), t43.g(new PropertyReference0Impl(FLTSettingsService.class, "enableRevokeMessageNotification", "<v#2>", 0)), t43.g(new PropertyReference0Impl(FLTSettingsService.class, cj.q, "<v#3>", 0)), t43.g(new PropertyReference0Impl(FLTSettingsService.class, cj.q, "<v#4>", 0)), t43.g(new PropertyReference0Impl(FLTSettingsService.class, AnalyticsConfig.RTD_START_TIME, "<v#5>", 0)), t43.g(new PropertyReference0Impl(FLTSettingsService.class, "endTime", "<v#6>", 0)), t43.g(new PropertyReference0Impl(FLTSettingsService.class, cj.q, "<v#7>", 0)), t43.g(new PropertyReference0Impl(FLTSettingsService.class, "partial", "<v#8>", 0)), t43.g(new PropertyReference0Impl(FLTSettingsService.class, "chatroomId", "<v#9>", 0)), t43.g(new PropertyReference0Impl(FLTSettingsService.class, "comment", "<v#10>", 0)), t43.g(new PropertyReference0Impl(FLTSettingsService.class, "fileTypes", "<v#11>", 0)), t43.g(new PropertyReference0Impl(FLTSettingsService.class, AnalyticsConfig.RTD_START_TIME, "<v#12>", 0)), t43.g(new PropertyReference0Impl(FLTSettingsService.class, "endTime", "<v#13>", 0)), t43.g(new PropertyReference0Impl(FLTSettingsService.class, "fileTypes", "<v#14>", 0)), t43.g(new PropertyReference0Impl(FLTSettingsService.class, AnalyticsConfig.RTD_START_TIME, "<v#15>", 0)), t43.g(new PropertyReference0Impl(FLTSettingsService.class, "endTime", "<v#16>", 0))};
    private final String serviceName;

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSettingsService$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
        AnonymousClass1(Object obj) {
            super(2, obj, FLTSettingsService.class, "enableMobilePushWhenPCOnline", "enableMobilePushWhenPCOnline(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
            return ((FLTSettingsService) this.receiver).enableMobilePushWhenPCOnline(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSettingsService$10, reason: invalid class name */
    /* synthetic */ class AnonymousClass10 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
        AnonymousClass10(Object obj) {
            super(2, obj, FLTSettingsService.class, "updateNotificationConfig", "updateNotificationConfig(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
            return ((FLTSettingsService) this.receiver).updateNotificationConfig(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSettingsService$11, reason: invalid class name */
    /* synthetic */ class AnonymousClass11 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<String>>, Object> {
        AnonymousClass11(Object obj) {
            super(2, obj, FLTSettingsService.class, "archiveLogs", "archiveLogs(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult<String>> o40Var) {
            return ((FLTSettingsService) this.receiver).archiveLogs(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSettingsService$12, reason: invalid class name */
    /* synthetic */ class AnonymousClass12 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<String>>, Object> {
        AnonymousClass12(Object obj) {
            super(2, obj, FLTSettingsService.class, "uploadLogs", "uploadLogs(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult<String>> o40Var) {
            return ((FLTSettingsService) this.receiver).uploadLogs(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSettingsService$13, reason: invalid class name */
    /* synthetic */ class AnonymousClass13 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<Long>>, Object> {
        AnonymousClass13(Object obj) {
            super(2, obj, FLTSettingsService.class, "getSizeOfDirCache", "getSizeOfDirCache(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult<Long>> o40Var) {
            return ((FLTSettingsService) this.receiver).getSizeOfDirCache(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSettingsService$14, reason: invalid class name */
    /* synthetic */ class AnonymousClass14 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
        AnonymousClass14(Object obj) {
            super(2, obj, FLTSettingsService.class, "clearDirCache", "clearDirCache(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
            return ((FLTSettingsService) this.receiver).clearDirCache(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSettingsService$2, reason: invalid class name */
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<Boolean>>, Object> {
        AnonymousClass2(Object obj) {
            super(2, obj, FLTSettingsService.class, "isMobilePushEnabledWhenPCOnline", "isMobilePushEnabledWhenPCOnline(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult<Boolean>> o40Var) {
            return ((FLTSettingsService) this.receiver).isMobilePushEnabledWhenPCOnline(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSettingsService$3, reason: invalid class name */
    /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
        AnonymousClass3(Object obj) {
            super(2, obj, FLTSettingsService.class, "enableNotification", "enableNotification(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
            return ((FLTSettingsService) this.receiver).enableNotification(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSettingsService$4, reason: invalid class name */
    /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
        AnonymousClass4(Object obj) {
            super(2, obj, FLTSettingsService.class, "enablePushService", "enablePushService(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
            return ((FLTSettingsService) this.receiver).enablePushService(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSettingsService$5, reason: invalid class name */
    /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<Boolean>>, Object> {
        AnonymousClass5(Object obj) {
            super(2, obj, FLTSettingsService.class, "isPushServiceEnabled", "isPushServiceEnabled(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult<Boolean>> o40Var) {
            return ((FLTSettingsService) this.receiver).isPushServiceEnabled(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSettingsService$6, reason: invalid class name */
    /* synthetic */ class AnonymousClass6 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<NoDisturbConfig>>, Object> {
        AnonymousClass6(Object obj) {
            super(2, obj, FLTSettingsService.class, "getPushNoDisturbConfig", "getPushNoDisturbConfig(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult<NoDisturbConfig>> o40Var) {
            return ((FLTSettingsService) this.receiver).getPushNoDisturbConfig(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSettingsService$7, reason: invalid class name */
    /* synthetic */ class AnonymousClass7 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
        AnonymousClass7(Object obj) {
            super(2, obj, FLTSettingsService.class, "setPushNoDisturbConfig", "setPushNoDisturbConfig(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
            return ((FLTSettingsService) this.receiver).setPushNoDisturbConfig(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSettingsService$8, reason: invalid class name */
    /* synthetic */ class AnonymousClass8 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<Boolean>>, Object> {
        AnonymousClass8(Object obj) {
            super(2, obj, FLTSettingsService.class, "isPushShowDetailEnabled", "isPushShowDetailEnabled(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult<Boolean>> o40Var) {
            return ((FLTSettingsService) this.receiver).isPushShowDetailEnabled(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSettingsService$9, reason: invalid class name */
    /* synthetic */ class AnonymousClass9 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
        AnonymousClass9(Object obj) {
            super(2, obj, FLTSettingsService.class, "enablePushShowDetail", "enablePushShowDetail(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
            return ((FLTSettingsService) this.receiver).enablePushShowDetail(map, o40Var);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FLTSettingsService(Context context, NimCore nimCore) {
        super(context, nimCore);
        pn1.f(context, "applicationContext");
        pn1.f(nimCore, "nimCore");
        this.serviceName = "SettingsService";
        registerFlutterMethodCalls(k14.a("enableMobilePushWhenPCOnline", new AnonymousClass1(this)), k14.a("isMobilePushEnabledWhenPCOnline", new AnonymousClass2(this)), k14.a("enableNotification", new AnonymousClass3(this)), k14.a("enablePushService", new AnonymousClass4(this)), k14.a("isPushServiceEnabled", new AnonymousClass5(this)), k14.a("getPushNoDisturbConfig", new AnonymousClass6(this)), k14.a("setPushNoDisturbConfig", new AnonymousClass7(this)), k14.a("isPushShowDetailEnabled", new AnonymousClass8(this)), k14.a("enablePushShowDetail", new AnonymousClass9(this)), k14.a("updateNotificationConfig", new AnonymousClass10(this)), k14.a("archiveLogs", new AnonymousClass11(this)), k14.a("uploadLogs", new AnonymousClass12(this)), k14.a("getSizeOfDirCache", new AnonymousClass13(this)), k14.a("clearDirCache", new AnonymousClass14(this)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object archiveLogs(Map<String, ?> map, o40<? super NimResult<String>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        ((MiscService) NIMClient.getService(MiscService.class)).zipLogs().setCallback(new NimResultContinuationCallback(muVar, null, 2, null));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object clearDirCache(Map<String, ?> map, o40<? super NimResult> o40Var) {
        Map mapB = z.b(map, new e31<String, Object>() { // from class: com.netease.nimflutter.services.FLTSettingsService$clearDirCache$args$1
            @Override // defpackage.e31
            public final Object invoke(String str) {
                pn1.f(str, "it");
                return null;
            }
        });
        List<String> listClearDirCache$lambda$22 = clearDirCache$lambda$22(mapB);
        ArrayList arrayList = new ArrayList(kotlin.collections.p.s(listClearDirCache$lambda$22, 10));
        for (String str : listClearDirCache$lambda$22) {
            Map<?, Object> map2 = EnumTypeMappingRegistry.INSTANCE.getEnumTypeMappingRegistry().get(DirCacheFileType.class);
            pn1.d(map2, "null cannot be cast to non-null type kotlin.collections.Map<TYPE of com.netease.nimflutter.EnumTypeMappingRegistry.enumFromValue, V of com.netease.nimflutter.EnumTypeMappingRegistry.enumFromValue>");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<?, Object> entry : map2.entrySet()) {
                if (pn1.a(entry.getValue(), str)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            arrayList.add((DirCacheFileType) CollectionsKt___CollectionsKt.L(linkedHashMap.keySet()));
        }
        List<DirCacheFileType> listI0 = CollectionsKt___CollectionsKt.i0(arrayList);
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        ((MiscService) NIMClient.getService(MiscService.class)).clearDirCache(listI0, clearDirCache$lambda$24(mapB).longValue(), clearDirCache$lambda$25(mapB).longValue()).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    private static final List<String> clearDirCache$lambda$22(Map<String, ? extends Object> map) {
        return (List) z.a(map, $$delegatedProperties[14].getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Number clearDirCache$lambda$24(Map<String, ? extends Object> map) {
        return (Number) z.a(map, $$delegatedProperties[15].getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Number clearDirCache$lambda$25(Map<String, ? extends Object> map) {
        return (Number) z.a(map, $$delegatedProperties[16].getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object enableMobilePushWhenPCOnline(Map<String, ?> map, o40<? super NimResult> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        ((SettingsService) NIMClient.getService(SettingsService.class)).updateMultiportPushConfig(!enableMobilePushWhenPCOnline$lambda$1$lambda$0(map)).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean enableMobilePushWhenPCOnline$lambda$1$lambda$0(Map<String, ?> map) {
        return ((Boolean) z.a(map, $$delegatedProperties[0].getName())).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object enableNotification(Map<String, ?> map, o40<? super NimResult> o40Var) {
        NIMClient.toggleNotification(enableNotification$lambda$2(map));
        NIMClient.toggleRevokeMessageNotification(enableNotification$lambda$3(map));
        return NimResult.Companion.getSUCCESS();
    }

    private static final boolean enableNotification$lambda$2(Map<String, ?> map) {
        return ((Boolean) z.a(map, $$delegatedProperties[1].getName())).booleanValue();
    }

    private static final boolean enableNotification$lambda$3(Map<String, ?> map) {
        return ((Boolean) z.a(map, $$delegatedProperties[2].getName())).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object enablePushService(Map<String, ?> map, o40<? super NimResult> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        ((MixPushService) NIMClient.getService(MixPushService.class)).enable(enablePushService$lambda$5$lambda$4(map)).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean enablePushService$lambda$5$lambda$4(Map<String, ?> map) {
        return ((Boolean) z.a(map, $$delegatedProperties[3].getName())).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object enablePushShowDetail(Map<String, ?> map, o40<? super NimResult> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        ((MixPushService) NIMClient.getService(MixPushService.class)).setPushShowNoDetail(!enablePushShowDetail$lambda$11$lambda$10(map)).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean enablePushShowDetail$lambda$11$lambda$10(Map<String, ?> map) {
        return ((Boolean) z.a(map, $$delegatedProperties[7].getName())).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getPushNoDisturbConfig(Map<String, ?> map, o40<? super NimResult<NoDisturbConfig>> o40Var) {
        return new NimResult(0, ((MixPushService) NIMClient.getService(MixPushService.class)).getPushNoDisturbConfig(), null, new e31<NoDisturbConfig, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTSettingsService.getPushNoDisturbConfig.2
            @Override // defpackage.e31
            public final Map<String, Object> invoke(NoDisturbConfig noDisturbConfig) {
                pn1.f(noDisturbConfig, "it");
                return b0.k(k14.a(cj.q, Boolean.valueOf(noDisturbConfig.isOpen())), k14.a(AnalyticsConfig.RTD_START_TIME, noDisturbConfig.getStartTimeString()), k14.a("endTime", noDisturbConfig.getStopTimeString()));
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getSizeOfDirCache(Map<String, ?> map, o40<? super NimResult<Long>> o40Var) {
        Map mapB = z.b(map, new e31<String, Object>() { // from class: com.netease.nimflutter.services.FLTSettingsService$getSizeOfDirCache$args$1
            @Override // defpackage.e31
            public final Object invoke(String str) {
                pn1.f(str, "it");
                return null;
            }
        });
        List<String> sizeOfDirCache$lambda$17 = getSizeOfDirCache$lambda$17(mapB);
        ArrayList arrayList = new ArrayList(kotlin.collections.p.s(sizeOfDirCache$lambda$17, 10));
        for (String str : sizeOfDirCache$lambda$17) {
            Map<?, Object> map2 = EnumTypeMappingRegistry.INSTANCE.getEnumTypeMappingRegistry().get(DirCacheFileType.class);
            pn1.d(map2, "null cannot be cast to non-null type kotlin.collections.Map<TYPE of com.netease.nimflutter.EnumTypeMappingRegistry.enumFromValue, V of com.netease.nimflutter.EnumTypeMappingRegistry.enumFromValue>");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<?, Object> entry : map2.entrySet()) {
                if (pn1.a(entry.getValue(), str)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            arrayList.add((DirCacheFileType) CollectionsKt___CollectionsKt.L(linkedHashMap.keySet()));
        }
        List<DirCacheFileType> listI0 = CollectionsKt___CollectionsKt.i0(arrayList);
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        ((MiscService) NIMClient.getService(MiscService.class)).getSizeOfDirCache(listI0, getSizeOfDirCache$lambda$19(mapB).longValue(), getSizeOfDirCache$lambda$20(mapB).longValue()).setCallback(new NimResultContinuationCallback(muVar, new e31<Long, NimResult<Long>>() { // from class: com.netease.nimflutter.services.FLTSettingsService$getSizeOfDirCache$2$1
            @Override // defpackage.e31
            public final NimResult<Long> invoke(Long l) {
                return new NimResult<>(0, l, null, null, 12, null);
            }
        }));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    private static final List<String> getSizeOfDirCache$lambda$17(Map<String, ? extends Object> map) {
        return (List) z.a(map, $$delegatedProperties[11].getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Number getSizeOfDirCache$lambda$19(Map<String, ? extends Object> map) {
        return (Number) z.a(map, $$delegatedProperties[12].getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Number getSizeOfDirCache$lambda$20(Map<String, ? extends Object> map) {
        return (Number) z.a(map, $$delegatedProperties[13].getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object isMobilePushEnabledWhenPCOnline(Map<String, ?> map, o40<? super NimResult<Boolean>> o40Var) {
        return new NimResult(0, rp.a(!((SettingsService) NIMClient.getService(SettingsService.class)).isMultiportPushOpen()), null, null, 12, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object isPushServiceEnabled(Map<String, ?> map, o40<? super NimResult<Boolean>> o40Var) {
        return new NimResult(0, rp.a(((MixPushService) NIMClient.getService(MixPushService.class)).isEnable()), null, null, 12, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object isPushShowDetailEnabled(Map<String, ?> map, o40<? super NimResult<Boolean>> o40Var) {
        return new NimResult(0, rp.a(!((MixPushService) NIMClient.getService(MixPushService.class)).isPushShowNoDetail()), null, null, 12, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object setPushNoDisturbConfig(Map<String, ?> map, o40<? super NimResult> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        Map mapB = z.b(map, new e31<String, Object>() { // from class: com.netease.nimflutter.services.FLTSettingsService$setPushNoDisturbConfig$2$args$1
            @Override // defpackage.e31
            public final Object invoke(String str) {
                pn1.f(str, "it");
                return null;
            }
        });
        ((MixPushService) NIMClient.getService(MixPushService.class)).setPushNoDisturbConfig(setPushNoDisturbConfig$lambda$9$lambda$6(mapB), setPushNoDisturbConfig$lambda$9$lambda$7(mapB), setPushNoDisturbConfig$lambda$9$lambda$8(mapB)).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setPushNoDisturbConfig$lambda$9$lambda$6(Map<String, ? extends Object> map) {
        return ((Boolean) z.a(map, $$delegatedProperties[4].getName())).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setPushNoDisturbConfig$lambda$9$lambda$7(Map<String, ? extends Object> map) {
        return (String) z.a(map, $$delegatedProperties[5].getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setPushNoDisturbConfig$lambda$9$lambda$8(Map<String, ? extends Object> map) {
        return (String) z.a(map, $$delegatedProperties[6].getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object updateNotificationConfig(Map<String, ?> map, o40<? super NimResult> o40Var) {
        NIMClient.updateStatusBarNotificationConfig(FLTConvertKt.convertToStatusBarNotificationConfig(map));
        return NimResult.Companion.getSUCCESS();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object uploadLogs(Map<String, ?> map, o40<? super NimResult<String>> o40Var) {
        Map mapB = z.b(map, new e31<String, Object>() { // from class: com.netease.nimflutter.services.FLTSettingsService$uploadLogs$args$1
            @Override // defpackage.e31
            public final Object invoke(String str) {
                pn1.f(str, "it");
                return null;
            }
        });
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        MiscService miscService = (MiscService) NIMClient.getService(MiscService.class);
        boolean zUploadLogs$lambda$13 = uploadLogs$lambda$13(mapB);
        String strUploadLogs$lambda$14 = uploadLogs$lambda$14(mapB);
        if (strUploadLogs$lambda$14 == null) {
            strUploadLogs$lambda$14 = "";
        }
        String strUploadLogs$lambda$15 = uploadLogs$lambda$15(mapB);
        miscService.getSdkLogUpload(zUploadLogs$lambda$13, strUploadLogs$lambda$14, strUploadLogs$lambda$15 != null ? strUploadLogs$lambda$15 : "").setCallback(new NimResultContinuationCallback(muVar, null, 2, null));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean uploadLogs$lambda$13(Map<String, ? extends Object> map) {
        return ((Boolean) z.a(map, $$delegatedProperties[8].getName())).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String uploadLogs$lambda$14(Map<String, ? extends Object> map) {
        return (String) z.a(map, $$delegatedProperties[9].getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String uploadLogs$lambda$15(Map<String, ? extends Object> map) {
        return (String) z.a(map, $$delegatedProperties[10].getName());
    }

    @Override // com.netease.nimflutter.FLTService
    public String getServiceName() {
        return this.serviceName;
    }
}
