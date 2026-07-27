package com.bytedance.sdk.openadsdk.core.tj;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes3.dex */
public class ae {
    private String j;
    private List<String> xt;

    public ae(Map<String, Object> map) {
        this.j = "";
        this.xt = new ArrayList();
        try {
            this.j = (String) map.get("auto_test_param");
            String str = (String) map.get("auto_test_hosts");
            if (TextUtils.isEmpty(str)) {
                return;
            }
            JSONArray jSONArray = new JSONArray(str);
            this.xt = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                this.xt.add(jSONArray.optString(i));
            }
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
    }

    public String j() {
        return this.j;
    }

    public List<String> xt() {
        return this.xt;
    }
}
