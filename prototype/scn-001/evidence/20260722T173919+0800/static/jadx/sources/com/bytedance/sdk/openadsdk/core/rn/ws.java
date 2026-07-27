package com.bytedance.sdk.openadsdk.core.rn;

import android.content.Intent;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class ws {
    private static volatile ws j;
    private com.bytedance.sdk.component.r.j.xt xt;

    /* JADX INFO: Access modifiers changed from: private */
    public com.bytedance.sdk.component.r.j.xt xt() {
        if (this.xt == null) {
            this.xt = h.j("hide_recent_activity_recorder");
        }
        return this.xt;
    }

    public static ws j() {
        if (j == null) {
            synchronized (ws.class) {
                if (j == null) {
                    j = new ws();
                }
            }
        }
        return j;
    }

    public void j(Intent intent) {
        final boolean z = (intent.getFlags() & 8388608) == 8388608;
        com.bytedance.sdk.component.utils.tl.j().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rn.ws.1
            @Override // java.lang.Runnable
            public void run() {
                int i = 0;
                int iXt = ws.this.xt().xt("all_activity_count", 0) + 1;
                if (z) {
                    int iXt2 = ws.this.xt().xt("hide_activity_count", 0) + 1;
                    if (iXt2 >= 10) {
                        ws.this.j(iXt);
                        iXt = 0;
                    } else {
                        i = iXt2;
                    }
                    ws.this.xt().j("hide_activity_count", i);
                }
                ws.this.xt().j("all_activity_count", iXt);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(final int i) {
        try {
            com.bytedance.sdk.openadsdk.core.kt.ws.j().xt(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.rn.ws.2
                @Override // com.bytedance.sdk.openadsdk.vl.j.j
                public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("ac", i);
                    return com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j("hide_activity_record").xt(jSONObject.toString());
                }
            }, "hide_activity_record");
        } catch (Throwable unused) {
        }
    }
}
