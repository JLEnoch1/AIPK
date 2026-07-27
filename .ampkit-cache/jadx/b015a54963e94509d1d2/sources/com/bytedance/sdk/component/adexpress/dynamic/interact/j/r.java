package com.bytedance.sdk.component.adexpress.dynamic.interact.j;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public class r implements View.OnTouchListener {
    private float ae;
    private float cw;
    private com.bytedance.sdk.component.adexpress.dynamic.interact.tl g;
    private float j;
    private float m;
    private int oq;
    private boolean qv;
    private float r;
    private boolean tl;
    private boolean up = true;
    private float xt;

    public r(com.bytedance.sdk.component.adexpress.dynamic.interact.tl tlVar, int i, boolean z) {
        this.g = tlVar;
        this.oq = i;
        this.qv = z;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        com.bytedance.sdk.component.adexpress.dynamic.interact.tl tlVar;
        com.bytedance.sdk.component.adexpress.dynamic.interact.tl tlVar2;
        com.bytedance.sdk.component.adexpress.dynamic.interact.tl tlVar3;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.j = motionEvent.getX();
            this.xt = motionEvent.getY();
            this.m = motionEvent.getY();
            this.up = true;
        } else if (action != 1) {
            if (action == 2) {
                float y = motionEvent.getY();
                this.ae = y;
                if (Math.abs(y - this.m) > 10.0f) {
                    this.tl = true;
                }
                this.r = motionEvent.getX();
                this.cw = motionEvent.getY();
                if (Math.abs(this.r - this.j) > 8.0f || Math.abs(this.cw - this.xt) > 8.0f) {
                    this.up = false;
                }
            }
        } else {
            if (!this.tl && !this.up) {
                return false;
            }
            if (this.qv || (tlVar3 = this.g) == null) {
                int iXt = com.bytedance.sdk.component.adexpress.r.tl.xt(com.bytedance.sdk.component.adexpress.r.getContext(), Math.abs(this.ae - this.m));
                if (this.ae - this.m < 0.0f && iXt > this.oq && (tlVar2 = this.g) != null) {
                    tlVar2.j();
                } else if (this.up && (tlVar = this.g) != null) {
                    tlVar.j();
                }
            } else {
                tlVar3.j();
            }
        }
        return true;
    }
}
