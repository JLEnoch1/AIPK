package com.bytedance.sdk.openadsdk.core.ws;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.rn.h;
import com.bytedance.sdk.openadsdk.core.v;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class r {
    private static void cw(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.bytedance.sdk.component.r.j.xt xtVarJ = h.j("fsswiper_freq");
        try {
            String strXt = xtVarJ.xt(str, "");
            JSONObject jSONObject = TextUtils.isEmpty(strXt) ? new JSONObject() : new JSONObject(strXt);
            String strJ = j();
            int iOptInt = jSONObject.optInt(strJ, 0);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(strJ, iOptInt + 1);
            xtVarJ.j(str, jSONObject2.toString());
        } catch (Exception unused) {
        }
    }

    public static boolean j(String str) {
        int iWi;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            String strXt = h.j("fsswiper_freq").xt(str, "");
            if (TextUtils.isEmpty(strXt) || (iWi = v.xt().wi()) <= 0) {
                return false;
            }
            if (new JSONObject(strXt).optInt(j(), 0) >= iWi) {
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static void xt(String str) {
        cw(str);
    }

    @SuppressLint({"SimpleDateFormat"})
    private static String j() {
        try {
            return new SimpleDateFormat("yyyyMMdd").format(new Date(System.currentTimeMillis()));
        } catch (Exception unused) {
            return null;
        }
    }
}
