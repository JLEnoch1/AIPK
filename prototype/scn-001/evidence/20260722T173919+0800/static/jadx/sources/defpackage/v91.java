package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.PluginRegistry;

/* JADX INFO: loaded from: classes2.dex */
public class v91 implements FlutterPlugin, ActivityAware {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final is2 f27009a = new is2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final u91 f27010b = new u91();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final bx1 f27011c = new bx1();

    @Nullable
    private ra2 d;

    @Nullable
    private wp3 e;

    @Nullable
    private py1 f;

    @Nullable
    private PluginRegistry.Registrar g;

    @Nullable
    private ActivityPluginBinding h;

    private void a() {
        ActivityPluginBinding activityPluginBinding = this.h;
        if (activityPluginBinding != null) {
            activityPluginBinding.removeActivityResultListener(this.f27010b);
            this.h.removeRequestPermissionsResultListener(this.f27009a);
        }
    }

    private void b() {
        PluginRegistry.Registrar registrar = this.g;
        if (registrar != null) {
            registrar.addActivityResultListener(this.f27010b);
            this.g.addRequestPermissionsResultListener(this.f27009a);
            return;
        }
        ActivityPluginBinding activityPluginBinding = this.h;
        if (activityPluginBinding != null) {
            activityPluginBinding.addActivityResultListener(this.f27010b);
            this.h.addRequestPermissionsResultListener(this.f27009a);
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(@NonNull ActivityPluginBinding activityPluginBinding) {
        ra2 ra2Var = this.d;
        if (ra2Var != null) {
            ra2Var.u(activityPluginBinding.getActivity());
        }
        wp3 wp3Var = this.e;
        if (wp3Var != null) {
            wp3Var.e(activityPluginBinding.getActivity());
        }
        py1 py1Var = this.f;
        if (py1Var != null) {
            py1Var.a(activityPluginBinding.getActivity());
        }
        this.h = activityPluginBinding;
        b();
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(@NonNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        ra2 ra2Var = new ra2(this.f27009a, this.f27010b, this.f27011c);
        this.d = ra2Var;
        ra2Var.v(flutterPluginBinding.getApplicationContext(), flutterPluginBinding.getBinaryMessenger());
        wp3 wp3Var = new wp3(this.f27010b, this.f27009a);
        this.e = wp3Var;
        wp3Var.f(flutterPluginBinding.getApplicationContext(), flutterPluginBinding.getBinaryMessenger());
        py1 py1Var = new py1();
        this.f = py1Var;
        py1Var.b(flutterPluginBinding.getApplicationContext(), flutterPluginBinding.getBinaryMessenger());
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        ra2 ra2Var = this.d;
        if (ra2Var != null) {
            ra2Var.u(null);
        }
        wp3 wp3Var = this.e;
        if (wp3Var != null) {
            wp3Var.e(null);
        }
        if (this.f != null) {
            this.e.e(null);
        }
        a();
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(@NonNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        ra2 ra2Var = this.d;
        if (ra2Var != null) {
            ra2Var.w();
            this.d = null;
        }
        wp3 wp3Var = this.e;
        if (wp3Var != null) {
            wp3Var.g();
            this.e = null;
        }
        py1 py1Var = this.f;
        if (py1Var != null) {
            py1Var.c();
            this.f = null;
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(@NonNull ActivityPluginBinding activityPluginBinding) {
        onAttachedToActivity(activityPluginBinding);
    }
}
