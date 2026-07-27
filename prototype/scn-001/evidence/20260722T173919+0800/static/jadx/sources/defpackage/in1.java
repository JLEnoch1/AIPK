package defpackage;

import android.app.Activity;
import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.Lifecycle;
import com.baidu.platform.comapi.map.MapBundleKey;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.PluginRegistry;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class in1 {
    private static String j = null;
    private static boolean k = false;
    private static boolean l = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ActivityPluginBinding f22269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private uv0 f22270b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Application f22271c;
    private FlutterPlugin.FlutterPluginBinding d;
    private Lifecycle e;
    private b f;
    private Activity g;
    private MethodChannel h;
    private MethodChannel.MethodCallHandler i;

    class a implements EventChannel.StreamHandler {
        a() {
        }

        @Override // io.flutter.plugin.common.EventChannel.StreamHandler
        public void onCancel(Object obj) {
            in1.this.f22270b.l(null);
        }

        @Override // io.flutter.plugin.common.EventChannel.StreamHandler
        public void onListen(Object obj, EventChannel.EventSink eventSink) {
            in1.this.f22270b.l(eventSink);
        }
    }

    private class b extends gd2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Activity f22273a;

        b(Activity activity) {
            this.f22273a = activity;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (this.f22273a != activity || activity.getApplicationContext() == null) {
                return;
            }
            ((Application) activity.getApplicationContext()).unregisterActivityLifecycleCallbacks(this);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }
    }

    private static class c implements MethodChannel.Result {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final MethodChannel.Result f22275a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Handler f22276b = new Handler(Looper.getMainLooper());

        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Object f22277a;

            a(Object obj) {
                this.f22277a = obj;
            }

            @Override // java.lang.Runnable
            public void run() {
                c.this.f22275a.success(this.f22277a);
            }
        }

        class b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f22279a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f22280b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Object f22281c;

            b(String str, String str2, Object obj) {
                this.f22279a = str;
                this.f22280b = str2;
                this.f22281c = obj;
            }

            @Override // java.lang.Runnable
            public void run() {
                c.this.f22275a.error(this.f22279a, this.f22280b, this.f22281c);
            }
        }

        /* JADX INFO: renamed from: in1$c$c, reason: collision with other inner class name */
        class RunnableC0686c implements Runnable {
            RunnableC0686c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                c.this.f22275a.notImplemented();
            }
        }

        c(MethodChannel.Result result) {
            this.f22275a = result;
        }

        @Override // io.flutter.plugin.common.MethodChannel.Result
        public void error(String str, String str2, Object obj) {
            this.f22276b.post(new b(str, str2, obj));
        }

        @Override // io.flutter.plugin.common.MethodChannel.Result
        public void notImplemented() {
            this.f22276b.post(new RunnableC0686c());
        }

        @Override // io.flutter.plugin.common.MethodChannel.Result
        public void success(Object obj) {
            this.f22276b.post(new a(obj));
        }
    }

    public in1(MethodChannel methodChannel, MethodChannel.MethodCallHandler methodCallHandler) {
        this.h = methodChannel;
        this.i = methodCallHandler;
    }

    private static String i(String str) {
        str.hashCode();
        switch (str) {
            case "custom":
            case "any":
                return "*/*";
            case "dir":
                return MapBundleKey.MapObjKey.OBJ_DIR;
            case "audio":
                return "audio/*";
            case "image":
                return "image/*";
            case "media":
                return "image/*,video/*";
            case "video":
                return "video/*";
            default:
                return null;
        }
    }

    private void j(BinaryMessenger binaryMessenger, Application application, Activity activity, PluginRegistry.Registrar registrar, ActivityPluginBinding activityPluginBinding) {
        this.g = activity;
        this.f22271c = application;
        this.f22270b = new uv0(activity);
        this.h.setMethodCallHandler(this.i);
        new EventChannel(binaryMessenger, "miguelruivo.flutter.plugins.filepickerevent").setStreamHandler(new a());
        b bVar = new b(activity);
        this.f = bVar;
        if (registrar != null) {
            application.registerActivityLifecycleCallbacks(bVar);
            registrar.addActivityResultListener(this.f22270b);
            registrar.addRequestPermissionsResultListener(this.f22270b);
        } else {
            activityPluginBinding.addActivityResultListener(this.f22270b);
            activityPluginBinding.addRequestPermissionsResultListener(this.f22270b);
            application.registerActivityLifecycleCallbacks(this.f);
        }
    }

    private void k() {
        this.f22269a.removeActivityResultListener(this.f22270b);
        this.f22269a.removeRequestPermissionsResultListener(this.f22270b);
        this.f22269a = null;
        b bVar = this.f;
        if (bVar != null) {
            this.f22271c.unregisterActivityLifecycleCallbacks(bVar);
        }
        this.e = null;
        this.f22270b.l(null);
        this.f22270b = null;
        this.h.setMethodCallHandler(null);
        this.h = null;
        this.f22271c = null;
    }

    public void b(ActivityPluginBinding activityPluginBinding) {
        this.f22269a = activityPluginBinding;
        j(this.d.getBinaryMessenger(), (Application) this.d.getApplicationContext(), this.f22269a.getActivity(), null, this.f22269a);
    }

    public void c(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        this.d = flutterPluginBinding;
    }

    public void d() {
        k();
    }

    public void e() {
        d();
    }

    public void f(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        this.d = null;
    }

    public void g(MethodCall methodCall, MethodChannel.Result result) {
        String[] strArrE;
        String str;
        if (this.g == null) {
            result.error("no_activity", "file picker plugin requires a foreground activity", null);
            return;
        }
        c cVar = new c(result);
        HashMap map = (HashMap) methodCall.arguments;
        String str2 = (String) map.get("fileType");
        if (str2 != null && str2.equals("clear")) {
            cVar.success(Boolean.valueOf(lw0.a(this.g.getApplicationContext())));
            return;
        }
        String strI = i(str2);
        j = strI;
        if (strI != null) {
            if (strI != MapBundleKey.MapObjKey.OBJ_DIR) {
                k = ((Boolean) map.get("allowMultipleSelection")).booleanValue();
                l = ((Boolean) map.get("withData")).booleanValue();
                strArrE = lw0.e((ArrayList) map.get("allowedExtensions"));
            }
            str = j;
            if (str == "custom" || !(strArrE == null || strArrE.length == 0)) {
                this.f22270b.o(str, k, l, strArrE, cVar);
            } else {
                cVar.error("FilePicker", "Unsupported filter. Make sure that you are only using the extension without the dot, (ie., jpg instead of .jpg). This could also have happened because you are using an unsupported file extension.  If the problem persists, you may want to consider using FileType.all instead.", null);
                return;
            }
        }
        cVar.notImplemented();
        strArrE = null;
        str = j;
        if (str == "custom") {
        }
        this.f22270b.o(str, k, l, strArrE, cVar);
    }

    public void h(ActivityPluginBinding activityPluginBinding) {
        b(activityPluginBinding);
    }
}
