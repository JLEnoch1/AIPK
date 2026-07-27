package com.bytedance.sdk.component.adexpress.dynamic.interact.j;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public class cw implements View.OnTouchListener {
    private int ae;
    private float cw;
    private boolean g;
    private float j;
    private com.bytedance.sdk.component.adexpress.dynamic.interact.tl m;
    private float r;
    private boolean tl;
    private boolean up;
    private float xt;

    public cw(com.bytedance.sdk.component.adexpress.dynamic.interact.tl tlVar) {
        this(tlVar, 5);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        com.bytedance.sdk.component.adexpress.dynamic.interact.tl tlVar;
        com.bytedance.sdk.component.adexpress.dynamic.interact.tl tlVar2;
        com.bytedance.sdk.component.adexpress.dynamic.interact.tl tlVar3;
        if (this.g) {
            return true;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.j = motionEvent.getX();
            this.xt = motionEvent.getY();
        } else if (action != 1) {
            if (action == 2) {
                this.r = motionEvent.getX();
                this.cw = motionEvent.getY();
                if (Math.abs(this.r - this.j) > 10.0f) {
                    this.up = true;
                }
                if (Math.abs(this.r - this.j) > 8.0f || Math.abs(this.cw - this.xt) > 8.0f) {
                    this.tl = false;
                }
                int iXt = com.bytedance.sdk.component.adexpress.r.tl.xt(com.bytedance.sdk.component.adexpress.r.getContext(), Math.abs(this.r - this.j));
                if (this.r > this.j && iXt > this.ae && (tlVar3 = this.m) != null) {
                    tlVar3.j();
                    this.g = true;
                }
            }
        } else {
            if (!this.up && !this.tl) {
                return false;
            }
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int iXt2 = com.bytedance.sdk.component.adexpress.r.tl.xt(com.bytedance.sdk.component.adexpress.r.getContext(), Math.abs(this.r - this.j));
            if (this.r > this.j && iXt2 > this.ae && (tlVar2 = this.m) != null) {
                tlVar2.j();
                this.g = true;
            }
            float fAbs = Math.abs(x - this.j);
            float fAbs2 = Math.abs(y - this.xt);
            if ((fAbs < 8.0f || fAbs2 < 8.0f) && (tlVar = this.m) != null) {
                tlVar.xt();
                this.g = true;
            }
        }
        return true;
    }

    public cw(com.bytedance.sdk.component.adexpress.dynamic.interact.tl tlVar, int i) {
        this.ae = 5;
        this.tl = true;
        this.m = tlVar;
        if (i > 0) {
            this.ae = i;
        }
    }
}
