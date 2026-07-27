package com.bytedance.adsdk.xt.xt.xt.j;

import com.xiaomi.mipush.sdk.Constants;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class oq implements com.bytedance.adsdk.xt.xt.xt.j {
    private com.bytedance.adsdk.xt.xt.j.j cw;
    private com.bytedance.adsdk.xt.xt.xt.j[] j;
    private String xt;

    public oq(String str) {
        this.xt = str;
    }

    public void j(com.bytedance.adsdk.xt.xt.xt.j[] jVarArr) {
        this.j = jVarArr;
    }

    @Override // com.bytedance.adsdk.xt.xt.xt.j
    public String xt() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.xt);
        sb.append("(");
        com.bytedance.adsdk.xt.xt.xt.j[] jVarArr = this.j;
        if (jVarArr != null && jVarArr.length > 0) {
            int i = 0;
            while (true) {
                com.bytedance.adsdk.xt.xt.xt.j[] jVarArr2 = this.j;
                if (i >= jVarArr2.length) {
                    break;
                }
                sb.append(jVarArr2[i].xt());
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                i++;
            }
        }
        sb.append(")");
        return sb.toString();
    }

    @Override // com.bytedance.adsdk.xt.xt.xt.j
    public Object j(Map<String, JSONObject> map) {
        com.bytedance.adsdk.xt.xt.j.j jVar = new com.bytedance.adsdk.xt.xt.j.j();
        this.cw = jVar;
        jVar.j(this.xt);
        Object[] objArr = new Object[this.j.length];
        int i = 0;
        while (true) {
            com.bytedance.adsdk.xt.xt.xt.j[] jVarArr = this.j;
            if (i >= jVarArr.length) {
                this.cw.j(objArr);
                return com.bytedance.adsdk.xt.qv.j(this.xt).j(map.get("default_key"), objArr);
            }
            com.bytedance.adsdk.xt.xt.xt.j jVar2 = jVarArr[i];
            if (jVar2 != null) {
                objArr[i] = jVar2.j(map);
            }
            i++;
        }
    }

    @Override // com.bytedance.adsdk.xt.xt.xt.j
    public com.bytedance.adsdk.xt.xt.r.up j() {
        return com.bytedance.adsdk.xt.xt.r.xt.METHOD;
    }
}
