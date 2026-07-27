package com.bytedance.sdk.openadsdk.core.ugeno.m;

import android.text.TextUtils;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.bytedance.sdk.component.adexpress.j.cw.j;
import com.bytedance.sdk.component.utils.vl;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class xt extends com.bytedance.sdk.component.adexpress.j.cw.j {
    public xt() {
    }

    public static xt up(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return xt(new JSONObject(str));
        } catch (JSONException e) {
            vl.j(e);
            return null;
        }
    }

    public static xt xt(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        xt xtVar = new xt();
        xtVar.j(jSONObject.optString("name"));
        xtVar.xt(jSONObject.optString("version"));
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("resources");
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    j.C0274j c0274j = new j.C0274j();
                    c0274j.j(jSONObjectOptJSONObject.optString("url"));
                    c0274j.xt(jSONObjectOptJSONObject.optString(FileAttachment.KEY_MD5));
                    c0274j.j(jSONObjectOptJSONObject.optInt(MapBundleKey.MapObjKey.OBJ_LEVEL));
                    arrayList.add(c0274j);
                }
            }
        }
        xtVar.j(arrayList);
        if (xtVar.m()) {
            return xtVar;
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.adexpress.j.cw.j
    public boolean m() {
        return (TextUtils.isEmpty(cw()) || TextUtils.isEmpty(xt())) ? false : true;
    }

    @Override // com.bytedance.sdk.component.adexpress.j.cw.j
    public String tl() {
        if (!m()) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("name", xt());
            jSONObject.putOpt("version", cw());
            JSONArray jSONArray = new JSONArray();
            if (getResources() != null) {
                for (j.C0274j c0274j : getResources()) {
                    if (c0274j != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.putOpt("url", c0274j.j());
                        jSONObject2.putOpt(FileAttachment.KEY_MD5, c0274j.xt());
                        jSONObject2.putOpt(MapBundleKey.MapObjKey.OBJ_LEVEL, Integer.valueOf(c0274j.cw()));
                        jSONArray.put(jSONObject2);
                    }
                }
            }
            jSONObject.putOpt("resources", jSONArray);
            return jSONObject.toString();
        } catch (JSONException e) {
            vl.j(e);
            return null;
        }
    }

    public xt(com.bytedance.sdk.component.adexpress.j.cw.j jVar) {
        if (jVar != null) {
            j(jVar.xt());
            xt(jVar.cw());
            j(jVar.getResources());
        }
    }
}
