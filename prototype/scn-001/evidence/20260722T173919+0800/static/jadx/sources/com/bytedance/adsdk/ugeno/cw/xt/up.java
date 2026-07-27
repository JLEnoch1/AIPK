package com.bytedance.adsdk.ugeno.cw.xt;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.bytedance.adsdk.ugeno.cw.av;
import com.bytedance.adsdk.ugeno.cw.w;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class up {
    private av ae;
    private String g;
    private j jy;
    private Context oq;
    private boolean qv;
    private av tl;
    private boolean vl;
    private float j = Float.MIN_VALUE;
    private float xt = Float.MIN_VALUE;
    private int cw = 0;
    private int r = Integer.MAX_VALUE;
    private int up = Integer.MAX_VALUE;
    private AtomicBoolean m = new AtomicBoolean(true);

    public up(Context context, av avVar, boolean z, boolean z2) {
        this.oq = context;
        this.ae = avVar;
        this.qv = z;
        this.vl = z2;
        cw();
    }

    private void cw() {
        if (this.vl) {
            this.jy = new j();
        }
        av avVar = this.ae;
        if (avVar == null) {
            return;
        }
        this.cw = avVar.cw().optInt("slideThreshold");
        this.g = this.ae.cw().optString("slideDirection");
        this.r = this.ae.cw().optInt("frequency", Integer.MAX_VALUE);
        this.up = this.ae.cw().optInt("effectiveDuration", Integer.MAX_VALUE);
        this.m.get();
    }

    public void xt() {
        this.j = Float.MIN_VALUE;
        this.xt = Float.MIN_VALUE;
    }

    public void j() {
        if (this.up == Integer.MAX_VALUE) {
            return;
        }
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.bytedance.adsdk.ugeno.cw.xt.up.1
            @Override // java.lang.Runnable
            public void run() {
                up.this.m.set(false);
            }
        }, this.up);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean j(com.bytedance.adsdk.ugeno.cw.w r7, com.bytedance.adsdk.ugeno.xt.cw r8, android.view.MotionEvent r9, boolean r10) {
        /*
            Method dump skipped, instruction units count: 235
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.cw.xt.up.j(com.bytedance.adsdk.ugeno.cw.w, com.bytedance.adsdk.ugeno.xt.cw, android.view.MotionEvent, boolean):boolean");
    }

    public up(Context context, av avVar, av avVar2, boolean z, boolean z2) {
        this.oq = context;
        this.ae = avVar;
        this.tl = avVar2;
        this.qv = z;
        this.vl = z2;
        cw();
    }

    private void j(com.bytedance.adsdk.ugeno.xt.cw cwVar) {
        j jVar = this.jy;
        if (jVar != null) {
            jVar.j(cwVar);
        }
    }

    private void j(w wVar, av avVar, com.bytedance.adsdk.ugeno.xt.cw cwVar) {
        if (this.r <= 0) {
            j(cwVar);
            return;
        }
        if (!this.m.get()) {
            j(cwVar);
            return;
        }
        wVar.j(avVar, cwVar, cwVar);
        int i = this.r;
        if (i != Integer.MAX_VALUE) {
            this.r = i - 1;
        }
    }
}
