package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;

/* JADX INFO: loaded from: classes3.dex */
public class i {
    private float cw;
    private float g;
    private View j;
    private float oq;
    private float qv;
    private float tl;
    private float xt;
    private float r = 0.0f;
    private float up = 0.0f;
    private float m = 0.0f;
    private float ae = 0.0f;
    private boolean vl = false;
    private boolean jy = false;
    private boolean ws = false;
    private boolean az = false;

    public i(View view) {
        this.j = view;
    }

    public boolean j(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.r = motionEvent.getX();
            this.up = motionEvent.getY();
            return false;
        }
        if (action != 2) {
            return false;
        }
        this.m = motionEvent.getX();
        this.ae = motionEvent.getY();
        if (Math.abs(this.m - this.r) < 5.0f || Math.abs(this.ae - this.up) < 5.0f) {
            this.az = false;
            return false;
        }
        this.az = true;
        return true;
    }

    public boolean xt(MotionEvent motionEvent) {
        this.xt = ((ViewGroup) this.j.getParent()).getWidth();
        this.cw = ((ViewGroup) this.j.getParent()).getHeight();
        int action = motionEvent.getAction();
        if (action != 1) {
            if (action == 2) {
                this.jy = false;
                this.ws = false;
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                float f = x - this.r;
                float f2 = y - this.up;
                this.tl = this.j.getLeft() + f;
                this.g = this.j.getTop() + f2;
                this.oq = this.j.getRight() + f;
                this.qv = this.j.getBottom() + f2;
                if (this.tl < 0.0f) {
                    this.ws = true;
                    this.tl = 0.0f;
                    this.oq = this.j.getWidth() + 0.0f;
                }
                float f3 = this.oq;
                float f4 = this.xt;
                if (f3 > f4) {
                    this.jy = true;
                    this.oq = f4;
                    this.tl = f4 - this.j.getWidth();
                }
                if (this.g < 0.0f) {
                    this.g = 0.0f;
                    this.qv = 0.0f + this.j.getHeight();
                }
                float f5 = this.qv;
                float f6 = this.cw;
                if (f5 > f6) {
                    this.qv = f6;
                    this.g = f6 - this.j.getHeight();
                }
                this.j.offsetLeftAndRight((int) f);
                this.j.offsetTopAndBottom((int) f2);
                if (this.ws) {
                    View view = this.j;
                    view.offsetLeftAndRight(-view.getLeft());
                }
                if (this.jy) {
                    this.j.offsetLeftAndRight((int) (this.xt - r7.getRight()));
                }
            }
        } else {
            if (!this.az) {
                return false;
            }
            if (((int) motionEvent.getRawX()) > this.xt / 2.0f) {
                this.vl = false;
                this.j.animate().setInterpolator(new DecelerateInterpolator()).setDuration(300L).x(this.xt - this.j.getWidth()).start();
                this.j.offsetLeftAndRight((int) (this.xt - r7.getRight()));
            } else {
                this.vl = true;
                this.j.animate().setInterpolator(new DecelerateInterpolator()).setDuration(300L).x(0.0f).start();
                View view2 = this.j;
                view2.offsetLeftAndRight(-view2.getLeft());
            }
            this.j.invalidate();
        }
        return true;
    }
}
