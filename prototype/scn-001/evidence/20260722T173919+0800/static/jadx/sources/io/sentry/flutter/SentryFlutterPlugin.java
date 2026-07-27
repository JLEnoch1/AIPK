package io.sentry.flutter;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Looper;
import android.util.Log;
import android.view.Display;
import android.view.Window;
import android.view.WindowManager;
import androidx.core.app.NotificationCompat;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import com.umeng.analytics.pro.bd;
import com.umeng.analytics.pro.f;
import defpackage.af1;
import defpackage.b90;
import defpackage.c31;
import defpackage.ce0;
import defpackage.e31;
import defpackage.gf3;
import defpackage.gm1;
import defpackage.k14;
import defpackage.mg3;
import defpackage.n60;
import defpackage.pe1;
import defpackage.pn1;
import defpackage.pv1;
import defpackage.q12;
import defpackage.q4;
import defpackage.q43;
import defpackage.qx3;
import defpackage.xc3;
import defpackage.y12;
import defpackage.y44;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.sentry.SentryOptions;
import io.sentry.SentryReplayOptions;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.core.d;
import io.sentry.android.core.e0;
import io.sentry.android.core.performance.AppStartMetrics;
import io.sentry.android.core.x;
import io.sentry.android.replay.ReplayIntegration;
import io.sentry.android.replay.a;
import io.sentry.c;
import io.sentry.flutter.SentryFlutterPlugin;
import io.sentry.j0;
import io.sentry.protocol.DebugImage;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.b0;
import kotlin.collections.o;
import kotlin.collections.p;
import kotlin.collections.t;

/* JADX INFO: loaded from: classes5.dex */
public final class SentryFlutterPlugin implements FlutterPlugin, MethodChannel.MethodCallHandler, ActivityAware {
    public static final Companion Companion = new Companion(null);
    private static final long NATIVE_CRASH_WAIT_TIME = 500;
    private WeakReference<Activity> activity;
    private MethodChannel channel;
    private Context context;
    private d framesTracker;
    private Long pluginRegistrationTime;
    private ReplayIntegration replay;
    private a replayConfig = new a(16, 16, 1.0f, 1.0f, 1, 75000);
    private SentryFlutter sentryFlutter;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(ce0 ce0Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final double adjustReplaySizeToBlockSize(double d) {
            double d2 = 16;
            double d3 = d % d2;
            return d3 <= 8.0d ? d - d3 : d + (d2 - d3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void crash() throws InterruptedException {
            RuntimeException runtimeException = new RuntimeException("FlutterSentry Native Integration: Sample RuntimeException");
            Thread thread = Looper.getMainLooper().getThread();
            pn1.e(thread, "getMainLooper().thread");
            thread.getUncaughtExceptionHandler().uncaughtException(thread, runtimeException);
            thread.join(SentryFlutterPlugin.NATIVE_CRASH_WAIT_TIME);
        }
    }

    private final void addBreadcrumb(Map<String, ? extends Object> map, MethodChannel.Result result) {
        if (map != null) {
            SentryOptions options = pe1.g().getOptions();
            pn1.e(options, "getInstance().options");
            j0.e(c.g(map, options));
        }
        result.success("");
    }

    private final void addReplayScreenshot(String str, Long l, MethodChannel.Result result) {
        ReplayIntegration replayIntegration = null;
        if (str == null || l == null) {
            result.error("5", "Arguments are null", null);
            return;
        }
        ReplayIntegration replayIntegration2 = this.replay;
        if (replayIntegration2 == null) {
            pn1.x("replay");
        } else {
            replayIntegration = replayIntegration2;
        }
        replayIntegration.b0(new File(str), l.longValue());
        result.success("");
    }

    private final void addToMap(qx3 qx3Var, Map<String, Object> map) {
        String strC;
        if (qx3Var.h() == null || (strC = qx3Var.c()) == null) {
            return;
        }
        map.put(strC, b0.k(k14.a("startTimestampMsSinceEpoch", Long.valueOf(qx3Var.i())), k14.a("stopTimestampMsSinceEpoch", Long.valueOf(qx3Var.f()))));
    }

    private final void beginNativeFrames(MethodChannel.Result result) {
        Activity activity;
        d dVar;
        SentryFlutter sentryFlutter = this.sentryFlutter;
        if (sentryFlutter == null) {
            pn1.x("sentryFlutter");
            sentryFlutter = null;
        }
        if (!sentryFlutter.getAutoPerformanceTracingEnabled()) {
            result.success(null);
            return;
        }
        WeakReference<Activity> weakReference = this.activity;
        if (weakReference != null && (activity = weakReference.get()) != null && (dVar = this.framesTracker) != null) {
            dVar.e(activity);
        }
        result.success(null);
    }

    private final void captureEnvelope(MethodCall methodCall, MethodChannel.Result result) {
        if (!j0.t()) {
            result.error("1", "The Sentry Android SDK is disabled", null);
            return;
        }
        List listJ = (List) methodCall.arguments();
        if (listJ == null) {
            listJ = o.j();
        }
        if (!listJ.isEmpty()) {
            byte[] bArr = (byte[]) CollectionsKt___CollectionsKt.M(listJ);
            Object obj = listJ.get(1);
            pn1.d(obj, "null cannot be cast to non-null type kotlin.Boolean");
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            if (bArr != null) {
                if (true ^ (bArr.length == 0)) {
                    if (x.d(bArr, zBooleanValue) != null) {
                        result.success("");
                        return;
                    } else {
                        result.error("2", "Failed to capture envelope", null);
                        return;
                    }
                }
            }
        }
        result.error("3", "Envelope is null or empty", null);
    }

    private final void captureReplay(Boolean bool, MethodChannel.Result result) {
        ReplayIntegration replayIntegration = null;
        if (bool == null) {
            result.error("5", "Arguments are null", null);
            return;
        }
        ReplayIntegration replayIntegration2 = this.replay;
        if (replayIntegration2 == null) {
            pn1.x("replay");
            replayIntegration2 = null;
        }
        replayIntegration2.h(bool);
        ReplayIntegration replayIntegration3 = this.replay;
        if (replayIntegration3 == null) {
            pn1.x("replay");
        } else {
            replayIntegration = replayIntegration3;
        }
        result.success(replayIntegration.T().toString());
    }

    private final void clearBreadcrumbs(MethodChannel.Result result) {
        j0.i();
        result.success("");
    }

    private final void closeNativeSdk(MethodChannel.Result result) {
        pe1.g().f();
        d dVar = this.framesTracker;
        if (dVar != null) {
            dVar.p();
        }
        this.framesTracker = null;
        result.success("");
    }

    private final void displayRefreshRate(MethodChannel.Result result) {
        Activity activity;
        Window window;
        WindowManager windowManager;
        Activity activity2;
        Integer numValueOf = null;
        if (Build.VERSION.SDK_INT >= 30) {
            WeakReference<Activity> weakReference = this.activity;
            Display display = (weakReference == null || (activity2 = weakReference.get()) == null) ? null : activity2.getDisplay();
            if (display != null) {
                numValueOf = Integer.valueOf((int) display.getRefreshRate());
            }
        } else {
            WeakReference<Activity> weakReference2 = this.activity;
            Display defaultDisplay = (weakReference2 == null || (activity = weakReference2.get()) == null || (window = activity.getWindow()) == null || (windowManager = window.getWindowManager()) == null) ? null : windowManager.getDefaultDisplay();
            if (defaultDisplay != null) {
                numValueOf = Integer.valueOf((int) defaultDisplay.getRefreshRate());
            }
        }
        result.success(numValueOf);
    }

    private final void endNativeFrames(String str, MethodChannel.Result result) {
        y12 y12Var;
        Number numberA;
        y12 y12Var2;
        Number numberA2;
        y12 y12Var3;
        Number numberA3;
        WeakReference<Activity> weakReference = this.activity;
        Activity activity = weakReference != null ? weakReference.get() : null;
        SentryFlutter sentryFlutter = this.sentryFlutter;
        if (sentryFlutter == null) {
            pn1.x("sentryFlutter");
            sentryFlutter = null;
        }
        if (!sentryFlutter.getAutoPerformanceTracingEnabled() || activity == null || str == null) {
            if (str == null) {
                Log.w("Sentry", "Parameter id cannot be null when calling endNativeFrames.");
            }
            result.success(null);
            return;
        }
        mg3 mg3Var = new mg3(str);
        d dVar = this.framesTracker;
        if (dVar != null) {
            dVar.n(activity, mg3Var);
        }
        d dVar2 = this.framesTracker;
        Map<String, y12> mapQ = dVar2 != null ? dVar2.q(mg3Var) : null;
        int iIntValue = (mapQ == null || (y12Var3 = mapQ.get("frames_total")) == null || (numberA3 = y12Var3.a()) == null) ? 0 : numberA3.intValue();
        int iIntValue2 = (mapQ == null || (y12Var2 = mapQ.get("frames_slow")) == null || (numberA2 = y12Var2.a()) == null) ? 0 : numberA2.intValue();
        int iIntValue3 = (mapQ == null || (y12Var = mapQ.get("frames_frozen")) == null || (numberA = y12Var.a()) == null) ? 0 : numberA.intValue();
        if (iIntValue == 0 && iIntValue2 == 0 && iIntValue3 == 0) {
            result.success(null);
        } else {
            result.success(b0.k(k14.a("totalFrames", Integer.valueOf(iIntValue)), k14.a("slowFrames", Integer.valueOf(iIntValue2)), k14.a("frozenFrames", Integer.valueOf(iIntValue3))));
        }
    }

    private final void fetchNativeAppStart(MethodChannel.Result result) {
        SentryFlutter sentryFlutter = this.sentryFlutter;
        if (sentryFlutter == null) {
            pn1.x("sentryFlutter");
            sentryFlutter = null;
        }
        if (!sentryFlutter.getAutoPerformanceTracingEnabled()) {
            result.success(null);
            return;
        }
        AppStartMetrics appStartMetricsP = AppStartMetrics.p();
        pn1.e(appStartMetricsP, "getInstance()");
        if (!appStartMetricsP.r() || appStartMetricsP.j().d() > 60000) {
            Log.w("Sentry", "Invalid app start data: app not launched in foreground or app start took too long (>60s)");
            result.success(null);
            return;
        }
        qx3 qx3VarJ = appStartMetricsP.j();
        pn1.e(qx3VarJ, "appStartMetrics.appStartTimeSpan");
        gf3 gf3VarH = qx3VarJ.h();
        boolean z = appStartMetricsP.l() == AppStartMetrics.AppStartType.COLD;
        if (gf3VarH == null) {
            Log.w("Sentry", "App start won't be sent due to missing appStartTime");
            result.success(null);
            return;
        }
        Map mapL = b0.l(k14.a("pluginRegistrationTime", this.pluginRegistrationTime), k14.a("appStartTime", Double.valueOf(b90.k(gf3VarH.g()))), k14.a("isColdStart", Boolean.valueOf(z)));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        qx3 qx3Var = new qx3();
        qx3Var.q("Process Initialization");
        qx3Var.r(qx3VarJ.i());
        qx3Var.s(qx3VarJ.k());
        qx3Var.t(appStartMetricsP.n());
        addToMap(qx3Var, linkedHashMap);
        qx3 qx3VarM = appStartMetricsP.m();
        pn1.e(qx3VarM, "appStartMetrics.applicationOnCreateTimeSpan");
        addToMap(qx3VarM, linkedHashMap);
        List<qx3> listO = appStartMetricsP.o();
        pn1.e(listO, "appStartMetrics.contentProviderOnCreateTimeSpans");
        for (qx3 qx3Var2 : listO) {
            pn1.e(qx3Var2, "span");
            addToMap(qx3Var2, linkedHashMap);
        }
        List<q4> listG = appStartMetricsP.g();
        pn1.e(listG, "appStartMetrics.activityLifecycleTimeSpans");
        for (q4 q4Var : listG) {
            qx3 qx3VarC = q4Var.c();
            pn1.e(qx3VarC, "span.onCreate");
            addToMap(qx3VarC, linkedHashMap);
            qx3 qx3VarD = q4Var.d();
            pn1.e(qx3VarD, "span.onStart");
            addToMap(qx3VarD, linkedHashMap);
        }
        mapL.put("nativeSpanTimes", linkedHashMap);
        result.success(mapL);
    }

    private final void initNativeSdk(MethodCall methodCall, MethodChannel.Result result) {
        Context context = null;
        if (this.context == null) {
            result.error("1", "Context is null", null);
            return;
        }
        final Map mapH = (Map) methodCall.arguments();
        if (mapH == null) {
            mapH = b0.h();
        }
        if (mapH.isEmpty()) {
            result.error("4", "Arguments is null or empty", null);
            return;
        }
        Context context2 = this.context;
        if (context2 == null) {
            pn1.x(f.X);
        } else {
            context = context2;
        }
        e0.g(context, new j0.a() { // from class: uf3
            @Override // io.sentry.j0.a
            public final void a(SentryOptions sentryOptions) {
                SentryFlutterPlugin.initNativeSdk$lambda$0(this.f26779a, mapH, (SentryAndroidOptions) sentryOptions);
            }
        });
        result.success("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initNativeSdk$lambda$0(SentryFlutterPlugin sentryFlutterPlugin, Map map, SentryAndroidOptions sentryAndroidOptions) {
        pn1.f(sentryFlutterPlugin, "this$0");
        pn1.f(map, "$args");
        pn1.f(sentryAndroidOptions, "options");
        SentryFlutter sentryFlutter = sentryFlutterPlugin.sentryFlutter;
        SentryFlutter sentryFlutter2 = null;
        if (sentryFlutter == null) {
            pn1.x("sentryFlutter");
            sentryFlutter = null;
        }
        sentryFlutter.updateOptions(sentryAndroidOptions, map);
        SentryFlutter sentryFlutter3 = sentryFlutterPlugin.sentryFlutter;
        if (sentryFlutter3 == null) {
            pn1.x("sentryFlutter");
        } else {
            sentryFlutter2 = sentryFlutter3;
        }
        if (sentryFlutter2.getAutoPerformanceTracingEnabled()) {
            sentryFlutterPlugin.framesTracker = new d(new pv1(), sentryAndroidOptions);
        }
        sentryFlutterPlugin.setupReplay(sentryAndroidOptions);
    }

    private final void loadContexts(MethodChannel.Result result) {
        SentryOptions options = pe1.g().getOptions();
        pn1.e(options, "getInstance().options");
        Context context = null;
        if (!(options instanceof SentryAndroidOptions)) {
            result.success(null);
            return;
        }
        io.sentry.o oVarG = x.g();
        Context context2 = this.context;
        if (context2 == null) {
            pn1.x(f.X);
        } else {
            context = context2;
        }
        Map<String, Object> mapK = x.k(context, (SentryAndroidOptions) options, oVarG);
        pn1.e(mapK, "serializeScope(\n        …    currentScope,\n      )");
        result.success(mapK);
    }

    private final void loadImageList(MethodCall methodCall, MethodChannel.Result result) {
        List<Map<String, Object>> listSerialize;
        SentryOptions options = pe1.g().getOptions();
        pn1.d(options, "null cannot be cast to non-null type io.sentry.android.core.SentryAndroidOptions");
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) options;
        List listJ = (List) methodCall.arguments();
        if (listJ == null) {
            listJ = o.j();
        }
        if (listJ.isEmpty()) {
            List<DebugImage> listB = sentryAndroidOptions.getDebugImagesLoader().b();
            listSerialize = serialize(listB != null ? CollectionsKt___CollectionsKt.i0(listB) : null);
        } else {
            Collection collectionA = sentryAndroidOptions.getDebugImagesLoader().a(CollectionsKt___CollectionsKt.m0(listJ));
            if (collectionA != null) {
                if (collectionA.isEmpty()) {
                    collectionA = sentryAndroidOptions.getDebugImagesLoader().b();
                }
                if (collectionA != null) {
                    listI0 = CollectionsKt___CollectionsKt.i0(collectionA);
                }
            }
            listSerialize = serialize(listI0);
        }
        result.success(listSerialize);
    }

    private final void removeContexts(final String str, final MethodChannel.Result result) {
        if (str == null) {
            result.success("");
        } else {
            j0.k(new xc3() { // from class: vf3
                @Override // defpackage.xc3
                public final void a(io.sentry.o oVar) {
                    SentryFlutterPlugin.removeContexts$lambda$7(str, result, oVar);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void removeContexts$lambda$7(String str, MethodChannel.Result result, io.sentry.o oVar) {
        pn1.f(result, "$result");
        pn1.f(oVar, "scope");
        oVar.x(str);
        result.success("");
    }

    private final void removeExtra(String str, MethodChannel.Result result) {
        if (str == null) {
            result.success("");
        } else {
            j0.A(str);
            result.success("");
        }
    }

    private final void removeTag(String str, MethodChannel.Result result) {
        if (str == null) {
            result.success("");
        } else {
            j0.B(str);
            result.success("");
        }
    }

    private final List<Map<String, Object>> serialize(List<DebugImage> list) {
        if (list == null) {
            return null;
        }
        List<DebugImage> list2 = list;
        ArrayList arrayList = new ArrayList(p.s(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(serialize((DebugImage) it.next()));
        }
        return arrayList;
    }

    private final void setContexts(final String str, final Object obj, final MethodChannel.Result result) {
        if (str == null || obj == null) {
            result.success("");
        } else {
            j0.k(new xc3() { // from class: wf3
                @Override // defpackage.xc3
                public final void a(io.sentry.o oVar) {
                    SentryFlutterPlugin.setContexts$lambda$6(str, obj, result, oVar);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setContexts$lambda$6(String str, Object obj, MethodChannel.Result result, io.sentry.o oVar) {
        pn1.f(result, "$result");
        pn1.f(oVar, "scope");
        oVar.l(str, obj);
        result.success("");
    }

    private final void setExtra(String str, String str2, MethodChannel.Result result) {
        if (str == null || str2 == null) {
            result.success("");
        } else {
            j0.D(str, str2);
            result.success("");
        }
    }

    private final void setReplayConfig(MethodCall methodCall, MethodChannel.Result result) {
        double dAdjustReplaySizeToBlockSize;
        double dAdjustReplaySizeToBlockSize2;
        Rect rect;
        Object objArgument = methodCall.argument(MediaFormat.KEY_WIDTH);
        ReplayIntegration replayIntegration = null;
        Double d = objArgument instanceof Double ? (Double) objArgument : null;
        double dDoubleValue = d != null ? d.doubleValue() : 0.0d;
        Object objArgument2 = methodCall.argument(MediaFormat.KEY_HEIGHT);
        Double d2 = objArgument2 instanceof Double ? (Double) objArgument2 : null;
        double dDoubleValue2 = d2 != null ? d2.doubleValue() : 0.0d;
        if (dDoubleValue < dDoubleValue2) {
            Companion companion = Companion;
            dAdjustReplaySizeToBlockSize2 = companion.adjustReplaySizeToBlockSize(dDoubleValue);
            dAdjustReplaySizeToBlockSize = companion.adjustReplaySizeToBlockSize(dDoubleValue2 * (dAdjustReplaySizeToBlockSize2 / dDoubleValue));
        } else {
            Companion companion2 = Companion;
            double dAdjustReplaySizeToBlockSize3 = companion2.adjustReplaySizeToBlockSize(dDoubleValue2);
            double dAdjustReplaySizeToBlockSize4 = companion2.adjustReplaySizeToBlockSize(dDoubleValue * (dAdjustReplaySizeToBlockSize3 / dDoubleValue2));
            dAdjustReplaySizeToBlockSize = dAdjustReplaySizeToBlockSize3;
            dAdjustReplaySizeToBlockSize2 = dAdjustReplaySizeToBlockSize4;
        }
        Context context = this.context;
        if (context == null) {
            pn1.x(f.X);
            context = null;
        }
        Object systemService = context.getSystemService("window");
        pn1.d(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        WindowManager windowManager = (WindowManager) systemService;
        if (Build.VERSION.SDK_INT >= 30) {
            rect = windowManager.getCurrentWindowMetrics().getBounds();
        } else {
            Point point = new Point();
            windowManager.getDefaultDisplay().getRealSize(point);
            rect = new Rect(0, 0, point.x, point.y);
        }
        pn1.e(rect, "if (VERSION.SDK_INT >= V…, screenBounds.y)\n      }");
        int iA = q12.a(dAdjustReplaySizeToBlockSize2);
        int iA2 = q12.a(dAdjustReplaySizeToBlockSize);
        float fWidth = ((float) dAdjustReplaySizeToBlockSize2) / rect.width();
        float fHeight = ((float) dAdjustReplaySizeToBlockSize) / rect.height();
        Object objArgument3 = methodCall.argument("frameRate");
        Integer num = objArgument3 instanceof Integer ? (Integer) objArgument3 : null;
        int iIntValue = num != null ? num.intValue() : 0;
        Object objArgument4 = methodCall.argument("bitRate");
        Integer num2 = objArgument4 instanceof Integer ? (Integer) objArgument4 : null;
        a aVar = new a(iA, iA2, fWidth, fHeight, iIntValue, num2 != null ? num2.intValue() : 0);
        this.replayConfig = aVar;
        String str = String.format("Configuring replay: %dx%d at %d FPS, %d BPS", Arrays.copyOf(new Object[]{Integer.valueOf(aVar.d()), Integer.valueOf(this.replayConfig.c()), Integer.valueOf(this.replayConfig.b()), Integer.valueOf(this.replayConfig.a())}, 4));
        pn1.e(str, "format(this, *args)");
        Log.i("Sentry", str);
        ReplayIntegration replayIntegration2 = this.replay;
        if (replayIntegration2 == null) {
            pn1.x("replay");
        } else {
            replayIntegration = replayIntegration2;
        }
        replayIntegration.onConfigurationChanged(new Configuration());
        result.success("");
    }

    private final void setTag(String str, String str2, MethodChannel.Result result) {
        if (str == null || str2 == null) {
            result.success("");
        } else {
            j0.E(str, str2);
            result.success("");
        }
    }

    private final void setUser(Map<String, ? extends Object> map, MethodChannel.Result result) {
        if (map != null) {
            SentryOptions options = pe1.g().getOptions();
            pn1.e(options, "getInstance().options");
            j0.F(y44.j(map, options));
        } else {
            j0.F(null);
        }
        result.success("");
    }

    private final void setupReplay(SentryAndroidOptions sentryAndroidOptions) {
        Context context;
        List<gm1> integrations = sentryAndroidOptions.getIntegrations();
        pn1.e(integrations, "options.integrations");
        t.B(integrations, new e31<gm1, Boolean>() { // from class: io.sentry.flutter.SentryFlutterPlugin.setupReplay.1
            @Override // defpackage.e31
            public final Boolean invoke(gm1 gm1Var) {
                return Boolean.valueOf(gm1Var instanceof ReplayIntegration);
            }
        });
        String cacheDirPath = sentryAndroidOptions.getCacheDirPath();
        SentryReplayOptions sessionReplay = sentryAndroidOptions.getSessionReplay();
        pn1.e(sessionReplay, "options.sessionReplay");
        boolean z = sessionReplay.o() || sessionReplay.p();
        ReplayIntegration replayIntegration = null;
        if (cacheDirPath == null || !z) {
            sentryAndroidOptions.setReplayController(null);
            return;
        }
        Context context2 = this.context;
        if (context2 == null) {
            pn1.x(f.X);
            context = null;
        } else {
            context = context2;
        }
        af1 af1VarB = n60.b();
        pn1.e(af1VarB, "getInstance()");
        ReplayIntegration replayIntegration2 = new ReplayIntegration(context, af1VarB, new c31<q43>() { // from class: io.sentry.flutter.SentryFlutterPlugin.setupReplay.2
            {
                super(0);
            }

            @Override // defpackage.c31
            public final q43 invoke() {
                MethodChannel methodChannel = SentryFlutterPlugin.this.channel;
                ReplayIntegration replayIntegration3 = null;
                if (methodChannel == null) {
                    pn1.x("channel");
                    methodChannel = null;
                }
                ReplayIntegration replayIntegration4 = SentryFlutterPlugin.this.replay;
                if (replayIntegration4 == null) {
                    pn1.x("replay");
                } else {
                    replayIntegration3 = replayIntegration4;
                }
                return new SentryFlutterReplayRecorder(methodChannel, replayIntegration3);
            }
        }, new e31<Boolean, a>() { // from class: io.sentry.flutter.SentryFlutterPlugin.setupReplay.3
            {
                super(1);
            }

            @Override // defpackage.e31
            public /* bridge */ /* synthetic */ a invoke(Boolean bool) {
                return invoke(bool.booleanValue());
            }

            public final a invoke(boolean z2) {
                String str = String.format("Replay configuration requested. Returning: %dx%d at %d FPS, %d BPS", Arrays.copyOf(new Object[]{Integer.valueOf(SentryFlutterPlugin.this.replayConfig.d()), Integer.valueOf(SentryFlutterPlugin.this.replayConfig.c()), Integer.valueOf(SentryFlutterPlugin.this.replayConfig.b()), Integer.valueOf(SentryFlutterPlugin.this.replayConfig.a())}, 4));
                pn1.e(str, "format(this, *args)");
                Log.i("Sentry", str);
                return SentryFlutterPlugin.this.replayConfig;
            }
        }, null);
        this.replay = replayIntegration2;
        replayIntegration2.t0(new SentryFlutterReplayBreadcrumbConverter());
        ReplayIntegration replayIntegration3 = this.replay;
        if (replayIntegration3 == null) {
            pn1.x("replay");
            replayIntegration3 = null;
        }
        sentryAndroidOptions.addIntegration(replayIntegration3);
        ReplayIntegration replayIntegration4 = this.replay;
        if (replayIntegration4 == null) {
            pn1.x("replay");
        } else {
            replayIntegration = replayIntegration4;
        }
        sentryAndroidOptions.setReplayController(replayIntegration);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        pn1.f(activityPluginBinding, "binding");
        this.activity = new WeakReference<>(activityPluginBinding.getActivity());
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        pn1.f(flutterPluginBinding, "flutterPluginBinding");
        this.pluginRegistrationTime = Long.valueOf(System.currentTimeMillis());
        Context applicationContext = flutterPluginBinding.getApplicationContext();
        pn1.e(applicationContext, "flutterPluginBinding.applicationContext");
        this.context = applicationContext;
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "sentry_flutter");
        this.channel = methodChannel;
        methodChannel.setMethodCallHandler(this);
        this.sentryFlutter = new SentryFlutter();
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        this.activity = null;
        this.framesTracker = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        pn1.f(flutterPluginBinding, "binding");
        MethodChannel methodChannel = this.channel;
        if (methodChannel == null) {
            return;
        }
        if (methodChannel == null) {
            pn1.x("channel");
            methodChannel = null;
        }
        methodChannel.setMethodCallHandler(null);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) throws InterruptedException {
        pn1.f(methodCall, NotificationCompat.CATEGORY_CALL);
        pn1.f(result, "result");
        String str = methodCall.method;
        if (str != null) {
            switch (str.hashCode()) {
                case -1446499610:
                    if (str.equals("beginNativeFrames")) {
                        beginNativeFrames(result);
                        return;
                    }
                    break;
                case -905799720:
                    if (str.equals("setTag")) {
                        setTag((String) methodCall.argument("key"), (String) methodCall.argument("value"), result);
                        return;
                    }
                    break;
                case -853417589:
                    if (str.equals("closeNativeSdk")) {
                        closeNativeSdk(result);
                        return;
                    }
                    break;
                case -535605191:
                    if (str.equals("displayRefreshRate")) {
                        displayRefreshRate(result);
                        return;
                    }
                    break;
                case -366888622:
                    if (str.equals("fetchNativeAppStart")) {
                        fetchNativeAppStart(result);
                        return;
                    }
                    break;
                case -317432340:
                    if (str.equals("removeExtra")) {
                        removeExtra((String) methodCall.argument("key"), result);
                        return;
                    }
                    break;
                case 89815947:
                    if (str.equals("setReplayConfig")) {
                        setReplayConfig(methodCall, result);
                        return;
                    }
                    break;
                case 98996078:
                    if (str.equals("addReplayScreenshot")) {
                        addReplayScreenshot((String) methodCall.argument(FileAttachment.KEY_PATH), (Long) methodCall.argument("timestamp"), result);
                        return;
                    }
                    break;
                case 145462582:
                    if (str.equals("captureEnvelope")) {
                        captureEnvelope(methodCall, result);
                        return;
                    }
                    break;
                case 263988819:
                    if (str.equals("loadImageList")) {
                        loadImageList(methodCall, result);
                        return;
                    }
                    break;
                case 545314163:
                    if (str.equals("initNativeSdk")) {
                        initNativeSdk(methodCall, result);
                        return;
                    }
                    break;
                case 716465066:
                    if (str.equals("loadContexts")) {
                        loadContexts(result);
                        return;
                    }
                    break;
                case 783581208:
                    if (str.equals("endNativeFrames")) {
                        endNativeFrames((String) methodCall.argument("id"), result);
                        return;
                    }
                    break;
                case 1126756228:
                    if (str.equals("addBreadcrumb")) {
                        addBreadcrumb((Map) methodCall.argument("breadcrumb"), result);
                        return;
                    }
                    break;
                case 1282363510:
                    if (str.equals("removeTag")) {
                        removeTag((String) methodCall.argument("key"), result);
                        return;
                    }
                    break;
                case 1391678670:
                    if (str.equals("setExtra")) {
                        setExtra((String) methodCall.argument("key"), (String) methodCall.argument("value"), result);
                        return;
                    }
                    break;
                case 1422008102:
                    if (str.equals("setContexts")) {
                        setContexts((String) methodCall.argument("key"), methodCall.argument("value"), result);
                        return;
                    }
                    break;
                case 1725209040:
                    if (str.equals("nativeCrash")) {
                        Companion.crash();
                        return;
                    }
                    break;
                case 1838399555:
                    if (str.equals("clearBreadcrumbs")) {
                        clearBreadcrumbs(result);
                        return;
                    }
                    break;
                case 1919151821:
                    if (str.equals("captureReplay")) {
                        captureReplay((Boolean) methodCall.argument("isCrash"), result);
                        return;
                    }
                    break;
                case 1985026893:
                    if (str.equals("setUser")) {
                        setUser((Map) methodCall.argument(bd.m), result);
                        return;
                    }
                    break;
                case 2133203272:
                    if (str.equals("removeContexts")) {
                        removeContexts((String) methodCall.argument("key"), result);
                        return;
                    }
                    break;
            }
        }
        result.notImplemented();
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        pn1.f(activityPluginBinding, "binding");
    }

    private final Map<String, Object> serialize(DebugImage debugImage) {
        return b0.k(k14.a("image_addr", debugImage.getImageAddr()), k14.a("image_size", debugImage.getImageSize()), k14.a("code_file", debugImage.getCodeFile()), k14.a("type", debugImage.getType()), k14.a("debug_id", debugImage.getDebugId()), k14.a("code_id", debugImage.getCodeId()), k14.a("debug_file", debugImage.getDebugFile()));
    }
}
