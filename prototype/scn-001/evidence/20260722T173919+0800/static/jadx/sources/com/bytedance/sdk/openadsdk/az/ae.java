package com.bytedance.sdk.openadsdk.az;

/* JADX INFO: loaded from: classes3.dex */
public class ae {
    private static j j;

    public interface j {
        void j(String str, String str2, Throwable th);
    }

    public static void j(j jVar) {
        j = jVar;
    }

    public static boolean j() {
        return j != null;
    }

    public static void j(String str, String str2, Throwable th) {
        if (j == null) {
            return;
        }
        if (th == null) {
            th = new Throwable();
        }
        j.j(str, str2, th);
    }
}
