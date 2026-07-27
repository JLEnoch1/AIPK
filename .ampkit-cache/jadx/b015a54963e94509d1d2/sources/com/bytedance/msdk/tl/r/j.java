package com.bytedance.msdk.tl.r;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    private static boolean j;

    public static void j(boolean z) {
        j = z;
    }

    public static boolean j() {
        if (com.bytedance.msdk.core.j.qv().ch()) {
            return j;
        }
        return false;
    }
}
