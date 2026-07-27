package com.baseflow.permissionhandler;

import android.app.Activity;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.PowerManager;
import android.provider.Settings;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.ContextCompat;
import com.huawei.hms.push.constant.RemoteMessageConst;
import io.flutter.plugin.common.PluginRegistry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class n implements PluginRegistry.ActivityResultListener, PluginRegistry.RequestPermissionsResultListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private b f6234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private Activity f6235b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<Integer, Integer> f6236c;
    private boolean d = false;

    @FunctionalInterface
    interface a {
        void a(int i);
    }

    @FunctionalInterface
    interface b {
        void onSuccess(Map<Integer, Integer> map);
    }

    @FunctionalInterface
    interface c {
        void a(boolean z);
    }

    n() {
    }

    private int a(Context context) {
        List<String> listA = o.a(context, 21);
        if (!(listA == null || listA.isEmpty())) {
            return 1;
        }
        Log.d("permissions_handler", "Bluetooth permission missing in manifest");
        return 0;
    }

    private int b(Context context) {
        return NotificationManagerCompat.from(context).areNotificationsEnabled() ? 1 : 0;
    }

    private int d(int i, Context context) {
        if (i == 17) {
            return b(context);
        }
        if (i == 21) {
            return a(context);
        }
        List<String> listA = o.a(context, i);
        if (listA == null) {
            Log.d("permissions_handler", "No android specific permissions needed for: " + i);
            return 1;
        }
        if (listA.size() == 0) {
            Log.d("permissions_handler", "No permissions found in manifest for: " + listA + i);
            if (i != 16 || Build.VERSION.SDK_INT >= 23) {
                return (i != 22 || Build.VERSION.SDK_INT >= 30) ? 0 : 2;
            }
            return 2;
        }
        boolean z = context.getApplicationInfo().targetSdkVersion >= 23;
        for (String str : listA) {
            if (z) {
                if (i == 16) {
                    String packageName = context.getPackageName();
                    PowerManager powerManager = (PowerManager) context.getSystemService("power");
                    if (Build.VERSION.SDK_INT >= 23) {
                        return (powerManager == null || !powerManager.isIgnoringBatteryOptimizations(packageName)) ? 0 : 1;
                    }
                    return 2;
                }
                if (i == 22) {
                    if (Build.VERSION.SDK_INT < 30) {
                        return 2;
                    }
                    return Environment.isExternalStorageManager() ? 1 : 0;
                }
                if (i == 23 && Build.VERSION.SDK_INT >= 23) {
                    return Settings.canDrawOverlays(context) ? 1 : 0;
                }
                if (i == 24 && Build.VERSION.SDK_INT >= 26) {
                    return context.getPackageManager().canRequestPackageInstalls() ? 1 : 0;
                }
                if (i == 27 && Build.VERSION.SDK_INT >= 23) {
                    return ((NotificationManager) context.getSystemService(RemoteMessageConst.NOTIFICATION)).isNotificationPolicyAccessGranted() ? 1 : 0;
                }
                if (ContextCompat.checkSelfPermission(context, str) != 0) {
                    return 0;
                }
            }
        }
        return 1;
    }

    private void e(String str, int i) {
        String packageName = this.f6235b.getPackageName();
        Intent intent = new Intent();
        intent.setAction(str);
        intent.setData(Uri.parse("package:" + packageName));
        this.f6235b.startActivityForResult(intent, i);
    }

    private void f(String str, int i) {
        this.f6235b.startActivityForResult(new Intent(str), i);
    }

    void c(int i, Context context, a aVar) {
        aVar.a(d(i, context));
    }

    void g(int i, Activity activity, c cVar, com.baseflow.permissionhandler.b bVar) {
        if (activity == null) {
            Log.d("permissions_handler", "Unable to detect current Activity.");
            bVar.onError("PermissionHandler.PermissionManager", "Unable to detect current Android Activity.");
            return;
        }
        List<String> listA = o.a(activity, i);
        if (listA == null) {
            Log.d("permissions_handler", "No android specific permissions needed for: " + i);
            cVar.a(false);
            return;
        }
        if (!listA.isEmpty()) {
            cVar.a(ActivityCompat.shouldShowRequestPermissionRationale(activity, listA.get(0)));
            return;
        }
        Log.d("permissions_handler", "No permissions found in manifest for: " + i + " no need to show request rationale");
        cVar.a(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v10, types: [int] */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v8 */
    @Override // io.flutter.plugin.common.PluginRegistry.ActivityResultListener
    public boolean onActivityResult(int i, int i2, Intent intent) {
        int i3;
        ?? CanDrawOverlays;
        if (i != 209 && i != 210 && i != 211 && i != 212 && i != 213) {
            return false;
        }
        boolean z = i2 == -1;
        if (i == 209) {
            i3 = 16;
            CanDrawOverlays = z;
        } else if (i == 210) {
            i3 = 22;
            CanDrawOverlays = Environment.isExternalStorageManager();
        } else if (i == 211) {
            if (Build.VERSION.SDK_INT < 23) {
                return false;
            }
            CanDrawOverlays = Settings.canDrawOverlays(this.f6235b);
            i3 = 23;
        } else if (i == 212) {
            if (Build.VERSION.SDK_INT < 26) {
                return false;
            }
            i3 = 24;
            CanDrawOverlays = this.f6235b.getPackageManager().canRequestPackageInstalls();
        } else {
            if (i != 213 || Build.VERSION.SDK_INT < 23) {
                return false;
            }
            i3 = 27;
            CanDrawOverlays = ((NotificationManager) this.f6235b.getSystemService(RemoteMessageConst.NOTIFICATION)).isNotificationPolicyAccessGranted();
        }
        HashMap map = new HashMap();
        map.put(Integer.valueOf(i3), Integer.valueOf((int) CanDrawOverlays));
        this.f6234a.onSuccess(map);
        return true;
    }

    @Override // io.flutter.plugin.common.PluginRegistry.RequestPermissionsResultListener
    public boolean onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (i != 24) {
            this.d = false;
            return false;
        }
        for (int i2 = 0; i2 < strArr.length; i2++) {
            String str = strArr[i2];
            int iD = o.d(str);
            if (iD != 20) {
                int i3 = iArr[i2];
                if (iD == 7) {
                    if (!this.f6236c.containsKey(7)) {
                        this.f6236c.put(7, Integer.valueOf(o.e(this.f6235b, str, i3)));
                    }
                    if (!this.f6236c.containsKey(14)) {
                        this.f6236c.put(14, Integer.valueOf(o.e(this.f6235b, str, i3)));
                    }
                } else if (iD == 4) {
                    int iE = o.e(this.f6235b, str, i3);
                    if (!this.f6236c.containsKey(4)) {
                        this.f6236c.put(4, Integer.valueOf(iE));
                    }
                } else if (iD == 3) {
                    int iE2 = o.e(this.f6235b, str, i3);
                    if (Build.VERSION.SDK_INT < 29 && !this.f6236c.containsKey(4)) {
                        this.f6236c.put(4, Integer.valueOf(iE2));
                    }
                    if (!this.f6236c.containsKey(5)) {
                        this.f6236c.put(5, Integer.valueOf(iE2));
                    }
                    this.f6236c.put(Integer.valueOf(iD), Integer.valueOf(iE2));
                } else if (!this.f6236c.containsKey(Integer.valueOf(iD))) {
                    this.f6236c.put(Integer.valueOf(iD), Integer.valueOf(o.e(this.f6235b, str, i3)));
                }
                o.f(this.f6235b, iD);
            }
        }
        this.f6234a.onSuccess(this.f6236c);
        this.d = false;
        return true;
    }

    void requestPermissions(List<Integer> list, Activity activity, b bVar, com.baseflow.permissionhandler.b bVar2) {
        if (this.d) {
            bVar2.onError("PermissionHandler.PermissionManager", "A request for permissions is already running, please wait for it to finish before doing another request (note that you can request multiple permissions at the same time).");
            return;
        }
        if (activity == null) {
            Log.d("permissions_handler", "Unable to detect current Activity.");
            bVar2.onError("PermissionHandler.PermissionManager", "Unable to detect current Android Activity.");
            return;
        }
        this.f6234a = bVar;
        this.f6235b = activity;
        this.f6236c = new HashMap();
        ArrayList arrayList = new ArrayList();
        for (Integer num : list) {
            if (d(num.intValue(), activity) != 1) {
                List<String> listA = o.a(activity, num.intValue());
                if (listA != null && !listA.isEmpty()) {
                    int i = Build.VERSION.SDK_INT;
                    if (i >= 23 && num.intValue() == 16) {
                        e("android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS", 209);
                    } else if (i >= 30 && num.intValue() == 22) {
                        e("android.settings.MANAGE_APP_ALL_FILES_ACCESS_PERMISSION", 210);
                    } else if (i >= 23 && num.intValue() == 23) {
                        e("android.settings.action.MANAGE_OVERLAY_PERMISSION", 211);
                    } else if (i >= 26 && num.intValue() == 24) {
                        e("android.settings.MANAGE_UNKNOWN_APP_SOURCES", 212);
                    } else if (i < 23 || num.intValue() != 27) {
                        arrayList.addAll(listA);
                    } else {
                        f("android.settings.NOTIFICATION_POLICY_ACCESS_SETTINGS", 213);
                    }
                } else if (!this.f6236c.containsKey(num)) {
                    if (num.intValue() != 16 || Build.VERSION.SDK_INT >= 23) {
                        this.f6236c.put(num, 0);
                    } else {
                        this.f6236c.put(num, 2);
                    }
                    if (num.intValue() != 22 || Build.VERSION.SDK_INT >= 30) {
                        this.f6236c.put(num, 0);
                    } else {
                        this.f6236c.put(num, 2);
                    }
                }
            } else if (!this.f6236c.containsKey(num)) {
                this.f6236c.put(num, 1);
            }
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        if (arrayList.size() > 0) {
            this.d = true;
            ActivityCompat.requestPermissions(activity, strArr, 24);
        } else {
            this.d = false;
            if (this.f6236c.size() > 0) {
                bVar.onSuccess(this.f6236c);
            }
        }
    }
}
