package defpackage;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class xv0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set<String> f27874a = Collections.synchronizedSet(new HashSet());

    public static void a(@NonNull String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        f27874a.remove(str);
    }

    @Nullable
    public static String b(@NonNull Context context, @NonNull String str) {
        String strF = yz2.f(context, "flutter_official_webview_files", str);
        if (TextUtils.isEmpty(strF)) {
            return null;
        }
        if (new File(strF).exists()) {
            return strF;
        }
        yz2.i(context, "flutter_official_webview_files", str, null);
        return null;
    }

    public static boolean c(@NonNull Context context, @NonNull String str) {
        return !TextUtils.isEmpty(b(context, str));
    }

    public static boolean d(@NonNull String str) {
        return !TextUtils.isEmpty(str) && f27874a.contains(str);
    }

    public static void e(@NonNull Context context, @NonNull String str, @Nullable String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            yz2.i(context, "flutter_official_webview_files", str, str2);
        }
        a(str);
    }

    public static void f(@NonNull String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        f27874a.add(str);
    }
}
