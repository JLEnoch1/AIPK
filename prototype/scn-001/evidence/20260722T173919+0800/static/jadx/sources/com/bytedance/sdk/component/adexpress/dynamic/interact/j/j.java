package com.bytedance.sdk.component.adexpress.dynamic.interact.j;

import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.SoftReference;

/* JADX INFO: loaded from: classes2.dex */
public class j implements View.OnTouchListener {
    private static int cw = 10;
    private float j;
    private com.bytedance.sdk.component.adexpress.dynamic.interact.tl r;
    private int up;
    private float xt;
    private RectF m = new RectF();
    private long ae = 0;
    private final int tl = 200;
    private final int g = 3;
    private SoftReference<ViewGroup> oq = new SoftReference<>(null);

    public j(com.bytedance.sdk.component.adexpress.dynamic.interact.tl tlVar, int i, final ViewGroup viewGroup) {
        this.up = cw;
        this.r = tlVar;
        if (i > 0) {
            this.up = i;
        }
        if (viewGroup != null) {
            viewGroup.post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.interact.j.j.1
                @Override // java.lang.Runnable
                public void run() {
                    j.this.oq = new SoftReference(viewGroup);
                }
            });
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        com.bytedance.sdk.component.adexpress.dynamic.interact.tl tlVar;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.m = j(this.oq.get());
            this.j = motionEvent.getRawX();
            this.xt = motionEvent.getRawY();
            this.ae = System.currentTimeMillis();
        } else if (action == 1) {
            RectF rectF = this.m;
            if (rectF != null && !rectF.contains(this.j, this.xt)) {
                return false;
            }
            float rawX = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            float fAbs = Math.abs(rawX - this.j);
            float fAbs2 = Math.abs(rawY - this.xt);
            int i = this.up;
            if (fAbs >= i && fAbs2 >= i) {
                com.bytedance.sdk.component.adexpress.dynamic.interact.tl tlVar2 = this.r;
                if (tlVar2 != null) {
                    tlVar2.j();
                }
            } else if ((System.currentTimeMillis() - this.ae < 200 || (fAbs < 3.0f && fAbs2 < 3.0f)) && (tlVar = this.r) != null) {
                tlVar.j();
            }
        }
        return true;
    }

    private RectF j(View view) {
        if (view == null) {
            return new RectF();
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return new RectF(iArr[0], iArr[1], r2 + view.getWidth(), iArr[1] + view.getHeight());
    }
}
