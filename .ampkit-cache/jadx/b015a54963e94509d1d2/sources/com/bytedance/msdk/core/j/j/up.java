package com.bytedance.msdk.core.j.j;

import android.text.TextUtils;
import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.l.qv;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.Map;
import java.util.function.Function;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class up {
    private static String j = "dex";

    public static Function<SparseArray<Object>, Object> cw(String str) {
        m mVarJ = j.j(str);
        if (mVarJ != null) {
            return mVarJ.xt();
        }
        return null;
    }

    public static int j(String str, int i) {
        if (j(str) && i > 0) {
            if (i == 1) {
                return 20012;
            }
            if (i == 2) {
                return 20013;
            }
            if (i == 3) {
                return 20014;
            }
            if (i == 4) {
                return 20015;
            }
        }
        return 20016;
    }

    private static Function<SparseArray<Object>, Object> r(String str) {
        m mVarJ = j.j(str);
        if (mVarJ == null) {
            com.bytedance.msdk.j.up.cw.xt(j, "strategy is null");
            return null;
        }
        if (!mVarJ.j()) {
            com.bytedance.msdk.j.up.cw.xt(j, "can not use dex load adn ad");
            return null;
        }
        if (!qv.ae("com.byted.mixed")) {
            com.bytedance.msdk.j.up.cw.xt(j, "dex is not installed");
            return null;
        }
        if (qv.m("com.byted.mixed")) {
            Function<SparseArray<Object>, Object> functionM = mVarJ.m();
            return functionM != null ? functionM : j(mVarJ);
        }
        com.bytedance.msdk.j.up.cw.xt(j, "dex is not loaded");
        return null;
    }

    public static Function<SparseArray<Object>, Object> xt(String str) {
        Function<SparseArray<Object>, Object> functionR = r(str);
        if (functionR == null) {
            return null;
        }
        try {
            return (Function) functionR.apply(com.bytedance.sdk.openadsdk.i.r.j().j(10000).j(Function.class).xt());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Integer j(String str, Function<SparseArray<Object>, Object> function) {
        if (function != null) {
            if (j(str)) {
                Object objApply = function.apply(com.bytedance.sdk.openadsdk.i.r.j().j(8271).j(Integer.class).xt());
                switch (objApply instanceof Integer ? ((Integer) objApply).intValue() : -1) {
                    case 20009:
                        return 2;
                    case 20010:
                        return 3;
                    case 20011:
                        return 4;
                    default:
                        return 1;
                }
            }
            Integer numJ = com.bytedance.sdk.openadsdk.core.wq.j.j.j(function.apply(com.bytedance.sdk.openadsdk.i.r.j().j(8121).j(20068, 1).j(Object.class).xt()));
            if (numJ != null) {
                return numJ;
            }
        }
        return 1;
    }

    public static int cw(com.bytedance.msdk.api.j.xt xtVar) {
        if (xtVar == null) {
            return 4;
        }
        if (com.bytedance.msdk.ae.j.j.j().ae()) {
            return xtVar.qv() == 1 ? 1 : 2;
        }
        if (com.bytedance.msdk.ae.j.j.j().tl() != 1) {
            return 3;
        }
        return xtVar.qv();
    }

    private static Function<SparseArray<Object>, Object> xt(String str, int i) {
        Function<SparseArray<Object>, Object> functionR = r(str);
        if (functionR == null) {
            return null;
        }
        try {
            return (Function) functionR.apply(com.bytedance.sdk.openadsdk.i.r.j().j(i).j(Function.class).xt());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static com.bytedance.msdk.core.j.j.j.j xt(String str, int i, int i2) {
        if (!TextUtils.equals(str, MediationConstant.ADN_GDT)) {
            return null;
        }
        switch (i) {
            case 1:
                return new com.bytedance.msdk.core.j.j.xt.j.j.j();
            case 2:
                return new com.bytedance.msdk.core.j.j.xt.j.up.j();
            case 3:
                return new com.bytedance.msdk.core.j.j.xt.j.ae.j();
            case 4:
            case 6:
            default:
                return null;
            case 5:
                if (i2 == 4) {
                    return new com.bytedance.msdk.core.j.j.xt.j.cw.j();
                }
                if (i2 == 3) {
                    return new com.bytedance.msdk.core.j.j.xt.j.j.j();
                }
                if (i2 == 5) {
                    return new com.bytedance.msdk.core.j.j.xt.j.xt.j();
                }
                return new com.bytedance.msdk.core.j.j.xt.j.cw.j();
            case 7:
                return new com.bytedance.msdk.core.j.j.xt.j.m.j();
            case 8:
                return new com.bytedance.msdk.core.j.j.xt.j.r.j();
            case 9:
                return new com.bytedance.msdk.core.j.j.xt.j.xt.j();
            case 10:
                if (i2 == 1) {
                    return new com.bytedance.msdk.core.j.j.xt.j.up.j();
                }
                if (i2 == 2) {
                    return new com.bytedance.msdk.core.j.j.xt.j.r.j();
                }
                return null;
        }
    }

    public static boolean j(String str) {
        return (str == null || r(str) == null) ? false : true;
    }

    private static Function<SparseArray<Object>, Object> j(m mVar) {
        if (mVar == null) {
            com.bytedance.msdk.j.up.cw.xt(j, "strategy is null");
            return null;
        }
        if (TextUtils.isEmpty(mVar.tl())) {
            com.bytedance.msdk.j.up.cw.xt(j, "adn name is empty");
            return null;
        }
        String strCw = mVar.cw();
        if (TextUtils.isEmpty(strCw)) {
            com.bytedance.msdk.j.up.cw.xt(j, "adn classname is empty");
            return null;
        }
        String strR = mVar.r();
        if (TextUtils.isEmpty(strR)) {
            com.bytedance.msdk.j.up.cw.xt(j, "adn versionListKey is empty");
            return null;
        }
        return j(mVar, strR, strCw);
    }

    public static void xt(com.bytedance.msdk.api.j.xt xtVar) {
        if (xtVar != null) {
            xtVar.ae(3);
        }
    }

    public static int xt() {
        return com.bytedance.msdk.ae.j.j.j().tl();
    }

    private static Function<SparseArray<Object>, Object> j(m mVar, String str, String str2) {
        JSONObject jSONObjectOptJSONObject;
        try {
            JSONObject jSONObjectUp = qv.up("com.byted.mixed");
            if (jSONObjectUp != null) {
                if (!jSONObjectUp.has("adn_version") || (jSONObjectOptJSONObject = jSONObjectUp.optJSONObject("adn_version")) == null || !jSONObjectOptJSONObject.has(str)) {
                    return null;
                }
                JSONArray jSONArray = jSONObjectOptJSONObject.getJSONArray(str);
                String strUp = mVar.up();
                if (TextUtils.isEmpty(strUp) || jSONArray.length() <= 0) {
                    return null;
                }
                boolean z = false;
                int i = 0;
                while (true) {
                    if (i >= jSONArray.length()) {
                        break;
                    }
                    if (TextUtils.equals(jSONArray.getString(i), strUp)) {
                        z = true;
                        break;
                    }
                    i++;
                }
                if (z) {
                    if (!jSONObjectUp.has(str2)) {
                        return null;
                    }
                    String strOptString = jSONObjectUp.optString(str2);
                    if (TextUtils.isEmpty(strOptString)) {
                        return null;
                    }
                    Object objNewInstance = Class.forName(strOptString).newInstance();
                    if (!(objNewInstance instanceof Function)) {
                        return null;
                    }
                    mVar.j((Function<SparseArray<Object>, Object>) objNewInstance);
                    return mVar.m();
                }
                mVar.j(strUp);
                return null;
            }
            com.bytedance.msdk.j.up.cw.xt(j, "adn config json is null");
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void j(Map<String, Object> map) {
        if (map != null) {
            j.j(map);
        }
    }

    public static Function<SparseArray<Object>, Object> j(String str, int i, int i2) {
        try {
            if (!j.xt(str)) {
                return null;
            }
            switch (i) {
                case 1:
                    return xt(str, 20001);
                case 2:
                    return xt(str, 20004);
                case 3:
                    return xt(str, 20007);
                case 4:
                case 6:
                default:
                    return null;
                case 5:
                    if (i2 == 4) {
                        return xt(str, 20005);
                    }
                    if (i2 == 3) {
                        return xt(str, 20001);
                    }
                    if (i2 == 5) {
                        return xt(str, 20002);
                    }
                    return xt(str, 20005);
                case 7:
                    return xt(str, 20006);
                case 8:
                    return xt(str, 20003);
                case 9:
                    return xt(str, 20002);
                case 10:
                    if (i2 == 1) {
                        return xt(str, 20004);
                    }
                    if (i2 == 2) {
                        return xt(str, 20003);
                    }
                    return null;
            }
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String j() {
        return com.bytedance.msdk.ae.j.j.j().ae() ? "load_plugin_gdt_adapter_v2" : "";
    }

    public static void j(com.bytedance.msdk.api.j.xt xtVar) {
        if (xtVar != null) {
            xtVar.ae(1);
        }
    }
}
