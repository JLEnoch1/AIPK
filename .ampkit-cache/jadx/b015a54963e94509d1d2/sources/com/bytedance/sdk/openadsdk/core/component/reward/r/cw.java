package com.bytedance.sdk.openadsdk.core.component.reward.r;

import android.text.TextUtils;
import android.view.View;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity;
import com.bytedance.sdk.openadsdk.core.component.reward.cw.xt;
import com.bytedance.sdk.openadsdk.core.component.reward.draw.cw;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class cw extends com.bytedance.sdk.openadsdk.core.component.reward.r.j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8131c;
    private int ed;
    private int gx;
    private final AtomicBoolean n;
    private final AtomicBoolean nd;
    private com.bytedance.sdk.openadsdk.core.component.reward.draw.up rh;
    private final List<com.bytedance.sdk.openadsdk.core.component.reward.draw.xt> rn;
    private int uf;
    private int wq;

    public interface j {
        Map<String, Object> cw();

        void j();

        void j(int i);

        void r();

        void xt();
    }

    public cw(TTBaseVideoActivity tTBaseVideoActivity, n nVar) {
        super(tTBaseVideoActivity, nVar);
        this.rn = new ArrayList();
        this.wq = 0;
        this.uf = 0;
        this.ed = 0;
        this.f8131c = 0;
        this.gx = 0;
        this.n = new AtomicBoolean(false);
        this.nd = new AtomicBoolean(false);
    }

    private void aq() {
        boolean z;
        boolean z2 = Math.max(0, this.gq.up() - ch()) == 0;
        int iR = z.r(this.xt);
        int iUp = z.up(this.xt);
        int iM = m(false);
        String str = "领取成功";
        if (iR == 0) {
            if (iM > 0) {
                str = iM + "s后可领取奖励";
            }
            z = true;
        } else {
            if (iM > 0) {
                str = iM + "s";
            }
            z = false;
        }
        xt(m(true));
        this.mi.j(z, str, (z2 && iUp == 1) ? "跳过" : null, z2 && iUp == 0, z2);
    }

    private void kc() {
        com.bytedance.sdk.openadsdk.core.component.reward.draw.up upVar = this.rh;
        if (upVar == null || !upVar.ed()) {
            int iR = this.rn.get(this.ed).r();
            if (iR > 0) {
                this.wq += iR;
            }
            if ((z.cw(this.xt) <= this.uf) && !this.n.get()) {
                this.j.r(0);
                this.j.qv();
                this.n.set(true);
            }
            int i = this.uf;
            if (i < this.wq) {
                this.uf = i + 1;
            }
        }
    }

    private void rr() {
        if (this.gq.cw() <= z.tl(this.xt) || this.nd.get() || zz() == null) {
            return;
        }
        zz().up();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st() {
        com.bykv.vk.openvk.component.video.api.cw.r rVarQv;
        com.bytedance.sdk.openadsdk.core.component.reward.draw.up upVar = this.rh;
        n nVarJ = null;
        com.bykv.vk.openvk.component.video.api.r.cw cwVarUf = upVar != null ? upVar.uf() : null;
        com.bytedance.sdk.openadsdk.core.component.reward.draw.xt xtVar = this.rn.get(this.ed);
        if (xtVar != null) {
            nVarJ = xtVar.j();
            rVarQv = xtVar.qv();
        } else {
            rVarQv = null;
        }
        this.kt.j(nVarJ, cwVarUf, rVarQv);
        this.kt.xt(this.j.ae());
    }

    public static int xt(n nVar) {
        return 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.bytedance.sdk.openadsdk.core.component.reward.layout.r zz() {
        com.bytedance.sdk.openadsdk.core.component.reward.layout.xt xtVar = this.g;
        if (xtVar instanceof com.bytedance.sdk.openadsdk.core.component.reward.layout.r) {
            return (com.bytedance.sdk.openadsdk.core.component.reward.layout.r) xtVar;
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public void az() {
        super.az();
        List<com.bytedance.sdk.openadsdk.core.component.reward.draw.xt> list = this.rn;
        if (list != null) {
            Iterator<com.bytedance.sdk.openadsdk.core.component.reward.draw.xt> it = list.iterator();
            while (it.hasNext()) {
                it.next().g();
            }
        }
        if (zz() != null) {
            zz().cw().r();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.xt
    public boolean e() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    protected int ed() {
        return z.cw(this.xt) - this.uf;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public void f() {
        if (this.tj.rn()) {
            return;
        }
        try {
            com.bytedance.sdk.openadsdk.core.component.reward.draw.up upVar = (com.bytedance.sdk.openadsdk.core.component.reward.draw.up) zz().xt().cw(this.f8131c);
            if (upVar != null) {
                upVar.l();
            }
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.vl.cw("cubic  resume exception:" + e.getMessage());
        }
        super.f();
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.xt
    public void ff() {
        this.mi.j(true);
        this.mi.xt(this.xt.xa());
        this.mi.cw(true);
        this.mi.up(true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    protected int gx() {
        return this.uf;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.xt
    protected void k() {
        aq();
        kc();
        rr();
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public boolean m() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public int p() {
        return xt(this.xt);
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.xt
    public boolean q() {
        return this.xt.tz() == 2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.xt
    public boolean qb() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public void tj() {
        super.tj();
        try {
            com.bytedance.sdk.openadsdk.core.component.reward.draw.up upVar = (com.bytedance.sdk.openadsdk.core.component.reward.draw.up) zz().xt().cw(this.f8131c);
            if (upVar != null) {
                upVar.a();
            }
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.vl.cw("cubic pause exception:" + e.getMessage());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public void x() {
        super.x();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(MapBundleKey.MapObjKey.OBJ_SL_VISI, false);
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
        this.tj.j(jSONObject);
        tj();
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    protected int ae(boolean z) {
        return z ? ed() : z.ae(this.xt) - this.uf;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public View g() {
        return com.bytedance.sdk.openadsdk.res.up.g(this.j);
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public void tl() {
        super.tl();
        this.rn.add(new com.bytedance.sdk.openadsdk.core.component.reward.draw.xt(this.j, this.xt, this.vl, q(), true));
        try {
            JSONArray jSONArray = new JSONArray(this.xt.kg());
            for (int i = 0; i < jSONArray.length(); i++) {
                this.rn.add(new com.bytedance.sdk.openadsdk.core.component.reward.draw.xt(this.j, com.bytedance.sdk.openadsdk.core.j.j(jSONArray.getJSONObject(i)), this.vl, q(), false));
            }
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
        Iterator<com.bytedance.sdk.openadsdk.core.component.reward.draw.xt> it = this.rn.iterator();
        while (it.hasNext()) {
            it.next().j(this.jy);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j, com.bytedance.sdk.openadsdk.core.component.reward.r.xt
    protected void cw() {
        this.g.cw(true);
        if (zz() != null) {
            zz().cw().j(this.rn);
            zz().r().j(new cw.j() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.r.cw.1
                @Override // com.bytedance.sdk.openadsdk.core.component.reward.draw.cw.j
                public void j() {
                    cw.this.ed = 0;
                    j((com.bytedance.sdk.openadsdk.core.component.reward.draw.up) cw.this.zz().xt().cw(0));
                    cw.this.st();
                    if (cw.this.rn.size() > 0) {
                        ((com.bytedance.sdk.openadsdk.core.component.reward.draw.xt) cw.this.rn.get(1)).ae();
                    }
                    cw.this.j.xt(false, true);
                }

                @Override // com.bytedance.sdk.openadsdk.core.component.reward.draw.cw.j
                public void j(boolean z, int i, boolean z2) {
                    int i2 = cw.this.f8131c;
                    if (cw.this.rh != null) {
                        cw.this.j.b().j(z, i2 + 1, cw.this.rh.la());
                    }
                    cw.this.f8131c = i;
                    cw cwVar = cw.this;
                    cwVar.gx = Math.max(cwVar.gx, i + 1);
                    cw cwVar2 = cw.this;
                    cwVar2.ed = i % cwVar2.rn.size();
                    j((com.bytedance.sdk.openadsdk.core.component.reward.draw.up) cw.this.zz().xt().cw(i));
                    cw.this.zz().m();
                    cw.this.nd.set(true);
                }

                @Override // com.bytedance.sdk.openadsdk.core.component.reward.draw.cw.j
                public void j(boolean z, int i) {
                    com.bytedance.sdk.openadsdk.core.component.reward.draw.up upVar = (com.bytedance.sdk.openadsdk.core.component.reward.draw.up) cw.this.zz().xt().cw(i);
                    if (upVar != null) {
                        upVar.xt(false);
                    }
                }

                private void j(com.bytedance.sdk.openadsdk.core.component.reward.draw.up upVar) {
                    if (upVar != null) {
                        cw.this.rh = upVar;
                        cw.this.rh.xt(true);
                        cw.this.rh.j(new j() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.r.cw.1.1
                            @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.cw.j
                            public Map<String, Object> cw() {
                                return cw.this.j.ae();
                            }

                            @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.cw.j
                            public void j() {
                                cw cwVar = cw.this;
                                cwVar.i = true;
                                cwVar.zz().j(false);
                            }

                            @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.cw.j
                            public void r() {
                                if (!z.m(cw.this.xt) || cw.this.zz() == null) {
                                    return;
                                }
                                cw.this.zz().xt().xt(cw.this.f8131c + 1);
                            }

                            @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.cw.j
                            public void xt() {
                                cw cwVar = cw.this;
                                cwVar.i = false;
                                cwVar.zz().j(true);
                            }

                            @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.cw.j
                            public void j(int i) {
                                cw.this.wq += i;
                                cw.this.uf += i;
                            }
                        });
                        cw.this.i = upVar.ed();
                        cw.this.zz().j(!upVar.c());
                    } else {
                        cw.this.i = false;
                    }
                    cw.this.st();
                }
            });
        }
        s();
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public void up(boolean z) {
        super.up(z);
        com.bytedance.sdk.openadsdk.core.component.reward.draw.up upVar = this.rh;
        if (upVar != null) {
            upVar.cw(z);
        }
        Iterator<com.bytedance.sdk.openadsdk.core.component.reward.draw.xt> it = this.rn.iterator();
        while (it.hasNext()) {
            it.next().j(z);
        }
    }

    public static boolean j(n nVar) {
        return (nVar == null || !z.j(nVar) || TextUtils.isEmpty(nVar.kg())) ? false : true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public com.bytedance.sdk.openadsdk.core.component.reward.layout.xt j(boolean z) {
        com.bytedance.sdk.openadsdk.core.component.reward.layout.r rVar = new com.bytedance.sdk.openadsdk.core.component.reward.layout.r(this.j, this.xt, z);
        float f = this.up;
        float f2 = this.m;
        float[] fArrMi = {f, f2};
        if (f < 10.0f || f2 < 10.0f) {
            fArrMi = mi();
        }
        rVar.j(fArrMi);
        this.g = rVar;
        return rVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public xt.j j(final com.bytedance.sdk.openadsdk.core.component.reward.cw.oq oqVar) {
        this.j.gx();
        com.bytedance.sdk.openadsdk.core.component.reward.cw.up upVar = new com.bytedance.sdk.openadsdk.core.component.reward.cw.up(this.j, this.xt);
        upVar.j(c());
        return upVar.xt(new com.bytedance.sdk.openadsdk.core.component.reward.cw.oq() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.r.cw.2
            @Override // com.bytedance.sdk.openadsdk.core.component.reward.cw.oq
            public void cw() {
                super.cw();
                com.bytedance.sdk.openadsdk.core.component.reward.cw.oq oqVar2 = oqVar;
                if (oqVar2 != null) {
                    oqVar2.cw();
                }
                cw.this.j.n();
                if (cw.this.zz() != null) {
                    cw.this.zz().xt().xt(cw.this.f8131c + 1);
                }
                cw.this.j.b().j("reward_retain_dialog_next", 0, "");
            }

            @Override // com.bytedance.sdk.openadsdk.core.component.reward.cw.oq
            public void j() {
                super.j();
                com.bytedance.sdk.openadsdk.core.component.reward.cw.oq oqVar2 = oqVar;
                if (oqVar2 != null) {
                    oqVar2.j();
                }
                cw.this.j.n();
            }

            @Override // com.bytedance.sdk.openadsdk.core.component.reward.cw.oq
            public void xt() {
                com.bytedance.sdk.openadsdk.core.component.reward.cw.oq oqVar2 = oqVar;
                if (oqVar2 != null) {
                    oqVar2.xt();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public void j(Map<String, Object> map) {
        super.j(map);
        map.put("group_pos", Integer.valueOf(this.f8131c + 1));
        com.bytedance.sdk.openadsdk.core.component.reward.draw.up upVar = this.rh;
        if (upVar != null) {
            map.put("duration", Long.valueOf(upVar.la()));
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public void j(JSONObject jSONObject) {
        super.j(jSONObject);
        try {
            jSONObject.put("group_pos", this.ed + 1);
            jSONObject.put("duration", this.rh.la());
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public void j(View view) {
        super.j(view);
        this.rh.j(view);
    }
}
