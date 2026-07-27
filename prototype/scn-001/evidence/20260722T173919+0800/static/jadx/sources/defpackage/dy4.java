package defpackage;

import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
public class dy4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f20306a = "MCS";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f20307b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f20308c = false;
    private static boolean d = true;
    private static boolean e = true;
    private static boolean f = true;
    private static String g = "-->";
    private static boolean h = true;

    public static void a(String str) {
        if (d && h) {
            Log.d("mcssdk---", f20306a + g + str);
        }
    }

    public static void b(String str) {
        if (f && h) {
            Log.e("mcssdk---", f20306a + g + str);
        }
    }

    public static void c(String str, String str2) {
        if (f && h) {
            Log.e(str, f20306a + g + str2);
        }
    }

    public static void d(boolean z) {
        h = z;
        boolean z2 = z;
        f20307b = z2;
        d = z2;
        f20308c = z2;
        e = z2;
        f = z2;
    }
}
