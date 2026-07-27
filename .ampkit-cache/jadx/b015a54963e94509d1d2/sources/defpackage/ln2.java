package defpackage;

import android.content.Context;
import android.content.Intent;
import com.taobao.agoo.a.a.b;
import com.umeng.analytics.pro.f;
import com.umeng.ccg.a;
import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: loaded from: classes.dex */
public final class ln2 implements ia2 {
    @Override // defpackage.ia2
    public void a(Context context, String str, Object obj, MethodChannel.Result result) {
        pn1.f(context, f.X);
        pn1.f(str, a.z);
        try {
            System.out.print((Object) ("调用打开设置页: " + obj));
            if ("push".equals(obj)) {
                b(context);
            } else {
                c(context);
            }
            if (result != null) {
                result.success(b.JSON_SUCCESS);
            }
        } catch (Exception e) {
            System.out.print((Object) ("调用打开设置页异常: " + e));
            if (result != null) {
                result.error("-1", "打开设置页异常", e);
            }
        }
    }

    public final void b(Context context) {
        pn1.f(context, f.X);
        Intent intent = new Intent();
        try {
            intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
            intent.putExtra("android.provider.extra.APP_PACKAGE", context.getPackageName());
            intent.putExtra("android.provider.extra.CHANNEL_ID", ii3.m(context));
            intent.putExtra("app_package", context.getPackageName());
            intent.putExtra("app_uid", ii3.m(context));
            context.startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
            intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.putExtra("package", context.getPackageName());
            context.startActivity(intent);
        }
    }

    public final void c(Context context) {
        pn1.f(context, f.X);
        try {
            Intent intent = new Intent();
            intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.putExtra("package", context.getPackageName());
            context.startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
