package com.bytedance.embedapplog;

import android.os.Build;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class hh extends l {
    hh() {
        super(true, false);
    }

    private boolean xt() {
        String str = Build.DISPLAY;
        return (!TextUtils.isEmpty(str) && str.contains("Flyme")) || "flyme".equals(Build.USER);
    }

    @Override // com.bytedance.embedapplog.l
    protected boolean j(JSONObject jSONObject) throws JSONException {
        StringBuilder sb = new StringBuilder(16);
        if (j()) {
            sb.append("MIUI-");
        } else if (xt()) {
            sb.append("FLYME-");
        } else {
            String strJ = g.j();
            if (g.j(strJ)) {
                sb.append("EMUI-");
            }
            if (!TextUtils.isEmpty(strJ)) {
                sb.append(strJ);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            }
        }
        sb.append(Build.VERSION.INCREMENTAL);
        jSONObject.put("rom", sb.toString());
        return true;
    }

    private boolean j() {
        try {
            return Class.forName("miui.os.Build").getName().length() > 0;
        } catch (Exception unused) {
            return false;
        }
    }
}
