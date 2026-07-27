package defpackage;

import android.content.Context;
import androidx.annotation.NonNull;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: loaded from: classes5.dex */
public class p44 implements FlutterPlugin {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MethodChannel f25119a;

    void a() {
        this.f25119a.setMethodCallHandler(null);
        this.f25119a = null;
    }

    void b(Context context, BinaryMessenger binaryMessenger) {
        this.f25119a = new MethodChannel(binaryMessenger, "in.lazymanstudios.uritofile/helper");
        this.f25119a.setMethodCallHandler(new o44(context));
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(@NonNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        b(flutterPluginBinding.getApplicationContext(), flutterPluginBinding.getBinaryMessenger());
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(@NonNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        a();
    }
}
