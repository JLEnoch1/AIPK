package com.bytedance.adsdk.ugeno.cw.xt;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.beizi.fusion.widget.ScrollClickView;
import com.bytedance.adsdk.ugeno.cw.av;
import com.bytedance.adsdk.ugeno.cw.w;
import com.bytedance.adsdk.ugeno.m.tl;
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
    */
    public boolean j(w wVar, com.bytedance.adsdk.ugeno.xt.cw cwVar, MotionEvent motionEvent, boolean z) {
        float x;
        float y;
        int iXt;
        j jVar = this.jy;
        if (jVar != null) {
            if (jVar.j(motionEvent)) {
                return false;
            }
            this.jy.j(cwVar, motionEvent);
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.j = motionEvent.getX();
            this.xt = motionEvent.getY();
        } else if (action == 1) {
            x = motionEvent.getX();
            y = motionEvent.getY();
            if (!this.qv && Math.abs(x - this.j) <= 10.0f && Math.abs(y - this.xt) <= 10.0f && wVar != null) {
                xt();
                wVar.j(this.tl, cwVar, cwVar);
                return true;
            }
            if (this.cw != 0 && wVar != null) {
                xt();
                j(wVar, this.ae, cwVar);
                return true;
            }
            iXt = tl.xt(this.oq, x - this.j);
            int iXt2 = tl.xt(this.oq, y - this.xt);
            if (!TextUtils.equals(this.g, "up")) {
                iXt = -iXt2;
            } else if (TextUtils.equals(this.g, ScrollClickView.DIR_DOWN)) {
                iXt = iXt2;
            } else if (TextUtils.equals(this.g, ScrollClickView.DIR_LEFT)) {
                iXt = -iXt;
            } else if (!TextUtils.equals(this.g, ScrollClickView.DIR_RIGHT)) {
                iXt = (int) Math.abs(Math.sqrt(Math.pow(iXt, 2.0d) + Math.pow(iXt2, 2.0d)));
            }
            if (iXt >= this.cw) {
                xt();
                j(cwVar);
                return false;
            }
            if (wVar != null) {
                xt();
                j(wVar, this.ae, cwVar);
                return true;
            }
            xt();
        } else if (action == 3) {
            if (this.j == Float.MIN_VALUE || this.xt == Float.MIN_VALUE) {
                return false;
            }
            x = motionEvent.getX();
            y = motionEvent.getY();
            if (!this.qv) {
            }
            if (this.cw != 0) {
            }
            iXt = tl.xt(this.oq, x - this.j);
            int iXt22 = tl.xt(this.oq, y - this.xt);
            if (!TextUtils.equals(this.g, "up")) {
            }
            if (iXt >= this.cw) {
            }
        }
        return true;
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
