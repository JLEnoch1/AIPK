package com.bytedance.adsdk.ugeno.cw.j;

import com.bytedance.adsdk.ugeno.cw.av;
import com.bytedance.adsdk.ugeno.cw.w;
import com.bytedance.adsdk.ugeno.up.m;
import com.bytedance.adsdk.ugeno.xt.cw;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class xt implements w {
    protected w j;
    protected JSONObject r;
    protected String xt;
    protected boolean cw = true;
    protected boolean up = false;

    public xt(w wVar) {
        this.j = wVar;
    }

    public abstract void cw(av avVar, w.xt xtVar, w.j jVar);

    public void j(JSONObject jSONObject) {
        this.r = jSONObject;
    }

    public void xt(boolean z) {
        this.up = z;
    }

    public void j(String str) {
        this.xt = str;
    }

    protected void xt(av avVar, w.xt xtVar, w.j jVar) {
        w wVar = this.j;
        if (wVar == null) {
            return;
        }
        wVar.j(avVar, xtVar, jVar);
    }

    public void j(boolean z) {
        this.cw = z;
    }

    public boolean j() {
        String str;
        return this.cw && (str = this.xt) != null && "3".compareTo(str) <= 0 && this.r != null;
    }

    @Override // com.bytedance.adsdk.ugeno.cw.w
    public void j(av avVar, w.xt xtVar, w.j jVar) {
        if (j()) {
            cw(avVar, xtVar, jVar);
        } else {
            xt(avVar, xtVar, jVar);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.cw.w
    public void j(cw cwVar, String str, m.j jVar) {
        w wVar = this.j;
        if (wVar == null) {
            return;
        }
        wVar.j(cwVar, str, jVar);
    }
}
