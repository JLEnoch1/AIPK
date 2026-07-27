package com.bykv.vk.openvk.component.video.api;

import android.content.Context;
import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.ILivePlayer;
import com.bytedance.sdk.component.xt.j.vl;
import java.io.File;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class cw {
    private static String cw = null;
    public static boolean j = false;
    private static int m = 1;
    private static boolean r = false;
    private static vl up;
    private static Context xt;

    public static vl cw() {
        if (up == null) {
            vl.j jVar = new vl.j("v_config");
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            up = jVar.j(ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT, timeUnit).xt(ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT, timeUnit).cw(ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT, timeUnit).j();
        }
        return up;
    }

    public static Context getContext() {
        return xt;
    }

    public static String j() {
        if (TextUtils.isEmpty(cw)) {
            try {
                File file = new File(com.bytedance.sdk.openadsdk.api.plugin.xt.j(getContext()), "ttad_dir");
                if (!file.exists()) {
                    file.mkdirs();
                }
                cw = file.getAbsolutePath();
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.vl.j(th);
            }
        }
        return cw;
    }

    public static boolean r() {
        return j;
    }

    public static int up() {
        return m;
    }

    public static boolean xt() {
        return r;
    }

    public static void j(Context context, String str) {
        xt = context;
        cw = str;
    }

    public static void j(boolean z) {
        r = z;
    }

    public static void j(vl vlVar) {
        up = vlVar;
    }
}
