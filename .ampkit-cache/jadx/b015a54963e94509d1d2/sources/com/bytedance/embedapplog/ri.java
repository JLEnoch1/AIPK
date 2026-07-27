package com.bytedance.embedapplog;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Looper;
import android.text.TextUtils;
import com.huawei.hms.framework.common.ContainerUtils;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class ri {
    private static String j = ":push";

    public static String cw() {
        ae aeVarH;
        tl tlVarVl = j.vl();
        return (tlVarVl == null || (aeVarH = tlVarVl.h()) == null) ? "" : aeVarH.xt();
    }

    public static boolean j(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static boolean r() {
        ae aeVarH;
        tl tlVarVl = j.vl();
        if (tlVarVl == null || (aeVarH = tlVarVl.h()) == null) {
            return false;
        }
        return aeVarH.r();
    }

    public static boolean xt() {
        ae aeVarH;
        tl tlVarVl = j.vl();
        if (tlVarVl == null || (aeVarH = tlVarVl.h()) == null) {
            return false;
        }
        return aeVarH.cw();
    }

    public static boolean j(JSONObject jSONObject, JSONObject jSONObject2) {
        return (jSONObject == null || jSONObject2 == null) ? j((Object) jSONObject, (Object) jSONObject2) : jSONObject.toString().equals(jSONObject2.toString());
    }

    public static String j(Context context) {
        ae aeVarH;
        tl tlVarVl = j.vl();
        return (tlVarVl == null || (aeVarH = tlVarVl.h()) == null) ? "" : aeVarH.j(context);
    }

    public static Looper xt(rn rnVar) {
        tl tlVarHh;
        ae aeVarH;
        if (rnVar == null || (tlVarHh = rnVar.hh()) == null || (aeVarH = tlVarHh.h()) == null) {
            return null;
        }
        return aeVarH.m();
    }

    public static boolean j() {
        tl tlVarVl = j.vl();
        if (tlVarVl != null) {
            return tlVarVl.s();
        }
        return true;
    }

    public static boolean xt(Context context) {
        String strJ = j(context);
        return strJ != null && strJ.endsWith(j);
    }

    public static JSONObject j(JSONObject jSONObject) {
        ae aeVarH;
        tl tlVarVl = j.vl();
        return (tlVarVl == null || (aeVarH = tlVarVl.h()) == null) ? jSONObject : aeVarH.j(jSONObject);
    }

    public static JSONObject xt(JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject.put(next, jSONObject2.opt(next));
            }
        } catch (JSONException e) {
            uc.xt(e);
        }
        return jSONObject;
    }

    public static Looper j(rn rnVar) {
        tl tlVarHh;
        ae aeVarH;
        if (rnVar == null || (tlVarHh = rnVar.hh()) == null || (aeVarH = tlVarHh.h()) == null) {
            return null;
        }
        return aeVarH.up();
    }

    public static JSONObject xt(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        JSONObject jSONObject2 = new JSONObject();
        xt(jSONObject2, jSONObject);
        try {
            String strJ = wo.j(jSONObject2.optJSONObject("oaid"));
            if (TextUtils.isEmpty(strJ)) {
                return jSONObject2;
            }
            jSONObject2.put("oaid", strJ);
            return jSONObject2;
        } catch (Exception e) {
            uc.xt(e);
            return jSONObject2;
        }
    }

    public static String j(String str, HashMap<String, String> map, String str2) {
        StringBuilder sb = new StringBuilder(str);
        for (String str3 : map.keySet()) {
            String strJ = j(str3, str2);
            String str4 = map.get(str3);
            String strJ2 = str4 != null ? j(str4, str2) : "";
            if (sb.length() > 0) {
                sb.append("&");
            }
            sb.append(strJ);
            sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
            sb.append(strJ2);
        }
        return sb.toString();
    }

    private static String j(String str, String str2) {
        if (str2 == null) {
            str2 = "ISO-8859-1";
        }
        try {
            return URLEncoder.encode(str, str2);
        } catch (UnsupportedEncodingException unused) {
            return "";
        }
    }

    public static void j(Cursor cursor) {
        if (cursor != null) {
            try {
                cursor.close();
            } catch (Throwable th) {
                uc.j(th);
            }
        }
    }

    public static void j(SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase != null) {
            try {
                sQLiteDatabase.endTransaction();
            } catch (Throwable th) {
                uc.xt(th);
            }
        }
    }

    public static String j(String str) {
        ae aeVarH;
        tl tlVarVl = j.vl();
        return (tlVarVl == null || (aeVarH = tlVarVl.h()) == null) ? "" : aeVarH.j(str);
    }
}
