package com.bytedance.sdk.openadsdk.l;

import android.text.TextUtils;
import android.util.SparseArray;
import com.bytedance.pangle.Zeus;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.h;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class qv {
    private static Map<String, Field> j = new HashMap();

    public static boolean ae(String str) {
        Object objApply;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Function<SparseArray<Object>, Object> functionM = com.bytedance.sdk.openadsdk.core.oq.i().m(4);
            if (functionM != null && (objApply = functionM.apply(com.bytedance.sdk.openadsdk.i.r.j().j(105).j(Boolean.class).j(0, str).xt())) != null) {
                return ((Boolean) objApply).booleanValue();
            }
        } catch (Throwable th) {
            vl.xt("ZeusUtil", th);
        }
        return false;
    }

    public static int cw(String str) {
        if (TextUtils.equals("com.byted.pangle", str)) {
            return 7012;
        }
        return j(str, 103);
    }

    public static void j(String str) {
        try {
            if (h.xt < 5500) {
                tl(str);
                return;
            }
            Function<SparseArray<Object>, Object> functionM = com.bytedance.sdk.openadsdk.core.oq.i().m(4);
            if (functionM != null) {
                functionM.apply(com.bytedance.sdk.openadsdk.i.r.j().j(100).j(Void.class).j(0, str).xt());
            }
        } catch (Throwable th) {
            vl.j(th);
        }
    }

    public static boolean m(String str) {
        Object objApply;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Function<SparseArray<Object>, Object> functionM = com.bytedance.sdk.openadsdk.core.oq.i().m(4);
            if (functionM != null && (objApply = functionM.apply(com.bytedance.sdk.openadsdk.i.r.j().j(104).j(Boolean.class).j(0, str).xt())) != null) {
                return ((Boolean) objApply).booleanValue();
            }
        } catch (Throwable th) {
            vl.xt("ZeusUtil", th);
        }
        return false;
    }

    public static int r(String str) {
        return TextUtils.equals("com.byted.pangle", str) ? h.xt : j(str, 102);
    }

    private static void tl(String str) {
        try {
            int i = Zeus.f8085a;
            Zeus.class.getDeclaredMethod("unInstallPlugin", String.class).invoke(null, str);
        } catch (Throwable unused) {
        }
    }

    public static JSONObject up(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            Function<SparseArray<Object>, Object> functionM = com.bytedance.sdk.openadsdk.core.oq.i().m(4);
            if (functionM != null) {
                Object objApply = functionM.apply(com.bytedance.sdk.openadsdk.i.r.j().j(13).j(JSONObject.class).j(0, str).xt());
                if (objApply instanceof JSONObject) {
                    return (JSONObject) objApply;
                }
            }
        } catch (Throwable th) {
            vl.xt("ZeusUtil", th);
        }
        return null;
    }

    public static int xt(String str) {
        return TextUtils.equals("com.byted.pangle", str) ? h.xt : j(str, 101);
    }

    private static int j(String str, int i) {
        Object objApply;
        try {
            Function<SparseArray<Object>, Object> functionM = com.bytedance.sdk.openadsdk.core.oq.i().m(4);
            if (functionM != null && (objApply = functionM.apply(com.bytedance.sdk.openadsdk.i.r.j().j(i).j(Integer.class).j(0, str).xt())) != null) {
                return ((Integer) objApply).intValue();
            }
        } catch (Throwable th) {
            vl.xt("ZeusUtil", th);
        }
        return 0;
    }
}
