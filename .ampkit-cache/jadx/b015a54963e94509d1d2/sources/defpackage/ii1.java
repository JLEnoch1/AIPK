package defpackage;

import android.content.Context;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import com.umeng.analytics.pro.f;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: loaded from: classes3.dex */
public final class ii1 implements FlutterPlugin, MethodChannel.MethodCallHandler {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f22247c = new a(null);
    private static boolean d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f22248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MethodChannel f22249b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }

        public final boolean a() {
            return ii1.d;
        }
    }

    public ii1() {
        x11 x11Var = x11.f27617a;
        x11Var.b(new uz(0));
        x11Var.b(new uz(1));
        x11Var.b(new fd1());
        x11Var.b(new uz(3));
    }

    private final int b(MethodCall methodCall) {
        d = pn1.a((Boolean) methodCall.arguments(), Boolean.TRUE);
        return 1;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        pn1.f(flutterPluginBinding, "binding");
        Context applicationContext = flutterPluginBinding.getApplicationContext();
        pn1.e(applicationContext, "binding.applicationContext");
        this.f22248a = applicationContext;
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "flutter_image_compress");
        this.f22249b = methodChannel;
        methodChannel.setMethodCallHandler(this);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        pn1.f(flutterPluginBinding, "binding");
        MethodChannel methodChannel = this.f22249b;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(null);
        }
        this.f22249b = null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        pn1.f(methodCall, NotificationCompat.CATEGORY_CALL);
        pn1.f(result, "result");
        String str = methodCall.method;
        if (str != null) {
            Context context = null;
            switch (str.hashCode()) {
                case -129880033:
                    if (str.equals("compressWithFileAndGetFile")) {
                        r10 r10Var = new r10(methodCall, result);
                        Context context2 = this.f22248a;
                        if (context2 == null) {
                            pn1.x(f.X);
                        } else {
                            context = context2;
                        }
                        r10Var.i(context);
                        return;
                    }
                    break;
                case 86054116:
                    if (str.equals("compressWithFile")) {
                        r10 r10Var2 = new r10(methodCall, result);
                        Context context3 = this.f22248a;
                        if (context3 == null) {
                            pn1.x(f.X);
                        } else {
                            context = context3;
                        }
                        r10Var2.g(context);
                        return;
                    }
                    break;
                case 86233094:
                    if (str.equals("compressWithList")) {
                        t10 t10Var = new t10(methodCall, result);
                        Context context4 = this.f22248a;
                        if (context4 == null) {
                            pn1.x(f.X);
                        } else {
                            context = context4;
                        }
                        t10Var.f(context);
                        return;
                    }
                    break;
                case 1262746611:
                    if (str.equals("getSystemVersion")) {
                        result.success(Integer.valueOf(Build.VERSION.SDK_INT));
                        return;
                    }
                    break;
                case 2067272455:
                    if (str.equals("showLog")) {
                        result.success(Integer.valueOf(b(methodCall)));
                        return;
                    }
                    break;
            }
        }
        result.notImplemented();
    }
}
