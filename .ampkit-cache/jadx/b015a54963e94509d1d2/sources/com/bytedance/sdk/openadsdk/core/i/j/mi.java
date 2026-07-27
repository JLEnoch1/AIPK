package com.bytedance.sdk.openadsdk.core.i.j;

import com.bytedance.sdk.component.j.r;
import java.lang.ref.WeakReference;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class mi extends com.bytedance.sdk.component.j.r<JSONObject, JSONObject> {
    private WeakReference<com.bytedance.sdk.openadsdk.core.rn> j;

    public mi(com.bytedance.sdk.openadsdk.core.rn rnVar) {
        this.j = new WeakReference<>(rnVar);
    }

    @Override // com.bytedance.sdk.component.j.r
    protected void r() {
        this.j = null;
    }

    public static void j(com.bytedance.sdk.component.j.i iVar, final com.bytedance.sdk.openadsdk.core.rn rnVar) {
        iVar.j("mallTopbarClick", new r.xt() { // from class: com.bytedance.sdk.openadsdk.core.i.j.mi.1
            @Override // com.bytedance.sdk.component.j.r.xt
            public com.bytedance.sdk.component.j.r j() {
                return new mi(rnVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.component.j.r
    public void j(JSONObject jSONObject, com.bytedance.sdk.component.j.m mVar) throws Exception {
        com.bytedance.sdk.openadsdk.core.oq.i().z();
        WeakReference<com.bytedance.sdk.openadsdk.core.rn> weakReference = this.j;
        if (weakReference == null) {
            return;
        }
        if (weakReference.get() != null && jSONObject != null) {
            String strOptString = jSONObject.optString("schema");
            if (strOptString.isEmpty()) {
                cw();
                return;
            } else {
                j(strOptString, jSONObject.optBoolean("sync_auth", false));
                return;
            }
        }
        cw();
    }

    private void j(final String str, boolean z) throws JSONException {
        final JSONObject jSONObject = new JSONObject();
        if (2 == com.bytedance.sdk.openadsdk.core.live.xt.j().up()) {
            j(str, jSONObject);
            return;
        }
        int iJ = com.bytedance.sdk.openadsdk.core.live.xt.j().j(new com.bytedance.sdk.openadsdk.core.live.xt.xt() { // from class: com.bytedance.sdk.openadsdk.core.i.j.mi.2
            @Override // com.bytedance.sdk.openadsdk.core.live.xt.xt
            protected void j(Object obj) {
                if (obj instanceof Map) {
                    Map map = (Map) obj;
                    if (map.containsKey("code")) {
                        Object obj2 = map.get("code");
                        if (obj2 instanceof String) {
                            try {
                                int i = Integer.parseInt((String) obj2);
                                if (i == 1) {
                                    mi.this.j(str, jSONObject);
                                    return;
                                }
                                try {
                                    jSONObject.putOpt("code", Integer.valueOf(i));
                                } catch (JSONException unused) {
                                }
                                mi.this.j(i, "授权失败");
                                mi.this.j(jSONObject);
                                return;
                            } catch (NumberFormatException unused2) {
                            }
                        }
                    }
                }
                try {
                    jSONObject.putOpt("code", -1);
                } catch (JSONException unused3) {
                }
                mi.this.j(-1, "授权失败");
                mi.this.j(jSONObject);
            }
        }, z);
        jSONObject.putOpt("code", Integer.valueOf(iJ));
        if (iJ != 1) {
            j(iJ, "执行授权失败");
            j(jSONObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(String str, JSONObject jSONObject) {
        int iJ = com.bytedance.sdk.openadsdk.core.live.xt.j().j(str);
        try {
            jSONObject.putOpt("code", Integer.valueOf(iJ));
        } catch (JSONException unused) {
        }
        if (iJ != 1) {
            j(iJ, "schema 解析失败");
        }
        j(jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(int i, String str) {
        com.bytedance.sdk.component.utils.vl.xt("MallTopBarClickMethod", "code = " + i + ", msg = " + str);
        com.bytedance.sdk.component.utils.a.j(com.bytedance.sdk.openadsdk.core.v.getContext(), "努力加载中，请稍后再试", 1);
    }
}
