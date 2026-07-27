package com.bytedance.adsdk.ugeno.up.cw;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.beizi.fusion.widget.ScrollClickView;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class r extends xt {
    private AtomicBoolean av;
    private int az;
    private String i;
    private int jy;
    private float qv;
    private float vl;
    private com.bytedance.adsdk.ugeno.cw.xt.j w;
    private int ws;

    public r(Context context) {
        super(context);
        this.jy = 0;
        this.ws = Integer.MAX_VALUE;
        this.az = Integer.MAX_VALUE;
        this.av = new AtomicBoolean(true);
        this.i = "up";
    }

    private void cw(com.bytedance.adsdk.ugeno.xt.cw cwVar) {
        if (this.ws <= 0) {
            xt(cwVar);
            return;
        }
        if (!this.av.get()) {
            xt(cwVar);
            return;
        }
        this.j.j(cwVar, this.m, this.cw.xt());
        int i = this.ws;
        if (i != Integer.MAX_VALUE) {
            this.ws = i - 1;
        }
    }

    private void xt(com.bytedance.adsdk.ugeno.xt.cw cwVar) {
        com.bytedance.adsdk.ugeno.cw.xt.j jVar = this.w;
        if (jVar != null) {
            jVar.j(cwVar);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.up.cw.xt
    public boolean j(Object... objArr) {
        if (objArr == null || objArr.length <= 0) {
            return false;
        }
        Map<String, String> map = this.up;
        if (map != null) {
            this.i = TextUtils.isEmpty(map.get(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION)) ? "all" : this.up.get(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION);
            this.jy = com.bytedance.adsdk.ugeno.m.cw.j(this.up.get("distance"), 0);
            if (this.ws == Integer.MAX_VALUE) {
                this.ws = com.bytedance.adsdk.ugeno.m.cw.j(this.up.get("frequency"), Integer.MAX_VALUE);
            }
            if (this.az == Integer.MAX_VALUE) {
                this.az = com.bytedance.adsdk.ugeno.m.cw.j(this.up.get("effectiveDuration"), Integer.MAX_VALUE);
            }
            this.av.get();
        }
        com.bytedance.adsdk.ugeno.xt.cw cwVar = this.xt;
        if (cwVar != null && cwVar.q() && this.w == null) {
            this.w = new com.bytedance.adsdk.ugeno.cw.xt.j();
        }
        MotionEvent motionEvent = (MotionEvent) objArr[0];
        j();
        return j(this.xt, motionEvent);
    }

    private void j() {
        if (this.az == Integer.MAX_VALUE || this.xt == null || System.currentTimeMillis() - this.xt.v() < this.az) {
            return;
        }
        this.av.set(false);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean j(com.bytedance.adsdk.ugeno.xt.cw cwVar, MotionEvent motionEvent) {
        byte b2;
        com.bytedance.adsdk.ugeno.cw.xt.j jVar = this.w;
        if (jVar != null) {
            if (jVar.j(motionEvent)) {
                return false;
            }
            this.w.j(cwVar, motionEvent);
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.qv = motionEvent.getX();
            this.vl = motionEvent.getY();
        } else if (action == 1 || action == 3) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (this.jy == 0 && this.j != null) {
                cw(cwVar);
                return true;
            }
            int iXt = com.bytedance.adsdk.ugeno.m.tl.xt(this.oq, x - this.qv);
            int iXt2 = com.bytedance.adsdk.ugeno.m.tl.xt(this.oq, y - this.vl);
            String str = this.i;
            switch (str.hashCode()) {
                case 3739:
                    b2 = !str.equals("up") ? (byte) -1 : (byte) 0;
                    break;
                case 96673:
                    if (str.equals("all")) {
                        b2 = 4;
                        break;
                    }
                    break;
                case 3089570:
                    if (str.equals(ScrollClickView.DIR_DOWN)) {
                        b2 = 1;
                        break;
                    }
                    break;
                case 3317767:
                    if (str.equals(ScrollClickView.DIR_LEFT)) {
                        b2 = 2;
                        break;
                    }
                    break;
                case 108511772:
                    if (str.equals(ScrollClickView.DIR_RIGHT)) {
                        b2 = 3;
                        break;
                    }
                    break;
            }
            if (b2 == 0) {
                iXt = -iXt2;
            } else if (b2 == 1) {
                iXt = iXt2;
            } else if (b2 == 2) {
                iXt = -iXt;
            } else if (b2 != 3) {
                iXt = (int) Math.abs(Math.sqrt(Math.pow(iXt, 2.0d) + Math.pow(iXt2, 2.0d)));
            }
            if (iXt >= this.jy) {
                if (this.j != null) {
                    this.qv = 0.0f;
                    this.vl = 0.0f;
                    cw(cwVar);
                    return true;
                }
            } else {
                xt(cwVar);
                return false;
            }
        }
        return true;
    }
}
