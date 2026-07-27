package com.bytedance.sdk.openadsdk.core.ugeno.component.xt;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.cw.az;
import com.bytedance.adsdk.ugeno.cw.g;
import com.bytedance.adsdk.ugeno.cw.kt;
import com.bytedance.adsdk.ugeno.cw.oq;
import com.bytedance.adsdk.ugeno.cw.w;
import com.bytedance.adsdk.ugeno.xt.j;
import com.bytedance.sdk.component.widget.recycler.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class up extends RecyclerView.j<RecyclerView.v> {
    private r ae;
    private Context cw;
    private oq g;
    private List<com.bytedance.sdk.openadsdk.core.ugeno.component.xt.cw> j;
    private Object m;
    private w oq;
    private kt qv;
    private com.bytedance.sdk.openadsdk.core.ugeno.component.xt.r r;
    private boolean tl = true;
    private cw up;
    private Map<Integer, g.j> xt;

    public interface cw {
    }

    public interface j {
        void J_();

        void K_();

        View cw();
    }

    public interface r {
        void j(RecyclerView.v vVar, int i);
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.ugeno.component.xt.up$up, reason: collision with other inner class name */
    public class C0360up extends RecyclerView.v implements j {
        com.bytedance.adsdk.ugeno.xt.cw i;
        az w;

        C0360up(View view) {
            super(view);
        }

        @Override // com.bytedance.sdk.openadsdk.core.ugeno.component.xt.up.j
        public void J_() {
            if (up.this.r != null) {
                up.this.r.xt(this.i);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.ugeno.component.xt.up.j
        public void K_() {
            if (up.this.r != null) {
                up.this.r.j(this.i);
            }
        }

        public com.bytedance.adsdk.ugeno.xt.cw a() {
            return this.i;
        }

        @Override // com.bytedance.sdk.openadsdk.core.ugeno.component.xt.up.j
        public View cw() {
            return this.i.g();
        }

        public void j(com.bytedance.adsdk.ugeno.xt.cw cwVar) {
            this.i = cwVar;
        }

        public void j(az azVar) {
            this.w = azVar;
        }
    }

    public class xt extends RecyclerView.v {
        public xt(View view) {
            super(view);
        }
    }

    public up(Context context) {
        this.cw = context;
    }

    public void j(Map<Integer, g.j> map) {
        this.xt = map;
    }

    public void j(List<com.bytedance.sdk.openadsdk.core.ugeno.component.xt.cw> list) {
        if (this.j == null) {
            this.j = new ArrayList();
        }
        this.j.addAll(list);
    }

    public void j(com.bytedance.sdk.openadsdk.core.ugeno.component.xt.r rVar) {
        this.r = rVar;
    }

    public void j(oq oqVar) {
        this.g = oqVar;
    }

    public void j(w wVar) {
        this.oq = wVar;
    }

    public void j(kt ktVar) {
        this.qv = ktVar;
    }

    public void j(cw cwVar) {
        this.up = cwVar;
    }

    @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.j
    public RecyclerView.v j(ViewGroup viewGroup, int i) {
        g.j jVar = this.xt.get(Integer.valueOf(i));
        az azVar = new az(this.cw);
        com.bytedance.adsdk.ugeno.xt.cw<View> cwVarJ = azVar.j(jVar);
        azVar.j(cwVarJ);
        if (cwVarJ != null) {
            cwVarJ.j(new ViewGroup.LayoutParams(cwVarJ.rn(), cwVarJ.wq()));
            C0360up c0360up = new C0360up(cwVarJ.g());
            c0360up.j((com.bytedance.adsdk.ugeno.xt.cw) cwVarJ);
            c0360up.j(azVar);
            return c0360up;
        }
        return new xt(new View(this.cw));
    }

    public void j(r rVar) {
        this.ae = rVar;
    }

    @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.j
    public int j(int i) {
        return this.j.get(i).xt();
    }

    @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.j
    public void j(RecyclerView.v vVar, int i, List<Object> list) {
        r rVar;
        if (list != null && !list.isEmpty()) {
            for (Object obj : list) {
                if (obj != null && this.m != null && TextUtils.equals(obj.toString(), this.m.toString()) && (rVar = this.ae) != null) {
                    rVar.j(vVar, i);
                }
            }
            return;
        }
        j(vVar, i);
    }

    @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.j
    public void j(RecyclerView.v vVar, int i) {
        com.bytedance.sdk.openadsdk.core.ugeno.component.xt.cw cwVar;
        com.bytedance.sdk.openadsdk.core.ugeno.component.xt.r rVar;
        if (vVar == null || (cwVar = this.j.get(i)) == null || !(vVar instanceof C0360up)) {
            return;
        }
        JSONObject jSONObjectJ = cwVar.j();
        C0360up c0360up = (C0360up) vVar;
        c0360up.i.j(new ViewGroup.LayoutParams(c0360up.i.rn(), c0360up.i.wq()));
        j(jSONObjectJ, c0360up.a());
        j(this.cw, jSONObjectJ, c0360up.a());
        if (i == 0 && (rVar = this.r) != null && this.tl) {
            this.tl = false;
            rVar.j(c0360up.i);
        }
    }

    @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.j
    public int j() {
        return this.j.size();
    }

    public void j(Object obj) {
        this.m = obj;
    }

    public void j(JSONObject jSONObject, com.bytedance.adsdk.ugeno.xt.cw cwVar) {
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
                j(jSONObject, it.next());
            }
            return;
        }
        cwVar.j(jSONObject);
    }

    public void j(Context context, JSONObject jSONObject, com.bytedance.adsdk.ugeno.xt.cw cwVar) {
        if (cwVar == null) {
            return;
        }
        if (cwVar instanceof com.bytedance.adsdk.ugeno.xt.j) {
            cwVar.j(this.g);
            cwVar.j(this.oq);
            cwVar.xt(true);
            cwVar.xt();
            List<com.bytedance.adsdk.ugeno.xt.cw<View>> listAe = ((com.bytedance.adsdk.ugeno.xt.j) cwVar).ae();
            if (listAe == null || listAe.size() <= 0) {
                return;
            }
            Iterator<com.bytedance.adsdk.ugeno.xt.cw<View>> it = listAe.iterator();
            while (it.hasNext()) {
                j(context, jSONObject, it.next());
            }
            return;
        }
        JSONObject jSONObjectX = cwVar.x();
        Iterator<String> itKeys = jSONObjectX.keys();
        com.bytedance.adsdk.ugeno.xt.j jVarH = cwVar.h();
        j.C0206j c0206jTl = jVarH != null ? jVarH.tl() : null;
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strJ = com.bytedance.adsdk.ugeno.r.xt.j(jSONObjectX.optString(next), jSONObject);
            cwVar.j(next, strJ);
            cwVar.j(this.g);
            cwVar.j(this.oq);
            if (c0206jTl != null) {
                c0206jTl.j(context, next, strJ);
            }
        }
        cwVar.xt(true);
        cwVar.xt();
    }
}
