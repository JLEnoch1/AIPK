package com.bytedance.sdk.component.adexpress.dynamic.interact.j;

import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.SoftReference;

/* JADX INFO: loaded from: classes2.dex */
public class ae implements View.OnTouchListener {
    private static int cw = 10;
    private float j;
    private com.bytedance.sdk.component.adexpress.dynamic.interact.tl r;
    private int up;
    private float xt;
    private RectF m = new RectF();
    private long ae = 0;
    private final int tl = 200;
    private final int g = 3;
    private SoftReference<View> oq = new SoftReference<>(null);

    public ae(com.bytedance.sdk.component.adexpress.dynamic.interact.tl tlVar, int i, final ViewGroup viewGroup) {
        this.up = cw;
        this.r = tlVar;
        if (i > 0) {
            this.up = i;
        }
        if (viewGroup != null) {
            viewGroup.post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.interact.j.ae.1
                @Override // java.lang.Runnable
                public void run() {
                    View viewFindViewById = viewGroup.findViewById(2097610746);
                    ae.this.oq = new SoftReference(viewFindViewById);
                }
            });
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        com.bytedance.sdk.component.adexpress.dynamic.interact.tl tlVar;
        com.bytedance.sdk.component.adexpress.dynamic.interact.tl tlVar2;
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
            int iXt = com.bytedance.sdk.component.adexpress.r.tl.xt(com.bytedance.sdk.component.adexpress.r.getContext(), Math.abs(rawX - this.j));
            int i = cw;
            if (fAbs < i || fAbs2 < i) {
                if ((System.currentTimeMillis() - this.ae < 200 || (fAbs < 3.0f && fAbs2 < 3.0f)) && (tlVar = this.r) != null) {
                    tlVar.j();
                }
            } else if (rawX > this.j && iXt > this.up && (tlVar2 = this.r) != null) {
                tlVar2.j();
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
