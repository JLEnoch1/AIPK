package defpackage;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import com.umeng.analytics.pro.cj;
import io.flutter.Log;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.platform.PlatformViewRegistry;
import java.util.Map;
import xyz.adscope.amps.AMPSSDK;
import xyz.adscope.amps.common.AMPSConstants;

/* JADX INFO: loaded from: classes5.dex */
public final class o5 implements FlutterPlugin, MethodChannel.MethodCallHandler, ActivityAware {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MethodChannel f24728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f24729b;

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        pn1.f(activityPluginBinding, "p0");
        Log.e(AMPSConstants.AMPS_LOG_TAG, "NativeSplashAdView onAttachedToActivity");
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(@NonNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        pn1.f(flutterPluginBinding, "flutterPluginBinding");
        Context applicationContext = flutterPluginBinding.getApplicationContext();
        pn1.e(applicationContext, "flutterPluginBinding.getApplicationContext()");
        this.f24729b = applicationContext;
        this.f24728a = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "advertise");
        PlatformViewRegistry platformViewRegistry = flutterPluginBinding.getPlatformViewRegistry();
        BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
        pn1.e(binaryMessenger, "flutterPluginBinding.binaryMessenger");
        platformViewRegistry.registerViewFactory("native-splash-ad-view", new qd2(binaryMessenger));
        MethodChannel methodChannel = this.f24728a;
        if (methodChannel == null) {
            pn1.x("channel");
            methodChannel = null;
        }
        methodChannel.setMethodCallHandler(this);
        Log.e("NativeSplashAdView", "AdvertisePlugin onAttachedToEngine");
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        Log.e(AMPSConstants.AMPS_LOG_TAG, "NativeSplashAdView onDetachedFromActivity");
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
        Log.e(AMPSConstants.AMPS_LOG_TAG, "NativeSplashAdView onDetachedFromActivityForConfigChanges");
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(@NonNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        pn1.f(flutterPluginBinding, "binding");
        MethodChannel methodChannel = this.f24728a;
        if (methodChannel == null) {
            pn1.x("channel");
            methodChannel = null;
        }
        methodChannel.setMethodCallHandler(null);
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(@NonNull MethodCall methodCall, @NonNull MethodChannel.Result result) {
        pn1.f(methodCall, NotificationCompat.CATEGORY_CALL);
        pn1.f(result, "result");
        Object obj = methodCall.arguments;
        pn1.d(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
        Map map = (Map) obj;
        if (!methodCall.method.equals("setPersonalRecommendAd")) {
            result.notImplemented();
            return;
        }
        try {
            Object obj2 = map.get(cj.q);
            pn1.d(obj2, "null cannot be cast to non-null type kotlin.Boolean");
            AMPSSDK.setPersonalRecommend(((Boolean) obj2).booleanValue());
            result.success(null);
        } catch (Exception unused) {
            result.success(null);
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        pn1.f(activityPluginBinding, "p0");
        Log.e(AMPSConstants.AMPS_LOG_TAG, "NativeSplashAdView onReattachedToActivityForConfigChanges");
    }
}
