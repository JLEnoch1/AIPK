package com.bytedance.msdk.tl;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes2.dex */
public class mi {
    private static final HashSet j = new HashSet(Arrays.asList("dalvik.system.VMStack.getThreadStackTrace", "java.lang.Thread.getStackTrace"));

    public static double cw() {
        return com.bytedance.msdk.core.xt.xt().wq();
    }

    public static String j() {
        StackTraceElement[] stackTrace;
        try {
            stackTrace = Thread.currentThread().getStackTrace();
        } catch (Throwable unused) {
            stackTrace = null;
        }
        if (stackTrace == null || stackTrace.length == 0) {
            return null;
        }
        try {
            JSONArray jSONArray = new JSONArray();
            for (StackTraceElement stackTraceElement : stackTrace) {
                if (stackTraceElement != null) {
                    if (!j.contains(stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName())) {
                        String className = stackTraceElement.getClassName();
                        if (className != null && className.startsWith("android.app")) {
                            break;
                        }
                        jSONArray.put(stackTraceElement.toString());
                    } else {
                        continue;
                    }
                }
            }
            return jSONArray.toString();
        } catch (OutOfMemoryError e) {
            com.bytedance.sdk.component.utils.vl.j(e);
            return "";
        }
    }

    private static boolean r() {
        Map<String, List<String>> mapRn = com.bytedance.msdk.core.xt.xt().rn();
        if (mapRn == null || mapRn.size() == 0) {
            return false;
        }
        return j(com.bytedance.msdk.core.xt.xt().wq());
    }

    public static String xt() {
        StackTraceElement[] stackTrace;
        Map<String, List<String>> mapRn;
        try {
            stackTrace = Thread.currentThread().getStackTrace();
        } catch (Throwable unused) {
            stackTrace = null;
        }
        if (stackTrace != null && stackTrace.length != 0 && (mapRn = com.bytedance.msdk.core.xt.xt().rn()) != null && !mapRn.isEmpty()) {
            for (String str : mapRn.keySet()) {
                if (j(mapRn.get(str), stackTrace)) {
                    return str;
                }
            }
        }
        return null;
    }

    public static String j(Map<String, String> map) {
        if (map == null || map.size() == 0) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        for (String str : map.keySet()) {
            if (j(map.get(str))) {
                jSONArray.put(str);
            }
        }
        if (jSONArray.length() == 0) {
            return null;
        }
        try {
            return jSONArray.toString();
        } catch (OutOfMemoryError e) {
            com.bytedance.sdk.component.utils.vl.j(e);
            return "";
        }
    }

    private static boolean j(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Class.forName(str);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private static boolean j(List<String> list, StackTraceElement[] stackTraceElementArr) {
        if (list != null) {
            for (int i = 0; i < list.size(); i++) {
                for (StackTraceElement stackTraceElement : stackTraceElementArr) {
                    if (list.get(i) != null) {
                        try {
                            if (stackTraceElement.toString().contains(list.get(i))) {
                                return true;
                            }
                        } catch (OutOfMemoryError e) {
                            com.bytedance.sdk.component.utils.vl.j(e);
                        }
                    }
                }
            }
        }
        return false;
    }

    public static boolean j(com.bytedance.msdk.xt.cw cwVar) {
        if (cwVar == null || !cwVar.dj()) {
            return false;
        }
        return r();
    }

    public static boolean j(com.bytedance.msdk.core.oq.oq oqVar) {
        if (oqVar == null || !oqVar.c()) {
            return false;
        }
        return r();
    }

    public static boolean j(double d) {
        return d > 0.0d && Math.random() <= d;
    }
}
