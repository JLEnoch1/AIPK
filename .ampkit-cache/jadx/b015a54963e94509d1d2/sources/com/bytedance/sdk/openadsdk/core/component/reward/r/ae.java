package com.bytedance.sdk.openadsdk.core.component.reward.r;

import android.app.Dialog;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.a;
import com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity;
import com.bytedance.sdk.openadsdk.core.component.reward.view.xt;
import com.bytedance.sdk.openadsdk.core.s;
import com.bytedance.sdk.openadsdk.core.tj.b;
import com.bytedance.sdk.openadsdk.core.tj.hh;
import com.bytedance.sdk.openadsdk.core.tj.hl;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.uf;
import com.bytedance.sdk.openadsdk.core.v;
import com.umeng.ccg.a;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class ae extends j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.core.xt.j f8130c;
    private com.bytedance.sdk.openadsdk.core.component.reward.view.xt ed;
    protected boolean rn;
    private boolean uf;
    protected final AtomicBoolean wq;

    public ae(TTBaseVideoActivity tTBaseVideoActivity, n nVar) {
        super(tTBaseVideoActivity, nVar);
        this.rn = false;
        this.wq = new AtomicBoolean(false);
    }

    private void aq() {
        com.bytedance.sdk.openadsdk.core.xt.up upVar;
        if (this.rn || (upVar = this.tl) == null) {
            return;
        }
        if (((com.bytedance.sdk.openadsdk.core.xt.j.j.j) upVar.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).xt().qv()) {
            this.rn = true;
            xt(8, 0);
            return;
        }
        if (hl.j(this.xt)) {
            int iUp = hl.up(this.xt);
            if (this.xt.zw() == 2) {
                xt(0, -1);
            }
            if (iUp != 3) {
                return;
            }
            long jAe = ((long) hl.ae(this.xt)) * 1000;
            if (this.kt.h() < jAe) {
                xt(0, (int) ((jAe - this.kt.h()) / 1000));
                return;
            }
            xt(8, 0);
            rr();
            this.rn = true;
        }
    }

    private JSONObject kc() {
        JSONObject jSONObject = new JSONObject();
        uf ufVarYv = this.xt.yv();
        if (ufVarYv == null) {
            return jSONObject;
        }
        String strR = ufVarYv.r();
        if (TextUtils.isEmpty(strR)) {
            return jSONObject;
        }
        try {
            String strOptString = new JSONObject(strR).optString("token");
            jSONObject.put("req_id", ufVarYv.m());
            jSONObject.put("token", strOptString);
            jSONObject.put(a.z, "query_box");
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
        return jSONObject;
    }

    private void rr() {
        if (this.tl == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("is_auto_click", Boolean.TRUE);
        ((com.bytedance.sdk.openadsdk.core.xt.j.cw.j) this.tl.j(com.bytedance.sdk.openadsdk.core.xt.j.cw.j.class)).j(map);
        this.tl.j(null, new com.bytedance.sdk.openadsdk.core.tj.qv());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tl(boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("showSkip", z);
            com.bytedance.sdk.openadsdk.core.component.reward.layout.up upVar = this.oq;
            if (upVar != null) {
                upVar.j("showSkipInLiveScene", jSONObject);
            }
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
    }

    private void up(int i) {
        com.bytedance.sdk.openadsdk.core.xt.up upVar = this.tl;
        if (upVar != null) {
            ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) upVar.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).j(i);
        }
        com.bytedance.sdk.openadsdk.core.nativeexpress.up upVar2 = this.x;
        if (upVar2 != null) {
            ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) upVar2.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).j(i);
        }
        com.bytedance.sdk.openadsdk.core.nativeexpress.m mVar = this.v;
        if (mVar != null) {
            ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) mVar.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).j(i);
        }
    }

    public static int xt(n nVar) {
        return 2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public void av() {
        super.av();
        this.mi.xt(this.xt.xa());
        this.mi.up(true);
        this.g.m(0);
        this.g.up(0);
        this.g.cw(0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.xt
    public boolean e() {
        return q() && hh.j(this.xt) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.xt
    public void ff() {
        if (m()) {
            this.mi.xt(false);
            this.mi.up(false);
            this.g.m(8);
            this.g.up(8);
            this.g.cw(8);
            return;
        }
        this.mi.xt(this.xt.xa());
        this.mi.up(true);
        this.g.m(0);
        this.g.up(0);
        this.g.cw(0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public View g() {
        return this.cw == 2 ? com.bytedance.sdk.openadsdk.res.up.ws(this.j) : com.bytedance.sdk.openadsdk.res.up.az(this.j);
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public boolean h() {
        return this.wq.get();
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public boolean i() {
        if (this.uf) {
            return true;
        }
        return (com.bytedance.sdk.openadsdk.core.live.xt.j().xt(this.xt) || hl.cw(this.xt)) ? false : true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public void kt() {
        super.kt();
        zz();
        if (this.oq.m()) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.core.live.xt.j().xt(this.xt)) {
            aq();
            return;
        }
        if (hl.j(this.xt) && this.ed == null && !com.bytedance.sdk.openadsdk.core.xt.j().xt("is_reward_deep_link_to_live", false) && hl.up(this.xt) != 1 && this.kt.h() >= ((long) hl.ae(this.xt)) * 1000) {
            this.wq.set(true);
            com.bytedance.sdk.openadsdk.core.component.reward.xt.m mVar = this.kt;
            if (mVar != null && mVar.xt()) {
                this.j.gx();
            }
            this.ed = new com.bytedance.sdk.openadsdk.core.component.reward.view.xt(this.j, this.xt, new xt.j() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.r.ae.2
                @Override // com.bytedance.sdk.openadsdk.core.component.reward.view.xt.j
                public void j(Dialog dialog) {
                    ae.this.ed.dismiss();
                    ae.this.j.n();
                    ae.this.wq.set(false);
                }

                @Override // com.bytedance.sdk.openadsdk.core.component.reward.view.xt.j
                public void xt(Dialog dialog) {
                    if (ae.this.f8130c != null) {
                        HashMap map = new HashMap();
                        map.put("is_auto_click", Boolean.TRUE);
                        ((com.bytedance.sdk.openadsdk.core.xt.j.cw.j) ae.this.f8130c.j(com.bytedance.sdk.openadsdk.core.xt.j.cw.j.class)).j(map);
                        ae.this.f8130c.j(null, new com.bytedance.sdk.openadsdk.core.tj.qv());
                    }
                }
            });
            com.bytedance.sdk.openadsdk.core.xt.j jVar = new com.bytedance.sdk.openadsdk.core.xt.j(this.j, this.xt, this.vl, 7) { // from class: com.bytedance.sdk.openadsdk.core.component.reward.r.ae.3
                @Override // com.bytedance.sdk.openadsdk.core.xt.xt, com.bytedance.sdk.openadsdk.core.xt.r
                public void j(View view, com.bytedance.sdk.openadsdk.core.tj.qv qvVar) {
                    super.j(view, qvVar);
                    ae.this.ed.dismiss();
                }
            };
            this.f8130c = jVar;
            this.j.j((com.bytedance.sdk.openadsdk.core.xt.j.cw.cw) jVar.j(com.bytedance.sdk.openadsdk.core.xt.j.cw.cw.class));
            this.ed.j(this.f8130c);
            if (this.j.isFinishing()) {
                return;
            }
            this.ed.show();
        }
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

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.xt
    protected boolean sm() {
        return true;
    }

    public void zz() {
        if (hl.j(this.xt)) {
            uf ufVarYv = this.xt.yv();
            if (ufVarYv != null || com.bytedance.sdk.openadsdk.core.live.xt.j().xt(this.xt)) {
                int iUf = uf();
                if (ufVarYv != null) {
                    ufVarYv.j(iUf);
                }
                up(iUf);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public void xt(boolean z) {
        super.xt(z);
        if (!com.bytedance.sdk.openadsdk.core.xt.j().xt("is_reward_deep_link_to_live", false) || hl.cw(this.xt) || z) {
            return;
        }
        v.j().j(kc(), new s.r() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.r.ae.1
            @Override // com.bytedance.sdk.openadsdk.core.s.r
            public void j(int i, String str) {
                ae.this.tl(false);
            }

            @Override // com.bytedance.sdk.openadsdk.core.s.r
            public void j(a.cw cwVar) {
                b bVar = cwVar.cw;
                if (bVar == null) {
                    return;
                }
                boolean zJ = bVar.j();
                ae.this.tl(zJ);
                if (zJ) {
                    ae.this.j.r(0);
                }
            }
        });
    }

    public static boolean j(n nVar) {
        return com.bytedance.sdk.openadsdk.core.video.cw.j.j(nVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public com.bytedance.sdk.openadsdk.core.component.reward.layout.xt j(boolean z) {
        com.bytedance.sdk.openadsdk.core.component.reward.layout.tl tlVar = new com.bytedance.sdk.openadsdk.core.component.reward.layout.tl(this.j, this.xt, z);
        this.g = tlVar;
        return tlVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public void j(int i, int i2, Intent intent) {
        super.j(i, i2, intent);
        if (hl.cw(this.xt) || i != 1 || intent == null || intent.getExtras() == null || this.uf) {
            return;
        }
        long j = intent.getExtras().getLong("csj.reward_countdown_duration_ms");
        int iUf = (int) (((long) uf()) - j);
        this.j.j(iUf, false);
        if (j <= 0) {
            tl(true);
            up(0);
            this.uf = true;
            return;
        }
        j(iUf);
    }

    private void xt(int i, int i2) {
        com.bytedance.sdk.openadsdk.core.component.reward.layout.xt xtVar = this.g;
        if (xtVar != null && (xtVar instanceof com.bytedance.sdk.openadsdk.core.component.reward.layout.tl)) {
            ((com.bytedance.sdk.openadsdk.core.component.reward.layout.tl) xtVar).j(i, i2);
        }
    }

    private void j(long j) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("showTime", j);
            com.bytedance.sdk.openadsdk.core.component.reward.layout.up upVar = this.oq;
            if (upVar == null || !upVar.m()) {
                return;
            }
            this.oq.j("rewardInnerLiveShowTime", jSONObject);
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
    }
}
