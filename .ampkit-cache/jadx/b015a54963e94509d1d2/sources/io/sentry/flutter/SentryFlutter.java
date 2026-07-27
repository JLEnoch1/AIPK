package io.sentry.flutter;

import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.taobao.accs.common.Constants;
import com.umeng.analytics.pro.bd;
import defpackage.ce0;
import defpackage.e31;
import defpackage.jd1;
import defpackage.k34;
import defpackage.ld3;
import defpackage.pn1;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.SentryReplayEvent;
import io.sentry.SentryReplayOptions;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.c0;
import io.sentry.flutter.SentryFlutter;
import io.sentry.rrweb.b;
import io.sentry.rrweb.e;
import java.net.Proxy;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.b0;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public final class SentryFlutter {
    public static final String ANDROID_SDK = "sentry.java.android.flutter";
    public static final Companion Companion = new Companion(null);
    public static final String FLUTTER_SDK = "sentry.dart.flutter";
    public static final String NATIVE_SDK = "sentry.native.android.flutter";
    private boolean autoPerformanceTracingEnabled;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(ce0 ce0Var) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateReplayOptions(SentryAndroidOptions sentryAndroidOptions, Map<String, ? extends Object> map) {
        SentryReplayOptions sessionReplay = sentryAndroidOptions.getSessionReplay();
        pn1.e(sessionReplay, "options.sessionReplay");
        Object obj = map.get("quality");
        String str = obj instanceof String ? (String) obj : null;
        sessionReplay.u(pn1.a(str, "low") ? SentryReplayOptions.SentryReplayQuality.LOW : pn1.a(str, "high") ? SentryReplayOptions.SentryReplayQuality.HIGH : SentryReplayOptions.SentryReplayQuality.MEDIUM);
        Object obj2 = map.get("sessionSampleRate");
        Number number = obj2 instanceof Number ? (Number) obj2 : null;
        sessionReplay.w(number != null ? Double.valueOf(number.doubleValue()) : null);
        Object obj3 = map.get("onErrorSampleRate");
        Number number2 = obj3 instanceof Number ? (Number) obj3 : null;
        sessionReplay.t(number2 != null ? Double.valueOf(number2.doubleValue()) : null);
        sessionReplay.x(false);
        Object obj4 = map.get("tags");
        final Map mapH = obj4 instanceof Map ? (Map) obj4 : null;
        if (mapH == null) {
            mapH = b0.h();
        }
        sentryAndroidOptions.setBeforeSendReplay(new SentryOptions.e() { // from class: tf3
            @Override // io.sentry.SentryOptions.e
            public final SentryReplayEvent a(SentryReplayEvent sentryReplayEvent, jd1 jd1Var) {
                return SentryFlutter.updateReplayOptions$lambda$4(mapH, sentryReplayEvent, jd1Var);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SentryReplayEvent updateReplayOptions$lambda$4(Map map, SentryReplayEvent sentryReplayEvent, jd1 jd1Var) {
        List<? extends b> listA;
        Object next;
        pn1.f(map, "$tags");
        pn1.f(sentryReplayEvent, NotificationCompat.CATEGORY_EVENT);
        pn1.f(jd1Var, "hint");
        c0 c0VarF = jd1Var.f();
        if (c0VarF != null && (listA = c0VarF.a()) != null) {
            Iterator<T> it = listA.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((b) next) instanceof e) {
                    break;
                }
            }
            b bVar = (b) next;
            if (bVar != null) {
                Map<String, Object> mapG = ((e) bVar).g();
                pn1.e(mapG, "optionsEvent as RRWebOptionsEvent).optionsPayload");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<String, Object> entry : mapG.entrySet()) {
                    String key = entry.getKey();
                    pn1.e(key, "it");
                    if (StringsKt__StringsKt.C(key, "mask", false, 2, null)) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                Iterator it2 = linkedHashMap.entrySet().iterator();
                while (it2.hasNext()) {
                    mapG.remove((String) ((Map.Entry) it2.next()).getKey());
                }
                mapG.putAll(map);
            }
        }
        return sentryReplayEvent;
    }

    public final boolean getAutoPerformanceTracingEnabled() {
        return this.autoPerformanceTracingEnabled;
    }

    public final void setAutoPerformanceTracingEnabled(boolean z) {
        this.autoPerformanceTracingEnabled = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v24, types: [T, ld3] */
    /* JADX WARN: Type inference failed for: r1v33, types: [T, ld3] */
    public final void updateOptions(final SentryAndroidOptions sentryAndroidOptions, final Map<String, ? extends Object> map) {
        pn1.f(sentryAndroidOptions, "options");
        pn1.f(map, "data");
        SentryFlutterKt.getIfNotNull(map, "dsn", new e31<String, k34>() { // from class: io.sentry.flutter.SentryFlutter.updateOptions.1
            {
                super(1);
            }

            @Override // defpackage.e31
            public /* bridge */ /* synthetic */ k34 invoke(String str) {
                invoke2(str);
                return k34.f23233a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                pn1.f(str, "it");
                sentryAndroidOptions.setDsn(str);
            }
        });
        SentryFlutterKt.getIfNotNull(map, "debug", new e31<Boolean, k34>() { // from class: io.sentry.flutter.SentryFlutter.updateOptions.2
            {
                super(1);
            }

            @Override // defpackage.e31
            public /* bridge */ /* synthetic */ k34 invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return k34.f23233a;
            }

            public final void invoke(boolean z) {
                sentryAndroidOptions.setDebug(z);
            }
        });
        SentryFlutterKt.getIfNotNull(map, "environment", new e31<String, k34>() { // from class: io.sentry.flutter.SentryFlutter.updateOptions.3
            {
                super(1);
            }

            @Override // defpackage.e31
            public /* bridge */ /* synthetic */ k34 invoke(String str) {
                invoke2(str);
                return k34.f23233a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                pn1.f(str, "it");
                sentryAndroidOptions.setEnvironment(str);
            }
        });
        SentryFlutterKt.getIfNotNull(map, "release", new e31<String, k34>() { // from class: io.sentry.flutter.SentryFlutter.updateOptions.4
            {
                super(1);
            }

            @Override // defpackage.e31
            public /* bridge */ /* synthetic */ k34 invoke(String str) {
                invoke2(str);
                return k34.f23233a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                pn1.f(str, "it");
                sentryAndroidOptions.setRelease(str);
            }
        });
        SentryFlutterKt.getIfNotNull(map, "dist", new e31<String, k34>() { // from class: io.sentry.flutter.SentryFlutter.updateOptions.5
            {
                super(1);
            }

            @Override // defpackage.e31
            public /* bridge */ /* synthetic */ k34 invoke(String str) {
                invoke2(str);
                return k34.f23233a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                pn1.f(str, "it");
                sentryAndroidOptions.setDist(str);
            }
        });
        SentryFlutterKt.getIfNotNull(map, "enableAutoSessionTracking", new e31<Boolean, k34>() { // from class: io.sentry.flutter.SentryFlutter.updateOptions.6
            {
                super(1);
            }

            @Override // defpackage.e31
            public /* bridge */ /* synthetic */ k34 invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return k34.f23233a;
            }

            public final void invoke(boolean z) {
                sentryAndroidOptions.setEnableAutoSessionTracking(z);
            }
        });
        SentryFlutterKt.getIfNotNull(map, "autoSessionTrackingIntervalMillis", new e31<Long, k34>() { // from class: io.sentry.flutter.SentryFlutter.updateOptions.7
            {
                super(1);
            }

            @Override // defpackage.e31
            public /* bridge */ /* synthetic */ k34 invoke(Long l) {
                invoke(l.longValue());
                return k34.f23233a;
            }

            public final void invoke(long j) {
                sentryAndroidOptions.setSessionTrackingIntervalMillis(j);
            }
        });
        SentryFlutterKt.getIfNotNull(map, "anrTimeoutIntervalMillis", new e31<Long, k34>() { // from class: io.sentry.flutter.SentryFlutter.updateOptions.8
            {
                super(1);
            }

            @Override // defpackage.e31
            public /* bridge */ /* synthetic */ k34 invoke(Long l) {
                invoke(l.longValue());
                return k34.f23233a;
            }

            public final void invoke(long j) {
                sentryAndroidOptions.setAnrTimeoutIntervalMillis(j);
            }
        });
        SentryFlutterKt.getIfNotNull(map, "attachThreads", new e31<Boolean, k34>() { // from class: io.sentry.flutter.SentryFlutter.updateOptions.9
            {
                super(1);
            }

            @Override // defpackage.e31
            public /* bridge */ /* synthetic */ k34 invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return k34.f23233a;
            }

            public final void invoke(boolean z) {
                sentryAndroidOptions.setAttachThreads(z);
            }
        });
        SentryFlutterKt.getIfNotNull(map, "attachStacktrace", new e31<Boolean, k34>() { // from class: io.sentry.flutter.SentryFlutter.updateOptions.10
            {
                super(1);
            }

            @Override // defpackage.e31
            public /* bridge */ /* synthetic */ k34 invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return k34.f23233a;
            }

            public final void invoke(boolean z) {
                sentryAndroidOptions.setAttachStacktrace(z);
            }
        });
        SentryFlutterKt.getIfNotNull(map, "enableAutoNativeBreadcrumbs", new e31<Boolean, k34>() { // from class: io.sentry.flutter.SentryFlutter.updateOptions.11
            {
                super(1);
            }

            @Override // defpackage.e31
            public /* bridge */ /* synthetic */ k34 invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return k34.f23233a;
            }

            public final void invoke(boolean z) {
                sentryAndroidOptions.setEnableActivityLifecycleBreadcrumbs(z);
                sentryAndroidOptions.setEnableAppLifecycleBreadcrumbs(z);
                sentryAndroidOptions.setEnableSystemEventBreadcrumbs(z);
                sentryAndroidOptions.setEnableAppComponentBreadcrumbs(z);
                sentryAndroidOptions.setEnableUserInteractionBreadcrumbs(z);
            }
        });
        SentryFlutterKt.getIfNotNull(map, "maxBreadcrumbs", new e31<Integer, k34>() { // from class: io.sentry.flutter.SentryFlutter.updateOptions.12
            {
                super(1);
            }

            @Override // defpackage.e31
            public /* bridge */ /* synthetic */ k34 invoke(Integer num) {
                invoke(num.intValue());
                return k34.f23233a;
            }

            public final void invoke(int i) {
                sentryAndroidOptions.setMaxBreadcrumbs(i);
            }
        });
        SentryFlutterKt.getIfNotNull(map, "maxCacheItems", new e31<Integer, k34>() { // from class: io.sentry.flutter.SentryFlutter.updateOptions.13
            {
                super(1);
            }

            @Override // defpackage.e31
            public /* bridge */ /* synthetic */ k34 invoke(Integer num) {
                invoke(num.intValue());
                return k34.f23233a;
            }

            public final void invoke(int i) {
                sentryAndroidOptions.setMaxCacheItems(i);
            }
        });
        SentryFlutterKt.getIfNotNull(map, "diagnosticLevel", new e31<String, k34>() { // from class: io.sentry.flutter.SentryFlutter.updateOptions.14
            {
                super(1);
            }

            @Override // defpackage.e31
            public /* bridge */ /* synthetic */ k34 invoke(String str) {
                invoke2(str);
                return k34.f23233a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                pn1.f(str, "it");
                if (sentryAndroidOptions.isDebug()) {
                    Locale locale = Locale.ROOT;
                    pn1.e(locale, "ROOT");
                    String upperCase = str.toUpperCase(locale);
                    pn1.e(upperCase, "this as java.lang.String).toUpperCase(locale)");
                    sentryAndroidOptions.setDiagnosticLevel(SentryLevel.valueOf(upperCase));
                }
            }
        });
        SentryFlutterKt.getIfNotNull(map, "anrEnabled", new e31<Boolean, k34>() { // from class: io.sentry.flutter.SentryFlutter.updateOptions.15
            {
                super(1);
            }

            @Override // defpackage.e31
            public /* bridge */ /* synthetic */ k34 invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return k34.f23233a;
            }

            public final void invoke(boolean z) {
                sentryAndroidOptions.setAnrEnabled(z);
            }
        });
        SentryFlutterKt.getIfNotNull(map, "sendDefaultPii", new e31<Boolean, k34>() { // from class: io.sentry.flutter.SentryFlutter.updateOptions.16
            {
                super(1);
            }

            @Override // defpackage.e31
            public /* bridge */ /* synthetic */ k34 invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return k34.f23233a;
            }

            public final void invoke(boolean z) {
                sentryAndroidOptions.setSendDefaultPii(z);
            }
        });
        SentryFlutterKt.getIfNotNull(map, "enableNdkScopeSync", new e31<Boolean, k34>() { // from class: io.sentry.flutter.SentryFlutter.updateOptions.17
            {
                super(1);
            }

            @Override // defpackage.e31
            public /* bridge */ /* synthetic */ k34 invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return k34.f23233a;
            }

            public final void invoke(boolean z) {
                sentryAndroidOptions.setEnableScopeSync(z);
            }
        });
        SentryFlutterKt.getIfNotNull(map, "proguardUuid", new e31<String, k34>() { // from class: io.sentry.flutter.SentryFlutter.updateOptions.18
            {
                super(1);
            }

            @Override // defpackage.e31
            public /* bridge */ /* synthetic */ k34 invoke(String str) {
                invoke2(str);
                return k34.f23233a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                pn1.f(str, "it");
                sentryAndroidOptions.setProguardUuid(str);
            }
        });
        SentryFlutterKt.getIfNotNull(map, "enableSpotlight", new e31<Boolean, k34>() { // from class: io.sentry.flutter.SentryFlutter.updateOptions.19
            {
                super(1);
            }

            @Override // defpackage.e31
            public /* bridge */ /* synthetic */ k34 invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return k34.f23233a;
            }

            public final void invoke(boolean z) {
                sentryAndroidOptions.setEnableSpotlight(z);
            }
        });
        SentryFlutterKt.getIfNotNull(map, "spotlightUrl", new e31<String, k34>() { // from class: io.sentry.flutter.SentryFlutter.updateOptions.20
            {
                super(1);
            }

            @Override // defpackage.e31
            public /* bridge */ /* synthetic */ k34 invoke(String str) {
                invoke2(str);
                return k34.f23233a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                pn1.f(str, "it");
                sentryAndroidOptions.setSpotlightConnectionUrl(str);
            }
        });
        Object obj = map.get("enableNativeCrashHandling");
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        if (!(bool != null ? bool.booleanValue() : true)) {
            sentryAndroidOptions.setEnableUncaughtExceptionHandler(false);
            sentryAndroidOptions.setAnrEnabled(false);
        }
        SentryFlutterKt.getIfNotNull(map, "enableAutoPerformanceTracing", new e31<Boolean, k34>() { // from class: io.sentry.flutter.SentryFlutter.updateOptions.21
            {
                super(1);
            }

            @Override // defpackage.e31
            public /* bridge */ /* synthetic */ k34 invoke(Boolean bool2) {
                invoke(bool2.booleanValue());
                return k34.f23233a;
            }

            public final void invoke(boolean z) {
                if (z) {
                    SentryFlutter.this.setAutoPerformanceTracingEnabled(true);
                }
            }
        });
        SentryFlutterKt.getIfNotNull(map, "sendClientReports", new e31<Boolean, k34>() { // from class: io.sentry.flutter.SentryFlutter.updateOptions.22
            {
                super(1);
            }

            @Override // defpackage.e31
            public /* bridge */ /* synthetic */ k34 invoke(Boolean bool2) {
                invoke(bool2.booleanValue());
                return k34.f23233a;
            }

            public final void invoke(boolean z) {
                sentryAndroidOptions.setSendClientReports(z);
            }
        });
        SentryFlutterKt.getIfNotNull(map, "maxAttachmentSize", new e31<Long, k34>() { // from class: io.sentry.flutter.SentryFlutter.updateOptions.23
            {
                super(1);
            }

            @Override // defpackage.e31
            public /* bridge */ /* synthetic */ k34 invoke(Long l) {
                invoke(l.longValue());
                return k34.f23233a;
            }

            public final void invoke(long j) {
                sentryAndroidOptions.setMaxAttachmentSize(j);
            }
        });
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ?? sdkVersion = sentryAndroidOptions.getSdkVersion();
        ref$ObjectRef.element = sdkVersion;
        if (sdkVersion == 0) {
            ref$ObjectRef.element = new ld3(ANDROID_SDK, "7.22.4");
        } else {
            sdkVersion.i(ANDROID_SDK);
        }
        sentryAndroidOptions.setSdkVersion((ld3) ref$ObjectRef.element);
        sentryAndroidOptions.setSentryClientName("sentry.java.android.flutter/7.22.4");
        sentryAndroidOptions.setNativeSdkName(NATIVE_SDK);
        SentryFlutterKt.getIfNotNull(map, "sdk", new e31<Map<String, ? extends Object>, k34>() { // from class: io.sentry.flutter.SentryFlutter.updateOptions.24
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // defpackage.e31
            public /* bridge */ /* synthetic */ k34 invoke(Map<String, ? extends Object> map2) {
                invoke2(map2);
                return k34.f23233a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Map<String, ? extends Object> map2) {
                pn1.f(map2, "flutterSdk");
                final Ref$ObjectRef<ld3> ref$ObjectRef2 = ref$ObjectRef;
                SentryFlutterKt.getIfNotNull(map2, "integrations", new e31<List<? extends String>, k34>() { // from class: io.sentry.flutter.SentryFlutter.updateOptions.24.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // defpackage.e31
                    public /* bridge */ /* synthetic */ k34 invoke(List<? extends String> list) {
                        invoke2((List<String>) list);
                        return k34.f23233a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(List<String> list) {
                        pn1.f(list, "it");
                        Ref$ObjectRef<ld3> ref$ObjectRef3 = ref$ObjectRef2;
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            ref$ObjectRef3.element.c((String) it.next());
                        }
                    }
                });
                final Ref$ObjectRef<ld3> ref$ObjectRef3 = ref$ObjectRef;
                SentryFlutterKt.getIfNotNull(map2, "packages", new e31<List<? extends Map<String, ? extends String>>, k34>() { // from class: io.sentry.flutter.SentryFlutter.updateOptions.24.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // defpackage.e31
                    public /* bridge */ /* synthetic */ k34 invoke(List<? extends Map<String, ? extends String>> list) {
                        invoke2((List<? extends Map<String, String>>) list);
                        return k34.f23233a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(List<? extends Map<String, String>> list) {
                        pn1.f(list, "it");
                        Ref$ObjectRef<ld3> ref$ObjectRef4 = ref$ObjectRef3;
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            Map map3 = (Map) it.next();
                            ld3 ld3Var = ref$ObjectRef4.element;
                            Object obj2 = map3.get("name");
                            pn1.d(obj2, "null cannot be cast to non-null type kotlin.String");
                            Object obj3 = map3.get("version");
                            pn1.d(obj3, "null cannot be cast to non-null type kotlin.String");
                            ld3Var.d((String) obj2, (String) obj3);
                        }
                    }
                });
            }
        });
        sentryAndroidOptions.setBeforeSend(new BeforeSendCallbackImpl());
        SentryFlutterKt.getIfNotNull(map, "connectionTimeoutMillis", new e31<Integer, k34>() { // from class: io.sentry.flutter.SentryFlutter.updateOptions.25
            {
                super(1);
            }

            @Override // defpackage.e31
            public /* bridge */ /* synthetic */ k34 invoke(Integer num) {
                invoke(num.intValue());
                return k34.f23233a;
            }

            public final void invoke(int i) {
                sentryAndroidOptions.setConnectionTimeoutMillis(i);
            }
        });
        SentryFlutterKt.getIfNotNull(map, "readTimeoutMillis", new e31<Integer, k34>() { // from class: io.sentry.flutter.SentryFlutter.updateOptions.26
            {
                super(1);
            }

            @Override // defpackage.e31
            public /* bridge */ /* synthetic */ k34 invoke(Integer num) {
                invoke(num.intValue());
                return k34.f23233a;
            }

            public final void invoke(int i) {
                sentryAndroidOptions.setReadTimeoutMillis(i);
            }
        });
        SentryFlutterKt.getIfNotNull(map, "proxy", new e31<Map<String, ? extends Object>, k34>() { // from class: io.sentry.flutter.SentryFlutter.updateOptions.27
            {
                super(1);
            }

            @Override // defpackage.e31
            public /* bridge */ /* synthetic */ k34 invoke(Map<String, ? extends Object> map2) {
                invoke2(map2);
                return k34.f23233a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Map<String, ? extends Object> map2) {
                Proxy.Type typeValueOf;
                pn1.f(map2, "proxyJson");
                SentryAndroidOptions sentryAndroidOptions2 = sentryAndroidOptions;
                SentryOptions.i iVar = new SentryOptions.i();
                Object obj2 = map2.get(Constants.KEY_HOST);
                iVar.e(obj2 instanceof String ? (String) obj2 : null);
                Object obj3 = map2.get("port");
                Integer num = obj3 instanceof Integer ? (Integer) obj3 : null;
                iVar.g(num != null ? String.valueOf(num.intValue()) : null);
                Object obj4 = map2.get("type");
                String str = obj4 instanceof String ? (String) obj4 : null;
                if (str != null) {
                    try {
                        Locale locale = Locale.ROOT;
                        pn1.e(locale, "ROOT");
                        String upperCase = str.toUpperCase(locale);
                        pn1.e(upperCase, "this as java.lang.String).toUpperCase(locale)");
                        typeValueOf = Proxy.Type.valueOf(upperCase);
                    } catch (IllegalArgumentException unused) {
                        Log.w("Sentry", "Could not parse `type` from proxy json: " + map2);
                        typeValueOf = null;
                    }
                    iVar.h(typeValueOf);
                }
                Object obj5 = map2.get(bd.m);
                iVar.i(obj5 instanceof String ? (String) obj5 : null);
                Object obj6 = map2.get("pass");
                iVar.f(obj6 instanceof String ? (String) obj6 : null);
                sentryAndroidOptions2.setProxy(iVar);
            }
        });
        SentryFlutterKt.getIfNotNull(map, "replay", new e31<Map<String, ? extends Object>, k34>() { // from class: io.sentry.flutter.SentryFlutter.updateOptions.28
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // defpackage.e31
            public /* bridge */ /* synthetic */ k34 invoke(Map<String, ? extends Object> map2) {
                invoke2(map2);
                return k34.f23233a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Map<String, ? extends Object> map2) {
                pn1.f(map2, "replayArgs");
                SentryFlutter.this.updateReplayOptions(sentryAndroidOptions, map2);
                Map<String, Object> map3 = map;
                final SentryAndroidOptions sentryAndroidOptions2 = sentryAndroidOptions;
                SentryFlutterKt.getIfNotNull(map3, "sdk", new e31<Map<String, ? extends Object>, k34>() { // from class: io.sentry.flutter.SentryFlutter.updateOptions.28.1
                    {
                        super(1);
                    }

                    @Override // defpackage.e31
                    public /* bridge */ /* synthetic */ k34 invoke(Map<String, ? extends Object> map4) {
                        invoke2(map4);
                        return k34.f23233a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Map<String, ? extends Object> map4) {
                        pn1.f(map4, "it");
                        SentryReplayOptions sessionReplay = sentryAndroidOptions2.getSessionReplay();
                        Object obj2 = map4.get("name");
                        pn1.d(obj2, "null cannot be cast to non-null type kotlin.String");
                        Object obj3 = map4.get("version");
                        pn1.d(obj3, "null cannot be cast to non-null type kotlin.String");
                        sessionReplay.v(new ld3((String) obj2, (String) obj3));
                    }
                });
            }
        });
    }
}
