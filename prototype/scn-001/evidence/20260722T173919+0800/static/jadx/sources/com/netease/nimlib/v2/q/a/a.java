package com.netease.nimlib.v2.q.a;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f17527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SharedPreferences f17528b;

    public a(String str) {
        this.f17527a = str;
    }

    private SharedPreferences d(Context context) {
        SharedPreferences sharedPreferences = this.f17528b;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("NOS_LBS_" + this.f17527a, 0);
        this.f17528b = sharedPreferences2;
        return sharedPreferences2;
    }

    public boolean a(Context context) {
        long jA = a(context, "nos_last_save_time_tag");
        if (jA <= 0) {
            return false;
        }
        boolean z = System.currentTimeMillis() - jA <= 86400000;
        if (!z) {
            c(context);
        }
        return z;
    }

    public String b(Context context) {
        return b(context, "nos_lbs_key");
    }

    public void c(Context context) {
        a(context, "nos_lbs_key", (String) null);
    }

    private String b(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                sb.append(jSONArray.getString(i));
                if (i != jSONArray.length() - 1) {
                    sb.append(";");
                }
            } catch (JSONException e) {
                com.netease.nimlib.log.c.b.a.d("V2NosLbsStorage", "get json string exception", e);
            }
        }
        return sb.toString();
    }

    public void a(Context context, JSONObject jSONObject) {
        try {
            String string = jSONObject.getString("lbs");
            com.netease.nimlib.log.c.b.a.c("V2NosLbsStorage", "get nos lbs ip: " + string);
            JSONArray jSONArray = jSONObject.getJSONArray("upload");
            String strB = b(jSONArray);
            com.netease.nimlib.log.c.b.a.c("V2NosLbsStorage", "get nos upload server ip string: " + strB);
            String strB2 = b(a(jSONArray));
            if (!TextUtils.isEmpty(string)) {
                a(context, "nos_lbs_key", string);
            }
            if (!TextUtils.isEmpty(strB)) {
                a(context, "nos_server_key", strB);
                com.netease.nimlib.log.c.b.a.d("V2NosLbsStorage", "save http upload server ip: " + strB);
            }
            if (!TextUtils.isEmpty(strB2)) {
                String strA = a(strB2);
                a(context, "nos_https_server_key", strA);
                com.netease.nimlib.log.c.b.a.c("V2NosLbsStorage", "save https upload server ip: " + strA);
            } else {
                a(context, "nos_https_server_key", (String) null);
            }
            a(context, "nos_last_save_time_tag", System.currentTimeMillis());
            com.netease.nimlib.log.c.b.a.c("V2NosLbsStorage", "save nos lbs response data");
        } catch (JSONException e) {
            com.netease.nimlib.log.c.b.a.d("V2NosLbsStorage", "get json array exception", e);
        }
    }

    private String b(Context context, String str) {
        try {
            String string = d(context).getString(str, null);
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            return new String(Base64.decode(string, 2));
        } catch (Exception e) {
            com.netease.nimlib.log.c.b.a.d("V2NosLbsStorage", "error base 64", e);
            return null;
        }
    }

    public JSONArray a(JSONArray jSONArray) {
        int length;
        JSONArray jSONArray2 = new JSONArray();
        if (jSONArray != null && (length = jSONArray.length()) > 0) {
            jSONArray2 = new JSONArray();
            for (int i = 0; i < length; i++) {
                try {
                    String string = jSONArray.getString(i);
                    if (!com.netease.nimlib.net.a.c.b.a(string)) {
                        jSONArray2.put(string);
                    }
                } catch (JSONException unused) {
                }
            }
        }
        return jSONArray2;
    }

    public String[] a(Context context, boolean z) {
        String strB;
        String[] strArrSplit = new String[0];
        if (z && (strB = b(context, "nos_https_server_key")) != null && !strB.isEmpty()) {
            strArrSplit = strB.split(";");
        }
        String[] strArrSplit2 = new String[0];
        String strB2 = b(context, "nos_server_key");
        if (strB2 != null && !strB2.isEmpty()) {
            strArrSplit2 = strB2.split(";");
        }
        String[] strArr = new String[strArrSplit.length + strArrSplit2.length];
        System.arraycopy(strArrSplit, 0, strArr, 0, strArrSplit.length);
        System.arraycopy(strArrSplit2, 0, strArr, strArrSplit.length, strArrSplit2.length);
        return strArr;
    }

    private String a(String str) {
        if (str == null) {
            return null;
        }
        return str.replace("http://", "https://");
    }

    private void a(Context context, String str, long j) {
        SharedPreferences.Editor editorEdit = d(context).edit();
        editorEdit.putLong(str, j);
        editorEdit.apply();
    }

    private long a(Context context, String str) {
        return d(context).getLong(str, 0L);
    }

    private void a(Context context, String str, String str2) {
        try {
            SharedPreferences.Editor editorEdit = d(context).edit();
            if (str2 == null) {
                str2 = "";
            }
            editorEdit.putString(str, Base64.encodeToString(str2.getBytes(), 2));
            editorEdit.apply();
        } catch (Exception e) {
            com.netease.nimlib.log.c.b.a.d("V2NosLbsStorage", "error base 64", e);
        }
    }
}
