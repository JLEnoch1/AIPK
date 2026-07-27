package com.bytedance.embedapplog;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import java.io.UnsupportedEncodingException;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class la extends l {
    private final Context up;

    la(Context context) {
        super(false, false);
        this.up = context;
    }

    public static String xt(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return new String(Base64.decode(str.getBytes("UTF-8"), 0));
        } catch (UnsupportedEncodingException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
            return str;
        }
    }

    @Override // com.bytedance.embedapplog.l
    protected boolean j(JSONObject jSONObject) throws Throwable {
        SharedPreferences sharedPreferencesXt = com.bytedance.sdk.openadsdk.api.plugin.xt.xt(this.up, "snssdk_openudid", 0);
        String strXt = xt(sharedPreferencesXt.getString("custom_a", null));
        if (TextUtils.isEmpty(strXt)) {
            strXt = sharedPreferencesXt.getString("clientudid", null);
        }
        if (!wq.j(strXt)) {
            try {
                strXt = UUID.randomUUID().toString();
                strXt = j("clientudid.dat", strXt);
            } catch (Exception unused) {
            }
            String strJ = j(strXt);
            SharedPreferences.Editor editorEdit = sharedPreferencesXt.edit();
            editorEdit.putString("custom_a", strJ);
            editorEdit.apply();
        }
        jSONObject.put("clientudid", strXt);
        return true;
    }

    public static String j(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            return Base64.encodeToString(str.getBytes("UTF-8"), 0);
        } catch (UnsupportedEncodingException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
            return str;
        }
    }
}
