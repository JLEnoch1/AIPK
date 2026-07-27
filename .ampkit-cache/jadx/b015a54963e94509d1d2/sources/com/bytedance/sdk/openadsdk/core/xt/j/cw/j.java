package com.bytedance.sdk.openadsdk.core.xt.j.cw;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.l;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.oq;
import com.bytedance.sdk.openadsdk.core.tj.qv;
import com.bytedance.sdk.openadsdk.core.ws.r;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.HashMap;
import java.util.Map;
import xyz.adscope.amps.common.AMPSConstants;

/* JADX INFO: loaded from: classes3.dex */
public class j extends xt {
    protected String ae;
    protected Map<String, Object> m;
    private String qv;
    protected boolean tl;
    protected oq up;
    private com.bytedance.sdk.openadsdk.core.video.xt.xt vl;
    private int g = -1;
    private int oq = -1;
    private boolean jy = false;

    public j() {
    }

    private void m() {
        com.bytedance.sdk.component.r.j.xt xtVarJ = com.bytedance.sdk.openadsdk.core.xt.j();
        long jXt = xtVarJ.xt("click_to_live_duration", 0L);
        if (jXt == 0) {
            Map<String, Object> map = this.m;
            if (map != null) {
                map.remove("click_livead_duration");
                return;
            }
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - jXt;
        HashMap map2 = new HashMap();
        map2.put("click_livead_duration", Long.valueOf(jCurrentTimeMillis));
        j(map2);
        xtVarJ.xt("click_to_live_duration", 0L);
    }

    public String cw() {
        return this.qv;
    }

    public void j(boolean z) {
        this.jy = z;
    }

    protected oq r() {
        int i = this.g;
        if (i != -1) {
            this.g = -1;
        } else {
            i = -1;
        }
        float fM = ed.m(this.xt);
        int iTl = ed.tl(this.xt);
        float fAe = ed.ae(this.xt);
        View viewAe = this.cw.ae();
        View viewM = this.cw.m();
        return new oq.j().m(this.cw.ws()).up(this.cw.az()).r(this.cw.av()).cw(this.cw.i()).xt(this.cw.vl()).j(this.cw.jy()).xt(ed.j(viewAe)).j(ed.j(viewM)).cw(ed.cw(viewAe)).r(ed.cw(viewM)).cw(this.cw.xt()).r(this.cw.cw()).up(this.cw.r()).j(this.cw.oq()).xt(com.bytedance.sdk.openadsdk.core.oq.i().cw() ? 1 : 2).j(this.qv).j(fM).j(iTl).xt(fAe).m(i).ae(this.oq).tl(this.cw.mi()).up(this.cw.w()).j(this.cw.j()).j();
    }

    public Map<String, Object> up() {
        return this.m;
    }

    public void xt(boolean z) {
        this.tl = z;
    }

    public void j(String str) {
        this.ae = str;
    }

    public void xt() {
        this.oq = 1;
    }

    public void j() {
        this.g = 1;
    }

    public void xt(String str) {
        this.qv = str;
    }

    public void j(oq oqVar) {
        this.up = oqVar;
    }

    public j(n nVar, Context context) {
        this.j = nVar;
        this.xt = context;
        this.m = new HashMap();
    }

    @Override // com.bytedance.sdk.openadsdk.core.xt.j.cw.xt, com.bytedance.sdk.openadsdk.core.xt.j.j
    public int j(Map<String, Object> map, com.bytedance.sdk.openadsdk.core.xt.j.cw cwVar) {
        if (this.jy) {
            return 0;
        }
        com.bytedance.sdk.openadsdk.core.video.xt.xt xtVar = this.vl;
        if (xtVar != null && xtVar.qv() == 1) {
            return 0;
        }
        if (this.cw == null) {
            this.cw = new qv();
        }
        if ("splash_ad".equals(this.ae) || "cache_splash_ad".equals(this.ae) || "splash_ad_landingpage".equals(this.ae)) {
            this.g = this.g == 1 ? 1 : 0;
        }
        Object obj = map.get("convert_res");
        boolean zBooleanValue = obj instanceof Boolean ? ((Boolean) obj).booleanValue() : false;
        if (this.up == null) {
            this.up = r();
        }
        Object obj2 = map.get("is_reward_live");
        if (obj2 instanceof Boolean ? ((Boolean) obj2).booleanValue() : false) {
            m();
        }
        if (map.containsKey("reward_browse_banner_from")) {
            this.m.put("refer", MediationConstant.RIT_TYPE_BANNER);
        }
        if (l.j(this.j) && !r.j(String.valueOf(uf.g(this.j))) && this.j.ng() != null) {
            this.m.put("refresh_num", Integer.valueOf(this.j.ng().cw()));
        }
        Object obj3 = map.get("click_saas_action");
        if (obj3 != null && (obj3 instanceof Integer)) {
            this.m.put("click_saas_action", obj3);
        }
        Object obj4 = map.get("click_saas_area");
        if (obj3 != null && (obj3 instanceof Integer)) {
            this.m.put("click_saas_area", obj4);
        }
        j(true);
        com.bytedance.sdk.openadsdk.core.jy.cw.j(AMPSConstants.FrequencyEventType.FREQUENCY_EVENT_TYPE_CLICK, this.j, this.up, this.ae, zBooleanValue, this.m, this.cw.up() ? 1 : 2, this.tl);
        return 0;
    }

    public void j(Map<String, Object> map) {
        Map<String, Object> map2 = this.m;
        if (map2 == null) {
            this.m = map;
        } else {
            map2.putAll(map);
        }
    }

    public void j(com.bytedance.sdk.openadsdk.core.video.xt.xt xtVar) {
        this.vl = xtVar;
    }
}
