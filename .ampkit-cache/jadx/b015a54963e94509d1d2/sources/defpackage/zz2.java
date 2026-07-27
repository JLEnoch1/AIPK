package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public class zz2 {
    private static SharedPreferences.Editor a(@NonNull Context context, @NonNull String str) {
        return context.getSharedPreferences(str, 0).edit();
    }

    public static int b(@NonNull Context context, @NonNull String str, @NonNull String str2, int i) {
        return d(context, str).getInt(str2, i);
    }

    public static Long c(Context context, @NonNull String str, String str2) {
        long j = !TextUtils.isEmpty(str2) ? d(context, str).getLong(str2, Long.MIN_VALUE) : Long.MIN_VALUE;
        if (j != Long.MIN_VALUE) {
            return Long.valueOf(j);
        }
        return null;
    }

    private static SharedPreferences d(@NonNull Context context, @NonNull String str) {
        return context.getSharedPreferences(str, 0);
    }

    public static String e(@NonNull Context context, @NonNull String str, @NonNull String str2) {
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        return d(context, str).getString(str2, null);
    }

    public static String f(@NonNull Context context, @NonNull String str, @NonNull String str2, String str3) {
        return !TextUtils.isEmpty(str2) ? d(context, str).getString(str2, str3) : str3;
    }

    public static void g(@NonNull Context context, @NonNull String str, @NonNull String str2, int i) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        a(context, str).putInt(str2, i).apply();
    }

    public static void h(@NonNull Context context, @NonNull String str, @NonNull String str2, Long l) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        a(context, str).putLong(str2, Long.valueOf(l == null ? Long.MIN_VALUE : l.longValue()).longValue()).apply();
    }

    public static void i(@NonNull Context context, @NonNull String str, @NonNull String str2, String str3) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        a(context, str).putString(str2, str3).apply();
    }
}
