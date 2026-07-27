package com.bytedance.adsdk.ugeno.r;

import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.r;
import com.bytedance.adsdk.ugeno.r.j;
import com.bytedance.sdk.component.utils.vl;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class xt {
    public static String j(String str, JSONObject jSONObject) {
        j jVarCw;
        j.InterfaceC0201j interfaceC0201jJ;
        if (!TextUtils.isEmpty(str) && jSONObject != null) {
            try {
                return (!str.startsWith("${") || !str.endsWith("}") || (jVarCw = r.j().cw()) == null || (interfaceC0201jJ = jVarCw.j(str.substring(2, str.length() + (-1)))) == null) ? str : (String) interfaceC0201jJ.j(jSONObject);
            } catch (Throwable th) {
                vl.j(th);
            }
        }
        return str;
    }
}
