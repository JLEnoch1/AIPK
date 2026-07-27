package com.bytedance.sdk.component.ae.cw.j;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.ats.AutoService;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import xyz.adscope.common.v2.dev.info.ResIdentify;

/* JADX INFO: loaded from: classes2.dex */
class cw {
    private static SoftReference<ConcurrentHashMap<String, Map<String, Object>>> j;

    private static SharedPreferences cw(String str) {
        return ((com.bytedance.sdk.component.r.r) AutoService.j(com.bytedance.sdk.component.r.r.class)).j(r(str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    static synchronized <T> void j(String str, String str2, T t) {
        SharedPreferences sharedPreferencesCw = cw(str);
        if (sharedPreferencesCw == null) {
            return;
        }
        if (t.equals(cw(str, str2))) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferencesCw.edit();
        if (t instanceof Boolean) {
            editorEdit.putBoolean(str2, ((Boolean) t).booleanValue());
        }
        if (t instanceof String) {
            editorEdit.putString(str2, (String) t);
        }
        if (t instanceof Integer) {
            editorEdit.putInt(str2, ((Integer) t).intValue());
        }
        if (t instanceof Long) {
            editorEdit.putLong(str2, ((Long) t).longValue());
        }
        if (t instanceof Float) {
            editorEdit.putFloat(str2, ((Float) t).floatValue());
        }
        editorEdit.apply();
        xt(str, str2, t);
    }

    private static String r(String str) {
        return TextUtils.isEmpty(str) ? "sphelper_ttopenadsdk" : str;
    }

    private static void up(String str) {
        Map<String, Object> map;
        SoftReference<ConcurrentHashMap<String, Map<String, Object>>> softReference = j;
        if (softReference == null || softReference.get() == null || (map = j.get().get(r(str))) == null) {
            return;
        }
        map.clear();
    }

    private static void xt(String str, String str2, Object obj) {
        SoftReference<ConcurrentHashMap<String, Map<String, Object>>> softReference = j;
        if (softReference == null || softReference.get() == null) {
            j = new SoftReference<>(new ConcurrentHashMap());
        }
        String strR = r(str);
        ConcurrentHashMap<String, Map<String, Object>> concurrentHashMap = j.get();
        if (concurrentHashMap.get(strR) == null) {
            concurrentHashMap.put(strR, new HashMap());
        }
        concurrentHashMap.get(strR).put(str2, obj);
    }

    private static Object cw(String str, String str2) {
        ConcurrentHashMap<String, Map<String, Object>> concurrentHashMap;
        Map<String, Object> map;
        SoftReference<ConcurrentHashMap<String, Map<String, Object>>> softReference = j;
        if (softReference == null || (concurrentHashMap = softReference.get()) == null || (map = concurrentHashMap.get(r(str))) == null) {
            return null;
        }
        return map.get(str2);
    }

    private static String cw(String str, String str2, String str3) {
        SharedPreferences sharedPreferencesCw = cw(str);
        return sharedPreferencesCw == null ? str3 : sharedPreferencesCw.getString(str2, str3);
    }

    private static Object xt(String str, String str2, String str3) {
        String strR = r(str);
        if (!j(strR, str2)) {
            return null;
        }
        if (str3.equalsIgnoreCase(ResIdentify.RES_TYPE_STRING)) {
            return cw(strR, str2, null);
        }
        if (str3.equalsIgnoreCase("boolean")) {
            return Boolean.valueOf(j(strR, str2, false));
        }
        if (str3.equalsIgnoreCase("int")) {
            return Integer.valueOf(j(strR, str2, 0));
        }
        if (str3.equalsIgnoreCase("long")) {
            return Long.valueOf(j(strR, str2, 0L));
        }
        if (str3.equalsIgnoreCase("float")) {
            return Float.valueOf(j(strR, str2, 0.0f));
        }
        if (str3.equalsIgnoreCase("string_set")) {
            return cw(strR, str2, null);
        }
        return null;
    }

    static String j(String str, String str2, String str3) {
        Object objCw = cw(str, str2);
        if (objCw != null) {
            return String.valueOf(objCw);
        }
        Object objXt = xt(str, str2, str3);
        xt(str, str2, objXt);
        return String.valueOf(objXt);
    }

    static void xt(String str, String str2) {
        Map<String, Object> map;
        try {
            SharedPreferences sharedPreferencesCw = cw(str);
            if (sharedPreferencesCw == null) {
                return;
            }
            SharedPreferences.Editor editorEdit = sharedPreferencesCw.edit();
            editorEdit.remove(str2);
            editorEdit.apply();
            SoftReference<ConcurrentHashMap<String, Map<String, Object>>> softReference = j;
            if (softReference == null || softReference.get() == null) {
                return;
            }
            String strR = r(str);
            if (!TextUtils.isEmpty(strR) && (map = j.get().get(strR)) != null && map.size() != 0) {
                map.remove(str2);
                SoftReference<ConcurrentHashMap<String, Map<String, Object>>> softReference2 = j;
                if (softReference2 == null || softReference2.get() == null) {
                    return;
                }
                j.get().put(strR, map);
            }
        } catch (Throwable unused) {
        }
    }

    private static int j(String str, String str2, int i) {
        SharedPreferences sharedPreferencesCw = cw(str);
        return sharedPreferencesCw == null ? i : sharedPreferencesCw.getInt(str2, i);
    }

    private static float j(String str, String str2, float f) {
        SharedPreferences sharedPreferencesCw = cw(str);
        return sharedPreferencesCw == null ? f : sharedPreferencesCw.getFloat(str2, f);
    }

    private static boolean j(String str, String str2, boolean z) {
        SharedPreferences sharedPreferencesCw = cw(str);
        return sharedPreferencesCw == null ? z : sharedPreferencesCw.getBoolean(str2, z);
    }

    private static long j(String str, String str2, long j2) {
        SharedPreferences sharedPreferencesCw = cw(str);
        return sharedPreferencesCw == null ? j2 : sharedPreferencesCw.getLong(str2, j2);
    }

    static boolean j(String str, String str2) {
        SharedPreferences sharedPreferencesCw = cw(str);
        return sharedPreferencesCw != null && sharedPreferencesCw.contains(str2);
    }

    static void j(String str) {
        SharedPreferences.Editor editorEdit = cw(str).edit();
        editorEdit.clear();
        editorEdit.apply();
        up(str);
    }

    static Map<String, ?> xt(String str) {
        return cw(str).getAll();
    }
}
