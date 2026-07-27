package defpackage;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.pm.PackageManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.apps.common.proguard.SideEffectFree;

/* JADX INFO: loaded from: classes3.dex */
public final class fi0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private static Boolean f20823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private static Boolean f20824b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private static Boolean f20825c;

    @Nullable
    private static Boolean d;

    public static boolean a(@NonNull Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (d == null) {
            boolean z = false;
            if (ax2.f() && packageManager.hasSystemFeature("android.hardware.type.automotive")) {
                z = true;
            }
            d = Boolean.valueOf(z);
        }
        return d.booleanValue();
    }

    @SideEffectFree
    @TargetApi(20)
    public static boolean b(@NonNull Context context) {
        return f(context.getPackageManager());
    }

    @TargetApi(26)
    public static boolean c(@NonNull Context context) {
        if (b(context) && !ax2.e()) {
            return true;
        }
        if (d(context)) {
            return !ax2.f() || ax2.h();
        }
        return false;
    }

    @TargetApi(21)
    public static boolean d(@NonNull Context context) {
        if (f20824b == null) {
            boolean z = false;
            if (ax2.d() && context.getPackageManager().hasSystemFeature("cn.google")) {
                z = true;
            }
            f20824b = Boolean.valueOf(z);
        }
        return f20824b.booleanValue();
    }

    public static boolean e(@NonNull Context context) {
        if (f20825c == null) {
            boolean z = true;
            if (!context.getPackageManager().hasSystemFeature("android.hardware.type.iot") && !context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) {
                z = false;
            }
            f20825c = Boolean.valueOf(z);
        }
        return f20825c.booleanValue();
    }

    @SideEffectFree
    @TargetApi(20)
    public static boolean f(@NonNull PackageManager packageManager) {
        if (f20823a == null) {
            boolean z = false;
            if (ax2.c() && packageManager.hasSystemFeature("android.hardware.type.watch")) {
                z = true;
            }
            f20823a = Boolean.valueOf(z);
        }
        return f20823a.booleanValue();
    }
}
