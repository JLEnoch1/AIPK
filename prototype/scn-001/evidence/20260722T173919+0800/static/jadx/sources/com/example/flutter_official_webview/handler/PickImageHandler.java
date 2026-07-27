package com.example.flutter_official_webview.handler;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import com.example.flutter_official_webview.LocalMethodCallHandler;
import com.example.flutter_official_webview.handler.PickImageHandler;
import com.haoge.easyandroid.easy.EasyPermissions;
import com.umeng.analytics.pro.f;
import defpackage.e31;
import defpackage.fe3;
import defpackage.k34;
import defpackage.pn1;
import defpackage.xr2;
import defpackage.zj1;
import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: loaded from: classes3.dex */
public final class PickImageHandler implements LocalMethodCallHandler {

    public static final class a extends xr2 {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void g(a aVar, Activity activity, DialogInterface dialogInterface, int i) {
            pn1.f(aVar, "this$0");
            pn1.f(activity, "$activity");
            aVar.c(activity);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void h(a aVar, Activity activity, DialogInterface dialogInterface, int i) {
            pn1.f(aVar, "this$0");
            pn1.f(activity, "$activity");
            aVar.a(activity);
        }

        @Override // defpackage.xr2
        public void d(String[] strArr, final Activity activity) {
            pn1.f(strArr, "permissions");
            pn1.f(activity, "activity");
            new AlertDialog.Builder(activity).setTitle("权限申请提醒").setMessage("以下部分权限已被默认拒绝，请前往设置页将其打开:\n\n").setPositiveButton("确定", new DialogInterface.OnClickListener() { // from class: hu2
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    PickImageHandler.a.g(this.f21997a, activity, dialogInterface, i);
                }
            }).setNegativeButton("取消", new DialogInterface.OnClickListener() { // from class: iu2
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    PickImageHandler.a.h(this.f22865a, activity, dialogInterface, i);
                }
            }).show();
        }
    }

    @Override // com.example.flutter_official_webview.LocalMethodCallHandler
    public void a(final Context context, String str, Object obj, final MethodChannel.Result result) {
        pn1.f(context, f.X);
        pn1.f(str, com.umeng.ccg.a.z);
        EasyPermissions.f.b("android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.CAMERA").g(new e31<Boolean, k34>() { // from class: com.example.flutter_official_webview.handler.PickImageHandler$handle$1

            public static final class a implements fe3<String> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ MethodChannel.Result f8975a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ PickImageHandler f8976b;

                a(MethodChannel.Result result, PickImageHandler pickImageHandler) {
                    this.f8975a = result;
                    this.f8976b = pickImageHandler;
                }

                @Override // defpackage.fe3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public void a(String str) {
                    if (TextUtils.isEmpty(str)) {
                        MethodChannel.Result result = this.f8975a;
                        if (result != null) {
                            result.success(this.f8976b.b(-3, "未选择图片"));
                            return;
                        }
                        return;
                    }
                    MethodChannel.Result result2 = this.f8975a;
                    if (result2 != null) {
                        PickImageHandler pickImageHandler = this.f8976b;
                        pn1.c(str);
                        result2.success(pickImageHandler.d(0, str));
                    }
                }
            }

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
                if (z) {
                    zj1.f28726a.g(context, new a(result, this));
                    return;
                }
                MethodChannel.Result result2 = result;
                if (result2 != null) {
                    result2.success(this.b(-1, "权限申请失败"));
                }
            }
        }).f(new a()).i((Activity) context);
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
