package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public final class cb4 {
    @Nullable
    private static String a(@NonNull Context context) {
        try {
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            if (applicationInfo == null) {
                return null;
            }
            return applicationInfo.sourceDir;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Nullable
    public static String b(@NonNull Context context) {
        return c(context, null);
    }

    @Nullable
    public static String c(@NonNull Context context, @NonNull String str) {
        yv yvVarD = d(context);
        return yvVarD == null ? str : yvVarD.a();
    }

    @Nullable
    public static yv d(@NonNull Context context) {
        String strA = a(context);
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        return aw.a(new File(strA));
    }
}
