package defpackage;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import androidx.annotation.RequiresApi;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.fluttercandies.photo_manager.core.utils.RequestTypeUtils;
import com.umeng.analytics.pro.f;
import io.flutter.plugin.common.MethodCall;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.k;

/* JADX INFO: loaded from: classes3.dex */
public final class os2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Activity f25032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f25033b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<String> f25034c = new ArrayList();
    private final List<String> d = new ArrayList();
    private final List<String> e = new ArrayList();
    private int f;
    private ns2 g;

    private static final void b(os2 os2Var, Context context, ArrayList<String> arrayList, boolean z, String str, String str2) {
        if (z) {
            if (os2Var.h(context, str2)) {
                arrayList.add(str2);
                return;
            }
            throw new IllegalStateException("Request " + str + " must have " + str2 + " in manifest.");
        }
    }

    private final boolean c(String... strArr) {
        if (Build.VERSION.SDK_INT < 23) {
            return true;
        }
        l();
        for (String str : strArr) {
            Activity activity = this.f25032a;
            pn1.c(activity);
            if (activity.checkSelfPermission(str) == -1) {
                this.f25034c.add(str);
            }
        }
        return this.f25034c.isEmpty();
    }

    @TargetApi(23)
    private final os2 g(int i, String... strArr) {
        if (this.f25032a == null) {
            throw new NullPointerException("Activity for the permission request is not exist.");
        }
        if (!(!this.f25033b)) {
            throw new IllegalStateException("Another permission request is ongoing.".toString());
        }
        this.f25033b = true;
        this.f = i;
        if (c((String[]) Arrays.copyOf(strArr, strArr.length))) {
            ns2 ns2Var = this.g;
            if (ns2Var != null) {
                this.f25033b = false;
                pn1.c(ns2Var);
                ns2Var.onGranted();
            }
        } else {
            Activity activity = this.f25032a;
            pn1.c(activity);
            Object[] array = this.f25034c.toArray(new String[0]);
            pn1.d(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            ActivityCompat.requestPermissions(activity, (String[]) array, i);
            int size = this.f25034c.size();
            for (int i2 = 0; i2 < size; i2++) {
                qz1.d("Permissions: " + this.f25034c.get(i2));
            }
        }
        return this;
    }

    private final void l() {
        if (!this.d.isEmpty()) {
            this.d.clear();
        }
        if (!this.f25034c.isEmpty()) {
            this.f25034c.clear();
        }
    }

    @RequiresApi(33)
    public final void a(Context context, ArrayList<String> arrayList, MethodCall methodCall, o83 o83Var) {
        pn1.f(context, f.X);
        pn1.f(arrayList, "permissions");
        pn1.f(methodCall, NotificationCompat.CATEGORY_CALL);
        pn1.f(o83Var, "resultHandler");
        String str = methodCall.method;
        if (pn1.a(str, "requestPermissionExtend")) {
            if (h(context, "android.permission.READ_MEDIA_IMAGES")) {
                arrayList.add("android.permission.READ_MEDIA_IMAGES");
            }
            if (h(context, "android.permission.READ_MEDIA_VIDEO")) {
                arrayList.add("android.permission.READ_MEDIA_VIDEO");
            }
            if (h(context, "android.permission.READ_MEDIA_AUDIO")) {
                arrayList.add("android.permission.READ_MEDIA_AUDIO");
                return;
            }
            return;
        }
        if (k.p(wa2.f27338a.a(), str)) {
            Integer num = (Integer) methodCall.argument("type");
            if (num == null) {
                o83.l(o83Var, "The " + str + " must pass the 'type' params", null, null, 6, null);
                return;
            }
            RequestTypeUtils requestTypeUtils = RequestTypeUtils.f9186a;
            boolean zC = requestTypeUtils.c(num.intValue());
            boolean zD = requestTypeUtils.d(num.intValue());
            boolean zB = requestTypeUtils.b(num.intValue());
            try {
                b(this, context, arrayList, zC, "image", "android.permission.READ_MEDIA_IMAGES");
                b(this, context, arrayList, zD, "video", "android.permission.READ_MEDIA_VIDEO");
                b(this, context, arrayList, zB, MediaFormat.KEY_AUDIO, "android.permission.READ_MEDIA_AUDIO");
            } catch (IllegalStateException e) {
                o83Var.k("Permissions check error", e.getMessage(), e);
            }
        }
    }

    public final os2 d(int i, String[] strArr, int[] iArr) {
        pn1.f(strArr, "permissions");
        pn1.f(iArr, "grantResults");
        if (i == this.f) {
            int length = strArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                qz1.d("Returned permissions: " + strArr[i2]);
                int i3 = iArr[i2];
                if (i3 == -1) {
                    this.d.add(strArr[i2]);
                } else if (i3 == 0) {
                    this.e.add(strArr[i2]);
                }
            }
            if (!this.d.isEmpty()) {
                ns2 ns2Var = this.g;
                pn1.c(ns2Var);
                ns2Var.a(this.d, this.e);
            } else {
                ns2 ns2Var2 = this.g;
                pn1.c(ns2Var2);
                ns2Var2.onGranted();
            }
        }
        this.f25033b = false;
        return this;
    }

    public final void e(Context context) {
        Intent intent = new Intent();
        intent.addFlags(268435456);
        intent.addFlags(1073741824);
        intent.addFlags(8388608);
        intent.addCategory("android.intent.category.DEFAULT");
        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        pn1.c(context);
        intent.setData(Uri.fromParts("package", context.getPackageName(), null));
        context.startActivity(intent);
    }

    public final os2 f(int i, List<String> list) {
        pn1.f(list, "permissions");
        Object[] array = list.toArray(new String[0]);
        pn1.d(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        String[] strArr = (String[]) array;
        return g(i, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public final boolean h(Context context, String str) {
        pn1.f(context, f.X);
        pn1.f(str, "permission");
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String[] strArr = (Build.VERSION.SDK_INT >= 33 ? context.getPackageManager().getPackageInfo(applicationInfo.packageName, PackageManager.PackageInfoFlags.of(4096L)) : context.getPackageManager().getPackageInfo(applicationInfo.packageName, 4096)).requestedPermissions;
        pn1.e(strArr, "packageInfo.requestedPermissions");
        return k.p(strArr, str);
    }

    public final boolean i() {
        return this.f25033b;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004e A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean j(MethodCall methodCall) {
        pn1.f(methodCall, NotificationCompat.CATEGORY_CALL);
        String str = methodCall.method;
        if (str == null) {
            return false;
        }
        switch (str.hashCode()) {
            case -1283288098:
                return str.equals("getLatLngAndroidQ");
            case -886445535:
                if (!str.equals("getFullFile")) {
                    return false;
                }
                Object objArgument = methodCall.argument("isOrigin");
                pn1.c(objArgument);
                if (!((Boolean) objArgument).booleanValue() || Build.VERSION.SDK_INT < 29) {
                    return false;
                }
                break;
            case 1063055279:
                if (!str.equals("getOriginBytes")) {
                    return false;
                }
                break;
            case 1477946491:
                if (!str.equals("copyAsset")) {
                    return false;
                }
                break;
            default:
                return false;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0050 A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean k(MethodCall methodCall) {
        pn1.f(methodCall, NotificationCompat.CATEGORY_CALL);
        String str = methodCall.method;
        if (str != null) {
            switch (str.hashCode()) {
                case -2060338679:
                    if (str.equals("saveImageWithPath")) {
                        return true;
                    }
                    break;
                case -1793329916:
                    if (str.equals("removeNoExistsAssets")) {
                    }
                    break;
                case -626940993:
                    if (!str.equals("moveAssetToPath")) {
                    }
                    break;
                case 163601886:
                    if (!str.equals("saveImage")) {
                    }
                    break;
                case 175491326:
                    if (!str.equals("saveVideo")) {
                    }
                    break;
                case 1150344167:
                    if (!str.equals("deleteWithIds")) {
                    }
                    break;
                case 1477946491:
                    if (!str.equals("copyAsset")) {
                    }
                    break;
            }
        }
        return false;
    }

    public final void m(ns2 ns2Var) {
        this.g = ns2Var;
    }

    public final os2 n(Activity activity) {
        this.f25032a = activity;
        return this;
    }
}
