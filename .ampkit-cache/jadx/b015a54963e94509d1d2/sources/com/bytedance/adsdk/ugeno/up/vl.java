package com.bytedance.adsdk.ugeno.up;

import android.net.Uri;
import android.text.TextUtils;
import anet.channel.util.HttpConstant;
import com.bytedance.adsdk.ugeno.up.m;
import java.util.HashMap;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class vl {
    public static m.j j(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        m.j jVar = new m.j();
        String strJ = com.bytedance.adsdk.ugeno.r.xt.j(str, jSONObject);
        Uri uri = Uri.parse(strJ);
        if (uri == null) {
            return null;
        }
        jVar.cw(strJ);
        if (!TextUtils.isEmpty(uri.getScheme())) {
            jVar.j(uri.getScheme());
        }
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            authority = uri.getPath();
        }
        jVar.xt(authority);
        jVar.r(jVar.j() + HttpConstant.SCHEME_SPLIT + jVar.xt());
        HashMap map = new HashMap();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        if (queryParameterNames != null && queryParameterNames.size() > 0) {
            for (String str2 : queryParameterNames) {
                map.put(str2, com.bytedance.adsdk.ugeno.r.xt.j(uri.getQueryParameter(str2), jSONObject));
            }
        }
        jVar.j(map);
        return jVar;
    }
}
