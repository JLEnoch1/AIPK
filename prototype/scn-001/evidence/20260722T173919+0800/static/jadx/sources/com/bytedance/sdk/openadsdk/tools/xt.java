package com.bytedance.sdk.openadsdk.tools;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.umeng.analytics.pro.bx;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class xt {
    private static Map<Integer, String> cw = null;
    private static String j = "SettingRitRepertoryImpl";
    private static long r = 0;
    private static boolean xt = false;

    public static String cw() {
        return "CREATE TABLE IF NOT EXISTS setting_rit (_id INTEGER PRIMARY KEY AUTOINCREMENT,rit TEXT UNIQUE,value TEXT,slot TEXT,config TEXT,preview_ads TEXT)";
    }

    public static JSONObject cw(String str) throws JSONException {
        int columnIndex;
        if (!j()) {
            return null;
        }
        Cursor cursorQuery = com.bytedance.sdk.openadsdk.core.multipro.j.j.query(v.getContext(), "setting_rit", null, "rit=?", new String[]{str}, null, null, null);
        if (cursorQuery == null || cursorQuery.getCount() <= 0) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return null;
        }
        try {
            String string = (!cursorQuery.moveToNext() || (columnIndex = cursorQuery.getColumnIndex("preview_ads")) < 0) ? "" : cursorQuery.getString(columnIndex);
            if (!TextUtils.isEmpty(string)) {
                return new JSONObject(com.bytedance.sdk.component.utils.j.cw(string));
            }
        } finally {
            try {
            } finally {
                try {
                    cursorQuery.close();
                } catch (Throwable unused) {
                }
            }
        }
        try {
            cursorQuery.close();
        } catch (Throwable unused2) {
        }
        return null;
    }

    public static void delete(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.multipro.j.j.delete(v.getContext(), "setting_rit", "rit=?", new String[]{str});
    }

    public static boolean j() {
        return xt;
    }

    private static Map<Integer, String> r() {
        HashMap map = new HashMap();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = com.bytedance.sdk.openadsdk.core.multipro.j.j.query(v.getContext(), "setting_global_info", new String[]{bx.d, "value"}, null, null, null, null, null);
            } finally {
                if (0 != 0) {
                    cursorQuery.close();
                }
            }
        } catch (Exception unused) {
            if (0 != 0) {
            }
            return map;
        }
        if (cursorQuery == null) {
            return map;
        }
        while (cursorQuery.moveToNext()) {
            try {
                int i = cursorQuery.getInt(cursorQuery.getColumnIndex(bx.d));
                String string = cursorQuery.getString(cursorQuery.getColumnIndex("value"));
                Integer numValueOf = Integer.valueOf(i);
                if (string == null) {
                    string = "";
                }
                map.put(numValueOf, string);
            } catch (Exception unused2) {
            }
        }
        cursorQuery.close();
        return map;
    }

    public static void xt() {
        xt = true;
    }

    public static String j(int i, String str) {
        if (cw == null || System.currentTimeMillis() - r > 2000) {
            r = System.currentTimeMillis();
            cw = r();
        }
        Map<Integer, String> map = cw;
        if (map != null && !map.containsKey(Integer.valueOf(i))) {
            return str;
        }
        try {
            String strCw = com.bytedance.sdk.component.utils.j.cw(map.get(Integer.valueOf(i)));
            return "null".equals(strCw) ? "" : strCw;
        } catch (Exception unused) {
            return str;
        }
    }

    public static JSONObject xt(String str) throws JSONException {
        int columnIndex;
        if (!j()) {
            return null;
        }
        Cursor cursorQuery = com.bytedance.sdk.openadsdk.core.multipro.j.j.query(v.getContext(), "setting_rit", null, "rit=?", new String[]{str}, null, null, null);
        if (cursorQuery == null || cursorQuery.getCount() <= 0) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return null;
        }
        try {
            String string = (!cursorQuery.moveToNext() || (columnIndex = cursorQuery.getColumnIndex("config")) < 0) ? "" : cursorQuery.getString(columnIndex);
            if (!TextUtils.isEmpty(string)) {
                return new JSONObject(com.bytedance.sdk.component.utils.j.cw(string));
            }
        } finally {
            try {
            } finally {
                try {
                    cursorQuery.close();
                } catch (Throwable unused) {
                }
            }
        }
        try {
            cursorQuery.close();
        } catch (Throwable unused2) {
        }
        return null;
    }

    public static Map<String, String> j(String str) throws JSONException {
        JSONObject jSONObjectXt = xt(str);
        HashMap map = null;
        if (jSONObjectXt == null) {
            return null;
        }
        String strOptString = jSONObjectXt.optString("ext");
        if (TextUtils.isEmpty(strOptString)) {
            return null;
        }
        try {
            HashMap map2 = new HashMap();
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(strOptString).optJSONObject("headers");
                if (jSONObjectOptJSONObject == null) {
                    return null;
                }
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map2.put(next, jSONObjectOptJSONObject.optString(next));
                }
                return map2;
            } catch (Exception unused) {
                map = map2;
                return map;
            }
        } catch (Exception unused2) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean r(java.lang.String r10) {
        /*
            android.content.Context r0 = com.bytedance.sdk.openadsdk.core.v.getContext()
            java.lang.String r1 = "setting_rit"
            r2 = 0
            java.lang.String r3 = "rit=?"
            r8 = 1
            java.lang.String[] r4 = new java.lang.String[r8]
            r9 = 0
            r4[r9] = r10
            r5 = 0
            r6 = 0
            r7 = 0
            android.database.Cursor r10 = com.bytedance.sdk.openadsdk.core.multipro.j.j.query(r0, r1, r2, r3, r4, r5, r6, r7)
            if (r10 == 0) goto L24
            int r0 = r10.getCount()     // Catch: java.lang.Throwable -> L1f
            if (r0 <= 0) goto L24
            goto L25
        L1f:
            r0 = move-exception
            r10.close()
            throw r0
        L24:
            r8 = 0
        L25:
            if (r10 == 0) goto L2a
            r10.close()
        L2a:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.tools.xt.r(java.lang.String):boolean");
    }

    public static void cw(int i, String str) {
        if (j()) {
            if (TextUtils.isEmpty(str)) {
                str = "null";
            }
            Cursor cursorQuery = com.bytedance.sdk.openadsdk.core.multipro.j.j.query(v.getContext(), "setting_global_info", null, "_id=?", new String[]{String.valueOf(i)}, null, null, null);
            boolean z = cursorQuery != null && cursorQuery.getCount() > 0;
            if (cursorQuery != null) {
                try {
                    cursorQuery.close();
                } catch (Exception unused) {
                }
            }
            String strXt = com.bytedance.sdk.component.utils.j.xt(str);
            ContentValues contentValues = new ContentValues();
            contentValues.put(bx.d, Integer.valueOf(i));
            contentValues.put("value", strXt);
            if (z) {
                com.bytedance.sdk.openadsdk.core.multipro.j.j.update(v.getContext(), "setting_global_info", contentValues, "_id=?", new String[]{String.valueOf(i)});
            } else {
                com.bytedance.sdk.openadsdk.core.multipro.j.j.insert(v.getContext(), "setting_global_info", contentValues);
            }
        }
    }

    public static void xt(JSONObject jSONObject, String str) throws JSONException {
        JSONObject jSONObjectCw;
        if ((jSONObject == null && TextUtils.isEmpty(str)) || (jSONObjectCw = cw(str)) == null) {
            return;
        }
        if (jSONObjectCw.has("image_mode")) {
            jSONObject.put("image_mode", jSONObjectCw.optString("image_mode"));
        }
        if (jSONObjectCw.has("preview_extra")) {
            jSONObject.put("preview_extra", jSONObjectCw.optString("preview_extra"));
        }
        if (jSONObjectCw.has("preview_ads")) {
            jSONObject.put("preview_ads", jSONObjectCw.optJSONObject("preview_ads"));
        }
    }

    public static void j(JSONObject jSONObject, String str) throws JSONException {
        JSONObject jSONObjectXt = xt(str);
        if (jSONObjectXt == null) {
            return;
        }
        String strOptString = jSONObjectXt.optString("aid");
        String strOptString2 = jSONObjectXt.optString("cid");
        String strOptString3 = jSONObjectXt.optString("ext");
        if (!TextUtils.isEmpty(strOptString)) {
            jSONObject.put(MediationConstant.EXTRA_ADID, strOptString);
        }
        if (!TextUtils.isEmpty(strOptString2)) {
            jSONObject.put("creative_id", strOptString2);
        }
        if (TextUtils.isEmpty(strOptString3)) {
            return;
        }
        jSONObject.put("ext", strOptString3);
    }

    public static void xt(int i, String str) {
        if (j()) {
            if (TextUtils.isEmpty(str)) {
                str = "null";
            }
            try {
                com.bytedance.sdk.openadsdk.core.multipro.j.j.j(v.getContext(), "INSERT OR REPLACE INTO setting_base_info (_id, value) VALUES (" + i + ", '" + com.bytedance.sdk.component.utils.j.xt(str) + "')");
            } catch (Exception e) {
                vl.j(e);
            }
        }
    }

    public static void j(String str, JSONObject jSONObject) {
        if (!j() || TextUtils.isEmpty(str) || jSONObject == null) {
            return;
        }
        Cursor cursorQuery = com.bytedance.sdk.openadsdk.core.multipro.j.j.query(v.getContext(), "setting_rit", null, "rit=?", new String[]{str}, null, null, null);
        boolean z = cursorQuery != null && cursorQuery.getCount() > 0;
        if (cursorQuery != null) {
            try {
                cursorQuery.close();
            } catch (Throwable unused) {
            }
        }
        JSONObject jSONObjectJ = com.bytedance.sdk.component.utils.j.j(jSONObject);
        ContentValues contentValues = new ContentValues();
        contentValues.put("rit", str);
        contentValues.put("value", jSONObjectJ.toString());
        if (z) {
            com.bytedance.sdk.openadsdk.core.multipro.j.j.update(v.getContext(), "setting_rit", contentValues, "rit=?", new String[]{str});
        } else {
            com.bytedance.sdk.openadsdk.core.multipro.j.j.insert(v.getContext(), "setting_rit", contentValues);
        }
    }

    public static void j(com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar) {
        if (j()) {
            String strR = xtVar.r();
            if (r(strR)) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("img_width", xtVar.m());
                    jSONObject.put("img_height", xtVar.ae());
                    jSONObject.put("express_width", xtVar.tl());
                    jSONObject.put("express_height", xtVar.g());
                    jSONObject.put("ad_count", xtVar.vl());
                } catch (JSONException e) {
                    vl.j(e);
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("rit", strR);
                contentValues.put("slot", com.bytedance.sdk.component.utils.j.xt(jSONObject.toString()));
                com.bytedance.sdk.openadsdk.core.multipro.j.j.update(v.getContext(), "setting_rit", contentValues, "rit=?", new String[]{strR});
            }
        }
    }
}
