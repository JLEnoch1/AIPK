package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes2.dex */
public final class ne {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ConcurrentMap<String, ct1> f24553a = new ConcurrentHashMap();

    @Nullable
    private static PackageInfo a(@NonNull Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException e) {
            Log.e("AppVersionSignature", "Cannot resolve info for" + context.getPackageName(), e);
            return null;
        }
    }

    @NonNull
    private static String b(@Nullable PackageInfo packageInfo) {
        return packageInfo != null ? String.valueOf(packageInfo.versionCode) : UUID.randomUUID().toString();
    }

    @NonNull
    public static ct1 c(@NonNull Context context) {
        String packageName = context.getPackageName();
        ConcurrentMap<String, ct1> concurrentMap = f24553a;
        ct1 ct1Var = concurrentMap.get(packageName);
        if (ct1Var != null) {
            return ct1Var;
        }
        ct1 ct1VarD = d(context);
        ct1 ct1VarPutIfAbsent = concurrentMap.putIfAbsent(packageName, ct1VarD);
        return ct1VarPutIfAbsent == null ? ct1VarD : ct1VarPutIfAbsent;
    }

    @NonNull
    private static ct1 d(@NonNull Context context) {
        return new hl2(b(a(context)));
    }
}
