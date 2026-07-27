package com.bytedance.sdk.component.adexpress.dynamic.r;

import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.bytedance.sdk.component.adexpress.dynamic.r.up;
import com.bytedance.sdk.component.adexpress.xt.jy;
import com.bytedance.sdk.component.utils.vl;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.qq.e.ads.nativ.NativeUnifiedADAppInfoImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class m {
    private static HashMap<String, String> ae;
    private com.bytedance.sdk.component.adexpress.dynamic.cw.cw cw;
    private JSONObject j;
    private com.bytedance.sdk.component.adexpress.dynamic.cw.r m;
    private j r;
    private cw up;
    private JSONObject xt;

    static class j {
        boolean cw;
        float j;
        float xt;

        public static j j(JSONObject jSONObject) {
            j jVar = new j();
            if (jSONObject != null) {
                jVar.j = (float) jSONObject.optDouble(MediaFormat.KEY_WIDTH);
                jVar.xt = (float) jSONObject.optDouble(MediaFormat.KEY_HEIGHT);
                jVar.cw = jSONObject.optBoolean("isLandscape");
            }
            return jVar;
        }
    }

    static {
        HashMap<String, String> map = new HashMap<>();
        ae = map;
        map.put(MediaFormat.KEY_SUBTITLE, "description");
        ae.put("source", "source|app.app_name");
        ae.put("screenshot", "dynamic_creative.screenshot");
    }

    public m(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4) {
        this.j = jSONObject;
        this.xt = jSONObject2;
        this.cw = new com.bytedance.sdk.component.adexpress.dynamic.cw.cw(jSONObject2);
        this.r = j.j(jSONObject3);
        this.m = com.bytedance.sdk.component.adexpress.dynamic.cw.r.j(jSONObject4);
    }

    private void xt(com.bytedance.sdk.component.adexpress.dynamic.cw.tl tlVar) {
        com.bytedance.sdk.component.adexpress.dynamic.cw.cw cwVar;
        Object objJ;
        Object objJ2;
        Object objJ3;
        Object objJ4;
        if (tlVar == null || (cwVar = this.cw) == null || (objJ = cwVar.j("image.0.url")) == null) {
            return;
        }
        String strValueOf = String.valueOf(objJ);
        if (TextUtils.isEmpty(strValueOf) || (objJ2 = this.cw.j("title")) == null) {
            return;
        }
        String strValueOf2 = String.valueOf(objJ2);
        if (TextUtils.isEmpty(strValueOf2) || (objJ3 = this.cw.j("description")) == null) {
            return;
        }
        String strValueOf3 = String.valueOf(objJ3);
        if (TextUtils.isEmpty(strValueOf3) || (objJ4 = this.cw.j(RemoteMessageConst.Notification.ICON)) == null) {
            return;
        }
        String strValueOf4 = String.valueOf(objJ4);
        if (TextUtils.isEmpty(strValueOf4)) {
            return;
        }
        Object objJ5 = this.cw.j("app.app_name");
        Object objJ6 = this.cw.j("source");
        if (objJ5 == null && objJ6 == null) {
            return;
        }
        if (objJ5 == null) {
            objJ5 = objJ6;
        }
        String strValueOf5 = String.valueOf(objJ5);
        if (TextUtils.isEmpty(strValueOf5)) {
            return;
        }
        tlVar.j("imageUrl", strValueOf);
        tlVar.j("title", strValueOf2);
        tlVar.j("description", strValueOf3);
        tlVar.j(RemoteMessageConst.Notification.ICON, strValueOf4);
        tlVar.j(NativeUnifiedADAppInfoImpl.Keys.APP_NAME, strValueOf5);
        tlVar.j(true);
    }

    public com.bytedance.sdk.component.adexpress.dynamic.cw.tl j(double d, int i, double d2, String str, jy jyVar) {
        JSONObject jSONObject;
        this.cw.j();
        try {
            jSONObject = new JSONObject(this.m.xt);
        } catch (JSONException e) {
            vl.j(e);
            jSONObject = null;
        }
        com.bytedance.sdk.component.adexpress.dynamic.cw.tl tlVarJ = j(r.j(this.j, jSONObject), (com.bytedance.sdk.component.adexpress.dynamic.cw.tl) null);
        j(tlVarJ);
        up upVar = new up(d, i, d2, str, jyVar);
        up.j jVar = new up.j();
        j jVar2 = this.r;
        jVar.j = jVar2.j;
        jVar.xt = jVar2.xt;
        jVar.cw = 0.0f;
        upVar.j(jVar);
        upVar.j(tlVarJ, 0.0f, 0.0f);
        upVar.j();
        com.bytedance.sdk.component.adexpress.dynamic.cw.xt xtVar = upVar.j;
        if (xtVar.r == 65536.0f) {
            return null;
        }
        return xtVar.m;
    }

    private void j(com.bytedance.sdk.component.adexpress.dynamic.cw.tl tlVar) {
        int iJ;
        if (tlVar == null) {
            return;
        }
        if (com.bytedance.sdk.component.adexpress.j.j.j.j().cw() != null) {
            iJ = com.bytedance.sdk.component.adexpress.j.j.j.j().cw().az();
        } else {
            iJ = com.bytedance.sdk.component.adexpress.r.tl.j(com.bytedance.sdk.component.adexpress.r.getContext());
        }
        int iXt = com.bytedance.sdk.component.adexpress.r.tl.xt(com.bytedance.sdk.component.adexpress.r.getContext(), iJ);
        j jVar = this.r;
        float fMin = jVar.cw ? jVar.j : Math.min(jVar.j, iXt);
        if (this.r.xt == 0.0f) {
            tlVar.up(fMin);
            tlVar.oq().up().oq("auto");
            tlVar.m(0.0f);
        } else {
            tlVar.up(fMin);
            int iXt2 = com.bytedance.sdk.component.adexpress.r.tl.xt(com.bytedance.sdk.component.adexpress.r.getContext(), com.bytedance.sdk.component.adexpress.r.tl.cw(com.bytedance.sdk.component.adexpress.r.getContext()));
            j jVar2 = this.r;
            tlVar.m(jVar2.cw ? jVar2.xt : Math.min(jVar2.xt, iXt2));
            tlVar.oq().up().oq("fixed");
        }
    }

    public com.bytedance.sdk.component.adexpress.dynamic.cw.tl j(JSONObject jSONObject, com.bytedance.sdk.component.adexpress.dynamic.cw.tl tlVar) {
        int length;
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString("type");
        if (TextUtils.equals(strOptString, "custom-component-vessel")) {
            int iOptInt = jSONObject.optInt("componentId");
            if (this.m != null) {
                cw cwVar = new cw();
                this.up = cwVar;
                JSONObject jSONObjectJ = cwVar.j(this.m.j, iOptInt, jSONObject);
                if (jSONObjectJ != null) {
                    jSONObject = jSONObjectJ;
                }
            }
        }
        com.bytedance.sdk.component.adexpress.dynamic.cw.tl tlVarJ = j(jSONObject);
        tlVarJ.j(tlVar);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("children");
        if (jSONArrayOptJSONArray == null) {
            tlVarJ.j((List<com.bytedance.sdk.component.adexpress.dynamic.cw.tl>) null);
            return tlVarJ;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            JSONArray jSONArrayOptJSONArray2 = jSONArrayOptJSONArray.optJSONArray(i);
            if (jSONArrayOptJSONArray2 != null) {
                ArrayList arrayList3 = new ArrayList();
                if (TextUtils.equals(strOptString, "tag-group")) {
                    length = tlVarJ.oq().up().st();
                } else {
                    length = jSONArrayOptJSONArray2.length();
                }
                for (int i2 = 0; i2 < length; i2++) {
                    com.bytedance.sdk.component.adexpress.dynamic.cw.tl tlVarJ2 = j(jSONArrayOptJSONArray2.optJSONObject(i2), tlVarJ);
                    if (com.bytedance.sdk.component.adexpress.r.j() && "skip-with-time".equals(tlVarJ.oq().getType()) && !"transparent".equals(tlVarJ.v()) && !TextUtils.isEmpty(tlVarJ.v())) {
                        tlVarJ2.cw(tlVarJ.v());
                    }
                    arrayList.add(tlVarJ2);
                    arrayList3.add(tlVarJ2);
                }
                arrayList2.add(arrayList3);
            }
        }
        if (arrayList.size() > 0) {
            tlVarJ.j(arrayList);
        }
        if (arrayList2.size() > 0) {
            tlVarJ.xt(arrayList2);
        }
        return tlVarJ;
    }

    public com.bytedance.sdk.component.adexpress.dynamic.cw.tl j(JSONObject jSONObject) {
        String strJ;
        JSONObject jSONObject2;
        String strOptString = jSONObject.optString("type");
        String strOptString2 = jSONObject.optString("id");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("values");
        g.j(strOptString, jSONObjectOptJSONObject);
        JSONObject jSONObjectJ = g.j(strOptString, g.j(jSONObject.optJSONArray("sceneValues")), jSONObjectOptJSONObject);
        com.bytedance.sdk.component.adexpress.dynamic.cw.tl tlVar = new com.bytedance.sdk.component.adexpress.dynamic.cw.tl();
        if (TextUtils.isEmpty(strOptString2)) {
            tlVar.xt(String.valueOf(tlVar.hashCode()));
        } else {
            tlVar.xt(strOptString2);
        }
        if (jSONObjectOptJSONObject != null) {
            xt(tlVar);
            tlVar.cw((float) jSONObjectOptJSONObject.optDouble("x"));
            tlVar.r((float) jSONObjectOptJSONObject.optDouble("y"));
            tlVar.up((float) jSONObjectOptJSONObject.optDouble(MediaFormat.KEY_WIDTH));
            tlVar.m((float) jSONObjectOptJSONObject.optDouble(MediaFormat.KEY_HEIGHT));
            tlVar.ae(jSONObjectOptJSONObject.optInt("remainWidth"));
            com.bytedance.sdk.component.adexpress.dynamic.cw.up upVar = new com.bytedance.sdk.component.adexpress.dynamic.cw.up();
            upVar.j(strOptString);
            upVar.xt(jSONObjectOptJSONObject.optString("data"));
            upVar.cw(jSONObjectOptJSONObject.optString("filterData"));
            upVar.r(jSONObjectOptJSONObject.optString("dataExtraInfo"));
            com.bytedance.sdk.component.adexpress.dynamic.cw.m mVarJ = com.bytedance.sdk.component.adexpress.dynamic.cw.m.j(jSONObjectOptJSONObject);
            upVar.j(mVarJ);
            com.bytedance.sdk.component.adexpress.dynamic.cw.m mVarJ2 = com.bytedance.sdk.component.adexpress.dynamic.cw.m.j(jSONObjectJ);
            if (mVarJ2 == null) {
                upVar.xt(mVarJ);
            } else {
                upVar.xt(mVarJ2);
            }
            j(mVarJ);
            j(mVarJ2);
            if (TextUtils.equals(strOptString, "video-image-budget") && (jSONObject2 = this.xt) != null) {
                j(upVar, jSONObject2.optInt("image_mode"));
            }
            String type = upVar.getType();
            com.bytedance.sdk.component.adexpress.dynamic.cw.m mVarUp = upVar.up();
            if (ae.containsKey(type) && !mVarUp.qb()) {
                mVarUp.kt(ae.get(type));
            }
            if (mVarUp.qb()) {
                strJ = upVar.xt();
            } else {
                strJ = j(upVar.xt());
            }
            if (com.bytedance.sdk.component.adexpress.r.j()) {
                if (TextUtils.equals(type, "star") || TextUtils.equals(type, "text_star")) {
                    strJ = j("dynamic_creative.score_exact_i18n|");
                }
                if (TextUtils.equals(type, "score-count") || TextUtils.equals(type, "score-count-type-1") || TextUtils.equals(type, "score-count-type-2")) {
                    strJ = j("dynamic_creative.comment_num_i18n|");
                }
                if ("root".equals(type) && mVarJ.tk()) {
                    strJ = j("image.0.url");
                }
            }
            if (!TextUtils.isEmpty(j()) && (TextUtils.equals("logo-union", strOptString) || TextUtils.equals("logo", strOptString))) {
                upVar.xt(strJ + "adx:" + j());
            } else {
                upVar.xt(strJ);
            }
            upVar.cw(j(upVar.cw()));
            tlVar.j(upVar);
        }
        return tlVar;
    }

    private void j(com.bytedance.sdk.component.adexpress.dynamic.cw.up upVar, int i) {
        int iLastIndexOf;
        if (i != 5 && i != 15 && i != 50 && i != 154) {
            upVar.j("image");
            String strJ = g.j("image");
            com.bytedance.sdk.component.adexpress.dynamic.cw.m mVarUp = upVar.up();
            mVarUp.kt(strJ);
            upVar.ae().kt(strJ);
            String strJ2 = g.j("image", "clickArea");
            if (!TextUtils.isEmpty(strJ2)) {
                mVarUp.az(strJ2);
                upVar.ae().az(strJ2);
            }
            JSONObject jSONObjectOm = mVarUp.om();
            if (jSONObjectOm != null) {
                mVarUp.v(jSONObjectOm.optString("imageLottieTosPath"));
                mVarUp.vl(jSONObjectOm.optBoolean("animationsLoop"));
                mVarUp.s(jSONObjectOm.optInt("lottieAppNameMaxLength"));
                mVarUp.l(jSONObjectOm.optInt("lottieAdDescMaxLength"));
                mVarUp.a(jSONObjectOm.optInt("lottieAdTitleMaxLength"));
            }
            upVar.xt(strJ);
            if (strJ != null && (iLastIndexOf = strJ.lastIndexOf(".")) > 0) {
                String strSubstring = strJ.substring(0, iLastIndexOf);
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(MediaFormat.KEY_WIDTH, j(strSubstring + ".width"));
                    jSONObject.put(MediaFormat.KEY_HEIGHT, j(strSubstring + ".height"));
                } catch (JSONException e) {
                    vl.j(e);
                }
                upVar.r(jSONObject.toString());
            }
            mVarUp.rs();
            return;
        }
        upVar.j("video");
        String strJ3 = g.j("video");
        upVar.up().kt(strJ3);
        String strJ4 = g.j("video", "clickArea");
        if (!TextUtils.isEmpty(strJ4)) {
            upVar.up().az(strJ4);
            upVar.ae().az(strJ4);
        }
        upVar.ae().kt(strJ3);
        upVar.xt(strJ3);
        upVar.up().qg();
    }

    private String j(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        for (String str2 : str.split("\\|")) {
            if (this.cw.xt(str2)) {
                String strValueOf = String.valueOf(this.cw.j(str2));
                if (!TextUtils.isEmpty(strValueOf)) {
                    return strValueOf;
                }
            }
        }
        return "";
    }

    private String j() {
        com.bytedance.sdk.component.adexpress.dynamic.cw.cw cwVar = this.cw;
        return cwVar == null ? "" : String.valueOf(cwVar.j("adx_name"));
    }

    private void j(com.bytedance.sdk.component.adexpress.dynamic.cw.m mVar) {
        if (mVar == null) {
            return;
        }
        String strP = mVar.p();
        if (com.bytedance.sdk.component.adexpress.r.j()) {
            String strR = com.bytedance.sdk.component.adexpress.r.tl.r(com.bytedance.sdk.component.adexpress.r.getContext());
            if ("zh".equals(strR)) {
                strR = "cn";
            }
            if (!TextUtils.isEmpty(strR) && mVar.m() != null) {
                String strOptString = mVar.m().optString(strR);
                if (!TextUtils.isEmpty(strOptString)) {
                    strP = strOptString;
                }
            }
        }
        if (TextUtils.isEmpty(strP)) {
            return;
        }
        int iIndexOf = strP.indexOf("{{");
        int iIndexOf2 = strP.indexOf("}}");
        if (iIndexOf >= 0 && iIndexOf2 >= 0 && iIndexOf2 >= iIndexOf) {
            String strJ = j(strP.substring(iIndexOf + 2, iIndexOf2));
            StringBuilder sb = new StringBuilder(strP.substring(0, iIndexOf));
            if (!TextUtils.isEmpty(strJ)) {
                sb.append(strJ);
            }
            sb.append(strP.substring(iIndexOf2 + 2));
            mVar.vl(sb.toString());
            return;
        }
        mVar.vl(strP);
    }
}
