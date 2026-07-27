package cn.gov.zcy.gpcclient.privacy;

import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a {
    static Map<String, String> a(String str) {
        HashMap map = new HashMap();
        try {
            JSONArray jSONArray = new JSONObject(str).getJSONArray("config");
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                if ("privacy".equals(jSONObject.getString("name"))) {
                    JSONArray jSONArray2 = jSONObject.getJSONArray("config");
                    for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                        if ("protocolList".equals(jSONArray2.getJSONObject(i2).getString("key"))) {
                            JSONArray jSONArray3 = jSONArray2.getJSONObject(i2).getJSONArray("value");
                            for (int i3 = 0; i3 < jSONArray3.length(); i3++) {
                                JSONObject jSONObject2 = new JSONObject(jSONArray3.getString(i3));
                                map.put(jSONObject2.getString("name"), jSONObject2.getString("urlPath"));
                            }
                        }
                    }
                }
            }
        } catch (JSONException unused) {
            Log.e("隐私协议", "json协议解析错误");
        }
        return map;
    }
}
