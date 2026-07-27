package com.bytedance.sdk.openadsdk.core.component.reward.layout;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.utils.kt;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.widget.TTProgressBar;

/* JADX INFO: loaded from: classes3.dex */
public class RewardFullBaseLayout extends FrameLayout {
    private FrameLayout ae;
    private int av;
    private int az;
    float cw;
    private FrameLayout g;
    private int i;
    protected TTProgressBar j;
    private FrameLayout jy;
    private FrameLayout m;
    private FrameLayout oq;
    private FrameLayout qv;
    long r;
    private FrameLayout tl;
    j up;
    private FrameLayout vl;
    private int ws;
    protected TTProgressBar xt;

    public interface j {
        void j();
    }

    public RewardFullBaseLayout(Context context) {
        super(context);
    }

    private FrameLayout cw() {
        FrameLayout frameLayoutUp = up();
        this.g = frameLayoutUp;
        return frameLayoutUp;
    }

    private FrameLayout r() {
        FrameLayout frameLayoutUp = up();
        this.oq = frameLayoutUp;
        return frameLayoutUp;
    }

    private FrameLayout up() {
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return frameLayout;
    }

    private FrameLayout xt() {
        this.jy = up();
        FrameLayout frameLayoutUp = up();
        this.vl = frameLayoutUp;
        this.jy.addView(frameLayoutUp);
        FrameLayout frameLayoutUp2 = up();
        this.ae = frameLayoutUp2;
        frameLayoutUp2.setVisibility(8);
        this.vl.addView(this.ae);
        FrameLayout frameLayoutUp3 = up();
        this.tl = frameLayoutUp3;
        frameLayoutUp3.setVisibility(8);
        this.vl.addView(this.tl);
        this.qv = up();
        return this.jy;
    }

    public FrameLayout getEasyPlayableContainer() {
        return this.qv;
    }

    public FrameLayout getEndCardFrameContainer() {
        return this.g;
    }

    public FrameLayout getExpressFrameContainer() {
        return this.tl;
    }

    public FrameLayout getSceneFrame() {
        return this.vl;
    }

    public FrameLayout getSceneFrameContainer() {
        return this.jy;
    }

    public FrameLayout getTopFrameContainer() {
        return this.oq;
    }

    public FrameLayout getWidgetFrameContainer() {
        return this.ae;
    }

    public void j(com.bytedance.sdk.openadsdk.core.component.reward.r.j jVar) {
        FrameLayout frameLayoutUp = up();
        this.m = frameLayoutUp;
        frameLayoutUp.setPadding(this.ws, this.az, this.av, this.i);
        this.m.setClipChildren(false);
        this.m.addView(xt());
        this.m.addView(cw());
        this.m.addView(r());
        addView(this.m);
        this.ae.addView(jVar.g());
        this.g.addView(jVar.oq());
        this.oq.addView(jVar.qv());
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.up == null) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.cw = motionEvent.getY();
            this.r = System.currentTimeMillis();
        } else if (action == 1) {
            float y = motionEvent.getY();
            float f = this.cw;
            if (y < f && Math.abs(y - f) > ed.cw(getContext(), 30.0f)) {
                this.up.j();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public void j(int i) {
        if (this.j == null) {
            this.j = new TTProgressBar(getContext());
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(120, 120);
            layoutParams.gravity = 17;
            this.j.setLayoutParams(layoutParams);
            try {
                this.j.setIndeterminateDrawable(kt.cw(getContext(), "tt_video_loading_progress_bar"));
            } catch (Throwable unused) {
            }
            addView(this.j);
        }
        this.j.setVisibility(i);
    }

    public void j(int i, TTProgressBar tTProgressBar) {
        TTProgressBar tTProgressBar2 = this.xt;
        if (tTProgressBar2 != null) {
            tTProgressBar2.setVisibility(8);
            removeView(this.xt);
        }
        if (tTProgressBar == null) {
            return;
        }
        this.xt = tTProgressBar;
        addView(tTProgressBar);
        this.xt.setVisibility(i);
    }

    public void j(j jVar) {
        this.up = jVar;
    }

    public void j() {
        this.up = null;
    }

    public void j(int i, int i2, int i3, int i4) {
        this.ws = i;
        this.az = i2;
        this.av = i3;
        this.i = i4;
    }
}
