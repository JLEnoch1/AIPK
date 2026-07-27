package com.bytedance.j.xt.up.j;

import android.content.Context;
import android.os.Process;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.bytedance.j.xt.tl;
import com.bytedance.j.xt.tl.az;
import com.qq.e.ads.nativ.NativeUnifiedADAppInfoImpl;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class cw {
    protected com.bytedance.j.xt.up cw = tl.j().cw();
    protected com.bytedance.j.xt.cw j;
    protected xt r;
    protected r up;
    protected Context xt;

    cw(com.bytedance.j.xt.cw cwVar, Context context, xt xtVar, r rVar) {
        this.j = cwVar;
        this.xt = context;
        this.r = xtVar;
        this.up = rVar;
    }

    private void up(com.bytedance.j.xt.cw.j jVar) {
        List<com.bytedance.j.xt.j> listJ = tl.xt().j(this.j);
        if (listJ != null) {
            JSONObject jSONObject = new JSONObject();
            Iterator<com.bytedance.j.xt.j> it = listJ.iterator();
            while (it.hasNext()) {
                Map<? extends String, ? extends String> mapJ = it.next().j(this.j);
                if (mapJ != null) {
                    try {
                        for (String str : mapJ.keySet()) {
                            jSONObject.put(str, mapJ.get(str));
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
            jVar.j("custom", jSONObject);
        }
    }

    void cw(com.bytedance.j.xt.cw.j jVar) {
        Map<String, Object> mapJ = tl.j().j();
        if (mapJ == null) {
            return;
        }
        if (mapJ.containsKey("app_version")) {
            jVar.j("crash_version", mapJ.get("app_version"));
        }
        if (mapJ.containsKey(NativeUnifiedADAppInfoImpl.Keys.VERSION_NAME)) {
            jVar.j("app_version", mapJ.get(NativeUnifiedADAppInfoImpl.Keys.VERSION_NAME));
        }
        if (mapJ.containsKey("version_code")) {
            try {
                jVar.j("crash_version_code", Integer.valueOf(Integer.parseInt(mapJ.get("version_code").toString())));
            } catch (Exception unused) {
                jVar.j("crash_version_code", mapJ.get("version_code"));
            }
        }
        if (mapJ.containsKey("update_version_code")) {
            try {
                jVar.j("crash_update_version_code", Integer.valueOf(Integer.parseInt(mapJ.get("update_version_code").toString())));
            } catch (Exception unused2) {
                jVar.j("crash_update_version_code", mapJ.get("update_version_code"));
            }
        }
    }

    public com.bytedance.j.xt.cw.j j(com.bytedance.j.xt.cw.j jVar) {
        if (jVar == null) {
            jVar = new com.bytedance.j.xt.cw.j();
        }
        xt(jVar);
        up(jVar);
        return jVar;
    }

    protected boolean j() {
        return true;
    }

    protected void r(com.bytedance.j.xt.cw.j jVar) {
        jVar.xt(com.bytedance.j.xt.up.r.j(tl.up().r(), tl.up().up()));
    }

    void xt(com.bytedance.j.xt.cw.j jVar) {
        xt xtVar;
        if (xt() && (xtVar = this.r) != null) {
            jVar.j(xtVar);
        }
        jVar.j(tl.m());
        xt xtVar2 = this.r;
        jVar.j("is_background", Boolean.valueOf((xtVar2 == null || !xtVar2.cw()) && !com.bytedance.j.xt.tl.j.j(this.xt)));
        jVar.j(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID, Integer.valueOf(Process.myPid()));
        jVar.j("battery", Integer.valueOf(this.up.j()));
        jVar.j(this.cw.up());
        jVar.xt(tl.g());
        jVar.j(tl.oq(), tl.qv());
        jVar.j(this.cw.m());
        jVar.j(az.j(this.xt));
        if (j()) {
            r(jVar);
        }
        jVar.j(this.cw.r());
        String strAe = tl.ae();
        if (strAe != null) {
            jVar.j("business", strAe);
        }
        if (tl.tl()) {
            jVar.j("is_mp", (Object) 1);
        }
        jVar.cw(tl.xt().j());
        jVar.j("crash_uuid", UUID.randomUUID().toString());
    }

    protected boolean xt() {
        return true;
    }
}
