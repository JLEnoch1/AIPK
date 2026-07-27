package defpackage;

import android.content.Context;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import com.umeng.analytics.pro.f;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: loaded from: classes5.dex */
public final class lx3 implements FlutterPlugin, MethodChannel.MethodCallHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MethodChannel f24045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f24046b;

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(@NonNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        pn1.f(flutterPluginBinding, "flutterPluginBinding");
        Context applicationContext = flutterPluginBinding.getApplicationContext();
        pn1.e(applicationContext, "flutterPluginBinding.getApplicationContext()");
        this.f24046b = applicationContext;
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "tide_fps_data");
        this.f24045a = methodChannel;
        methodChannel.setMethodCallHandler(this);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(@NonNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        pn1.f(flutterPluginBinding, "binding");
        MethodChannel methodChannel = this.f24045a;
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
        if (!methodCall.method.equals("getRefreshRate")) {
            result.notImplemented();
            return;
        }
        try {
            Context context = this.f24046b;
            if (context == null) {
                pn1.x(f.X);
                context = null;
            }
            Object systemService = context.getSystemService("window");
            pn1.d(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            result.success(Float.valueOf(((WindowManager) systemService).getDefaultDisplay().getRefreshRate()));
        } catch (Exception unused) {
            result.success(null);
        }
    }
}
