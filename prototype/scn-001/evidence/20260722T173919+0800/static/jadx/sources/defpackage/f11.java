package defpackage;

import android.content.Context;
import com.umeng.analytics.pro.f;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: loaded from: classes5.dex */
public final class f11 implements FlutterPlugin {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f20667b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MethodChannel f20668a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }
    }

    private final void b() {
        MethodChannel methodChannel = this.f20668a;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(null);
        }
        this.f20668a = null;
    }

    public final void a(BinaryMessenger binaryMessenger, Context context) {
        pn1.f(binaryMessenger, "messenger");
        pn1.f(context, f.X);
        this.f20668a = new MethodChannel(binaryMessenger, "PonnamKarthik/flutter_toast");
        sa2 sa2Var = new sa2(context);
        MethodChannel methodChannel = this.f20668a;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(sa2Var);
        }
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        pn1.f(flutterPluginBinding, "binding");
        BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
        pn1.e(binaryMessenger, "binding.binaryMessenger");
        Context applicationContext = flutterPluginBinding.getApplicationContext();
        pn1.e(applicationContext, "binding.applicationContext");
        a(binaryMessenger, applicationContext);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        pn1.f(flutterPluginBinding, "p0");
        b();
    }
}
