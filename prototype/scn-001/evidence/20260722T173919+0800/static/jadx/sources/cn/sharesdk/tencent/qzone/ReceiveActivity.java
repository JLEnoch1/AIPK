package cn.sharesdk.tencent.qzone;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import cn.sharesdk.framework.PlatformActionListener;
import cn.sharesdk.framework.utils.SSDKLog;
import com.mob.tools.MobUIShell;
import com.mob.tools.utils.Hashon;
import com.mob.tools.utils.ResHelper;
import com.umeng.ccg.a;

/* JADX INFO: loaded from: classes.dex */
public class ReceiveActivity extends Activity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f3047a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static PlatformActionListener f3048b;

    public static void a(String str) {
        f3047a = str;
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        SSDKLog.b().a("Qzone CallBack Start", new Object[0]);
        super.onCreate(bundle);
        try {
            Intent intent = getIntent();
            String scheme = intent.getScheme();
            if (scheme == null || !scheme.startsWith(f3047a)) {
                return;
            }
            finish();
            Bundle bundleUrlToBundle = ResHelper.urlToBundle(intent.getDataString());
            String strValueOf = String.valueOf(bundleUrlToBundle.get("result"));
            String strValueOf2 = String.valueOf(bundleUrlToBundle.get(a.z));
            if ("shareToQQ".equals(strValueOf2) || "shareToQzone".equals(strValueOf2)) {
                if ("complete".equals(strValueOf)) {
                    if (f3048b != null) {
                        f3048b.onComplete(null, 9, new Hashon().fromJson(String.valueOf(bundleUrlToBundle.get("response"))));
                    }
                } else if (!"error".equals(strValueOf)) {
                    PlatformActionListener platformActionListener = f3048b;
                    if (platformActionListener != null) {
                        platformActionListener.onCancel(null, 9);
                    }
                } else if (f3048b != null) {
                    f3048b.onError(null, 9, new Throwable(String.valueOf(bundleUrlToBundle.get("response"))));
                }
            }
            Intent intent2 = new Intent("android.intent.action.VIEW");
            intent2.setClass(this, MobUIShell.class);
            intent2.setFlags(335544320);
            startActivity(intent2);
        } catch (Throwable th) {
            SSDKLog.b().a(th);
            PlatformActionListener platformActionListener2 = f3048b;
            if (platformActionListener2 != null) {
                platformActionListener2.onError(null, 9, th);
            }
        }
    }

    public static void a(PlatformActionListener platformActionListener) {
        f3048b = platformActionListener;
    }
}
