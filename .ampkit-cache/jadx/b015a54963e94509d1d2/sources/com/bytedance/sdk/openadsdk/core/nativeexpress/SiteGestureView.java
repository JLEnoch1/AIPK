package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.tj.x;
import com.bytedance.sdk.openadsdk.core.tj.ya;
import xyz.adscope.amps.common.AMPSConstants;

/* JADX INFO: loaded from: classes3.dex */
public class SiteGestureView extends View {
    private long ae;
    private float cw;
    private f j;
    private float m;
    private float r;
    private float up;
    private ya xt;

    public SiteGestureView(Context context, ya yaVar, f fVar) {
        super(context);
        this.xt = yaVar;
        this.j = fVar;
        setTag(2097610717, AMPSConstants.FrequencyEventType.FREQUENCY_EVENT_TYPE_CLICK);
    }

    private boolean j(int i, MotionEvent motionEvent) {
        if (this.xt.j() == 1 && this.j.j()) {
            com.bytedance.sdk.component.utils.vl.j("xdy", i + " ad");
            this.j.j(motionEvent);
            return false;
        }
        com.bytedance.sdk.component.utils.vl.j("xdy", i + " site");
        xt(i, motionEvent);
        return true;
    }

    private void xt(int i, MotionEvent motionEvent) {
        int[] iArrJ = ed.j(this);
        com.bytedance.sdk.openadsdk.core.tj.x xVarJ = new x.j().j("express_gesture_view").r(this.up).cw(this.m).xt(motionEvent.getRawX()).j(motionEvent.getRawY()).xt(this.ae).cw(getWidth()).r(getHeight()).j(iArrJ == null ? 0 : iArrJ[0]).xt(iArrJ != null ? iArrJ[1] : 0).j(true).j(System.currentTimeMillis()).j();
        this.xt.j(i);
        this.j.j(this, 1, xVarJ, this.xt);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.cw = ed.r(getContext(), motionEvent.getX());
            this.r = ed.r(getContext(), motionEvent.getY());
            this.up = motionEvent.getRawX();
            this.m = motionEvent.getRawY();
            this.ae = System.currentTimeMillis();
            this.j.j(motionEvent);
            if (this.xt.xt() == -1) {
                com.bytedance.sdk.component.utils.vl.j("xdy", "nt ad");
                return false;
            }
            if (!this.j.cw()) {
                com.bytedance.sdk.component.utils.vl.j("xdy", "un ad");
                return false;
            }
        } else {
            if (action == 1) {
                this.j.xt();
                float fR = ed.r(getContext(), motionEvent.getX());
                float fR2 = ed.r(getContext(), motionEvent.getY());
                if (this.xt.cw() == 0.0d) {
                    com.bytedance.sdk.component.utils.vl.j("xdy", "nh g");
                    xt(-1, motionEvent);
                    return true;
                }
                float f = fR - this.cw;
                float f2 = fR2 - this.r;
                float fAbs = Math.abs(f);
                float fAbs2 = Math.abs(f2);
                if (fAbs <= 3.0f && fAbs2 <= 3.0f) {
                    com.bytedance.sdk.component.utils.vl.j("xdy", "c ad");
                    this.j.j(motionEvent);
                    return true;
                }
                double dCw = this.xt.cw();
                int iR = this.xt.r();
                if (fAbs > fAbs2) {
                    if (fAbs > dCw) {
                        long j = iR;
                        if (com.bytedance.sdk.openadsdk.core.mi.xt.j(j, 2L) && f < 0.0f) {
                            return j(2, motionEvent);
                        }
                        if (com.bytedance.sdk.openadsdk.core.mi.xt.j(j, 4L) && f > 0.0f) {
                            return j(4, motionEvent);
                        }
                    }
                } else if (fAbs2 > dCw) {
                    long j2 = iR;
                    if (com.bytedance.sdk.openadsdk.core.mi.xt.j(j2, 8L) && f2 < 0.0f) {
                        return j(8, motionEvent);
                    }
                    if (com.bytedance.sdk.openadsdk.core.mi.xt.j(j2, 16L) && f2 > 0.0f) {
                        return j(16, motionEvent);
                    }
                }
                return false;
            }
            if (action == 3) {
                com.bytedance.sdk.component.utils.vl.j("xdy", "gesture cancel");
            }
        }
        return true;
    }
}
