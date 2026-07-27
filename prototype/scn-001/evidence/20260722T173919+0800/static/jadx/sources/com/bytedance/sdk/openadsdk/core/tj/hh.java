package com.bytedance.sdk.openadsdk.core.tj;

import android.text.TextUtils;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class hh {
    private rr ae;
    private int cw;
    private int j;
    private aq m;
    private int r;
    private JSONObject tl;
    private int up;
    private int xt;

    public hh(JSONObject jSONObject, String str, nd ndVar) {
        this.j = 2;
        this.xt = 0;
        this.cw = 1;
        this.r = 0;
        this.up = 100;
        if (jSONObject == null) {
            return;
        }
        this.j = jSONObject.optInt("render_control", ndVar != null ? ndVar.m : 1);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("render");
        if (jSONObjectOptJSONObject != null) {
            this.xt = jSONObjectOptJSONObject.optInt("render_sequence", 0);
            this.cw = jSONObjectOptJSONObject.optInt("backup_render_control", 1);
            this.r = jSONObjectOptJSONObject.optInt("render_thread", 0);
            this.up = jSONObjectOptJSONObject.optInt("reserve_time", 100);
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("tpl_info");
        if (jSONObjectOptJSONObject2 != null) {
            aq aqVar = new aq();
            aqVar.xt(jSONObjectOptJSONObject2.optString("id"));
            aqVar.cw(jSONObjectOptJSONObject2.optString(FileAttachment.KEY_MD5));
            aqVar.r(jSONObjectOptJSONObject2.optString("url"));
            aqVar.up(jSONObjectOptJSONObject2.optString("data"));
            aqVar.m(jSONObjectOptJSONObject2.optString("diff_data"));
            aqVar.ae(jSONObjectOptJSONObject2.optString("dynamic_creative"));
            aqVar.j(jSONObjectOptJSONObject2.optString("version"));
            aqVar.tl(jSONObjectOptJSONObject2.optString("material_type"));
            aqVar.g(jSONObjectOptJSONObject2.optString("ugen_url"));
            aqVar.oq(jSONObjectOptJSONObject2.optString("ugen_md5"));
            aqVar.vl(jSONObjectOptJSONObject2.optString("express_gesture_priority"));
            aqVar.qv(jSONObjectOptJSONObject2.optString("engine_version"));
            this.m = aqVar;
            com.bytedance.sdk.component.adexpress.j.cw.r rVarJ = j(str);
            if (rVarJ != null) {
                com.bytedance.sdk.component.adexpress.j.xt.xt.j(rVarJ);
            }
            if (!TextUtils.isEmpty(aqVar.g())) {
                com.bytedance.sdk.openadsdk.core.ugeno.oq.j(aqVar);
            }
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("tpl_info_v3");
        if (jSONObjectOptJSONObject3 != null) {
            rr rrVarJ = rr.j(jSONObjectOptJSONObject3);
            this.ae = rrVarJ;
            com.bytedance.sdk.openadsdk.core.nativeexpress.j.xt.j().j(rrVarJ, str, "ad");
        }
        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("dynamic_creative");
        if (jSONObjectOptJSONObject4 != null) {
            this.tl = jSONObjectOptJSONObject4;
        }
    }

    public static rr ae(n nVar) {
        hh hhVarOq = oq(nVar);
        if (hhVarOq == null) {
            return null;
        }
        return hhVarOq.ae;
    }

    public static int cw(n nVar) {
        hh hhVarOq = oq(nVar);
        if (hhVarOq == null) {
            return 1;
        }
        return hhVarOq.cw;
    }

    public static com.bytedance.sdk.component.adexpress.j.cw.r g(n nVar) {
        hh hhVarOq = oq(nVar);
        if (hhVarOq == null) {
            return null;
        }
        return hhVarOq.j(String.valueOf(com.bytedance.sdk.openadsdk.core.rn.uf.g(nVar)));
    }

    public static void j(n nVar, int i) {
        hh hhVarOq = oq(nVar);
        if (hhVarOq == null) {
            return;
        }
        hhVarOq.j = i;
    }

    public static aq m(n nVar) {
        hh hhVarOq = oq(nVar);
        if (hhVarOq == null) {
            return null;
        }
        return hhVarOq.m;
    }

    private static hh oq(n nVar) {
        if (nVar == null) {
            return null;
        }
        return nVar.q();
    }

    public static int r(n nVar) {
        hh hhVarOq = oq(nVar);
        if (hhVarOq == null) {
            return 0;
        }
        return hhVarOq.r;
    }

    public static boolean tl(n nVar) {
        hh hhVarOq = oq(nVar);
        if (hhVarOq == null) {
            return false;
        }
        aq aqVar = hhVarOq.m;
        if (aqVar != null) {
            return !TextUtils.isEmpty(aqVar.qv());
        }
        int i = hhVarOq.xt;
        return i == 9 || i == 10;
    }

    public static int up(n nVar) {
        hh hhVarOq = oq(nVar);
        if (hhVarOq == null) {
            return 100;
        }
        return hhVarOq.up;
    }

    public static int xt(n nVar) {
        hh hhVarOq = oq(nVar);
        if (hhVarOq == null) {
            return 0;
        }
        return hhVarOq.xt;
    }

    public void j(JSONObject jSONObject) {
        try {
            jSONObject.put("render_control", this.j);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("render_sequence", this.xt);
            jSONObject2.put("backup_render_control", this.cw);
            jSONObject2.put("render_thread", this.r);
            jSONObject2.put("reserve_time", this.up);
            jSONObject.put("render", jSONObject2);
            if (this.m != null) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("id", this.m.xt());
                jSONObject3.put(FileAttachment.KEY_MD5, this.m.cw());
                jSONObject3.put("url", this.m.r());
                jSONObject3.put("data", this.m.up());
                jSONObject3.put("diff_data", this.m.m());
                jSONObject3.put("version", this.m.j());
                jSONObject3.put("dynamic_creative", this.m.ae());
                jSONObject3.put("material_type", this.m.tl());
                jSONObject3.put("ugen_url", this.m.g());
                jSONObject3.put("ugen_md5", this.m.oq());
                jSONObject3.put("engine_version", this.m.qv());
                jSONObject3.put("express_gesture_priority", this.m.vl());
                jSONObject.put("tpl_info", jSONObject3);
            }
            jSONObject.put("dynamic_creative", this.tl);
            rr rrVar = this.ae;
            if (rrVar != null) {
                jSONObject.put("tpl_info_v3", rrVar.g());
            }
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
    }

    private com.bytedance.sdk.component.adexpress.j.cw.r j(String str) {
        aq aqVar = this.m;
        if (aqVar == null) {
            return null;
        }
        String strXt = aqVar.xt();
        String strR = this.m.r();
        String strCw = this.m.cw();
        String strUp = this.m.up();
        return com.bytedance.sdk.component.adexpress.j.cw.r.j().j(strXt).xt(strCw).cw(strR).r(strUp).up(this.m.j()).m(String.valueOf(str));
    }

    public static int j(n nVar) {
        hh hhVarOq = oq(nVar);
        if (hhVarOq == null) {
            return 2;
        }
        return hhVarOq.j;
    }
}
