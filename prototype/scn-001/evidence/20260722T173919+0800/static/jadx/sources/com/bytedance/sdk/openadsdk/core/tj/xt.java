package com.bytedance.sdk.openadsdk.core.tj;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.Collection;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class xt {
    private int ae;
    public int cw = 1;
    private long g;
    public String j;
    public com.bytedance.sdk.openadsdk.i.cw.cw.xt m;
    private long oq;
    private long qv;
    public String r;
    private long tl;
    public ArrayList<Integer> up;
    private JSONObject vl;
    public int xt;

    public com.bytedance.sdk.openadsdk.i.cw.cw.xt ae() {
        return this.m;
    }

    public int cw() {
        return this.ae;
    }

    public long g() {
        return this.tl;
    }

    public String j() {
        return this.j;
    }

    public int m() {
        return this.cw;
    }

    public long oq() {
        return this.g;
    }

    public long qv() {
        return this.oq;
    }

    public String r() {
        return this.r;
    }

    public ArrayList<Integer> tl() {
        return this.up;
    }

    public JSONObject up() {
        return this.vl;
    }

    public long vl() {
        return this.qv;
    }

    public int xt() {
        return this.xt;
    }

    public void cw(int i) {
        this.cw = i;
    }

    public void j(String str) {
        this.j = str;
    }

    public void r(long j) {
        this.qv = j;
    }

    public void xt(int i) {
        this.ae = i;
    }

    public void cw(long j) {
        this.oq = j;
    }

    public void j(int i) {
        this.xt = i;
    }

    public void xt(String str) {
        this.r = str;
    }

    public void j(JSONObject jSONObject) {
        this.vl = jSONObject;
    }

    public void xt(long j) {
        this.g = j;
    }

    public void j(com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar) {
        this.m = xtVar;
    }

    public void j(ArrayList<Integer> arrayList) {
        this.up = arrayList;
    }

    public static void j(xt xtVar) {
        int iXt;
        if (xtVar == null || xtVar.ae() == null || (iXt = xtVar.xt()) >= 0 || iXt == -8) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.kt.ws.j().xt(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.tj.xt.1
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                JSONObject jSONObjectUp = xt.this.up();
                if (jSONObjectUp == null) {
                    jSONObjectUp = new JSONObject();
                }
                jSONObjectUp.put(RemoteMessageConst.FROM, xt.this.m());
                jSONObjectUp.put("err_code", xt.this.xt());
                jSONObjectUp.put("err_msg", xt.this.r());
                jSONObjectUp.put("server_res_str", xt.this.j());
                if (xt.this.tl() != null && xt.this.tl().size() > 0) {
                    jSONObjectUp.put("mate_unavailable_code_list", new JSONArray((Collection) xt.this.tl()).toString());
                }
                com.bytedance.sdk.component.utils.vl.j("AdLogInfoModel", "rd_client_custom_error = ", jSONObjectUp);
                return com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j("rd_client_custom_error").j(xt.this.ae().kt()).xt(jSONObjectUp.toString());
            }
        }, "rd_client_custom_error");
    }

    public void j(long j) {
        this.tl = j;
    }
}
