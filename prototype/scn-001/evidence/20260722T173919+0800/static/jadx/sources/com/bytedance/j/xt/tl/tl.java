package com.bytedance.j.xt.tl;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.NonNull;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class tl {
    @SuppressLint({"SdCardPath"})
    private static String cw(@NonNull Context context) {
        String path;
        try {
            if (com.bytedance.sdk.openadsdk.api.plugin.xt.j(context) != null) {
                path = com.bytedance.sdk.openadsdk.api.plugin.xt.j(context).getPath();
            } else {
                File fileJ = com.bytedance.sdk.openadsdk.api.plugin.xt.j(context, "/data/data/" + context.getPackageName() + "/files/", 0);
                path = fileJ != null ? fileJ.getPath() : null;
            }
            return path != null ? path : "/sdcard/";
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.vl.j(e);
            return "/sdcard/";
        }
    }

    public static File j(@NonNull Context context) {
        return new File(cw(context), "CrashLogJava");
    }

    public static File xt(@NonNull Context context) {
        return new File(cw(context), "crash_history");
    }

    public static String j() {
        return String.format("java_%s.npth", String.valueOf(System.nanoTime()));
    }

    public static String xt() {
        return String.format("anr_%s.npth", String.valueOf(System.nanoTime()));
    }
}
