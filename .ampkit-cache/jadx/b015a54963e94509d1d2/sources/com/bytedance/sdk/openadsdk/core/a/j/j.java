package com.bytedance.sdk.openadsdk.core.a.j;

import com.bytedance.sdk.openadsdk.core.v;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class j {
    protected boolean cw(int i) {
        return i == 2 || i == 3;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int j(int i) {
        int iOptInt;
        JSONObject jSONObjectWf = v.xt().wf();
        if (jSONObjectWf == null) {
            iOptInt = -1;
        } else if (xt(i)) {
            iOptInt = jSONObjectWf.optInt("explicit_interval", 0);
        } else if (cw(i)) {
            iOptInt = jSONObjectWf.optInt("ambiguous_interval", 0);
        }
        if (iOptInt > 86400000) {
            return 86400000;
        }
        return iOptInt;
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
