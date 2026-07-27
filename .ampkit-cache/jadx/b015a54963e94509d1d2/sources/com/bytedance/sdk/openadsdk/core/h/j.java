package com.bytedance.sdk.openadsdk.core.h;

import com.bytedance.sdk.component.oq.ae;
import com.bytedance.sdk.component.oq.j.xt;
import com.bytedance.sdk.component.oq.qv;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.v;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class j {
    public static volatile boolean j = true;
    private static boolean xt = false;

    public static void j() {
        if (xt) {
            return;
        }
        xt = true;
        qv qvVar = qv.xt;
        qvVar.j(11);
        qvVar.r(h.j());
        qvVar.cw(true);
        qvVar.j(true);
        qvVar.xt(true);
        qvVar.j(new xt() { // from class: com.bytedance.sdk.openadsdk.core.h.j.1
            @Override // com.bytedance.sdk.component.oq.j.xt
            public String j(String str) {
                return str != null ? str.startsWith("csj") ? str : "csj_".concat(str) : "csj_uk";
            }
        });
    }

    public static void xt() {
        JSONObject jSONObjectXq = v.xt().xq();
        if (jSONObjectXq == null) {
            return;
        }
        qv qvVar = qv.xt;
        int iOptInt = jSONObjectXq.optInt("big_max_mum", 50);
        if (iOptInt > 0) {
            qvVar.r(iOptInt);
        }
        int iOptInt2 = jSONObjectXq.optInt("core_count", 0);
        if (iOptInt2 > 0) {
            qvVar.cw(iOptInt2);
        }
        int iOptInt3 = jSONObjectXq.optInt("big_keep_alive", 0);
        if (iOptInt3 > 0) {
            qvVar.j(iOptInt3);
        }
        qvVar.up(jSONObjectXq.optBoolean("big_priority", false));
        qvVar.cw(jSONObjectXq.optBoolean("catch_oom", true));
        qvVar.xt(jSONObjectXq.optBoolean("forbid_autosize_oom", true));
        qvVar.m(jSONObjectXq.optBoolean("enable_proxy", true));
        j = jSONObjectXq.optBoolean("can_set_crash", true);
        ae.j(jSONObjectXq.optBoolean("autosize", true));
        qvVar.g(jSONObjectXq.optBoolean("report_task", false));
        qvVar.xt(jSONObjectXq.optInt("wait_in_big", 50));
        qvVar.cw(jSONObjectXq.optInt("wait_in_little", 2000));
        qvVar.r(jSONObjectXq.optInt("run_cost", 6000));
    }
}
