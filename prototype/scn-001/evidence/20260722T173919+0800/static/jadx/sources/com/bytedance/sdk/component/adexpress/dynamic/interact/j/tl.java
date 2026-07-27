package com.bytedance.sdk.component.adexpress.dynamic.interact.j;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public class tl implements View.OnTouchListener {
    private float ae;
    private final int cw = 10;
    private final com.bytedance.sdk.component.adexpress.dynamic.interact.tl j;
    private float m;
    private float r;
    private float up;
    private final boolean xt;

    public tl(com.bytedance.sdk.component.adexpress.dynamic.interact.tl tlVar, boolean z) {
        this.j = tlVar;
        this.xt = z;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        com.bytedance.sdk.component.adexpress.dynamic.interact.tl tlVar;
        com.bytedance.sdk.component.adexpress.dynamic.interact.tl tlVar2;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.r = motionEvent.getX();
            this.up = motionEvent.getY();
            new StringBuilder(", mStartY: ").append(this.up);
        } else if (action == 1) {
            this.m = motionEvent.getX();
            this.ae = motionEvent.getY();
            new StringBuilder(", mEndY: ").append(this.ae);
            if (this.xt || (tlVar2 = this.j) == null) {
                float f = this.m - this.r;
                float f2 = this.ae - this.up;
                if (com.bytedance.sdk.component.adexpress.r.tl.xt(com.bytedance.sdk.component.adexpress.r.getContext(), Math.abs((float) Math.sqrt((f * f) + (f2 * f2)))) > 10.0f && (tlVar = this.j) != null) {
                    tlVar.j();
                }
            } else {
                tlVar2.j();
            }
        }
        return true;
    }
}
