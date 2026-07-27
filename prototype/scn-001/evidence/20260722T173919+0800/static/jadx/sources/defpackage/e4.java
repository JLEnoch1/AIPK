package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import de.mintware.barcode_scan.BarcodeScannerActivity;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.PluginRegistry;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.collections.b0;

/* JADX INFO: loaded from: classes5.dex */
public final class e4 implements PluginRegistry.ActivityResultListener, PluginRegistry.RequestPermissionsResultListener {
    public static final a e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f20375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Activity f20376b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap<Integer, PluginRegistry.ActivityResultListener> f20377c;
    private final HashMap<Integer, PluginRegistry.RequestPermissionsResultListener> d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }
    }

    public e4(Context context, Activity activity) {
        this.f20375a = context;
        this.f20376b = activity;
        this.f20377c = new LinkedHashMap();
        this.d = new LinkedHashMap();
    }

    public final boolean a(EventChannel.EventSink eventSink) {
        if (this.f20376b == null) {
            Log.d("BarcodeScanPlugin", "Could not launch BarcodeScannerActivity because the plugin is not attached to any activity");
            return false;
        }
        this.d.put(200, new o63(eventSink));
        String[] strArr = {"android.permission.CAMERA"};
        Activity activity = this.f20376b;
        pn1.c(activity);
        if (ContextCompat.checkSelfPermission(activity, "android.permission.CAMERA") == 0) {
            return false;
        }
        Activity activity2 = this.f20376b;
        pn1.c(activity2);
        ActivityCompat.requestPermissions(activity2, strArr, 200);
        return true;
    }

    public final void b(Activity activity) {
        this.f20376b = activity;
    }

    public final void c(MethodChannel.Result result, d23 d23Var) {
        pn1.f(result, "result");
        pn1.f(d23Var, "config");
        if (this.f20376b == null) {
            Log.d("BarcodeScanPlugin", "Could not launch BarcodeScannerActivity because the plugin is not attached to any activity");
            return;
        }
        this.f20377c.put(100, new hc3(result));
        Intent intent = new Intent(this.f20375a, (Class<?>) BarcodeScannerActivity.class);
        intent.putExtra("config", d23Var.c());
        Activity activity = this.f20376b;
        pn1.c(activity);
        activity.startActivityForResult(intent, 100);
    }

    public final Activity getActivity() {
        return this.f20376b;
    }

    @Override // io.flutter.plugin.common.PluginRegistry.ActivityResultListener
    public boolean onActivityResult(int i, int i2, Intent intent) {
        if (this.f20377c.containsKey(Integer.valueOf(i))) {
            return ((PluginRegistry.ActivityResultListener) b0.i(this.f20377c, Integer.valueOf(i))).onActivityResult(i, i2, intent);
        }
        return false;
    }

    @Override // io.flutter.plugin.common.PluginRegistry.RequestPermissionsResultListener
    public boolean onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        pn1.f(strArr, "permissions");
        pn1.f(iArr, "grantResults");
        if (this.d.containsKey(Integer.valueOf(i))) {
            return ((PluginRegistry.RequestPermissionsResultListener) b0.i(this.d, Integer.valueOf(i))).onRequestPermissionsResult(i, strArr, iArr);
        }
        return false;
    }

    public /* synthetic */ e4(Context context, Activity activity, int i, ce0 ce0Var) {
        this(context, (i & 2) != 0 ? null : activity);
    }
}
