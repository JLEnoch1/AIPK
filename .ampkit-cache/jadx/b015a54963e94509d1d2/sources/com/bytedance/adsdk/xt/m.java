package com.bytedance.adsdk.xt;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.vl;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class m implements tl {
    @Override // com.bytedance.adsdk.xt.tl
    /* JADX INFO: renamed from: xt, reason: merged with bridge method [inline-methods] */
    public String j(JSONObject jSONObject, Object[] objArr) {
        if (objArr != null && objArr.length >= 2) {
            String strValueOf = String.valueOf(objArr[0]);
            if (TextUtils.isEmpty(strValueOf)) {
                return null;
            }
            try {
                JSONObject jSONObject2 = new JSONObject(strValueOf);
                String strValueOf2 = String.valueOf(objArr[1]);
                if (TextUtils.isEmpty(strValueOf2)) {
                    return null;
                }
                Object objJ = com.bytedance.adsdk.xt.xt.j.j(strValueOf2).j(jSONObject2);
                if (!TextUtils.isEmpty(String.valueOf(objJ))) {
                    return String.valueOf(objJ);
                }
                if (objArr.length >= 3) {
                    return String.valueOf(objArr[2]);
                }
                return null;
            } catch (JSONException e) {
                vl.j(e);
            }
        }
        return null;
    }
}
