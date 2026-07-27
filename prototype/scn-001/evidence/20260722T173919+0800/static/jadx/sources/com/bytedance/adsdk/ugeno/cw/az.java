package com.bytedance.adsdk.ugeno.cw;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.adsdk.ugeno.cw.g;
import com.bytedance.adsdk.ugeno.xt.j;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class az {
    private kt ae;
    private boolean av;
    private com.bytedance.adsdk.ugeno.up.j.j az;
    private com.bytedance.adsdk.ugeno.xt.cw<View> cw;
    private qv f;
    private g g;
    private List<String> i;
    private Context j;
    private float kt;
    private f m;
    private m mi;
    private String oq;
    private ws qv;
    private oq r;
    private float tj;
    private mi tl;
    private w up;
    private JSONObject vl;
    private tl w;
    private JSONObject xt;
    private boolean jy = true;
    private boolean ws = false;

    public az(Context context) {
        this.j = context;
    }

    private void cw(com.bytedance.adsdk.ugeno.xt.cw cwVar) {
        try {
            if (!cwVar.p() || cwVar.l() == null || cwVar.l().m() == null) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("i18n", cwVar.l().m());
            this.xt.put("xNode", jSONObject);
        } catch (Exception unused) {
        }
    }

    public void j(String str, ws wsVar) {
        this.qv = wsVar;
        this.oq = str;
        if (wsVar != null) {
            this.xt = wsVar.j();
        }
    }

    public com.bytedance.adsdk.ugeno.xt.cw<View> xt(g.j jVar, com.bytedance.adsdk.ugeno.xt.cw<View> cwVar) {
        List<g.j> listCw;
        j.C0206j c0206jTl = null;
        if (!g.r(jVar)) {
            return null;
        }
        tl tlVar = this.w;
        if (tlVar != null) {
            tlVar.xt(jVar);
        }
        String strCw = jVar.cw();
        xt xtVarJ = r.j(strCw);
        if (xtVarJ == null) {
            this.av = true;
            if (this.i == null) {
                this.i = new ArrayList();
            }
            this.i.add(strCw);
            return null;
        }
        com.bytedance.adsdk.ugeno.xt.cw cwVarJ = xtVarJ.j(this.j);
        if (cwVarJ == null) {
            return null;
        }
        cwVarJ.ae(com.bytedance.adsdk.ugeno.r.xt.j(jVar.j(), this.xt));
        cwVarJ.tl(strCw);
        cwVarJ.cw(jVar.r());
        cwVarJ.j(jVar);
        cwVarJ.j(this.qv);
        if (cwVar instanceof com.bytedance.adsdk.ugeno.xt.j) {
            com.bytedance.adsdk.ugeno.xt.j jVar2 = (com.bytedance.adsdk.ugeno.xt.j) cwVar;
            cwVarJ.j(jVar2);
            c0206jTl = jVar2.tl();
        }
        Iterator<String> itKeys = jVar.r().keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strJ = com.bytedance.adsdk.ugeno.r.xt.j(jVar.r().optString(next), this.xt);
            cwVarJ.j(next, strJ);
            if (c0206jTl != null) {
                c0206jTl.j(this.j, next, strJ);
            }
        }
        if (cwVarJ instanceof com.bytedance.adsdk.ugeno.xt.j) {
            List<g.j> listUp = jVar.up();
            if (listUp == null || listUp.size() <= 0) {
                if (TextUtils.equals(cwVarJ.gq(), "RecyclerLayout") && (listCw = this.g.cw()) != null && listCw.size() > 0) {
                    Iterator<g.j> it = listCw.iterator();
                    while (it.hasNext()) {
                        com.bytedance.adsdk.ugeno.xt.cw<View> cwVarXt = xt(it.next(), cwVarJ);
                        if (cwVarXt != null && cwVarXt.ed()) {
                            ((com.bytedance.adsdk.ugeno.xt.j) cwVarJ).j(cwVarXt);
                        }
                    }
                }
                return cwVarJ;
            }
            if (TextUtils.equals(cwVarJ.gq(), "Swiper") && listUp.size() != 1) {
                com.bytedance.sdk.component.utils.vl.r("UGTemplateEngine", "Swiper must be only one widget");
            }
            Iterator<g.j> it2 = listUp.iterator();
            while (it2.hasNext()) {
                com.bytedance.adsdk.ugeno.xt.cw<View> cwVarXt2 = xt(it2.next(), cwVarJ);
                if (cwVarXt2 != null && cwVarXt2.ed()) {
                    ((com.bytedance.adsdk.ugeno.xt.j) cwVarJ).j(cwVarXt2);
                }
            }
        }
        if (c0206jTl != null) {
            cwVarJ.j(c0206jTl.j());
        }
        this.cw = cwVarJ;
        return cwVarJ;
    }

    public com.bytedance.adsdk.ugeno.xt.cw<View> j(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        this.xt = jSONObject2;
        f fVar = this.m;
        if (fVar != null) {
            fVar.j();
        }
        g gVar = new g(jSONObject, jSONObject2, jSONObject3);
        this.g = gVar;
        gVar.j(this.kt, this.tj);
        this.az = new com.bytedance.adsdk.ugeno.up.j.j();
        w wVar = this.up;
        if (wVar instanceof com.bytedance.adsdk.ugeno.cw.j.xt) {
            ((com.bytedance.adsdk.ugeno.cw.j.xt) wVar).j(this.g.xt());
        }
        this.cw = j(this.g.j(), (com.bytedance.adsdk.ugeno.xt.cw<View>) null);
        qv qvVar = this.f;
        if (qvVar != null) {
            qvVar.xt();
            if (this.f.cw()) {
                this.f.j(this.tl);
            }
            this.f.j(this.m);
        }
        f fVar2 = this.m;
        if (fVar2 != null) {
            fVar2.xt();
            this.cw.j(this.m);
            this.m.cw();
        }
        xt(this.cw);
        if (this.m != null) {
            tj tjVar = new tj();
            tjVar.j(0);
            tjVar.j(this.cw);
            this.m.j(tjVar);
        }
        return this.cw;
    }

    public com.bytedance.adsdk.ugeno.xt.cw<View> j(g.j jVar, com.bytedance.adsdk.ugeno.xt.cw<View> cwVar) {
        List<g.j> listCw;
        j.C0206j c0206jTl = null;
        if (!g.r(jVar)) {
            return null;
        }
        tl tlVar = this.w;
        if (tlVar != null) {
            tlVar.j(jVar);
        }
        String strCw = jVar.cw();
        xt xtVarJ = r.j(strCw);
        xt xtVar = xtVarJ;
        if (xtVarJ == null) {
            this.av = true;
            if (this.i == null) {
                this.i = new ArrayList();
            }
            this.i.add(strCw);
            strCw = "View";
            jVar.j("View");
            xt xtVarJ2 = r.j("View");
            xtVar = xtVarJ2;
            if (xtVarJ2 == null) {
                return null;
            }
        }
        com.bytedance.adsdk.ugeno.xt.cw cwVarJ = xtVar.j(this.j);
        if (cwVarJ == null) {
            return null;
        }
        JSONObject jSONObjectR = jVar.r();
        cwVarJ.ae(com.bytedance.adsdk.ugeno.r.xt.j(jVar.j(), this.xt));
        cwVarJ.tl(strCw);
        cwVarJ.cw(jSONObjectR);
        cwVarJ.j(jVar);
        cwVarJ.xt(this.xt);
        g gVar = this.g;
        if (gVar == null) {
            cwVarJ.cw(true);
        } else {
            cwVarJ.cw(gVar.r());
        }
        cwVarJ.j(this.qv);
        cwVarJ.j(this.az);
        Iterator<String> itKeys = jSONObjectR.keys();
        if (cwVar instanceof com.bytedance.adsdk.ugeno.xt.j) {
            com.bytedance.adsdk.ugeno.xt.j jVar2 = (com.bytedance.adsdk.ugeno.xt.j) cwVar;
            c0206jTl = jVar2.tl();
            cwVarJ.j(jVar2);
        }
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strJ = com.bytedance.adsdk.ugeno.r.xt.j(jSONObjectR.optString(next), this.xt);
            cwVarJ.j(next, strJ);
            qv qvVar = this.f;
            if (qvVar != null) {
                qvVar.j(next, strJ);
            }
            if (c0206jTl != null) {
                c0206jTl.j(this.j, next, strJ);
            }
        }
        if (c0206jTl != null) {
            cwVarJ.j(c0206jTl.j());
        }
        if (cwVarJ instanceof com.bytedance.adsdk.ugeno.xt.j) {
            List<g.j> listUp = jVar.up();
            if (listUp != null && listUp.size() > 0) {
                if (TextUtils.equals(cwVarJ.gq(), "Swiper") && listUp.size() != 1) {
                    com.bytedance.sdk.component.utils.vl.r("UGTemplateEngine", "Swiper must be only one widget");
                }
                try {
                    Collections.sort(listUp, new Comparator<g.j>() { // from class: com.bytedance.adsdk.ugeno.cw.az.1
                        @Override // java.util.Comparator
                        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                        public int compare(g.j jVar3, g.j jVar4) {
                            return jVar3.r().optInt("order", 0) - jVar4.r().optInt("order", 0);
                        }
                    });
                } catch (Throwable unused) {
                }
                Iterator<g.j> it = listUp.iterator();
                while (it.hasNext()) {
                    com.bytedance.adsdk.ugeno.xt.cw<View> cwVarJ2 = j(it.next(), (com.bytedance.adsdk.ugeno.xt.cw<View>) cwVarJ);
                    if (cwVarJ2 != null && !cwVarJ2.e()) {
                        ((com.bytedance.adsdk.ugeno.xt.j) cwVarJ).j(cwVarJ2, cwVarJ2.a());
                    }
                }
            } else {
                if (TextUtils.equals(cwVarJ.gq(), "RecyclerLayout") && (listCw = this.g.cw()) != null && listCw.size() > 0) {
                    Iterator<g.j> it2 = listCw.iterator();
                    while (it2.hasNext()) {
                        com.bytedance.adsdk.ugeno.xt.cw<View> cwVarJ3 = j(it2.next(), (com.bytedance.adsdk.ugeno.xt.cw<View>) cwVarJ);
                        if (cwVarJ3 != null && cwVarJ3.ed()) {
                            ((com.bytedance.adsdk.ugeno.xt.j) cwVarJ).j(cwVarJ3);
                        }
                    }
                }
                return cwVarJ;
            }
        }
        this.cw = cwVarJ;
        return cwVarJ;
    }

    public void xt(JSONObject jSONObject) {
        f fVar = this.m;
        if (fVar != null) {
            fVar.cw();
        }
        this.xt = jSONObject;
        j(this.cw, jSONObject);
        xt(this.cw);
        if (this.m != null) {
            tj tjVar = new tj();
            tjVar.j(0);
            tjVar.j(this.cw);
            this.m.j(tjVar);
        }
    }

    private void xt(com.bytedance.adsdk.ugeno.xt.cw<View> cwVar) {
        List<com.bytedance.adsdk.ugeno.xt.cw<View>> listAe;
        if (cwVar == null) {
            return;
        }
        JSONObject jSONObjectX = cwVar.x();
        Iterator<String> itKeys = jSONObjectX.keys();
        com.bytedance.adsdk.ugeno.xt.j jVarH = cwVar.h();
        j.C0206j c0206jTl = jVarH != null ? jVarH.tl() : null;
        cw(cwVar);
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strJ = com.bytedance.adsdk.ugeno.r.xt.j(jSONObjectX.optString(next), this.xt);
            cwVar.j(next, strJ);
            if (c0206jTl != null) {
                c0206jTl.j(this.j, next, strJ);
            }
        }
        cwVar.j(this.r);
        cwVar.j(this.up);
        cwVar.j(this.ae);
        qv qvVar = this.f;
        if (qvVar != null) {
            cwVar.j(qvVar);
        }
        m mVar = this.mi;
        if (mVar != null) {
            cwVar.j(mVar);
        }
        if ((cwVar instanceof com.bytedance.adsdk.ugeno.xt.j) && (listAe = ((com.bytedance.adsdk.ugeno.xt.j) cwVar).ae()) != null && listAe.size() > 0) {
            Iterator<com.bytedance.adsdk.ugeno.xt.cw<View>> it = listAe.iterator();
            while (it.hasNext()) {
                xt(it.next());
            }
        }
        if (c0206jTl != null) {
            cwVar.j(c0206jTl.j());
        }
        cwVar.xt();
    }

    public List<String> xt() {
        return this.i;
    }

    public com.bytedance.adsdk.ugeno.xt.cw<View> j(JSONObject jSONObject) {
        f fVar = this.m;
        if (fVar != null) {
            fVar.j();
        }
        g gVar = new g(jSONObject, this.xt);
        this.g = gVar;
        w wVar = this.up;
        if (wVar instanceof com.bytedance.adsdk.ugeno.cw.j.xt) {
            ((com.bytedance.adsdk.ugeno.cw.j.xt) wVar).j(gVar.xt());
        }
        this.cw = xt(this.g.j(), null);
        f fVar2 = this.m;
        if (fVar2 != null) {
            fVar2.xt();
            this.cw.j(this.m);
        }
        return this.cw;
    }

    public com.bytedance.adsdk.ugeno.xt.cw<View> j(g.j jVar) {
        com.bytedance.adsdk.ugeno.xt.cw<View> cwVarXt = xt(jVar, null);
        this.cw = cwVarXt;
        return cwVarXt;
    }

    public void j(com.bytedance.adsdk.ugeno.xt.cw cwVar) {
        List<com.bytedance.adsdk.ugeno.xt.cw<View>> listAe;
        if (cwVar == null) {
            return;
        }
        com.bytedance.adsdk.ugeno.xt.j jVarH = cwVar.h();
        if (jVarH != null) {
            j.C0206j c0206jTl = jVarH.tl();
            Iterator<String> itKeys = cwVar.x().keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String strJ = com.bytedance.adsdk.ugeno.r.xt.j(cwVar.x().optString(next), this.xt);
                cwVar.j(next, strJ);
                c0206jTl.j(this.j, next, strJ);
            }
            cwVar.j(c0206jTl.j());
        }
        if (!(cwVar instanceof com.bytedance.adsdk.ugeno.xt.j) || (listAe = ((com.bytedance.adsdk.ugeno.xt.j) cwVar).ae()) == null || listAe.size() <= 0) {
            return;
        }
        Iterator<com.bytedance.adsdk.ugeno.xt.cw<View>> it = listAe.iterator();
        while (it.hasNext()) {
            j(it.next());
        }
    }

    public void j(com.bytedance.adsdk.ugeno.xt.cw cwVar, JSONObject jSONObject) {
        if (cwVar == null) {
            return;
        }
        if (cwVar instanceof com.bytedance.adsdk.ugeno.xt.j) {
            cwVar.j(jSONObject);
            List<com.bytedance.adsdk.ugeno.xt.cw<View>> listAe = ((com.bytedance.adsdk.ugeno.xt.j) cwVar).ae();
            if (listAe == null || listAe.size() <= 0) {
                return;
            }
            Iterator<com.bytedance.adsdk.ugeno.xt.cw<View>> it = listAe.iterator();
            while (it.hasNext()) {
                j(it.next(), jSONObject);
            }
            return;
        }
        cwVar.j(jSONObject);
    }

    public void j(oq oqVar) {
        this.r = oqVar;
    }

    public void j(w wVar) {
        com.bytedance.adsdk.ugeno.cw.j.j jVarUp = com.bytedance.adsdk.ugeno.r.j().up();
        if (jVarUp == null) {
            this.up = wVar;
            return;
        }
        com.bytedance.adsdk.ugeno.cw.j.xt xtVarJ = jVarUp.j(wVar);
        if (xtVarJ == null) {
            this.up = wVar;
            return;
        }
        xtVarJ.j(this.vl);
        xtVarJ.j(this.jy);
        xtVarJ.xt(this.ws);
        g gVar = this.g;
        if (gVar != null) {
            xtVarJ.j(gVar.xt());
        }
        this.up = xtVarJ;
    }

    public void j(kt ktVar) {
        this.ae = ktVar;
    }

    public void j(com.bytedance.adsdk.ugeno.xt.cw cwVar, String str, Object... objArr) {
        List<com.bytedance.adsdk.ugeno.xt.cw<View>> listAe;
        if (cwVar == null) {
            return;
        }
        cwVar.j(str, objArr);
        if (!(cwVar instanceof com.bytedance.adsdk.ugeno.xt.j) || (listAe = ((com.bytedance.adsdk.ugeno.xt.j) cwVar).ae()) == null || listAe.isEmpty()) {
            return;
        }
        Iterator<com.bytedance.adsdk.ugeno.xt.cw<View>> it = listAe.iterator();
        while (it.hasNext()) {
            j(it.next(), str, objArr);
        }
    }

    public boolean j() {
        return this.av;
    }

    public void j(tl tlVar) {
        this.w = tlVar;
    }
}
