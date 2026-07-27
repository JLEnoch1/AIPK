package com.bytedance.sdk.openadsdk.core.f;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.kt.ws;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class j {
    static HashSet<String> j = new HashSet<>();

    public static void j(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        j.add(str);
    }

    public static void xt(final String str) {
        if (TextUtils.isEmpty(str) || !j.contains(str)) {
            return;
        }
        j.remove(str);
        ws.j().xt(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.f.j.1
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("union_key", str);
                return com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j("listener_process_but_not_register").xt(jSONObject.toString());
            }
        }, "listener_process_but_not_register");
    }
}
