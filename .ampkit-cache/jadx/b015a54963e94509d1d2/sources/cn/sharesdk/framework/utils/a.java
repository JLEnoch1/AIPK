package cn.sharesdk.framework.utils;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.mob.MobSDK;

/* JADX INFO: loaded from: classes.dex */
public class a {
    public static boolean a(String str) {
        PackageInfo packageInfo;
        if (str == null || str.isEmpty()) {
            return false;
        }
        try {
            packageInfo = MobSDK.getContext().getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            packageInfo = null;
        }
        return packageInfo != null;
    }
}
