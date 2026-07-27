package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Debug;
import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import com.umeng.analytics.pro.f;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public final class kx3 implements FlutterPlugin, MethodChannel.MethodCallHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MethodChannel f23750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f23751b;

    private final Object a() {
        Context context = this.f23751b;
        if (context == null) {
            pn1.x(f.X);
            context = null;
        }
        Object systemService = context.getSystemService("activity");
        pn1.d(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        ((ActivityManager) systemService).getMemoryInfo(new ActivityManager.MemoryInfo());
        Debug.getMemoryInfo(new Debug.MemoryInfo());
        HashMap map = new HashMap();
        long j = 1024;
        map.put("availMemory", Double.valueOf(b((r1.availMem / j) / j)));
        map.put("totalMemory", Double.valueOf(b(r1.totalMem / j)));
        map.put("cpuUsedPercent", Double.valueOf(b(n50.f24497a.a())));
        map.put("usedMemory", Double.valueOf(b(r0.getTotalPss() >> 10)));
        return map;
    }

    public final double b(double d) {
        DecimalFormat decimalFormat = new DecimalFormat("0.##");
        decimalFormat.setRoundingMode(RoundingMode.FLOOR);
        String str = decimalFormat.format(d);
        pn1.e(str, "format.format(number)");
        return Double.parseDouble(str);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(@NonNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        pn1.f(flutterPluginBinding, "flutterPluginBinding");
        this.f23750a = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "tide_device_data");
        Context applicationContext = flutterPluginBinding.getApplicationContext();
        pn1.e(applicationContext, "flutterPluginBinding.getApplicationContext()");
        this.f23751b = applicationContext;
        MethodChannel methodChannel = this.f23750a;
        if (methodChannel == null) {
            pn1.x("channel");
            methodChannel = null;
        }
        methodChannel.setMethodCallHandler(this);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(@NonNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        pn1.f(flutterPluginBinding, "binding");
        MethodChannel methodChannel = this.f23750a;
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
        if (pn1.a(methodCall.method, "getPlatformVersion")) {
            result.success("Android " + Build.VERSION.RELEASE);
            return;
        }
        if (pn1.a(methodCall.method, "getDeviceData")) {
            result.success(a());
        } else {
            result.notImplemented();
        }
    }
}
