package defpackage;

import android.content.Context;
import androidx.annotation.NonNull;
import io.flutter.Log;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class qr implements FlutterPlugin, MethodChannel.MethodCallHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MethodChannel f25678a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private tr f25679b;

    class a implements ur {
        a() {
        }

        @Override // defpackage.ur
        public void a(Map<String, Object> map) {
            qr.this.f25678a.invokeMethod("receiveActionEvent", map);
        }

        @Override // defpackage.ur
        public void b(Map<String, Object> map) {
            qr.this.f25678a.invokeMethod("receiveCaMessage", map);
        }
    }

    private void b(Context context) {
        this.f25679b = new tr(context);
        c();
    }

    private void c() {
        this.f25679b.g(new a());
    }

    private boolean d(MethodCall methodCall, String str) {
        return str.equals(methodCall.method) && (methodCall.arguments() instanceof String) && ((String) methodCall.arguments()).length() > 0;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(@NonNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        Log.d("huixin_ca", "======onAttachedToEngine===============");
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "ca_core_huixin");
        this.f25678a = methodChannel;
        methodChannel.setMethodCallHandler(this);
        b(flutterPluginBinding.getApplicationContext());
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(@NonNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        this.f25678a.setMethodCallHandler(null);
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(@NonNull MethodCall methodCall, @NonNull MethodChannel.Result result) {
        Log.d("huixin_ca", "======onMethodCall===============" + methodCall.method + "manager: " + methodCall.arguments());
        if (d(methodCall, "openCaManagerListPage")) {
            this.f25679b.h((String) methodCall.arguments());
        } else if (d(methodCall, "openCaUsePage")) {
            this.f25679b.i((String) methodCall.arguments());
        } else {
            result.notImplemented();
        }
    }
}
