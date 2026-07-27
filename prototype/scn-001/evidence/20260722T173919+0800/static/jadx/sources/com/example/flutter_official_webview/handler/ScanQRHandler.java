package com.example.flutter_official_webview.handler;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.Window;
import android.view.WindowManager;
import com.example.flutter_official_webview.LocalMethodCallHandler;
import com.example.flutter_official_webview.handler.ScanQRHandler;
import com.haoge.easyandroid.easy.EasyPermissions;
import com.umeng.analytics.pro.f;
import defpackage.pn1;
import defpackage.xr2;
import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: loaded from: classes3.dex */
public final class ScanQRHandler implements LocalMethodCallHandler {

    public static final class a extends xr2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f8977a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AlertDialog f8978b;

        a(Context context, AlertDialog alertDialog) {
            this.f8977a = context;
            this.f8978b = alertDialog;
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
            AlertDialog.Builder positiveButton = new AlertDialog.Builder(this.f8977a).setTitle("相机权限使用说明").setMessage("为了使用拍摄、扫一扫等功能，需要申请相机权限。您可以在手机'设置'中开启访问权限\n").setPositiveButton("去设置", new DialogInterface.OnClickListener() { // from class: fc3
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    ScanQRHandler.a.g(this.f20768a, activity, dialogInterface, i);
                }
            });
            final AlertDialog alertDialog = this.f8978b;
            AlertDialog alertDialogCreate = positiveButton.setNegativeButton("取消", new DialogInterface.OnClickListener() { // from class: gc3
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    ScanQRHandler.a.h(this.f21527a, activity, alertDialog, dialogInterface, i);
                }
            }).create();
            alertDialogCreate.setCanceledOnTouchOutside(false);
            alertDialogCreate.show();
        }
    }

    @Override // com.example.flutter_official_webview.LocalMethodCallHandler
    public void a(Context context, String str, Object obj, MethodChannel.Result result) {
        pn1.f(context, f.X);
        pn1.f(str, com.umeng.ccg.a.z);
        if (c(context)) {
            AlertDialog.Builder builder = new AlertDialog.Builder(context);
            builder.setTitle("相机权限使用说明");
            builder.setMessage("为了使用拍摄、扫一扫等功能，需要申请相机权限");
            AlertDialog alertDialogCreate = builder.create();
            Window window = alertDialogCreate.getWindow();
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.gravity = 48;
            if (window != null) {
                window.setAttributes(layoutParams);
            }
            alertDialogCreate.show();
            EasyPermissions.f.b("android.permission.CAMERA").g(new ScanQRHandler$handle$1(alertDialogCreate, this, context, result)).f(new a(context, alertDialogCreate)).i((Activity) context);
        }
    }

    @Override // com.example.flutter_official_webview.LocalMethodCallHandler
    public Object b(int i, String str) {
        return LocalMethodCallHandler.DefaultImpls.b(this, i, str);
    }

    @Override // com.example.flutter_official_webview.LocalMethodCallHandler
    public boolean c(Context context) {
        return LocalMethodCallHandler.DefaultImpls.d(this, context);
    }

    public Object d(int i, Object obj) {
        return LocalMethodCallHandler.DefaultImpls.c(this, i, obj);
    }
}
