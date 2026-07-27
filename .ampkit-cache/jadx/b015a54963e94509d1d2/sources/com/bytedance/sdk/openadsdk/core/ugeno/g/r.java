package com.bytedance.sdk.openadsdk.core.ugeno.g;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.cw.w;
import com.bytedance.sdk.component.widget.recycler.RecyclerView;
import com.bytedance.sdk.openadsdk.core.jy.up;
import com.bytedance.sdk.openadsdk.core.tj;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.ugeno.component.xt.m;
import com.bytedance.sdk.openadsdk.core.ugeno.component.xt.up;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class r extends com.bytedance.sdk.openadsdk.core.ugeno.ae.j {
    private List<com.bytedance.sdk.openadsdk.core.ugeno.component.xt.cw> f;
    private int v;
    private boolean x;

    public r(Context context, ViewGroup viewGroup, up upVar, n nVar, String str, int i) {
        super(context, viewGroup, upVar, nVar, str, i);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void ae() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public int cw() {
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void g() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public long getActualPlayDuration() {
        return 0L;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public long j() {
        return 0L;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void j(float f) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void j(float f, float f2, float f3, float f4, int i) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void j(int i) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void j(int i, String str) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.ugeno.ae.r
    public void j(RecyclerView recyclerView, int i) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void j(boolean z) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void m() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.ugeno.ae.r
    public void m(com.bytedance.adsdk.ugeno.xt.cw<View> cwVar) {
        JSONObject jSONObjectOq;
        if (cwVar == null || (jSONObjectOq = cwVar.oq()) == null) {
            return;
        }
        w.j jVarR = cwVar.r("video_".concat(String.valueOf(jSONObjectOq.optInt("image_mode"))));
        if (jVarR instanceof com.bytedance.sdk.openadsdk.core.ugeno.component.video.xt) {
            ((com.bytedance.sdk.openadsdk.core.ugeno.component.video.xt) jVarR).xq();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void oq() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void qv() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void r() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.ugeno.ae.r
    public void r(com.bytedance.adsdk.ugeno.xt.cw<View> cwVar) {
        j(cwVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void setPauseFromExpressView(boolean z) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void tl() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void up() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.ugeno.ae.r
    public void up(com.bytedance.adsdk.ugeno.xt.cw<View> cwVar) {
        if (cwVar == null) {
            return;
        }
        if (this.v <= 0 && !this.x && TextUtils.equals(cwVar.la(), "header")) {
            cw(0);
            this.x = true;
        }
        JSONObject jSONObjectOq = cwVar.oq();
        if (jSONObjectOq == null) {
            return;
        }
        w.j jVarR = cwVar.r("video_".concat(String.valueOf(jSONObjectOq.optInt("image_mode"))));
        if (jVarR instanceof com.bytedance.sdk.openadsdk.core.ugeno.component.video.xt) {
            com.bytedance.sdk.openadsdk.core.ugeno.component.video.xt xtVar = (com.bytedance.sdk.openadsdk.core.ugeno.component.video.xt) jVarR;
            xtVar.j(this.jy);
            xtVar.qb();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.ugeno.ae.j
    public List<com.bytedance.sdk.openadsdk.core.ugeno.component.xt.cw> vl() {
        this.f = new ArrayList();
        JSONObject jSONObjectTv = this.up.tv();
        this.f.add(0, new com.bytedance.sdk.openadsdk.core.ugeno.component.xt.cw(jSONObjectTv, -1221270899));
        this.f.add(new com.bytedance.sdk.openadsdk.core.ugeno.component.xt.cw(jSONObjectTv, -2134548432));
        return this.f;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public int xt() {
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void xt(int i) {
    }

    public void cw(int i) {
        this.v = i;
        if (i < 0) {
            return;
        }
        final String str = String.format("浏览%d秒可领金币", Integer.valueOf(i));
        if (this.ae instanceof m) {
            tj.m().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.g.r.1
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.ugeno.ae.j) r.this).ae != null) {
                        try {
                            RecyclerView recyclerView = (RecyclerView) ((m) ((com.bytedance.sdk.openadsdk.core.ugeno.ae.j) r.this).ae).j();
                            if (recyclerView.getScrollState() != 0 || recyclerView.ws()) {
                                return;
                            }
                            ((m) ((com.bytedance.sdk.openadsdk.core.ugeno.ae.j) r.this).ae).j(0, "header");
                        } catch (Exception unused) {
                        }
                    }
                }
            });
            ((m) this.ae).j(new up.r() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.g.r.2
                @Override // com.bytedance.sdk.openadsdk.core.ugeno.component.xt.up.r
                public void j(RecyclerView.v vVar, int i2) {
                    com.bytedance.adsdk.ugeno.xt.cw cwVarR = ((up.C0360up) vVar).a().r("count_down");
                    if (cwVarR instanceof com.bytedance.adsdk.ugeno.widget.text.xt) {
                        ((com.bytedance.adsdk.ugeno.widget.text.xt) cwVarR).qv(str);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.ugeno.ae.r
    public void j(int i, int i2) {
        if (i2 > 0) {
            this.oq.set(1);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.ugeno.ae.r
    public void j(com.bytedance.adsdk.ugeno.xt.cw cwVar, int i, View view, com.bytedance.sdk.openadsdk.core.ugeno.component.xt.cw cwVar2) {
        if (cwVar2 == null || cwVar2.j() == null) {
            return;
        }
        int iHashCode = cwVar2.j().hashCode();
        if (this.qv.get(Integer.valueOf(iHashCode)) != null && this.qv.containsKey(Integer.valueOf(iHashCode)) && this.qv.get(Integer.valueOf(iHashCode)).booleanValue()) {
            return;
        }
        j(cwVar2.j());
        this.qv.put(Integer.valueOf(iHashCode), Boolean.TRUE);
    }

    @Override // com.bytedance.sdk.openadsdk.core.ugeno.ae.cw
    public void cw(com.bytedance.adsdk.ugeno.xt.cw cwVar) {
        n nVarJ;
        if (cwVar == null || (nVarJ = com.bytedance.sdk.openadsdk.core.j.j(cwVar.oq())) == null) {
            return;
        }
        j(nVarJ, cwVar);
    }
}
