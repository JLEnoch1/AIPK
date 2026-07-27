package com.bytedance.adsdk.ugeno.cw;

import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.android.agoo.common.AgooConstants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class g {
    private boolean ae;
    private String cw;
    private float g;
    private JSONObject j;
    private JSONObject m;
    private JSONObject r;
    private float tl;
    private String up;
    private JSONObject xt;

    public static class j {
        private String ae;
        private JSONObject cw;
        private boolean g;
        private String j;
        private j m;
        private boolean oq;
        private JSONObject r;
        private String tl;
        private LinkedList<j> up;
        private String xt;

        public JSONObject m() {
            return this.r;
        }

        public String toString() {
            return "UGNode{id='" + this.j + "', name='" + this.xt + "'}";
        }

        public List<j> up() {
            return this.up;
        }

        public JSONObject r() {
            return this.cw;
        }

        public String cw() {
            return this.xt;
        }

        public String xt() {
            return this.ae;
        }

        public String j() {
            return this.j;
        }

        public void xt(boolean z) {
            this.oq = z;
        }

        public void j(String str) {
            this.xt = str;
        }

        public void xt(j jVar) {
            if (this.up == null) {
                this.up = new LinkedList<>();
            }
            this.up.addLast(jVar);
        }

        public void j(boolean z) {
            this.g = z;
        }

        public void j(j jVar) {
            if (this.up == null) {
                this.up = new LinkedList<>();
            }
            this.up.add(jVar);
        }

        public void j(int i, j jVar) {
            if (this.up == null) {
                this.up = new LinkedList<>();
            }
            this.up.add(i, jVar);
        }
    }

    public g(JSONObject jSONObject, JSONObject jSONObject2) {
        this(jSONObject, jSONObject2, null);
    }

    private j up() {
        if (!r()) {
            return j(this.j, (j) null);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("flexDirection", "row");
            jSONObject.put("justifyContent", "flex_start");
            jSONObject.put("alignItems", "flex_start");
            jSONObject.put("clickable", false);
            jSONObject.put(MediaFormat.KEY_WIDTH, "match_parent");
            jSONObject.put(MediaFormat.KEY_HEIGHT, "wrap_content");
            float f = this.tl;
            if (f > 0.0f) {
                jSONObject.put(MediaFormat.KEY_WIDTH, f);
            }
            float f2 = this.g;
            if (f2 > 0.0f) {
                jSONObject.put(MediaFormat.KEY_HEIGHT, f2);
            }
            String strOptString = this.r.optString("xSize");
            if (!TextUtils.isEmpty(strOptString)) {
                JSONObject jSONObject2 = new JSONObject(strOptString);
                if (jSONObject2.optInt(MediaFormat.KEY_WIDTH) > 0) {
                    jSONObject.put(MediaFormat.KEY_WIDTH, jSONObject2.optInt(MediaFormat.KEY_WIDTH));
                }
                if (jSONObject2.optInt(MediaFormat.KEY_HEIGHT) > 0) {
                    jSONObject.put(MediaFormat.KEY_HEIGHT, jSONObject2.optInt(MediaFormat.KEY_HEIGHT));
                }
            }
        } catch (JSONException unused) {
        }
        j jVar = new j();
        jVar.xt = "View";
        jVar.j = "virtualNode";
        jVar.cw = jSONObject;
        jVar.m = null;
        jVar.ae = this.cw;
        jVar.tl = this.up;
        jVar.j(j(this.j, jVar));
        return jVar;
    }

    public List<j> cw() {
        if (this.xt == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> itKeys = this.xt.keys();
        while (itKeys.hasNext()) {
            j jVarJ = j(this.xt.optJSONObject(itKeys.next()), (j) null);
            if (jVarJ != null) {
                arrayList.add(jVarJ);
            }
        }
        return arrayList;
    }

    public j j() {
        return up();
    }

    public boolean r() {
        return this.ae;
    }

    public String xt() {
        return this.cw;
    }

    public g(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        if (jSONObject != null) {
            if (jSONObject.has(AgooConstants.MESSAGE_BODY)) {
                this.j = jSONObject.optJSONObject(AgooConstants.MESSAGE_BODY);
            } else {
                this.j = jSONObject.optJSONObject("main_template");
            }
            this.xt = jSONObject.optJSONObject("sub_templates");
            JSONObject jSONObjectOptJSONObject = jSONObject.has("meta") ? jSONObject.optJSONObject("meta") : jSONObject.optJSONObject("template_info");
            if (jSONObjectOptJSONObject != null) {
                if (jSONObject.has(AgooConstants.MESSAGE_BODY)) {
                    this.ae = true;
                    String strOptString = jSONObjectOptJSONObject.optString("version");
                    this.cw = strOptString;
                    if (TextUtils.isEmpty(strOptString)) {
                        this.cw = "3.0";
                    }
                } else {
                    this.cw = jSONObjectOptJSONObject.optString("sdk_version");
                }
                if (jSONObjectOptJSONObject.has("adType")) {
                    this.up = jSONObjectOptJSONObject.optString("adType");
                }
            } else if (jSONObject.has(AgooConstants.MESSAGE_BODY)) {
                this.cw = "3.0";
                this.ae = true;
            }
            this.r = jSONObject2;
            this.m = jSONObject3;
        }
    }

    public static boolean r(j jVar) {
        return (jVar == null || jVar.cw == null) ? false : true;
    }

    public void j(float f, float f2) {
        this.tl = f;
        this.g = f2;
    }

    public boolean xt(j jVar) {
        JSONObject jSONObjectR;
        if (jVar == null || (jSONObjectR = jVar.r()) == null) {
            return false;
        }
        return TextUtils.equals(jSONObjectR.optString(MediaFormat.KEY_HEIGHT), "match_parent");
    }

    private j j(JSONObject jSONObject, j jVar) {
        String strOptString;
        String strOptString2;
        j jVarJ;
        if (jSONObject == null) {
            return null;
        }
        if (jSONObject.has("type")) {
            strOptString = jSONObject.optString("type");
        } else {
            strOptString = jSONObject.optString("name");
        }
        String strOptString3 = jSONObject.optString("id");
        JSONObject jSONObject2 = new JSONObject();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!TextUtils.equals(next, "children")) {
                try {
                    jSONObject2.put(next, jSONObject.opt(next));
                } catch (JSONException e) {
                    com.bytedance.sdk.component.utils.vl.j(e);
                }
            }
        }
        j jVar2 = new j();
        jVar2.j = strOptString3;
        if (!this.ae || !TextUtils.equals("Video", strOptString)) {
            jVar2.xt = strOptString;
        } else {
            jVar2.xt = strOptString + "V3";
        }
        jVar2.cw = jSONObject2;
        jVar2.m = jVar;
        jVar2.ae = this.cw;
        jVar2.tl = this.up;
        if (jSONObject2.has("i18n")) {
            jVar2.r = jSONObject2.optJSONObject("i18n");
        }
        if (TextUtils.equals(strOptString, "CustomComponent")) {
            j(jSONObject, jVar2.cw);
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("children");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            int i = 0;
            for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i2);
                if (jSONObject.has("type")) {
                    strOptString2 = jSONObject.optString("type");
                } else {
                    strOptString2 = jSONObject.optString("name");
                }
                String strJ = com.bytedance.adsdk.ugeno.r.xt.j(jSONObjectOptJSONObject.optString("id"), this.r);
                if (TextUtils.equals(strOptString2, "Template")) {
                    JSONObject jSONObject3 = this.xt;
                    if (jSONObject3 != null) {
                        jSONObjectOptJSONObject = jSONObject3.optJSONObject(strJ);
                        jVarJ = j(jSONObjectOptJSONObject, jVar2);
                    } else {
                        jVarJ = null;
                    }
                } else {
                    jVarJ = j(jSONObjectOptJSONObject, jVar2);
                }
                if (jVarJ != null) {
                    jVarJ.xt(xt(jVarJ));
                    jVarJ.j(j(jVarJ));
                }
                if (cw(jVarJ)) {
                    i++;
                    jVar2.xt(jVarJ);
                } else if (jVarJ != null) {
                    jVar2.j(i2 - i, jVarJ);
                }
            }
        }
        return jVar2;
    }

    public boolean cw(j jVar) {
        JSONObject jSONObjectR;
        if (jVar == null || (jSONObjectR = jVar.r()) == null) {
            return false;
        }
        return TextUtils.equals(jSONObjectR.optString("position"), "absolute");
    }

    public boolean j(j jVar) {
        JSONObject jSONObjectR;
        if (jVar == null || (jSONObjectR = jVar.r()) == null) {
            return false;
        }
        return TextUtils.equals(jSONObjectR.optString(MediaFormat.KEY_WIDTH), "match_parent");
    }

    private void j(JSONObject jSONObject, JSONObject jSONObject2) {
        if (this.m == null || jSONObject2 == null) {
            return;
        }
        try {
            String strOptString = this.m.optString(jSONObject2.optString("targetId"));
            if (TextUtils.isEmpty(strOptString)) {
                return;
            }
            JSONObject jSONObject3 = new JSONObject(strOptString);
            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("targetProps");
            if (jSONObjectOptJSONObject != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object objOpt = jSONObjectOptJSONObject.opt(next);
                    if (TextUtils.equals(next, com.umeng.analytics.pro.f.ax) && jSONObject3.has(com.umeng.analytics.pro.f.ax)) {
                        if (objOpt instanceof JSONArray) {
                            com.bytedance.adsdk.ugeno.m.xt.j(jSONObject3.optJSONArray(com.umeng.analytics.pro.f.ax), (JSONArray) objOpt);
                        }
                    } else {
                        jSONObject3.put(next, objOpt);
                    }
                }
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("children");
                if (jSONArrayOptJSONArray == null) {
                    jSONArrayOptJSONArray = new JSONArray();
                }
                jSONArrayOptJSONArray.put(jSONObject3);
                if (jSONObject.has("children")) {
                    return;
                }
                jSONObject.put("children", jSONArrayOptJSONArray);
            }
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
    }
}
