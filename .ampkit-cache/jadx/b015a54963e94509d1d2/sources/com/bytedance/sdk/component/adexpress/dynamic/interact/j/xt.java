package com.bytedance.sdk.component.adexpress.dynamic.interact.j;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.component.adexpress.dynamic.interact.InteractViewContainer;

/* JADX INFO: loaded from: classes2.dex */
public class xt implements View.OnTouchListener {
    private long cw;
    private float j;
    private com.bytedance.sdk.component.adexpress.dynamic.interact.tl m;
    private boolean r;
    private InteractViewContainer up;
    private float xt;

    public xt(InteractViewContainer interactViewContainer, com.bytedance.sdk.component.adexpress.dynamic.interact.tl tlVar) {
        this.up = interactViewContainer;
        this.m = tlVar;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.cw = System.currentTimeMillis();
            this.j = motionEvent.getX();
            this.xt = motionEvent.getY();
            this.up.up();
        } else if (action != 1) {
            if (action == 2) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (Math.abs(x - this.j) >= com.bytedance.sdk.component.adexpress.r.tl.j(com.bytedance.sdk.component.adexpress.r.getContext(), 10.0f) || Math.abs(y - this.xt) >= com.bytedance.sdk.component.adexpress.r.tl.j(com.bytedance.sdk.component.adexpress.r.getContext(), 10.0f)) {
                    this.r = true;
                    this.up.m();
                }
            }
        } else {
            if (this.r) {
                return false;
            }
            if (System.currentTimeMillis() - this.cw >= 1500) {
                com.bytedance.sdk.component.adexpress.dynamic.interact.tl tlVar = this.m;
                if (tlVar != null) {
                    tlVar.j();
                }
            } else {
                this.up.m();
            }
        }
        return true;
    }
}
