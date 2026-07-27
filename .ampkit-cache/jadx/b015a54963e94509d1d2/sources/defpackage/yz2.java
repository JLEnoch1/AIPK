package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class yz2 {
    public static boolean a(@NonNull Context context, @NonNull String str, @NonNull String str2, boolean z) {
        return e(context, str).getBoolean(str2, z);
    }

    private static SharedPreferences.Editor b(@NonNull Context context, @NonNull String str) {
        return context.getSharedPreferences(str, 0).edit();
    }

    public static int c(@NonNull Context context, @NonNull String str, @NonNull String str2, int i) {
        return e(context, str).getInt(str2, i);
    }

    public static Long d(Context context, @NonNull String str, String str2) {
        long j = !TextUtils.isEmpty(str2) ? e(context, str).getLong(str2, Long.MIN_VALUE) : Long.MIN_VALUE;
        if (j != Long.MIN_VALUE) {
            return Long.valueOf(j);
        }
        return null;
    }

    private static SharedPreferences e(@NonNull Context context, @NonNull String str) {
        return context.getSharedPreferences(str, 0);
    }

    public static String f(@NonNull Context context, @NonNull String str, @NonNull String str2) {
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        return e(context, str).getString(str2, null);
    }

    public static String g(@NonNull Context context, @NonNull String str, @NonNull String str2, String str3) {
        return !TextUtils.isEmpty(str2) ? e(context, str).getString(str2, str3) : str3;
    }

    public static void h(Context context, @NonNull String str, String str2, boolean z) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        b(context, str).putBoolean(str2, z).apply();
    }

    public static void i(@NonNull Context context, @NonNull String str, @NonNull String str2, String str3) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        b(context, str).putString(str2, str3).apply();
    }
}
