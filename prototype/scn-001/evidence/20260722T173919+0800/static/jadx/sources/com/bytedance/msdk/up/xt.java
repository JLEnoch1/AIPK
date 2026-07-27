package com.bytedance.msdk.up;

import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class xt {
    private static volatile xt j;
    private List<j> xt = new CopyOnWriteArrayList();

    public static class j {
        private r j;
        private JSONObject xt;

        public j(r rVar, JSONObject jSONObject) {
            this.j = rVar;
            this.xt = jSONObject;
        }

        public r j() {
            return this.j;
        }

        public JSONObject xt() {
            return this.xt;
        }
    }

    private xt() {
    }

    public static xt j() {
        if (j == null) {
            synchronized (xt.class) {
                if (j == null) {
                    j = new xt();
                }
            }
        }
        return j;
    }

    public void cw() {
        com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "--==-- 清空埋点辅助模块");
        List<j> list = this.xt;
        if (list != null) {
            list.clear();
        }
    }

    public List<j> xt() {
        return this.xt;
    }

    public void j(r rVar, JSONObject jSONObject) {
        com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "--==-- 保存到埋点辅助模块");
        this.xt.add(new j(rVar, jSONObject));
    }
}
