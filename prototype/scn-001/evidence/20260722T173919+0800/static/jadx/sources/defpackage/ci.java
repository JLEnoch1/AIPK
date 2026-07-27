package defpackage;

import androidx.annotation.NonNull;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class ci implements FlutterPlugin, MethodChannel.MethodCallHandler {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Map<?, ?> f2496c;
    private static List<ci> d = new ArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MethodChannel f2497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private w7 f2498b;

    private void a(String str, Object... objArr) {
        for (ci ciVar : d) {
            ciVar.f2497a.invokeMethod(str, new ArrayList(Arrays.asList(objArr)));
        }
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(@NonNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
        MethodChannel methodChannel = new MethodChannel(binaryMessenger, "com.ryanheise.audio_session");
        this.f2497a = methodChannel;
        methodChannel.setMethodCallHandler(this);
        this.f2498b = new w7(flutterPluginBinding.getApplicationContext(), binaryMessenger);
        d.add(this);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(@NonNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        this.f2497a.setMethodCallHandler(null);
        this.f2497a = null;
        this.f2498b.c();
        this.f2498b = null;
        d.remove(this);
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        List list = (List) methodCall.arguments;
        String str = methodCall.method;
        str.hashCode();
        if (str.equals("setConfiguration")) {
            f2496c = (Map) list.get(0);
            result.success(null);
            a("onConfigurationChanged", f2496c);
        } else if (str.equals("getConfiguration")) {
            result.success(f2496c);
        } else {
            result.notImplemented();
        }
    }
}
