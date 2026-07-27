package defpackage;

import android.content.Context;
import android.os.Vibrator;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: loaded from: classes5.dex */
public class o64 implements FlutterPlugin {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MethodChannel f24746a;

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        Context applicationContext = flutterPluginBinding.getApplicationContext();
        BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
        n64 n64Var = new n64((Vibrator) applicationContext.getSystemService("vibrator"));
        MethodChannel methodChannel = new MethodChannel(binaryMessenger, "vibrate");
        this.f24746a = methodChannel;
        methodChannel.setMethodCallHandler(n64Var);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        this.f24746a.setMethodCallHandler(null);
        this.f24746a = null;
    }
}
