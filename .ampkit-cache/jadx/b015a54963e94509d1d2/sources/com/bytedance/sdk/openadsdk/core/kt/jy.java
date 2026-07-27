package com.bytedance.sdk.openadsdk.core.kt;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class jy implements com.bytedance.sdk.openadsdk.core.kt.cw.j {
    public static final jy j = new jy();

    private jy() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.kt.cw.j
    public void j(final com.bytedance.sdk.openadsdk.vl.j.j jVar, final String str, final boolean z) {
        com.bytedance.sdk.openadsdk.l.ae.xt(new com.bytedance.sdk.component.oq.g("uploadLogEvent") { // from class: com.bytedance.sdk.openadsdk.core.kt.jy.1
            @Override // java.lang.Runnable
            public void run() {
                if (up.j(str, 1.0d) || !z) {
                    jy.this.j(jVar, z);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(com.bytedance.sdk.openadsdk.vl.j.j jVar, boolean z) {
        JSONObject jSONObject;
        try {
            JSONObject jSONObjectJ = jVar.j().j();
            if (jSONObjectJ != null) {
                String strOptString = jSONObjectJ.optString("event_extra");
                if (TextUtils.isEmpty(strOptString)) {
                    jSONObject = new JSONObject();
                } else {
                    jSONObject = new JSONObject(strOptString);
                }
                int iIncrementAndGet = xt.xt.incrementAndGet();
                jSONObject.put("stats_index", iIncrementAndGet);
                jSONObject.put("sdk_session_id", xt.j);
                jSONObject.put("csj_type", com.bytedance.sdk.openadsdk.core.oq.i().nd() ? 1 : 0);
                if (!TextUtils.isEmpty(uf.g)) {
                    jSONObject.put("wrong_stats_url", uf.g);
                }
                if (!TextUtils.isEmpty(uf.oq)) {
                    jSONObject.put("wrong_applog_url", uf.oq);
                }
                try {
                    jSONObject.put("device_score", Double.parseDouble(com.bytedance.sdk.openadsdk.core.ch.j.j().j("DeviceRate", "bytebench_value")));
                } catch (Exception unused) {
                }
                try {
                    jSONObject.put("abtest_version", com.bytedance.sdk.openadsdk.core.oq.i().ff());
                } catch (Exception unused2) {
                }
                if (com.bytedance.sdk.openadsdk.core.oq.i().ae()) {
                    jSONObject.putOpt("first_of_two", 1);
                }
                jSONObjectJ.put("event_extra", jSONObject.toString());
                com.bytedance.sdk.component.tl.xt.r.j.j jVar2 = new com.bytedance.sdk.component.tl.xt.r.j.j(UUID.randomUUID().toString(), jSONObjectJ);
                jVar2.cw((byte) 0);
                jVar2.xt((byte) 3);
                jVar2.j((byte) 1);
                xt.j(jVar2, jSONObjectJ.optString("type"), iIncrementAndGet);
            }
        } catch (Throwable unused3) {
        }
    }
}
