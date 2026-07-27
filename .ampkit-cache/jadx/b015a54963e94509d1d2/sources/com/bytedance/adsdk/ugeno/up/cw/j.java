package com.bytedance.adsdk.ugeno.up.cw;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.location.LocationConst;
import com.bytedance.adsdk.ugeno.up.qv;
import com.umeng.analytics.pro.cj;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class j extends xt implements com.bytedance.adsdk.ugeno.j.xt {
    private String qv;

    public j(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.up.cw.xt
    public boolean j(Object... objArr) {
        com.bytedance.adsdk.ugeno.xt.cw cwVar;
        com.bytedance.adsdk.ugeno.xt.cw cwVarXt;
        com.bytedance.adsdk.ugeno.j.j jVarOq;
        Map<String, String> map = this.up;
        if (map != null && map.size() > 0) {
            String str = this.up.get("name");
            this.qv = this.up.get(LocationConst.HDYawConst.KEY_HD_YAW_STATE);
            if (!TextUtils.isEmpty(str) && (cwVarXt = (cwVar = this.xt).xt(cwVar)) != null && (jVarOq = cwVarXt.m(str).oq(str)) != null) {
                jVarOq.j(this);
            }
        }
        return false;
    }

    @Override // com.bytedance.adsdk.ugeno.j.xt
    public void xt() {
        qv qvVar;
        if ((TextUtils.equals(this.qv, "complete") || TextUtils.isEmpty(this.qv)) && (qvVar = this.j) != null) {
            qvVar.j(this.xt, this.m, this.cw.xt());
        }
    }

    @Override // com.bytedance.adsdk.ugeno.j.xt
    public void j() {
        qv qvVar;
        if ((TextUtils.equals(this.qv, cj.r) || TextUtils.isEmpty(this.qv)) && (qvVar = this.j) != null) {
            qvVar.j(this.xt, this.m, this.cw.xt());
        }
    }
}
