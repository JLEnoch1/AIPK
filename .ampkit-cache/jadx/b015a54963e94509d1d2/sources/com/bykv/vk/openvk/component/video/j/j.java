package com.bykv.vk.openvk.component.video.j;

import android.content.Context;
import android.os.Build;
import com.bykv.vk.openvk.component.video.api.j.xt;
import com.bykv.vk.openvk.component.video.api.m.cw;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    public static int cw = 10;
    public static int j = 10;
    public static int r = 10;
    private static xt up = null;
    public static int xt = 10;

    public static int cw() {
        return xt;
    }

    public static void j(Context context) {
        com.bykv.vk.openvk.component.video.api.m.j.j(context);
        if (Build.VERSION.SDK_INT < 23) {
            com.bykv.vk.openvk.component.video.j.xt.m.j.j();
        }
    }

    public static int r() {
        return cw;
    }

    public static int up() {
        return r;
    }

    public static int xt() {
        return j;
    }

    public static void j(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            j = jSONObject.optInt("splash", 10);
            xt = jSONObject.optInt("reward", 10);
            cw = jSONObject.optInt("brand", 10);
            int iOptInt = jSONObject.optInt("other", 10);
            r = iOptInt;
            if (j < 0) {
                j = 10;
            }
            if (xt < 0) {
                xt = 10;
            }
            if (cw < 0) {
                cw = 10;
            }
            if (iOptInt < 0) {
                r = 10;
            }
            cw.j("MediaConfig", "splash=", Integer.valueOf(j), ",reward=", Integer.valueOf(xt), ",brand=", Integer.valueOf(cw), ",other=", Integer.valueOf(r));
        } catch (Throwable th) {
            cw.cw("MediaConfig", th.getMessage());
        }
    }

    public static void j(xt xtVar) {
        up = xtVar;
    }

    public static void j() {
        xt xtVar = up;
        if (xtVar != null) {
            xtVar.up();
        }
    }
}
