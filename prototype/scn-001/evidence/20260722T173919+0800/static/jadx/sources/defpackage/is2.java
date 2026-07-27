package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.baseflow.geolocator.errors.ErrorCodes;
import com.baseflow.geolocator.errors.PermissionUndefinedException;
import com.baseflow.geolocator.permission.LocationPermission;
import io.flutter.plugin.common.PluginRegistry;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class is2 implements PluginRegistry.RequestPermissionsResultListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private Activity f22846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private gp0 f22847b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private js2 f22848c;

    private static List<String> b(Context context) throws PermissionUndefinedException {
        boolean zA = ls2.a(context, "android.permission.ACCESS_FINE_LOCATION");
        boolean zA2 = ls2.a(context, "android.permission.ACCESS_COARSE_LOCATION");
        if (!zA && !zA2) {
            throw new PermissionUndefinedException();
        }
        ArrayList arrayList = new ArrayList();
        if (zA) {
            arrayList.add("android.permission.ACCESS_FINE_LOCATION");
        }
        if (zA2) {
            arrayList.add("android.permission.ACCESS_COARSE_LOCATION");
        }
        return arrayList;
    }

    @RequiresApi(api = 29)
    private boolean c(String[] strArr, int[] iArr) {
        int iE = e(strArr, "android.permission.ACCESS_BACKGROUND_LOCATION");
        return iE >= 0 && iArr[iE] == 0;
    }

    private static <T> int e(T[] tArr, T t) {
        return Arrays.asList(tArr).indexOf(t);
    }

    public LocationPermission a(Context context) throws PermissionUndefinedException {
        byte b2;
        List<String> listB = b(context);
        if (Build.VERSION.SDK_INT < 23) {
            return LocationPermission.always;
        }
        Iterator<String> it = listB.iterator();
        while (true) {
            if (!it.hasNext()) {
                b2 = -1;
                break;
            }
            if (ContextCompat.checkSelfPermission(context, it.next()) == 0) {
                b2 = 0;
                break;
            }
        }
        return b2 == -1 ? LocationPermission.denied : Build.VERSION.SDK_INT < 29 ? LocationPermission.always : !ls2.a(context, "android.permission.ACCESS_BACKGROUND_LOCATION") ? LocationPermission.whileInUse : ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_BACKGROUND_LOCATION") == 0 ? LocationPermission.always : LocationPermission.whileInUse;
    }

    public boolean d(Context context) throws PermissionUndefinedException {
        LocationPermission locationPermissionA = a(context);
        return locationPermissionA == LocationPermission.whileInUse || locationPermissionA == LocationPermission.always;
    }

    public void f(Activity activity, js2 js2Var, gp0 gp0Var) throws PermissionUndefinedException {
        if (activity == null) {
            gp0Var.a(ErrorCodes.activityMissing);
            return;
        }
        int i = Build.VERSION.SDK_INT;
        if (i < 23) {
            js2Var.a(LocationPermission.always);
            return;
        }
        List<String> listB = b(activity);
        if (i >= 29 && ls2.a(activity, "android.permission.ACCESS_BACKGROUND_LOCATION") && a(activity) == LocationPermission.whileInUse) {
            listB.add("android.permission.ACCESS_BACKGROUND_LOCATION");
        }
        this.f22847b = gp0Var;
        this.f22848c = js2Var;
        this.f22846a = activity;
        ActivityCompat.requestPermissions(activity, (String[]) listB.toArray(new String[0]), 109);
    }

    @Override // io.flutter.plugin.common.PluginRegistry.RequestPermissionsResultListener
    public boolean onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (i != 109) {
            return false;
        }
        Activity activity = this.f22846a;
        if (activity == null) {
            Log.e("Geolocator", "Trying to process permission result without an valid Activity instance");
            gp0 gp0Var = this.f22847b;
            if (gp0Var != null) {
                gp0Var.a(ErrorCodes.activityMissing);
            }
            return false;
        }
        try {
            List<String> listB = b(activity);
            if (iArr.length == 0) {
                Log.i("Geolocator", "The grantResults array is empty. This can happen when the user cancels the permission request");
                return false;
            }
            LocationPermission locationPermission = LocationPermission.denied;
            byte b2 = -1;
            boolean z = false;
            boolean z2 = false;
            for (String str : listB) {
                int iE = e(strArr, str);
                if (iE >= 0) {
                    z = true;
                }
                if (iArr[iE] == 0) {
                    b2 = 0;
                }
                if (ActivityCompat.shouldShowRequestPermissionRationale(this.f22846a, str)) {
                    z2 = true;
                }
            }
            if (!z) {
                Log.w("Geolocator", "Location permissions not part of permissions send to onRequestPermissionsResult method.");
                return false;
            }
            if (b2 == 0) {
                locationPermission = (Build.VERSION.SDK_INT < 29 || c(strArr, iArr)) ? LocationPermission.always : LocationPermission.whileInUse;
            } else if (!z2) {
                locationPermission = LocationPermission.deniedForever;
            }
            js2 js2Var = this.f22848c;
            if (js2Var != null) {
                js2Var.a(locationPermission);
            }
            return true;
        } catch (PermissionUndefinedException unused) {
            gp0 gp0Var2 = this.f22847b;
            if (gp0Var2 != null) {
                gp0Var2.a(ErrorCodes.permissionDefinitionsNotFound);
            }
            return false;
        }
    }
}
