package com.zcy.mobile.advertise.view;

import android.content.Context;
import android.content.MutableContextWrapper;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.platform.comapi.map.NodeType;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.umeng.analytics.pro.f;
import com.zcy.mobile.advertise.view.NativeSplashAdView;
import defpackage.bx2;
import defpackage.ce0;
import defpackage.hf1;
import defpackage.k14;
import defpackage.lf0;
import defpackage.pn1;
import defpackage.q12;
import io.flutter.Log;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.platform.PlatformView;
import java.text.DateFormat;
import java.util.Map;
import kotlin.collections.b0;
import kotlin.text.n;
import xyz.adscope.amps.ad.splash.AMPSSplashAd;
import xyz.adscope.amps.ad.splash.AMPSSplashLoadEventListener;
import xyz.adscope.amps.common.AMPSConstants;
import xyz.adscope.amps.common.AMPSError;
import xyz.adscope.amps.config.AMPSRequestParameters;
import xyz.adscope.amps.tool.util.AMPSScreenUtil;
import xyz.adscope.common.v2.dev.oaid.OAIDHelper;

/* JADX INFO: loaded from: classes5.dex */
public final class NativeSplashAdView implements PlatformView, DefaultLifecycleObserver {
    public static final a m = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f19884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f19885b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, Object> f19886c;
    private ViewGroup d;
    private MethodChannel e;
    private AMPSSplashAd f;
    private long g;
    private long h;
    private long i;
    private Handler j;
    private Runnable k;
    private boolean l;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }
    }

    public static final class b implements hf1 {
        b() {
        }

        @Override // defpackage.hf1
        public void show() {
        }
    }

    public static final class c implements AMPSSplashLoadEventListener {
        c() {
        }

        @Override // xyz.adscope.amps.ad.splash.AMPSSplashLoadEventListener
        public void onAmpsAdClicked() {
            Log.e(AMPSConstants.AMPS_LOG_TAG, "NativeSplashAdView onAmpsAdClicked");
            NativeSplashAdView.this.s(b0.k(k14.a(NotificationCompat.CATEGORY_EVENT, "onAmpsAdClicked"), k14.a(WiseOpenHianalyticsData.UNION_COSTTIME, Long.valueOf(System.currentTimeMillis() - NativeSplashAdView.this.i))));
        }

        @Override // xyz.adscope.amps.ad.splash.AMPSSplashLoadEventListener
        public void onAmpsAdDismiss() {
            Log.e(AMPSConstants.AMPS_LOG_TAG, "NativeSplashAdView onAmpsAdDismiss");
            Log.e(AMPSConstants.AMPS_LOG_TAG, "NativeSplashAdView onAmpsAdDismiss, 时间为: " + DateFormat.getDateTimeInstance().format(Long.valueOf(System.currentTimeMillis())));
            NativeSplashAdView.this.s(b0.k(k14.a(NotificationCompat.CATEGORY_EVENT, "onAmpsAdDismiss"), k14.a(WiseOpenHianalyticsData.UNION_COSTTIME, Long.valueOf(System.currentTimeMillis() - NativeSplashAdView.this.i))));
            NativeSplashAdView.this.p();
        }

        @Override // xyz.adscope.amps.ad.splash.AMPSSplashLoadEventListener
        public void onAmpsAdFailed(AMPSError aMPSError) {
            StringBuilder sb = new StringBuilder();
            sb.append("NativeSplashAdView onAdError code:");
            sb.append(aMPSError != null ? aMPSError.getCode() : null);
            sb.append("; message:");
            sb.append(aMPSError != null ? aMPSError.getMessage() : null);
            Log.e(AMPSConstants.AMPS_LOG_TAG, sb.toString());
            NativeSplashAdView.this.s(b0.k(k14.a(NotificationCompat.CATEGORY_EVENT, "onAmpsAdFailed"), k14.a(WiseOpenHianalyticsData.UNION_COSTTIME, Long.valueOf(System.currentTimeMillis() - NativeSplashAdView.this.g))));
            NativeSplashAdView.this.o();
        }

        @Override // xyz.adscope.amps.ad.splash.AMPSSplashLoadEventListener
        public void onAmpsAdLoaded() {
            NativeSplashAdView.this.i = System.currentTimeMillis();
            long j = NativeSplashAdView.this.i - NativeSplashAdView.this.g;
            Log.e(AMPSConstants.AMPS_LOG_TAG, "NativeSplashAdView onAdLoad, 耗时: " + j + " ms");
            ViewGroup viewGroup = NativeSplashAdView.this.d;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
            AMPSSplashAd aMPSSplashAd = NativeSplashAdView.this.f;
            if (aMPSSplashAd != null) {
                aMPSSplashAd.show(NativeSplashAdView.this.d);
            }
            NativeSplashAdView.this.s(b0.k(k14.a(NotificationCompat.CATEGORY_EVENT, "onAmpsAdLoaded"), k14.a(WiseOpenHianalyticsData.UNION_COSTTIME, Long.valueOf(j))));
        }

        @Override // xyz.adscope.amps.ad.splash.AMPSSplashLoadEventListener
        public void onAmpsAdShow() {
            if (NativeSplashAdView.this.d != null && (NativeSplashAdView.this.d instanceof ExposureLayout)) {
                ViewGroup viewGroup = NativeSplashAdView.this.d;
                pn1.d(viewGroup, "null cannot be cast to non-null type com.zcy.mobile.advertise.view.ExposureLayout");
                ((ExposureLayout) viewGroup).a();
            }
            NativeSplashAdView.this.h = System.currentTimeMillis();
            NativeSplashAdView.this.s(b0.k(k14.a(NotificationCompat.CATEGORY_EVENT, "onAmpsAdShow"), k14.a(WiseOpenHianalyticsData.UNION_COSTTIME, Long.valueOf(NativeSplashAdView.this.h - NativeSplashAdView.this.i))));
            Log.e(AMPSConstants.AMPS_LOG_TAG, "NativeSplashAdView onAmpsAdShow, 耗时: " + (System.currentTimeMillis() - NativeSplashAdView.this.g) + "ms");
            Handler handler = NativeSplashAdView.this.j;
            if (handler != null) {
                Runnable runnable = NativeSplashAdView.this.k;
                pn1.c(runnable);
                handler.postDelayed(runnable, 1000L);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NativeSplashAdView(Context context, BinaryMessenger binaryMessenger, int i, Map<String, ? extends Object> map) {
        pn1.f(context, f.X);
        pn1.f(binaryMessenger, "messenger");
        this.f19884a = context;
        this.f19885b = i;
        this.f19886c = map;
        this.e = new MethodChannel(binaryMessenger, "advertise/native-splash-ad-view-" + i);
        if (!(context instanceof MutableContextWrapper)) {
            q(context);
            return;
        }
        Context baseContext = ((MutableContextWrapper) context).getBaseContext();
        if (baseContext instanceof LifecycleOwner) {
            ((LifecycleOwner) baseContext).getLifecycle().addObserver(this);
        }
        pn1.e(baseContext, "ctx");
        q(baseContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o() {
        s(b0.k(k14.a(NotificationCompat.CATEGORY_EVENT, "onAdShowTime"), k14.a(WiseOpenHianalyticsData.UNION_COSTTIME, Long.valueOf(System.currentTimeMillis() - this.i)), k14.a("showTime", Long.valueOf(this.h))));
        Log.e(AMPSConstants.AMPS_LOG_TAG, "NativeSplashAdView goToNext, 停留时长" + (System.currentTimeMillis() - this.i) + "ms");
        MethodChannel methodChannel = this.e;
        if (methodChannel != null) {
            methodChannel.invokeMethod("onAmpsAdDismiss", null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p() {
        Log.d(AMPSConstants.AMPS_LOG_TAG, "NativeSplashAdView jumpWhenCanClick canJumpImmediately== " + this.l);
        if (this.l) {
            o();
        } else {
            this.l = true;
        }
    }

    private final void q(Context context) {
        Object obj;
        String string;
        Double dH;
        Object obj2;
        String string2;
        Double dH2;
        Log.e(AMPSConstants.AMPS_LOG_TAG, "NativeSplashAdView OAID: " + OAIDHelper.getInstance().getOAID(context));
        int screenWidth = AMPSScreenUtil.getScreenWidth(context);
        int screenHeight = AMPSScreenUtil.getScreenHeight(context);
        Map<String, Object> map = this.f19886c;
        int iA = (map == null || (obj2 = map.get("realWidth")) == null || (string2 = obj2.toString()) == null || (dH2 = n.h(string2)) == null) ? screenWidth : q12.a(dH2.doubleValue());
        Map<String, Object> map2 = this.f19886c;
        int iA2 = (map2 == null || (obj = map2.get("realHeight")) == null || (string = obj.toString()) == null || (dH = n.h(string)) == null) ? screenHeight : q12.a(dH.doubleValue());
        ExposureLayout exposureLayout = new ExposureLayout(context);
        exposureLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        exposureLayout.setBackgroundColor(0);
        exposureLayout.setVisibility(8);
        exposureLayout.setShowRatio(0.7f);
        exposureLayout.setTimeLimit(1000);
        exposureLayout.setExposureCallback(new b());
        this.d = exposureLayout;
        Log.e(AMPSConstants.AMPS_LOG_TAG, "NativeSplashAdView 原生侧屏幕宽高 width: " + screenWidth + ", height: " + screenHeight);
        this.f = new AMPSSplashAd(context, new AMPSRequestParameters.Builder().setSpaceId("118083").setTimeOut(NodeType.E_PARTICLE).setWidth(iA).setHeight(iA2).build(), new c());
        this.j = new Handler(context.getMainLooper());
        this.k = new Runnable() { // from class: pd2
            @Override // java.lang.Runnable
            public final void run() {
                NativeSplashAdView.r(this.f25213a);
            }
        };
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.g = jCurrentTimeMillis;
        this.i = jCurrentTimeMillis;
        AMPSSplashAd aMPSSplashAd = this.f;
        if (aMPSSplashAd != null) {
            aMPSSplashAd.loadAd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(NativeSplashAdView nativeSplashAdView) {
        pn1.f(nativeSplashAdView, "this$0");
        nativeSplashAdView.s(b0.k(k14.a(NotificationCompat.CATEGORY_EVENT, "adSplashExposure"), k14.a("timeElapsed", 1000)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s(Map<String, ? extends Object> map) {
        MethodChannel methodChannel = this.e;
        if (methodChannel != null) {
            methodChannel.invokeMethod("uploadEvent", map);
        }
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public void dispose() {
        Log.e(AMPSConstants.AMPS_LOG_TAG, "NativeSplashAdView dispose");
        AMPSSplashAd aMPSSplashAd = this.f;
        if (aMPSSplashAd != null && aMPSSplashAd != null) {
            aMPSSplashAd.destroy();
        }
        Handler handler = this.j;
        if (handler != null) {
            Runnable runnable = this.k;
            pn1.c(runnable);
            handler.removeCallbacks(runnable);
        }
        this.j = null;
        this.k = null;
        Context context = this.f19884a;
        if (context instanceof MutableContextWrapper) {
            Object baseContext = ((MutableContextWrapper) context).getBaseContext();
            if (baseContext instanceof LifecycleOwner) {
                ((LifecycleOwner) baseContext).getLifecycle().removeObserver(this);
            }
        }
        this.f = null;
        ViewGroup viewGroup = this.d;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        this.d = null;
        MethodChannel methodChannel = this.e;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(null);
        }
        this.e = null;
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public View getView() {
        ViewGroup viewGroup = this.d;
        return viewGroup != null ? viewGroup : new View(this.f19884a);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
        lf0.a(this, lifecycleOwner);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onDestroy(LifecycleOwner lifecycleOwner) {
        lf0.b(this, lifecycleOwner);
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public void onFlutterViewAttached(View view) {
        pn1.f(view, "flutterView");
        Log.e(AMPSConstants.AMPS_LOG_TAG, "NativeSplashAdView onFlutterViewAttached");
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public void onFlutterViewDetached() {
        AMPSSplashAd aMPSSplashAd = this.f;
        if (aMPSSplashAd != null) {
            aMPSSplashAd.destroy();
        }
        Log.e(AMPSConstants.AMPS_LOG_TAG, "NativeSplashAdView onFlutterViewDetached");
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public /* synthetic */ void onInputConnectionLocked() {
        bx2.c(this);
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public /* synthetic */ void onInputConnectionUnlocked() {
        bx2.d(this);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onPause(LifecycleOwner lifecycleOwner) {
        pn1.f(lifecycleOwner, "owner");
        Log.d(AMPSConstants.AMPS_LOG_TAG, "NativeSplashAdView onPause");
        lf0.c(this, lifecycleOwner);
        this.l = false;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onResume(LifecycleOwner lifecycleOwner) {
        pn1.f(lifecycleOwner, "owner");
        Log.d(AMPSConstants.AMPS_LOG_TAG, "NativeSplashAdView onResume");
        lf0.d(this, lifecycleOwner);
        if (this.l) {
            p();
        }
        this.l = true;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
        lf0.e(this, lifecycleOwner);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
        lf0.f(this, lifecycleOwner);
    }
}
