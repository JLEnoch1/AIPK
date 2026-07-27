package com.zcy.mobile.flutter_scan_code;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentActivity;
import com.google.zxing.integration.android.a;
import com.google.zxing.integration.android.b;
import com.haoge.easyandroid.easy.EasyPermissions;
import com.zcy.mobile.flutter_scan_code.FlutterScanCodePlugin;
import defpackage.e31;
import defpackage.h83;
import defpackage.k34;
import defpackage.pn1;
import defpackage.t31;
import defpackage.xr2;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: loaded from: classes5.dex */
public final class FlutterScanCodePlugin implements MethodChannel.MethodCallHandler, FlutterPlugin, ActivityAware {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MethodChannel f19888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Activity f19889b;

    public static final class a extends xr2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AlertDialog f19890a;

        a(AlertDialog alertDialog) {
            this.f19890a = alertDialog;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void g(a aVar, Activity activity, DialogInterface dialogInterface, int i) {
            pn1.f(aVar, "this$0");
            pn1.f(activity, "$activity");
            aVar.c(activity);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void h(a aVar, Activity activity, AlertDialog alertDialog, DialogInterface dialogInterface, int i) {
            pn1.f(aVar, "this$0");
            pn1.f(activity, "$activity");
            aVar.a(activity);
            alertDialog.dismiss();
        }

        @Override // defpackage.xr2
        public void d(String[] strArr, final Activity activity) {
            pn1.f(strArr, "permissions");
            pn1.f(activity, "activity");
            AlertDialog.Builder positiveButton = new AlertDialog.Builder(activity).setTitle("相机权限申请").setMessage("为了使用拍摄、扫一扫等功能，需要申请相机权限，请在设置中开启【相机】").setPositiveButton("去设置", new DialogInterface.OnClickListener() { // from class: d11
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    FlutterScanCodePlugin.a.g(this.f19994a, activity, dialogInterface, i);
                }
            });
            final AlertDialog alertDialog = this.f19890a;
            AlertDialog alertDialogCreate = positiveButton.setNegativeButton("取消", new DialogInterface.OnClickListener() { // from class: e11
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    FlutterScanCodePlugin.a.h(this.f20342a, activity, alertDialog, dialogInterface, i);
                }
            }).create();
            alertDialogCreate.setCanceledOnTouchOutside(false);
            alertDialogCreate.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(final MethodChannel.Result result) {
        Activity activity = this.f19889b;
        pn1.d(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        final FragmentActivity fragmentActivity = (FragmentActivity) activity;
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: c11
            @Override // java.lang.Runnable
            public final void run() {
                FlutterScanCodePlugin.d(this.f2362a, fragmentActivity, result);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(final FlutterScanCodePlugin flutterScanCodePlugin, FragmentActivity fragmentActivity, final MethodChannel.Result result) {
        pn1.f(flutterScanCodePlugin, "this$0");
        pn1.f(fragmentActivity, "$fragmentActivity");
        com.google.zxing.integration.android.a aVar = new com.google.zxing.integration.android.a(flutterScanCodePlugin.f19889b);
        aVar.l(ScanActivity.class);
        h83.a aVar2 = h83.f21775a;
        Intent intentC = aVar.c();
        pn1.e(intentC, "intent.createScanIntent()");
        aVar2.a(fragmentActivity, intentC, 49374, new t31<Integer, Integer, Intent, k34>() { // from class: com.zcy.mobile.flutter_scan_code.FlutterScanCodePlugin$scan$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @Override // defpackage.t31
            public /* bridge */ /* synthetic */ k34 invoke(Integer num, Integer num2, Intent intent) {
                invoke(num.intValue(), num2.intValue(), intent);
                return k34.f23233a;
            }

            public final void invoke(int i, int i2, Intent intent) {
                MethodChannel.Result result2 = result;
                b bVarH = a.h(i, i2, intent);
                if (bVarH == null || bVarH.b() == null) {
                    if (result2 != null) {
                        result2.success(null);
                    }
                } else if (result2 != null) {
                    result2.success(bVarH.b());
                }
            }
        });
        fragmentActivity.overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        pn1.f(activityPluginBinding, "binding");
        this.f19889b = activityPluginBinding.getActivity();
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(@NonNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        pn1.f(flutterPluginBinding, "flutterPluginBinding");
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "flutter_scan_code");
        this.f19888a = methodChannel;
        methodChannel.setMethodCallHandler(this);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        this.f19889b = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
        this.f19889b = null;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(@NonNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        pn1.f(flutterPluginBinding, "binding");
        MethodChannel methodChannel = this.f19888a;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(null);
        }
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall methodCall, final MethodChannel.Result result) {
        pn1.f(methodCall, NotificationCompat.CATEGORY_CALL);
        pn1.f(result, "result");
        if (!pn1.a(methodCall.method, "barcodeScan")) {
            result.notImplemented();
            return;
        }
        Activity activity = this.f19889b;
        pn1.c(activity);
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        builder.setTitle("相机权限使用说明");
        builder.setMessage("为了使用拍摄、扫一扫等功能，需要申请相机权限");
        final AlertDialog alertDialogCreate = builder.create();
        Window window = alertDialogCreate.getWindow();
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.gravity = 48;
        if (window != null) {
            window.setAttributes(layoutParams);
        }
        alertDialogCreate.show();
        EasyPermissions easyPermissionsF = EasyPermissions.f.b("android.permission.CAMERA").g(new e31<Boolean, k34>() { // from class: com.zcy.mobile.flutter_scan_code.FlutterScanCodePlugin.onMethodCall.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // defpackage.e31
            public /* bridge */ /* synthetic */ k34 invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return k34.f23233a;
            }

            public final void invoke(boolean z) {
                alertDialogCreate.dismiss();
                if (z) {
                    this.c(result);
                }
            }
        }).f(new a(alertDialogCreate));
        Activity activity2 = this.f19889b;
        pn1.c(activity2);
        easyPermissionsF.i(activity2);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        pn1.f(activityPluginBinding, "binding");
        this.f19889b = activityPluginBinding.getActivity();
    }
}
