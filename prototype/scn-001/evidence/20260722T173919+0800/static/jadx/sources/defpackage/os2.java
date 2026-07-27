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
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean j(io.flutter.plugin.common.MethodCall r5) {
        /*
            r4 = this;
            java.lang.String r0 = "call"
            defpackage.pn1.f(r5, r0)
            java.lang.String r0 = r5.method
            r1 = 0
            if (r0 == 0) goto L4f
            int r2 = r0.hashCode()
            r3 = 1
            switch(r2) {
                case -1283288098: goto L46;
                case -886445535: goto L25;
                case 1063055279: goto L1c;
                case 1477946491: goto L13;
                default: goto L12;
            }
        L12:
            goto L4f
        L13:
            java.lang.String r5 = "copyAsset"
            boolean r5 = r0.equals(r5)
            if (r5 != 0) goto L4e
            goto L4f
        L1c:
            java.lang.String r5 = "getOriginBytes"
            boolean r5 = r0.equals(r5)
            if (r5 != 0) goto L4e
            goto L4f
        L25:
            java.lang.String r2 = "getFullFile"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L2e
            goto L4f
        L2e:
            java.lang.String r0 = "isOrigin"
            java.lang.Object r5 = r5.argument(r0)
            defpackage.pn1.c(r5)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L4f
            int r5 = android.os.Build.VERSION.SDK_INT
            r0 = 29
            if (r5 < r0) goto L4f
            goto L4e
        L46:
            java.lang.String r5 = "getLatLngAndroidQ"
            boolean r5 = r0.equals(r5)
            if (r5 == 0) goto L4f
        L4e:
            r1 = 1
        L4f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.os2.j(io.flutter.plugin.common.MethodCall):boolean");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0050 A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean k(io.flutter.plugin.common.MethodCall r2) {
        /*
            r1 = this;
            java.lang.String r0 = "call"
            defpackage.pn1.f(r2, r0)
            java.lang.String r2 = r2.method
            if (r2 == 0) goto L52
            int r0 = r2.hashCode()
            switch(r0) {
                case -2060338679: goto L47;
                case -1793329916: goto L3e;
                case -626940993: goto L35;
                case 163601886: goto L2c;
                case 175491326: goto L23;
                case 1150344167: goto L1a;
                case 1477946491: goto L11;
                default: goto L10;
            }
        L10:
            goto L52
        L11:
            java.lang.String r0 = "copyAsset"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L50
            goto L52
        L1a:
            java.lang.String r0 = "deleteWithIds"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L50
            goto L52
        L23:
            java.lang.String r0 = "saveVideo"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L50
            goto L52
        L2c:
            java.lang.String r0 = "saveImage"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L50
            goto L52
        L35:
            java.lang.String r0 = "moveAssetToPath"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L50
            goto L52
        L3e:
            java.lang.String r0 = "removeNoExistsAssets"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L52
            goto L50
        L47:
            java.lang.String r0 = "saveImageWithPath"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L50
            goto L52
        L50:
            r2 = 1
            goto L53
        L52:
            r2 = 0
        L53:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.os2.k(io.flutter.plugin.common.MethodCall):boolean");
    }

    public final void m(ns2 ns2Var) {
        this.g = ns2Var;
    }

    public final os2 n(Activity activity) {
        this.f25032a = activity;
        return this;
    }
}
