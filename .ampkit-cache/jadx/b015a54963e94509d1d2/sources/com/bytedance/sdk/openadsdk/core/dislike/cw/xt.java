package com.bytedance.sdk.openadsdk.core.dislike.cw;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.i.cw.xt.m;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class xt {
    private String ae;
    private String cw;
    private final int j;
    private final String m;
    private final boolean r;
    private final String up;
    private final List<m> xt = new ArrayList();

    public xt(JSONObject jSONObject, cw cwVar) {
        boolean z = false;
        this.j = jSONObject.optInt("dislike_control", 0);
        this.r = jSONObject.optBoolean("close_on_dislike", false);
        String strJ = cwVar != null ? cwVar.j() : "";
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("filter_words");
        if (jSONArrayOptJSONArray != null) {
            boolean zEquals = false;
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                cw cwVarJ = cw.j(jSONArrayOptJSONArray.optJSONObject(i));
                if (cwVarJ != null && cwVarJ.up()) {
                    this.xt.add(cwVarJ);
                    if (!zEquals) {
                        zEquals = TextUtils.equals(cwVarJ.j(), strJ);
                    }
                }
            }
            z = zEquals;
        }
        if (cwVar != null && !z) {
            this.xt.add(cwVar);
        }
        this.up = jSONObject.optString(MediationConstant.EXTRA_ADID);
        this.m = jSONObject.optString("ext");
    }

    public String ae() {
        return this.ae;
    }

    public String cw() {
        return this.up;
    }

    public void j(JSONObject jSONObject) throws JSONException {
        jSONObject.put("dislike_control", this.j);
        jSONObject.put("filter_words", m());
        jSONObject.put("close_on_dislike", tl());
    }

    public JSONArray m() {
        JSONObject jSONObjectAe;
        JSONArray jSONArray = new JSONArray();
        List<m> list = this.xt;
        if (list != null) {
            for (m mVar : list) {
                if ((mVar instanceof cw) && (jSONObjectAe = ((cw) mVar).ae()) != null) {
                    jSONArray.put(jSONObjectAe);
                }
            }
        }
        return jSONArray;
    }

    public String r() {
        return this.m;
    }

    public boolean tl() {
        return this.r;
    }

    public boolean up() {
        return this.j == 1;
    }

    public String xt() {
        return this.cw;
    }

    public void xt(String str) {
        this.ae = str;
    }

    public List<m> j() {
        return this.xt;
    }

    public void j(String str) {
        this.cw = str;
    }
}
