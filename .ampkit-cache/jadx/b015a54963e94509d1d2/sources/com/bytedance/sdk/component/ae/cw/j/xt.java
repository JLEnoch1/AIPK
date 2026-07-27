package com.bytedance.sdk.component.ae.cw.j;

import android.annotation.TargetApi;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import xyz.adscope.common.v2.dev.info.ResIdentify;

/* JADX INFO: loaded from: classes2.dex */
public class xt {
    private static String cw() {
        return up.xt + "/t_sp/";
    }

    public static Context getContext() {
        return com.bytedance.sdk.component.ae.cw.getContext();
    }

    public static boolean j() {
        return com.bytedance.sdk.component.ae.cw.getContext() != null;
    }

    private static ContentResolver xt() {
        try {
            if (j()) {
                return com.bytedance.sdk.component.ae.cw.getContext().getContentResolver();
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static String cw(String str) {
        return TextUtils.isEmpty(str) ? "" : "?sp_file_name=".concat(String.valueOf(str));
    }

    public static synchronized void j(String str, String str2, Boolean bool) {
        if (j()) {
            try {
                ContentResolver contentResolverXt = xt();
                if (contentResolverXt != null) {
                    Uri uri = Uri.parse(cw("boolean", str2, str));
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("value", bool);
                    contentResolverXt.update(uri, contentValues, null, null);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static String xt(String str, String str2, String str3) {
        String type;
        if (!j()) {
            return str3;
        }
        try {
            ContentResolver contentResolverXt = xt();
            if (contentResolverXt != null && (type = contentResolverXt.getType(Uri.parse(cw(ResIdentify.RES_TYPE_STRING, str2, str)))) != null && !type.equals("null")) {
                if (!TextUtils.isEmpty(type)) {
                    return type;
                }
            }
        } catch (Throwable unused) {
        }
        return str3;
    }

    private static String cw(String str, String str2, String str3) {
        return cw() + str + HXBridgeUtil.SPLIT_MARK + str2 + cw(str3);
    }

    @TargetApi(11)
    public static Set<String> xt(String str, String str2, Set<String> set) {
        String type;
        if (!j()) {
            return set;
        }
        try {
            ContentResolver contentResolverXt = xt();
            if (contentResolverXt == null || (type = contentResolverXt.getType(Uri.parse(cw("string_set", str2, str)))) == null || type.equals("null") || TextUtils.isEmpty(type) || !type.matches("\\[.*\\]")) {
                return set;
            }
            String strSubstring = type.substring(1, type.length() - 1);
            String[] strArrSplit = strSubstring.split(", ");
            HashSet hashSet = new HashSet();
            if (!TextUtils.isEmpty(strSubstring)) {
                for (String str3 : strArrSplit) {
                    hashSet.add(str3.replace("__COMMA__", ", "));
                }
            }
            return hashSet;
        } catch (Throwable unused) {
        }
        return set;
    }

    public static synchronized void j(String str, String str2, String str3) {
        if (j()) {
            try {
                ContentResolver contentResolverXt = xt();
                if (contentResolverXt != null) {
                    Uri uri = Uri.parse(cw(ResIdentify.RES_TYPE_STRING, str2, str));
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("value", str3);
                    contentResolverXt.update(uri, contentValues, null, null);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static synchronized void j(String str, String str2, Integer num) {
        if (j()) {
            try {
                ContentResolver contentResolverXt = xt();
                if (contentResolverXt != null) {
                    Uri uri = Uri.parse(cw("int", str2, str));
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("value", num);
                    contentResolverXt.update(uri, contentValues, null, null);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static void xt(String str, String str2) {
        if (j()) {
            try {
                ContentResolver contentResolverXt = xt();
                if (contentResolverXt != null) {
                    contentResolverXt.delete(Uri.parse(cw("long", str2, str)), null, null);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static Map<String, ?> xt(String str) {
        Cursor cursorQuery;
        Object string;
        if (!j()) {
            return null;
        }
        try {
            ContentResolver contentResolverXt = xt();
            if (contentResolverXt != null) {
                cursorQuery = contentResolverXt.query(Uri.parse(cw() + "get_all" + cw(str)), null, null, null, null);
                try {
                    HashMap map = new HashMap();
                    if (cursorQuery != null && cursorQuery.moveToFirst()) {
                        int columnIndex = cursorQuery.getColumnIndex("cursor_name");
                        int columnIndex2 = cursorQuery.getColumnIndex("cursor_type");
                        int columnIndex3 = cursorQuery.getColumnIndex("cursor_value");
                        do {
                            String string2 = cursorQuery.getString(columnIndex);
                            String string3 = cursorQuery.getString(columnIndex2);
                            if (string3.equalsIgnoreCase(ResIdentify.RES_TYPE_STRING)) {
                                String string4 = cursorQuery.getString(columnIndex3);
                                boolean zContains = string4.contains("__COMMA__");
                                string = string4;
                                if (zContains) {
                                    boolean zMatches = string4.matches("\\[.*\\]");
                                    string = string4;
                                    if (zMatches) {
                                        String strSubstring = string4.substring(1, string4.length() - 1);
                                        String[] strArrSplit = strSubstring.split(", ");
                                        HashSet hashSet = new HashSet();
                                        if (!TextUtils.isEmpty(strSubstring)) {
                                            for (String str2 : strArrSplit) {
                                                hashSet.add(str2.replace("__COMMA__", ", "));
                                            }
                                        }
                                        string = hashSet;
                                    }
                                }
                            } else if (string3.equalsIgnoreCase("boolean")) {
                                string = cursorQuery.getString(columnIndex3);
                            } else if (string3.equalsIgnoreCase("int")) {
                                string = Integer.valueOf(cursorQuery.getInt(columnIndex3));
                            } else if (string3.equalsIgnoreCase("long")) {
                                string = Long.valueOf(cursorQuery.getLong(columnIndex3));
                            } else if (string3.equalsIgnoreCase("float")) {
                                string = Float.valueOf(cursorQuery.getFloat(columnIndex3));
                            } else {
                                string = string3.equalsIgnoreCase("string_set") ? cursorQuery.getString(columnIndex3) : null;
                            }
                            map.put(string2, string);
                        } while (cursorQuery.moveToNext());
                    }
                    if (cursorQuery != null && !cursorQuery.isClosed()) {
                        cursorQuery.close();
                    }
                    return map;
                } catch (Throwable unused) {
                    if (cursorQuery != null && !cursorQuery.isClosed()) {
                        cursorQuery.close();
                    }
                    return null;
                }
            }
        } catch (Throwable unused2) {
            cursorQuery = null;
        }
        return null;
    }

    public static synchronized void j(String str, String str2, Long l) {
        if (j()) {
            try {
                ContentResolver contentResolverXt = xt();
                if (contentResolverXt != null) {
                    Uri uri = Uri.parse(cw("long", str2, str));
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("value", l);
                    contentResolverXt.update(uri, contentValues, null, null);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static synchronized void j(String str, String str2, Float f) {
        if (j()) {
            try {
                ContentResolver contentResolverXt = xt();
                if (contentResolverXt != null) {
                    Uri uri = Uri.parse(cw("float", str2, str));
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("value", f);
                    contentResolverXt.update(uri, contentValues, null, null);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static synchronized void j(String str, String str2, Set<String> set) {
        if (j()) {
            try {
                ContentResolver contentResolverXt = xt();
                if (contentResolverXt != null) {
                    Uri uri = Uri.parse(cw("string_set", str2, str));
                    ContentValues contentValues = new ContentValues();
                    HashSet hashSet = new HashSet();
                    Iterator<String> it = set.iterator();
                    while (it.hasNext()) {
                        hashSet.add(it.next().replace(Constants.ACCEPT_TIME_SEPARATOR_SP, "__COMMA__"));
                    }
                    contentValues.put("value", hashSet.toString());
                    contentResolverXt.update(uri, contentValues, null, null);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static int j(String str, String str2, int i) {
        String type;
        if (!j()) {
            return i;
        }
        try {
            ContentResolver contentResolverXt = xt();
            if (contentResolverXt != null && (type = contentResolverXt.getType(Uri.parse(cw("int", str2, str)))) != null && !type.equals("null") && !TextUtils.isEmpty(type)) {
                return Integer.parseInt(type);
            }
        } catch (Throwable unused) {
        }
        return i;
    }

    public static float j(String str, String str2, float f) {
        String type;
        if (!j()) {
            return f;
        }
        try {
            ContentResolver contentResolverXt = xt();
            if (contentResolverXt != null && (type = contentResolverXt.getType(Uri.parse(cw("float", str2, str)))) != null && !type.equals("null") && !TextUtils.isEmpty(type)) {
                return Float.parseFloat(type);
            }
        } catch (Throwable unused) {
        }
        return f;
    }

    public static boolean j(String str, String str2, boolean z) {
        String type;
        if (!j()) {
            return z;
        }
        try {
            ContentResolver contentResolverXt = xt();
            if (contentResolverXt != null && (type = contentResolverXt.getType(Uri.parse(cw("boolean", str2, str)))) != null && !type.equals("null") && !TextUtils.isEmpty(type)) {
                return Boolean.parseBoolean(type);
            }
        } catch (Throwable unused) {
        }
        return z;
    }

    public static long j(String str, String str2, long j) {
        String type;
        if (!j()) {
            return j;
        }
        try {
            ContentResolver contentResolverXt = xt();
            if (contentResolverXt != null && (type = contentResolverXt.getType(Uri.parse(cw("long", str2, str)))) != null && !type.equals("null") && !TextUtils.isEmpty(type)) {
                return Long.parseLong(type);
            }
        } catch (Throwable unused) {
        }
        return j;
    }

    public static boolean j(String str, String str2) {
        String type;
        if (!j()) {
            return false;
        }
        try {
            ContentResolver contentResolverXt = xt();
            if (contentResolverXt != null && (type = contentResolverXt.getType(Uri.parse(cw("contain", str2, str)))) != null && !type.equals("null") && !TextUtils.isEmpty(type)) {
                return Boolean.parseBoolean(type);
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static void j(String str) {
        if (j()) {
            try {
                ContentResolver contentResolverXt = xt();
                if (contentResolverXt != null) {
                    contentResolverXt.delete(Uri.parse(cw() + "clean" + cw(str)), null, null);
                }
            } catch (Throwable unused) {
            }
        }
    }
}
