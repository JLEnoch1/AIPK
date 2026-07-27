package com.huawei.hms.framework.network.grs.g.k;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.GrsApp;
import com.huawei.hms.framework.network.grs.g.l.d;
import com.huawei.hms.framework.network.grs.h.c;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f12284a = "a";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static d f12285b;

    public static synchronized d a(Context context) {
        d dVar = f12285b;
        if (dVar != null) {
            return dVar;
        }
        String strA = c.a(GrsApp.getInstance().getBrand(HXBridgeUtil.SPLIT_MARK) + "grs_sdk_server_config.json", context);
        ArrayList arrayList = null;
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(strA).getJSONObject("grs_server");
            JSONArray jSONArray = jSONObject.getJSONArray("grs_base_url");
            if (jSONArray != null && jSONArray.length() > 0) {
                arrayList = new ArrayList();
                for (int i = 0; i < jSONArray.length(); i++) {
                    arrayList.add(jSONArray.get(i).toString());
                }
            }
            d dVar2 = new d();
            f12285b = dVar2;
            dVar2.a(arrayList);
            f12285b.b(jSONObject.getString("grs_query_endpoint_1.0"));
            f12285b.a(jSONObject.getString("grs_query_endpoint_2.0"));
            f12285b.a(jSONObject.getInt("grs_query_timeout"));
        } catch (JSONException e) {
            Logger.w(f12284a, "getGrsServerBean catch JSONException", e);
        }
        return f12285b;
    }
}
