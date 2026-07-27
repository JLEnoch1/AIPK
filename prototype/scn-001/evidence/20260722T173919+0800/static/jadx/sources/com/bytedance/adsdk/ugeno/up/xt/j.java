package com.bytedance.adsdk.ugeno.up.xt;

import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.up.m;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class j {
    public static final HashSet<String> j = new HashSet<>(Arrays.asList("convert", "dislike", "openAppPermission", "openAppPolicy", "openPrivacy", "openAppFunction", "close", "skip", "videoControl", "pauseVideo", "resumeVideo", "muteVideo", "preventEvent"));
    protected String ae;
    protected com.bytedance.adsdk.ugeno.xt.cw cw;
    protected Map<String, String> m;
    protected String r;
    protected String tl;
    protected String up;
    protected m.j xt;

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.up.xt.j$j, reason: collision with other inner class name */
    public static class C0202j {
        public static j j(com.bytedance.adsdk.ugeno.xt.cw cwVar, String str, m.j jVar) {
            if (jVar == null) {
                return null;
            }
            com.bytedance.adsdk.ugeno.up.xt xtVarJ = com.bytedance.adsdk.ugeno.up.r.j(jVar.xt());
            if (xtVarJ == null) {
                return new cw(cwVar, str, jVar);
            }
            j jVarJ = xtVarJ.j(cwVar, str, jVar);
            return jVarJ == null ? new cw(cwVar, str, jVar) : jVarJ;
        }
    }

    public j(com.bytedance.adsdk.ugeno.xt.cw cwVar, String str, m.j jVar) {
        this.cw = cwVar;
        this.xt = jVar;
        this.ae = str;
        up();
    }

    private void up() {
        m.j jVar = this.xt;
        if (jVar == null) {
            return;
        }
        this.r = jVar.j();
        this.up = this.xt.xt();
        Map<String, String> mapCw = this.xt.cw();
        this.m = mapCw;
        if (mapCw == null || mapCw.isEmpty() || !this.m.containsKey("emitCustomEvent")) {
            return;
        }
        this.tl = this.m.get("emitCustomEvent");
    }

    public void cw() {
        if (r()) {
            m.j jVar = new m.j();
            jVar.j("custom");
            jVar.xt("emit");
            HashMap map = new HashMap();
            map.put("name", this.tl);
            jVar.j(map);
            new xt(this.cw, this.up, jVar).j();
        }
    }

    public abstract void j();

    public boolean r() {
        return !TextUtils.isEmpty(this.tl);
    }

    public void xt() {
        cw();
    }
}
