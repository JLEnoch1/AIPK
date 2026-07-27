package com.baseflow.permissionhandler;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.PluginRegistry;

/* JADX INFO: loaded from: classes2.dex */
public final class m implements FlutterPlugin, ActivityAware {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f6231a = new n();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MethodChannel f6232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private PluginRegistry.Registrar f6233c;

    @Nullable
    private ActivityPluginBinding d;

    @Nullable
    private l e;

    private void a() {
        ActivityPluginBinding activityPluginBinding = this.d;
        if (activityPluginBinding != null) {
            activityPluginBinding.removeActivityResultListener(this.f6231a);
            this.d.removeRequestPermissionsResultListener(this.f6231a);
        }
    }

    private void b() {
        PluginRegistry.Registrar registrar = this.f6233c;
        if (registrar != null) {
            registrar.addActivityResultListener(this.f6231a);
            this.f6233c.addRequestPermissionsResultListener(this.f6231a);
            return;
        }
        ActivityPluginBinding activityPluginBinding = this.d;
        if (activityPluginBinding != null) {
            activityPluginBinding.addActivityResultListener(this.f6231a);
            this.d.addRequestPermissionsResultListener(this.f6231a);
        }
    }

    private void c(Context context, BinaryMessenger binaryMessenger) {
        this.f6232b = new MethodChannel(binaryMessenger, "flutter.baseflow.com/permissions/methods");
        l lVar = new l(context, new a(), this.f6231a, new p());
        this.e = lVar;
        this.f6232b.setMethodCallHandler(lVar);
    }

    private void d(Activity activity) {
        l lVar = this.e;
        if (lVar != null) {
            lVar.i(activity);
        }
    }

    private void e() {
        this.f6232b.setMethodCallHandler(null);
        this.f6232b = null;
        this.e = null;
    }

    private void f() {
        l lVar = this.e;
        if (lVar != null) {
            lVar.i(null);
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(@NonNull ActivityPluginBinding activityPluginBinding) {
        d(activityPluginBinding.getActivity());
        this.d = activityPluginBinding;
        b();
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(@NonNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        c(flutterPluginBinding.getApplicationContext(), flutterPluginBinding.getBinaryMessenger());
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        f();
        a();
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(@NonNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        e();
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(@NonNull ActivityPluginBinding activityPluginBinding) {
        onAttachedToActivity(activityPluginBinding);
    }
}
