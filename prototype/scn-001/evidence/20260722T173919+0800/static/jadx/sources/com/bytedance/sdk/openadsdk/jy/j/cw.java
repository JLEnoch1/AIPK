package com.bytedance.sdk.openadsdk.jy.j;

import android.content.Context;
import android.net.Uri;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.component.xt.j.oq;
import com.bytedance.sdk.openadsdk.core.kt.ws;
import com.bytedance.sdk.openadsdk.jy.j.j;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class cw extends j {
    private String tl;

    public cw(com.bytedance.sdk.openadsdk.jy.j jVar, String str, String str2, JSONObject jSONObject, String str3, String str4) {
        super(jVar, str, str2, jSONObject, str3, str4);
        this.tl = "inspect_data";
    }

    @Override // com.bytedance.sdk.openadsdk.jy.j.j
    public void cw() {
        this.j.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.jy.j.cw.1
            @Override // java.lang.Runnable
            public void run() {
                cw.this.r();
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.jy.j.j
    public void j() {
        try {
            this.m.putOpt("req_id", this.cw);
            this.m.put(this.tl, new JSONArray());
        } catch (Exception e) {
            vl.j(e);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.jy.j.j
    public void j(Context context, String str, com.bytedance.sdk.openadsdk.jy.xt xtVar, WebResourceResponse webResourceResponse, oq oqVar, Map<String, Object> map) {
    }

    @Override // com.bytedance.sdk.openadsdk.jy.j.j
    public void j(String str, String str2) {
    }

    @Override // com.bytedance.sdk.openadsdk.jy.j.j
    protected void j(JSONObject jSONObject, String str, oq oqVar, String str2, String str3, Map<String, String> map, Map<String, Object> map2) {
    }

    @Override // com.bytedance.sdk.openadsdk.jy.j.j
    public boolean j(WebView webView) {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.jy.j.j
    public boolean j(oq oqVar) {
        return true;
    }

    public void r() {
        JSONObject jSONObject = this.m;
        if (jSONObject == null) {
            return;
        }
        ws.j().cw(jSONObject.toString(), this.m.optString("req_id"));
    }

    public JSONObject up() {
        try {
            int i = this.j.xt().get();
            JSONArray jSONArrayOptJSONArray = this.m.optJSONArray(this.tl);
            if (jSONArrayOptJSONArray == null) {
                return null;
            }
            int length = jSONArrayOptJSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(i2);
                int iOptInt = jSONObject.optInt("jump_number", -1);
                if (iOptInt != -1 && iOptInt == i) {
                    return jSONObject;
                }
            }
        } catch (Exception e) {
            vl.j(e);
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.jy.j.j
    public void xt(Context context, String str, com.bytedance.sdk.openadsdk.jy.xt xtVar, WebResourceResponse webResourceResponse, oq oqVar, Map<String, Object> map) {
    }

    @Override // com.bytedance.sdk.openadsdk.jy.j.j
    public void j(String str) {
        int i = this.j.xt().get();
        JSONArray jSONArrayOptJSONArray = this.m.optJSONArray(this.tl);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("jump_number", i);
            jSONObject.put("jump_url", str);
            jSONArrayOptJSONArray.put(jSONObject);
            this.m.put("inspect_data", jSONArrayOptJSONArray);
        } catch (Exception e) {
            vl.j(e);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.jy.j.j
    public void j(com.bytedance.sdk.openadsdk.jy.xt xtVar, WebResourceResponse webResourceResponse, oq oqVar, j.InterfaceC0379j interfaceC0379j) {
        Uri uriJ = xtVar.j();
        if (uriJ != null) {
            try {
                String string = uriJ.toString();
                String lowerCase = "unknown";
                if (oqVar != null && oqVar.xt() != null) {
                    lowerCase = oqVar.xt().trim().toLowerCase();
                }
                JSONObject jSONObjectUp = up();
                if (jSONObjectUp != null) {
                    JSONArray jSONArrayOptJSONArray = jSONObjectUp.optJSONArray(lowerCase);
                    if (jSONArrayOptJSONArray == null) {
                        jSONArrayOptJSONArray = new JSONArray();
                    }
                    jSONArrayOptJSONArray.put(string);
                    jSONObjectUp.putOpt(lowerCase, jSONArrayOptJSONArray);
                } else {
                    vl.r("weblp", "error pageCountJson is null");
                }
            } catch (Exception e) {
                vl.j(e);
                vl.cw("weblp", "error", e);
            }
        }
        interfaceC0379j.j(false, null);
    }
}
