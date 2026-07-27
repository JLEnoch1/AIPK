package com.bytedance.sdk.component.adexpress.dynamic.interact.j;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public class up implements View.OnTouchListener {
    private boolean cw;
    private float j;
    private com.bytedance.sdk.component.adexpress.dynamic.interact.tl r;
    private int up;
    private float xt;

    public up(com.bytedance.sdk.component.adexpress.dynamic.interact.tl tlVar, int i) {
        this.r = tlVar;
        this.up = i;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        com.bytedance.sdk.component.adexpress.dynamic.interact.tl tlVar;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.j = motionEvent.getY();
        } else if (action != 1) {
            if (action == 2) {
                float y = motionEvent.getY();
                this.xt = y;
                if (Math.abs(y - this.j) > 10.0f) {
                    this.cw = true;
                }
            }
        } else {
            if (!this.cw) {
                return false;
            }
            int iXt = com.bytedance.sdk.component.adexpress.r.tl.xt(com.bytedance.sdk.component.adexpress.r.getContext(), Math.abs(this.xt - this.j));
            if (this.xt - this.j < 0.0f && iXt > this.up && (tlVar = this.r) != null) {
                tlVar.j();
                this.j = 0.0f;
                this.xt = 0.0f;
                this.cw = false;
            }
        }
        return true;
    }
}
