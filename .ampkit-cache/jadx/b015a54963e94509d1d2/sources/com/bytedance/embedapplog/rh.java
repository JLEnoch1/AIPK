package com.bytedance.embedapplog;

import android.content.Context;
import android.content.SharedPreferences;
import android.provider.Settings;
import android.text.TextUtils;
import java.math.BigInteger;
import java.security.SecureRandom;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class rh extends l {
    private final rn m;
    private final Context up;

    rh(Context context, rn rnVar) {
        super(false, false);
        this.up = context;
        this.m = rnVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x002b -> B:14:0x002c). Please report as a decompilation issue!!! */
    @Override // com.bytedance.embedapplog.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected boolean j(JSONObject jSONObject) throws Throwable {
        String strOl;
        rn rnVar;
        try {
            rnVar = this.m;
        } catch (Exception e) {
            uc.cw("", e);
        }
        if (rnVar == null) {
            strOl = null;
        } else if (rnVar.rh()) {
            strOl = Settings.Secure.getString(this.up.getContentResolver(), "android_id");
        } else {
            strOl = this.m.ol();
            if (TextUtils.isEmpty(strOl)) {
            }
        }
        if (!wq.j(strOl) || "9774d56d682e549c".equals(strOl)) {
            SharedPreferences sharedPreferencesXt = com.bytedance.sdk.openadsdk.api.plugin.xt.xt(this.up, "snssdk_openudid", 0);
            String strXt = la.xt(sharedPreferencesXt.getString("custom_b", null));
            String string = TextUtils.isEmpty(strXt) ? sharedPreferencesXt.getString("openudid", null) : strXt;
            if (!wq.j(string)) {
                string = new BigInteger(64, new SecureRandom()).toString(16);
                if (string.charAt(0) == '-') {
                    string = string.substring(1);
                }
                int length = 13 - string.length();
                if (length > 0) {
                    StringBuilder sb = new StringBuilder();
                    while (length > 0) {
                        sb.append('F');
                        length--;
                    }
                    sb.append(string);
                    string = sb.toString();
                }
                try {
                    string = j("openudid.dat", string);
                } catch (Exception unused) {
                }
                String strJ = la.j(string);
                SharedPreferences.Editor editorEdit = sharedPreferencesXt.edit();
                editorEdit.putString("custom_b", strJ);
                editorEdit.apply();
            }
            strOl = string;
        }
        jSONObject.put("openudid", strOl);
        return true;
    }
}
