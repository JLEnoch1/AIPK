package com.bytedance.adsdk.ugeno.up.cw;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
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
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean j(com.bytedance.adsdk.ugeno.xt.cw r10, android.view.MotionEvent r11) {
        /*
            Method dump skipped, instruction units count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.up.cw.r.j(com.bytedance.adsdk.ugeno.xt.cw, android.view.MotionEvent):boolean");
    }
}
