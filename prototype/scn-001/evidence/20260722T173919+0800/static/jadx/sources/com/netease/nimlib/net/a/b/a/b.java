package com.netease.nimlib.net.a.b.a;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class b {
    static void a(Context context) {
        a(context, "nos_preload_time", System.currentTimeMillis());
    }

    static boolean b(Context context) {
        long jA = a(context, "netease_pomelo_nos_last_save_time_new");
        if (jA <= 0) {
            return false;
        }
        boolean z = System.currentTimeMillis() - jA <= 86400000;
        if (!z) {
            d(context);
        }
        return z;
    }

    static String c(Context context) {
        return b(context, "netease_pomelo_nos_lbs");
    }

    public static void d(Context context) {
        a(context, "netease_pomelo_nos_lbs", (String) null);
    }

    private static SharedPreferences e(Context context) {
        return context.getSharedPreferences("xx_NOS_LBS", 0);
    }

    static void a(Context context, JSONObject jSONObject) {
        try {
            String string = jSONObject.getString("lbs");
            com.netease.nimlib.log.c.b.a.c("NOS_LBS", "get nos lbs ip: " + string);
            JSONArray jSONArray = jSONObject.getJSONArray("upload");
            String strB = b(jSONArray);
            com.netease.nimlib.log.c.b.a.c("NOS_LBS", "get nos upload server ip string: " + strB);
            String strB2 = b(a(jSONArray));
            if (!TextUtils.isEmpty(string)) {
                a(context, "netease_pomelo_nos_lbs", string);
            }
            if (!TextUtils.isEmpty(strB)) {
                a(context, "netease_pomelo_nos_server", strB);
                com.netease.nimlib.log.c.b.a.d("NOS_LBS", "save http upload server ip: " + strB);
            }
            if (!TextUtils.isEmpty(strB2)) {
                String strA = a(strB2);
                a(context, "netease_pomelo_nos_https_server", strA);
                com.netease.nimlib.log.c.b.a.c("NOS_LBS", "save https upload server ip: " + strA);
            } else {
                a(context, "netease_pomelo_nos_https_server", (String) null);
            }
            a(context, "netease_pomelo_nos_last_save_time_new", System.currentTimeMillis());
            com.netease.nimlib.log.c.b.a.c("NOS_LBS", "save nos lbs response data");
        } catch (JSONException e) {
            com.netease.nimlib.log.c.b.a.d("NOS_LBS", "get json array exception", e);
        }
    }

    private static String b(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return null;
        }
        String str = "";
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                str = str + jSONArray.getString(i);
                if (i != jSONArray.length() - 1) {
                    str = str + ";";
                }
            } catch (JSONException e) {
                com.netease.nimlib.log.c.b.a.d("NOS_LBS", "get json string exception", e);
            }
        }
        return str;
    }

    private static String b(Context context, String str) {
        try {
            String string = e(context).getString(str, null);
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            return new String(Base64.decode(string, 2));
        } catch (Exception e) {
            com.netease.nimlib.log.c.b.a.d("NOS_LBS", "error base 64", e);
            return null;
        }
    }

    static JSONArray a(JSONArray jSONArray) {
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

    static String[] a(Context context, boolean z) {
        String strB;
        String[] strArrSplit = new String[0];
        if (z && (strB = b(context, "netease_pomelo_nos_https_server")) != null && !strB.isEmpty()) {
            strArrSplit = strB.split(";");
        }
        String[] strArrSplit2 = new String[0];
        String strB2 = b(context, "netease_pomelo_nos_server");
        if (strB2 != null && !strB2.isEmpty()) {
            strArrSplit2 = strB2.split(";");
        }
        String[] strArr = new String[strArrSplit.length + strArrSplit2.length];
        System.arraycopy(strArrSplit, 0, strArr, 0, strArrSplit.length);
        System.arraycopy(strArrSplit2, 0, strArr, strArrSplit.length, strArrSplit2.length);
        return strArr;
    }

    private static String a(String str) {
        if (str == null) {
            return null;
        }
        return str.replaceAll("http://", "https://");
    }

    private static void a(Context context, String str, long j) {
        SharedPreferences.Editor editorEdit = e(context).edit();
        editorEdit.putLong(str, j);
        editorEdit.apply();
    }

    private static long a(Context context, String str) {
        return e(context).getLong(str, 0L);
    }

    private static void a(Context context, String str, String str2) {
        try {
            SharedPreferences.Editor editorEdit = e(context).edit();
            if (str2 == null) {
                str2 = "";
            }
            editorEdit.putString(str, Base64.encodeToString(str2.getBytes(), 2));
            editorEdit.apply();
        } catch (Exception e) {
            com.netease.nimlib.log.c.b.a.d("NOS_LBS", "error base 64", e);
        }
    }
}
