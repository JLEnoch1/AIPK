package com.bytedance.sdk.openadsdk.core.component.reward.r;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.tj.e;
import com.bytedance.sdk.openadsdk.core.tj.hl;
import com.bytedance.sdk.openadsdk.core.tj.ln;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.oq;
import com.bytedance.sdk.openadsdk.core.v;
import java.util.HashMap;
import xyz.adscope.amps.common.AMPSConstants;

/* JADX INFO: loaded from: classes3.dex */
public class oq extends j {
    boolean rn;
    private boolean wq;

    public oq(TTBaseVideoActivity tTBaseVideoActivity, n nVar) {
        super(tTBaseVideoActivity, nVar);
        this.rn = false;
        this.wq = false;
        this.wq = com.bytedance.sdk.openadsdk.core.live.cw.xt.j(nVar) == 1;
    }

    public static int j(n nVar) {
        return 9;
    }

    private void tl(final boolean z) {
        if (this.g instanceof com.bytedance.sdk.openadsdk.core.component.reward.layout.g) {
            com.bytedance.sdk.openadsdk.l.ae.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.r.oq.2
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.openadsdk.core.component.reward.layout.xt xtVar = oq.this.g;
                    if (xtVar == null) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.core.component.reward.layout.g gVar = (com.bytedance.sdk.openadsdk.core.component.reward.layout.g) xtVar;
                    if (z) {
                        gVar.xt();
                    } else {
                        gVar.cw();
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zz() {
        if (this.rn) {
            return;
        }
        this.rn = true;
        tl(false);
        this.j.finish();
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j, com.bytedance.sdk.openadsdk.core.component.reward.r.xt
    protected void cw() {
        this.j.xt(true, true);
        this.g.cw(true);
        this.oq.cw(false);
        this.mi.j(false);
        int iTl = ed.tl(v.getContext());
        com.bytedance.sdk.openadsdk.core.jy.cw.j(AMPSConstants.FrequencyEventType.FREQUENCY_EVENT_TYPE_CLICK, this.xt, new oq.j().m(-1.0f).up(-1.0f).r(-1.0f).cw(-1.0f).xt(-1L).j(-1L).cw(-1).r(-1).up(-1024).xt(com.bytedance.sdk.openadsdk.core.oq.i().cw() ? 1 : 2).j(iTl).j(ed.m(v.getContext())).xt(ed.ae(v.getContext())).j(), this.vl, true, this.j.nd(), -1, false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.xt
    public boolean e() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.xt
    public void ff() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public View g() {
        FrameLayout frameLayout = new FrameLayout(this.j);
        frameLayout.setId(2114387959);
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        return frameLayout;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public boolean m() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public int p() {
        return j(this.xt);
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.xt
    public boolean q() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.xt
    public boolean qb() {
        return false;
    }

    public static boolean j(Context context, n nVar) {
        if (!hl.r(nVar)) {
            return false;
        }
        long jMin = Math.min(e.j(), (long) ((com.bytedance.sdk.openadsdk.core.tj.ed.j(nVar) ? ((long) com.bytedance.sdk.openadsdk.core.tj.ed.xt(nVar)) * 1000 : ln.ws(nVar) != null ? (long) (ln.m(nVar) * 1000.0d) : 0L) * (nVar.nw() / 100.0f)));
        HashMap map = new HashMap(3);
        map.put("reward_countdown", Long.valueOf(jMin));
        map.put("event_tag", "rewarded_video");
        map.put("reward_live_scene", Integer.valueOf(com.bytedance.sdk.openadsdk.core.live.cw.xt.j(nVar)));
        return com.bytedance.sdk.openadsdk.core.live.xt.j().xt(context, nVar, map) == 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public com.bytedance.sdk.openadsdk.core.component.reward.layout.xt j(boolean z) {
        com.bytedance.sdk.openadsdk.core.component.reward.layout.g gVar = new com.bytedance.sdk.openadsdk.core.component.reward.layout.g(this.j, this.xt, z);
        this.g = gVar;
        return gVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public void j(int i, int i2, Intent intent) {
        super.j(i, i2, intent);
        if (i != 1) {
            this.j.finish();
            return;
        }
        if (intent == null || intent.getExtras() == null) {
            this.j.finish();
            return;
        }
        if (intent.getExtras().getLong("csj.reward_countdown_duration_ms") <= 0) {
            int i3 = intent.getExtras().getInt("csj.reward_auth_status", 0);
            if (this.wq && i3 == 1) {
                this.j.finish();
                return;
            }
            com.bytedance.sdk.component.utils.vl.r("rewardAuthFlag", "verify rew....");
            this.j.r(0);
            tl(true);
            this.j.uf().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.r.oq.1
                @Override // java.lang.Runnable
                public void run() {
                    oq.this.zz();
                }
            }, 2000L);
            return;
        }
        this.j.finish();
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public void j(int i) {
        super.j(i);
        if (i == 0) {
            zz();
        }
    }
}
