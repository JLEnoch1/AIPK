package com.cntrust.securecore.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.PermissionChecker;
import com.github.dfqin.grantor.PermissionActivity;
import com.github.dfqin.grantor.PermissionListener;
import com.github.dfqin.grantor.PermissionsUtil;
import defpackage.ko4;
import java.io.Serializable;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class PermissionUtil {
    public static final String TAG = "PermissionGrantor";
    private static HashMap<String, PermissionListener> listenerMap = new HashMap<>();

    public static class TipInfo implements Serializable {
        private static final long serialVersionUID = 1;
        public String cancel;
        public String content;
        public String ensure;
        public String title;

        public TipInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
            this.title = str;
            this.content = str2;
            this.cancel = str3;
            this.ensure = str4;
        }
    }

    public static PermissionListener fetchListener(String str) {
        return listenerMap.remove(str);
    }

    public static void gotoSetting(@NonNull Context context) {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        StringBuilder sbA = ko4.a("package:");
        sbA.append(context.getPackageName());
        intent.setData(Uri.parse(sbA.toString()));
        context.startActivity(intent);
    }

    public static boolean hasPermission(@NonNull Context context, @NonNull String... strArr) {
        for (String str : strArr) {
            if (PermissionChecker.checkSelfPermission(context, str) != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean isGranted(@NonNull int... iArr) {
        for (int i : iArr) {
            if (i != 0) {
                return false;
            }
        }
        return true;
    }

    public static void requestPermission(Activity activity, PermissionListener permissionListener, String... strArr) {
        requestPermission(activity, permissionListener, strArr, true, null);
    }

    public static void requestPermission(@NonNull Activity activity, @NonNull PermissionListener permissionListener, @NonNull String[] strArr, boolean z, @Nullable PermissionsUtil.TipInfo tipInfo) {
        if (permissionListener == null) {
            Log.e(TAG, "listener is null");
            return;
        }
        int i = Build.VERSION.SDK_INT;
        if (i < 23) {
            if (PermissionsUtil.hasPermission(activity, strArr)) {
                permissionListener.permissionGranted(strArr);
            } else {
                permissionListener.permissionDenied(strArr);
            }
            Log.e(TAG, "API level : " + i + "不需要申请动态权限!");
            return;
        }
        String strValueOf = String.valueOf(System.currentTimeMillis());
        listenerMap.put(strValueOf, permissionListener);
        Intent intent = new Intent(activity, (Class<?>) PermissionActivity.class);
        intent.putExtra("permission", strArr);
        intent.putExtra("key", strValueOf);
        intent.putExtra("showTip", z);
        intent.putExtra("tip", (Serializable) tipInfo);
        activity.startActivity(intent);
    }
}
