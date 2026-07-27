package com.bytedance.sdk.openadsdk.core.xt;

import android.content.Context;
import android.graphics.Point;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.bytedance.sdk.openadsdk.core.p.g;
import com.bytedance.sdk.openadsdk.core.tj.qv;
import com.bytedance.sdk.openadsdk.core.tj.x;
import com.bytedance.sdk.openadsdk.core.v;

/* JADX INFO: loaded from: classes3.dex */
public abstract class r implements View.OnClickListener, View.OnTouchListener {
    private static float cw = 0.0f;
    protected static int g = 8;
    private static float j;
    private static float r;
    private static long up;
    private static float xt;
    protected final Context m;
    protected qv ae = new qv();
    protected final com.bytedance.sdk.openadsdk.core.xt.j.r tl = new com.bytedance.sdk.openadsdk.core.xt.j.r();

    public static class j {
        public double cw;
        public int j;
        public long r;
        public double xt;

        public j(int i, double d, double d2, long j) {
            this.j = i;
            this.xt = d;
            this.cw = d2;
            this.r = j;
        }
    }

    static {
        try {
            if (ViewConfiguration.get(v.getContext()) != null) {
                g = ViewConfiguration.get(v.getContext()).getScaledTouchSlop();
            }
        } catch (Exception unused) {
        }
    }

    public r(Context context) {
        if (context == null) {
            this.m = v.getContext();
        } else {
            this.m = context;
        }
    }

    public void cw() {
    }

    public <T extends com.bytedance.sdk.openadsdk.core.xt.j.j> T j(Class<T> cls) {
        return (T) this.tl.j(cls);
    }

    protected abstract void j(View view, qv qvVar);

    public void j(x xVar) {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (g.j()) {
            j(view, this.ae);
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(final View view, MotionEvent motionEvent) {
        int i;
        this.ae.cw(motionEvent.getDeviceId());
        this.ae.xt(motionEvent.getToolType(0));
        this.ae.r(motionEvent.getSource());
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.ae.up((int) motionEvent.getRawX());
            this.ae.m((int) motionEvent.getRawY());
            this.ae.j(motionEvent.getRawX());
            this.ae.xt(motionEvent.getRawY());
            this.ae.j(System.currentTimeMillis());
            this.ae.xt(motionEvent.getToolType(0));
            this.ae.cw(motionEvent.getDeviceId());
            this.ae.r(motionEvent.getSource());
            up = System.currentTimeMillis();
            this.ae.j(true);
            com.bytedance.sdk.openadsdk.core.rn.v.j(motionEvent);
            i = 0;
        } else if (actionMasked != 1) {
            i = 2;
            if (actionMasked == 2) {
                cw += Math.abs(motionEvent.getX() - j);
                r += Math.abs(motionEvent.getY() - xt);
                j = motionEvent.getX();
                xt = motionEvent.getY();
                long jCurrentTimeMillis = System.currentTimeMillis() - up;
                this.ae.cw(motionEvent.getRawX());
                this.ae.r(motionEvent.getRawY());
                if (Math.abs(this.ae.av() - this.ae.tl()) >= g || Math.abs(this.ae.i() - this.ae.g()) >= g) {
                    this.ae.j(false);
                }
                if (jCurrentTimeMillis > 200) {
                    float f = cw;
                    int i2 = g;
                    if (f > i2 || xt > i2) {
                        i = 1;
                    }
                }
            } else if (actionMasked != 3) {
                i = -1;
            } else {
                if (com.bytedance.sdk.component.adexpress.dynamic.xt.j.j(view) && com.bytedance.sdk.component.adexpress.dynamic.xt.j.xt(view)) {
                    view.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.xt.r.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (view.isShown()) {
                                r rVar = r.this;
                                rVar.j(view, rVar.ae);
                            }
                        }
                    });
                    return true;
                }
                i = 4;
            }
        } else {
            this.ae.cw(motionEvent.getRawX());
            this.ae.r(motionEvent.getRawY());
            if (Math.abs(this.ae.av() - this.ae.tl()) >= g || Math.abs(this.ae.i() - this.ae.g()) >= g) {
                this.ae.j(false);
            }
            this.ae.xt(System.currentTimeMillis());
            Context context = this.m;
            if (context == null) {
                context = v.getContext();
            }
            com.bytedance.sdk.openadsdk.core.xt.j.xt xtVar = (com.bytedance.sdk.openadsdk.core.xt.j.xt) j(com.bytedance.sdk.openadsdk.core.xt.j.xt.class);
            if (xtVar != null) {
                xtVar.j(this.ae);
            }
            if (com.bytedance.sdk.component.adexpress.dynamic.xt.j.j(view)) {
                if (com.bytedance.sdk.component.adexpress.dynamic.xt.j.j(view, this.ae.av(), this.ae.i(), this.ae.tl(), this.ae.g())) {
                    return false;
                }
                if (com.bytedance.sdk.component.adexpress.dynamic.xt.j.xt(view)) {
                    j(view, this.ae);
                }
                return true;
            }
            if (xtVar != null) {
                Point point = new Point((int) this.ae.av(), (int) this.ae.i());
                if (view != null && !xtVar.j(view, context) && xtVar.j((View) view.getParent(), point)) {
                    return true;
                }
            }
            i = 3;
        }
        this.ae.oq().put(motionEvent.getActionMasked(), new j(i, motionEvent.getSize(), motionEvent.getPressure(), System.currentTimeMillis()));
        return false;
    }

    public void r() {
    }

    public void up(int i) {
    }
}
