package defpackage;

import androidx.annotation.NonNull;
import creativemaybeno.wakelock.NoActivityException;
import defpackage.y92;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;

/* JADX INFO: loaded from: classes5.dex */
public final class ab4 implements FlutterPlugin, y92.c, ActivityAware {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private za4 f1227a;

    @Override // y92.c
    public void a(y92.b bVar) throws NoActivityException {
        za4 za4Var = this.f1227a;
        pn1.c(za4Var);
        pn1.c(bVar);
        za4Var.d(bVar);
    }

    @Override // y92.c
    public y92.a isEnabled() {
        za4 za4Var = this.f1227a;
        pn1.c(za4Var);
        return za4Var.b();
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        pn1.f(activityPluginBinding, "binding");
        za4 za4Var = this.f1227a;
        if (za4Var == null) {
            return;
        }
        za4Var.c(activityPluginBinding.getActivity());
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(@NonNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        pn1.f(flutterPluginBinding, "flutterPluginBinding");
        x92.d(flutterPluginBinding.getBinaryMessenger(), this);
        this.f1227a = new za4();
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        za4 za4Var = this.f1227a;
        if (za4Var == null) {
            return;
        }
        za4Var.c(null);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(@NonNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        pn1.f(flutterPluginBinding, "binding");
        x92.d(flutterPluginBinding.getBinaryMessenger(), null);
        this.f1227a = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        pn1.f(activityPluginBinding, "binding");
        onAttachedToActivity(activityPluginBinding);
    }
}
