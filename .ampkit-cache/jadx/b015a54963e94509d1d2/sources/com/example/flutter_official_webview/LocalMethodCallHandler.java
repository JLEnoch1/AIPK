package com.example.flutter_official_webview;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import com.example.flutter_official_webview.LocalMethodCallHandler;
import com.haoge.easyandroid.easy.EasyPermissions;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import com.umeng.analytics.pro.f;
import defpackage.c31;
import defpackage.e31;
import defpackage.k34;
import defpackage.pn1;
import defpackage.xr2;
import defpackage.y4;
import io.flutter.plugin.common.MethodChannel;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public interface LocalMethodCallHandler {

    public static final class DefaultImpls {

        public static final class a extends xr2 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Context f8955a;

            a(Context context) {
                this.f8955a = context;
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
                new AlertDialog.Builder(this.f8955a).setTitle("权限申请提醒").setMessage("以下部分权限已被默认拒绝，请前往设置页将其打开:\n\n").setPositiveButton("确定", new DialogInterface.OnClickListener() { // from class: iw1
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        LocalMethodCallHandler.DefaultImpls.a.g(this.f22877a, activity, dialogInterface, i);
                    }
                }).setNegativeButton("取消", new DialogInterface.OnClickListener() { // from class: jw1
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        LocalMethodCallHandler.DefaultImpls.a.h(this.f23179a, activity, dialogInterface, i);
                    }
                }).show();
            }
        }

        public static void a(final LocalMethodCallHandler localMethodCallHandler, Context context, Object obj, final MethodChannel.Result result, final c31<k34> c31Var) {
            String str;
            pn1.f(context, f.X);
            Integer num = -4;
            if (!(obj instanceof Map)) {
                str = "param format must be Map";
            } else if (TextUtils.isEmpty(String.valueOf(((Map) obj).get(FileAttachment.KEY_PATH)))) {
                str = "filepath is empty.";
            } else {
                num = null;
                str = null;
            }
            if (str == null || num == null) {
                if (localMethodCallHandler.c(context)) {
                    EasyPermissions.f.b("android.permission.WRITE_EXTERNAL_STORAGE").g(new e31<Boolean, k34>() { // from class: com.example.flutter_official_webview.LocalMethodCallHandler$checkPermissionAndParam$1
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
                                c31<k34> c31Var2 = c31Var;
                                if (c31Var2 != null) {
                                    c31Var2.invoke();
                                    return;
                                }
                                return;
                            }
                            MethodChannel.Result result2 = result;
                            if (result2 != null) {
                                result2.success(localMethodCallHandler.b(-1, "权限申请失败"));
                            }
                        }
                    }).f(new a(context)).i((Activity) context);
                }
            } else if (result != null) {
                result.success(localMethodCallHandler.b(num.intValue(), str));
            }
        }

        public static Object b(LocalMethodCallHandler localMethodCallHandler, int i, String str) {
            pn1.f(str, "data");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("code", Integer.valueOf(i));
            linkedHashMap.put("msg", str);
            return linkedHashMap;
        }

        public static Object c(LocalMethodCallHandler localMethodCallHandler, int i, Object obj) {
            pn1.f(obj, "data");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("code", Integer.valueOf(i));
            linkedHashMap.put("data", obj);
            return linkedHashMap;
        }

        public static boolean d(LocalMethodCallHandler localMethodCallHandler, Context context) {
            pn1.f(context, f.X);
            return y4.a((Activity) context);
        }

        public static Map<?, ?> e(LocalMethodCallHandler localMethodCallHandler, Object obj, MethodChannel.Result result) {
            if (obj instanceof Map) {
                return (Map) obj;
            }
            if (result == null) {
                return null;
            }
            result.success(localMethodCallHandler.b(-4, "param format must be Map"));
            return null;
        }
    }

    void a(Context context, String str, Object obj, MethodChannel.Result result);

    Object b(int i, String str);

    boolean c(Context context);
}
