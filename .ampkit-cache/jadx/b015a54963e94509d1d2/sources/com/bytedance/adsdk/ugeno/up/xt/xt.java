package com.bytedance.adsdk.ugeno.up.xt;

import com.bytedance.adsdk.ugeno.up.m;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class xt extends j {
    private List<com.bytedance.adsdk.ugeno.up.j.r> g;

    public xt(com.bytedance.adsdk.ugeno.xt.cw cwVar, String str, m.j jVar) {
        super(cwVar, str, jVar);
        this.g = new CopyOnWriteArrayList();
    }

    @Override // com.bytedance.adsdk.ugeno.up.xt.j
    public void j() {
        com.bytedance.adsdk.ugeno.up.j.cw cwVarJ;
        Map<String, String> map = this.m;
        if (map == null || map.size() <= 0) {
            return;
        }
        String str = this.m.get("name");
        com.bytedance.adsdk.ugeno.up.j.j jVarGx = this.cw.gx();
        if (jVarGx == null || (cwVarJ = jVarGx.j(str)) == null) {
            return;
        }
        cwVarJ.j(str);
    }
}
