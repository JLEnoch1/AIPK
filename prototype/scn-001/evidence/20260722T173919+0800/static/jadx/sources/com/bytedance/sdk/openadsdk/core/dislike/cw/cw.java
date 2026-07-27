package com.bytedance.sdk.openadsdk.core.dislike.cw;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.i.cw.xt.m;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class cw extends m {
    private boolean cw;
    private String j;
    private List<m> r;
    private String xt;

    public cw(String str, String str2) {
        super(null);
        this.j = str;
        this.xt = str2;
    }

    public JSONObject ae() {
        try {
            if (!up()) {
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", j());
            jSONObject.put("name", xt());
            jSONObject.put("is_selected", cw());
            if (m()) {
                JSONArray jSONArray = new JSONArray();
                for (m mVar : r()) {
                    if (mVar instanceof cw) {
                        jSONArray.put(((cw) mVar).ae());
                    }
                }
                if (jSONArray.length() > 0) {
                    jSONObject.put("options", jSONArray);
                }
            }
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.m
    public boolean cw() {
        return this.cw;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.m
    public String j() {
        return this.j;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.m
    public boolean m() {
        List<m> list = this.r;
        return (list == null || list.isEmpty()) ? false : true;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.m
    public List<m> r() {
        return this.r;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.m
    public boolean up() {
        return (TextUtils.isEmpty(this.j) || TextUtils.isEmpty(this.xt)) ? false : true;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.m
    public String xt() {
        return this.xt;
    }

    public void j(String str) {
        this.j = str;
    }

    public void xt(String str) {
        this.xt = str;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.m
    public void j(boolean z) {
        this.cw = z;
    }

    public cw() {
        super(null);
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.m
    public void j(m mVar) {
        if (mVar == null) {
            return;
        }
        if (this.r == null) {
            this.r = new ArrayList();
        }
        this.r.add(mVar);
    }

    public static cw j(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            cw cwVar = new cw();
            cwVar.j(jSONObject.optString("id"));
            cwVar.xt(jSONObject.optString("name"));
            cwVar.j(jSONObject.optBoolean("is_selected"));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("options");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    cw cwVarJ = j(jSONArrayOptJSONArray.optJSONObject(i));
                    if (cwVarJ != null && cwVarJ.up()) {
                        cwVar.j(cwVarJ);
                    }
                }
            }
            return cwVar;
        } catch (Throwable unused) {
            return null;
        }
    }
}
