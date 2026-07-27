package com.bytedance.sdk.openadsdk.core.tj;

import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class tj {
    private int ae;
    private int av;
    private int az;
    private int cw;
    private int g;
    private int i;
    private int j;
    private int jy;
    private String kt;
    private int m;
    private int mi;
    private int oq;
    private int qv;
    private int r;
    private String tj;
    private int tl;
    private int up;
    private int vl;
    private int w;
    private int ws;
    private int xt;

    public tj(JSONObject jSONObject) {
        this.j = 0;
        this.xt = 1;
        this.cw = 1;
        this.r = 1;
        this.up = 1;
        this.m = 1;
        this.ae = 0;
        this.tl = 0;
        this.g = 0;
        this.oq = 300;
        this.qv = -1;
        this.vl = 1;
        this.jy = 1;
        this.ws = 31457280;
        this.az = 0;
        this.av = 0;
        this.i = 0;
        this.w = 0;
        this.mi = 0;
        if (jSONObject == null) {
            return;
        }
        this.m = jSONObject.optInt("auto_open", 1);
        this.ae = jSONObject.optInt("download_mode", 0);
        this.tl = jSONObject.optInt("auto_control", 0);
        this.g = jSONObject.optInt("auto_control_choose", 0);
        this.oq = jSONObject.optInt("auto_control_time", 300);
        this.qv = jSONObject.optInt("download_type", -1);
        this.vl = jSONObject.optInt("if_suspend_download", 1);
        this.j = jSONObject.optInt("if_send_click", 0);
        this.xt = jSONObject.optInt("dl_popup", 1);
        this.cw = jSONObject.optInt("market_popup", 1);
        this.r = jSONObject.optInt("if_pop_lp", 1);
        this.up = jSONObject.optInt("pop_up_style_id", 1);
        this.jy = jSONObject.optInt("dl_network", 1);
        this.ws = jSONObject.optInt("dl_size", 31457280);
        this.az = jSONObject.optInt("if_toast_market", 0);
        this.av = jSONObject.optInt("enable_download_opt", 0);
        if (com.bytedance.sdk.openadsdk.core.multipro.xt.cw()) {
            this.i = 0;
        } else {
            this.i = jSONObject.optInt("dl_suspend_popup", 0);
        }
        this.w = jSONObject.optInt("is_use_obm_convert", 0);
        this.mi = jSONObject.optInt("enable_notification", 0);
        this.kt = jSONObject.optString("ugen_url");
        String strOptString = jSONObject.optString("ugen_md5");
        this.tj = strOptString;
        com.bytedance.sdk.openadsdk.core.ugeno.oq.j(this.kt, strOptString);
    }

    public static boolean ae(n nVar) {
        tj tjVarF = f(nVar);
        return tjVarF != null && tjVarF.tl == 1;
    }

    public static int av(n nVar) {
        tj tjVarF = f(nVar);
        if (tjVarF == null) {
            return 31457280;
        }
        return tjVarF.ws * 1048576;
    }

    public static int az(n nVar) {
        tj tjVarF = f(nVar);
        if (tjVarF == null) {
            return 1;
        }
        return tjVarF.jy;
    }

    public static String cw(n nVar) {
        tj tjVarF = f(nVar);
        if (tjVarF == null) {
            return "close_obm";
        }
        int iR = tjVarF.r();
        String strVm = nVar.vm();
        if (iR == 1 && strVm != null) {
            return "open";
        }
        return "close_" + iR + HXBridgeUtil.UNDERLINE_STR + strVm;
    }

    private static tj f(n nVar) {
        if (nVar == null) {
            return null;
        }
        return nVar.fx();
    }

    public static int g(n nVar) {
        tj tjVarF = f(nVar);
        if (tjVarF == null) {
            return 300;
        }
        return tjVarF.oq;
    }

    public static boolean i(n nVar) {
        tj tjVarF = f(nVar);
        return tjVarF != null && tjVarF.az == 1;
    }

    public static boolean j(n nVar) {
        tj tjVarF = f(nVar);
        return tjVarF != null && tjVarF.av == 1;
    }

    public static int jy(n nVar) {
        tj tjVarF = f(nVar);
        if (tjVarF == null) {
            return 1;
        }
        return tjVarF.cw;
    }

    public static String kt(n nVar) {
        tj tjVarF = f(nVar);
        return tjVarF == null ? "" : tjVarF.kt;
    }

    public static int m(n nVar) {
        tj tjVarF = f(nVar);
        if (tjVarF == null) {
            return -1;
        }
        return tjVarF.qv;
    }

    public static int mi(n nVar) {
        tj tjVarF = f(nVar);
        if (tjVarF == null) {
            return 0;
        }
        return tjVarF.i;
    }

    public static boolean oq(n nVar) {
        tj tjVarF = f(nVar);
        return tjVarF != null && tjVarF.vl == 1;
    }

    public static int qv(n nVar) {
        tj tjVarF = f(nVar);
        if (tjVarF == null) {
            return 0;
        }
        return tjVarF.j;
    }

    public static int r(n nVar) {
        tj tjVarF = f(nVar);
        if (tjVarF == null) {
            return 1;
        }
        return tjVarF.m;
    }

    public static String tj(n nVar) {
        tj tjVarF = f(nVar);
        return tjVarF == null ? "" : tjVarF.tj;
    }

    public static boolean tl(n nVar) {
        tj tjVarF = f(nVar);
        return tjVarF != null && tjVarF.g == 1;
    }

    public static int up(n nVar) {
        tj tjVarF = f(nVar);
        if (tjVarF == null) {
            return 0;
        }
        return tjVarF.ae;
    }

    public static int vl(n nVar) {
        tj tjVarF = f(nVar);
        if (tjVarF == null) {
            return 1;
        }
        return tjVarF.xt;
    }

    public static int w(n nVar) {
        tj tjVarF = f(nVar);
        if (tjVarF == null) {
            return 1;
        }
        return tjVarF.up;
    }

    public static int ws(n nVar) {
        tj tjVarF = f(nVar);
        if (tjVarF == null) {
            return 1;
        }
        return tjVarF.r;
    }

    public static int xt(n nVar) {
        tj tjVarF = f(nVar);
        if (tjVarF == null) {
            return 0;
        }
        return tjVarF.r();
    }

    public int j() {
        return this.xt;
    }

    public int r() {
        return this.w;
    }

    public int up() {
        return this.i;
    }

    public int xt() {
        return this.ae;
    }

    public void j(JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("auto_open", this.m);
            jSONObject2.put("download_mode", this.ae);
            jSONObject2.put("download_type", this.qv);
            jSONObject2.put("auto_control", this.tl);
            jSONObject2.put("auto_control_choose", this.g);
            jSONObject2.put("auto_control_time", this.oq);
            jSONObject2.put("if_suspend_download", this.vl);
            jSONObject2.put("if_send_click", this.j);
            jSONObject2.put("dl_popup", this.xt);
            jSONObject2.put("market_popup", this.cw);
            jSONObject2.put("if_pop_lp", this.r);
            jSONObject2.put("pop_up_style_id", this.up);
            jSONObject2.put("dl_network", this.jy);
            jSONObject2.put("dl_size", this.ws);
            jSONObject2.put("if_toast_market", this.az);
            jSONObject2.put("enable_download_opt", this.av);
            jSONObject2.put("dl_suspend_popup", this.i);
            jSONObject2.put("is_use_obm_convert", this.w);
            jSONObject2.put("ugen_url", this.kt);
            jSONObject2.put("ugen_md5", this.tj);
            jSONObject2.put("enable_notification", this.mi);
            jSONObject.put("download_conf", jSONObject2);
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
    }

    public boolean cw() {
        return this.vl == 1;
    }
}
