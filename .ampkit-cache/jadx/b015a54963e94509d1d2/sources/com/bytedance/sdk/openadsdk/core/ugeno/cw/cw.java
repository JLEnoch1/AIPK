package com.bytedance.sdk.openadsdk.core.ugeno.cw;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import anetwork.channel.util.RequestConstant;
import com.bytedance.adsdk.ugeno.cw.kt;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.jy.up;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.rn.tj;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.oq;
import com.bytedance.sdk.openadsdk.core.v;
import org.json.JSONObject;
import xyz.adscope.amps.common.AMPSConstants;

/* JADX INFO: loaded from: classes3.dex */
public class cw extends j implements kt {
    private float ae;
    private float g;
    private boolean m;
    private float oq;
    private long qv;
    private float tl;
    private com.bytedance.adsdk.ugeno.xt.cw vl;

    public cw(Activity activity, ViewGroup viewGroup, up upVar, n nVar, String str, int i, com.bytedance.sdk.openadsdk.core.multipro.xt.j jVar) {
        super(activity, viewGroup, upVar, nVar, str, i, jVar);
    }

    private void m() {
        Animation animation;
        com.bytedance.adsdk.ugeno.xt.cw cwVar = this.vl;
        if (cwVar != null) {
            cwVar.xt(8);
            View viewG = this.vl.g();
            if (viewG == null || (animation = viewG.getAnimation()) == null) {
                return;
            }
            animation.cancel();
        }
    }

    private int up() {
        return (int) (((double) (tj.up(this.j) * this.j.nw())) / 100.0d);
    }

    @Override // com.bytedance.sdk.openadsdk.core.ugeno.cw.j
    protected void j(JSONObject jSONObject) {
        this.xt.j((kt) this);
        try {
            jSONObject.put("isPlayable", RequestConstant.TRUE);
            jSONObject.put("remainTime", up());
        } catch (Exception e) {
            vl.j(e);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.ugeno.cw.j
    public void r() {
        super.r();
        m();
    }

    @Override // com.bytedance.sdk.openadsdk.core.ugeno.cw.j
    protected void j(com.bytedance.adsdk.ugeno.xt.cw<View> cwVar) {
        this.vl = cwVar.r("fl_count_down");
    }

    private void j(MotionEvent motionEvent) {
        if (!this.m) {
            int iTl = ed.tl(v.getContext());
            com.bytedance.sdk.openadsdk.core.jy.cw.j(AMPSConstants.FrequencyEventType.FREQUENCY_EVENT_TYPE_CLICK, this.j, new oq.j().m(this.ae).up(this.tl).r(this.g).cw(this.oq).xt(this.qv).j(motionEvent.getEventTime()).cw(motionEvent.getToolType(0)).r(motionEvent.getDeviceId()).up(this.up).xt(com.bytedance.sdk.openadsdk.core.oq.i().cw() ? 1 : 2).j(iTl).j(ed.m(v.getContext())).xt(ed.ae(v.getContext())).j(), this.r, true, null, -1, false);
        }
        this.m = true;
    }

    @Override // com.bytedance.adsdk.ugeno.cw.kt
    public void j(com.bytedance.adsdk.ugeno.xt.cw cwVar, MotionEvent motionEvent) {
        if (motionEvent == null || this.m) {
            return;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.qv = motionEvent.getDownTime();
            this.ae = motionEvent.getRawX();
            this.tl = motionEvent.getRawY();
            m();
            return;
        }
        if (action != 1) {
            return;
        }
        this.g = motionEvent.getRawX();
        this.oq = motionEvent.getRawY();
        j(motionEvent);
    }
}
