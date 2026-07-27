package com.bytedance.sdk.openadsdk.core.a.j;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class j {
    protected boolean cw(int i) {
        return i == 2 || i == 3;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int j(int r4) {
        /*
            r3 = this;
            com.bytedance.sdk.openadsdk.core.p.oq r0 = com.bytedance.sdk.openadsdk.core.v.xt()
            org.json.JSONObject r0 = r0.wf()
            if (r0 == 0) goto L25
            boolean r1 = r3.xt(r4)
            r2 = 0
            if (r1 == 0) goto L18
            java.lang.String r4 = "explicit_interval"
            int r4 = r0.optInt(r4, r2)
            goto L26
        L18:
            boolean r4 = r3.cw(r4)
            if (r4 == 0) goto L25
            java.lang.String r4 = "ambiguous_interval"
            int r4 = r0.optInt(r4, r2)
            goto L26
        L25:
            r4 = -1
        L26:
            r0 = 86400000(0x5265c00, float:7.82218E-36)
            if (r4 <= r0) goto L2e
            r4 = 86400000(0x5265c00, float:7.82218E-36)
        L2e:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.a.j.j.j(int):int");
    }

    protected boolean xt(int i) {
        return i == 0 || i == 1;
    }

    protected void j(int i, long j, long j2) {
        com.bytedance.sdk.openadsdk.core.a.j jVarJ = com.bytedance.sdk.openadsdk.core.a.j.j();
        jVarJ.j(i);
        jVarJ.j(j, j2);
    }

    protected int j(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optInt("delay", 200);
        }
        return 200;
    }
}
