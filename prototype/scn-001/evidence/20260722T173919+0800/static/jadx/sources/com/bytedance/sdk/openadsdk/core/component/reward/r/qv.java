package com.bytedance.sdk.openadsdk.core.component.reward.r;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity;
import com.bytedance.sdk.openadsdk.core.component.reward.cw.xt;
import com.bytedance.sdk.openadsdk.core.kt.ws;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.l;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class qv extends j {
    private final List<com.bytedance.sdk.openadsdk.core.component.reward.swiper.j> rn;
    private int wq;

    public qv(TTBaseVideoActivity tTBaseVideoActivity, n nVar) {
        super(tTBaseVideoActivity, nVar);
        this.rn = new ArrayList();
        this.wq = 0;
    }

    private com.bytedance.sdk.openadsdk.core.component.reward.layout.oq aq() {
        com.bytedance.sdk.openadsdk.core.component.reward.layout.xt xtVar = this.g;
        if (xtVar instanceof com.bytedance.sdk.openadsdk.core.component.reward.layout.oq) {
            return (com.bytedance.sdk.openadsdk.core.component.reward.layout.oq) xtVar;
        }
        return null;
    }

    public static boolean j(n nVar) {
        if (nVar == null || !l.j(nVar)) {
            return false;
        }
        if (!com.bytedance.sdk.openadsdk.core.ws.r.j(String.valueOf(uf.g(nVar)))) {
            return true;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cid", nVar.so());
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
        ws.j().j(nVar, "refresh_max", jSONObject);
        com.bytedance.sdk.openadsdk.core.jy.cw.ae(nVar, uf.xt(nVar), "refresh_max", null);
        return false;
    }

    private int rr() {
        int iUp;
        com.bytedance.sdk.openadsdk.core.component.reward.swiper.j jVar;
        n nVarJ;
        l lVarNg;
        com.bytedance.sdk.openadsdk.core.component.reward.layout.oq oqVar = (com.bytedance.sdk.openadsdk.core.component.reward.layout.oq) this.g;
        if (oqVar == null || (iUp = oqVar.up()) < 0 || iUp >= this.rn.size() || (jVar = this.rn.get(iUp)) == null || (nVarJ = jVar.j()) == null || (lVarNg = nVarJ.ng()) == null) {
            return 0;
        }
        return lVarNg.cw();
    }

    public static int xt(n nVar) {
        return 11;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    protected int ae(boolean z) {
        return z ? ed() : z.ae(this.xt) - this.wq;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public void az() {
        super.az();
        this.g.oq();
        List<com.bytedance.sdk.openadsdk.core.component.reward.swiper.j> list = this.rn;
        if (list != null) {
            Iterator<com.bytedance.sdk.openadsdk.core.component.reward.swiper.j> it = list.iterator();
            while (it.hasNext()) {
                it.next().g();
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j, com.bytedance.sdk.openadsdk.core.component.reward.r.xt
    protected void cw() {
        this.g.cw(true);
        if (aq() != null) {
            aq().j(this.rn);
        }
        this.j.xt(false, true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.xt
    public boolean e() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    protected int ed() {
        return z.cw(this.xt) - this.wq;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public void f() {
        super.f();
        ((com.bytedance.sdk.openadsdk.core.component.reward.layout.oq) this.g).cw();
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.xt
    public void ff() {
        this.mi.j(false);
        this.mi.xt(false);
        this.mi.up(false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public View g() {
        FrameLayout frameLayout = new FrameLayout(this.j);
        frameLayout.setId(2114387959);
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        frameLayout.setBackgroundColor(0);
        return frameLayout;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public void gq() {
        super.gq();
        com.bytedance.sdk.openadsdk.core.component.reward.layout.xt xtVar = this.g;
        if (xtVar instanceof com.bytedance.sdk.openadsdk.core.component.reward.layout.oq) {
            ((com.bytedance.sdk.openadsdk.core.component.reward.layout.oq) xtVar).r();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    protected int gx() {
        return this.wq;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.xt
    protected void k() {
    }

    public void kc() {
        ((com.bytedance.sdk.openadsdk.core.component.reward.layout.oq) this.g).m();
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
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.xt
    public boolean qb() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public void tj() {
        super.tj();
        ((com.bytedance.sdk.openadsdk.core.component.reward.layout.oq) this.g).xt();
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public void tl() {
        super.tl();
        com.bytedance.sdk.openadsdk.core.component.reward.swiper.j jVar = new com.bytedance.sdk.openadsdk.core.component.reward.swiper.j(this.j, this.xt, this.vl, q(), true);
        jVar.j(this.jy);
        this.rn.add(jVar);
        if (l.xt(this.xt)) {
            try {
                JSONArray jSONArray = new JSONArray(this.xt.kg());
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < jSONArray.length(); i++) {
                    arrayList.add(com.bytedance.sdk.openadsdk.core.j.j(jSONArray.getJSONObject(i)));
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(this.xt);
                arrayList2.addAll(arrayList);
                if (l.j(arrayList2)) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        com.bytedance.sdk.openadsdk.core.component.reward.swiper.j jVar2 = new com.bytedance.sdk.openadsdk.core.component.reward.swiper.j(this.j, (n) arrayList.get(i2), this.vl, q(), false);
                        jVar2.j(this.jy);
                        this.rn.add(jVar2);
                    }
                }
            } catch (JSONException e) {
                com.bytedance.sdk.component.utils.vl.j(e);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public void up(boolean z) {
        super.up(z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public void ws() {
        super.ws();
        ((com.bytedance.sdk.openadsdk.core.component.reward.layout.oq) this.g).xt();
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public void x() {
        super.x();
        com.bytedance.sdk.openadsdk.core.component.reward.layout.xt xtVar = this.g;
        if (xtVar instanceof com.bytedance.sdk.openadsdk.core.component.reward.layout.oq) {
            ((com.bytedance.sdk.openadsdk.core.component.reward.layout.oq) xtVar).oq();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public void xt(boolean z) {
        super.xt(z);
        ((com.bytedance.sdk.openadsdk.core.component.reward.layout.oq) this.g).cw();
    }

    public void zz() {
        ((com.bytedance.sdk.openadsdk.core.component.reward.layout.oq) this.g).r();
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public void xt(Map<String, Object> map) {
        super.xt(map);
        map.put("refresh_num", Integer.valueOf(rr()));
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public com.bytedance.sdk.openadsdk.core.component.reward.layout.xt j(boolean z) {
        com.bytedance.sdk.openadsdk.core.component.reward.layout.oq oqVar = new com.bytedance.sdk.openadsdk.core.component.reward.layout.oq(this.j, this.xt, z);
        oqVar.j(new float[]{this.up, this.m});
        this.g = oqVar;
        return oqVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public xt.j j(final com.bytedance.sdk.openadsdk.core.component.reward.cw.oq oqVar) {
        this.j.gx();
        com.bytedance.sdk.openadsdk.core.component.reward.cw.up upVar = new com.bytedance.sdk.openadsdk.core.component.reward.cw.up(this.j, this.xt);
        upVar.j(c());
        return upVar.xt(new com.bytedance.sdk.openadsdk.core.component.reward.cw.oq() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.r.qv.1
            @Override // com.bytedance.sdk.openadsdk.core.component.reward.cw.oq
            public void cw() {
                super.cw();
                com.bytedance.sdk.openadsdk.core.component.reward.cw.oq oqVar2 = oqVar;
                if (oqVar2 != null) {
                    oqVar2.cw();
                }
                qv.this.j.n();
                qv.this.j.b().j("reward_retain_dialog_next", 0, "");
            }

            @Override // com.bytedance.sdk.openadsdk.core.component.reward.cw.oq
            public void j() {
                super.j();
                com.bytedance.sdk.openadsdk.core.component.reward.cw.oq oqVar2 = oqVar;
                if (oqVar2 != null) {
                    oqVar2.j();
                }
                qv.this.j.n();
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
        map.put("refresh_num", Integer.valueOf(rr()));
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public void j(JSONObject jSONObject) {
        super.j(jSONObject);
        try {
            jSONObject.put("refresh_num", rr());
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public void j(View view) {
        super.j(view);
    }
}
