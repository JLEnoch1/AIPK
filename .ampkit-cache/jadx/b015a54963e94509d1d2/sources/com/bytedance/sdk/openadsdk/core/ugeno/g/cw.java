package com.bytedance.sdk.openadsdk.core.ugeno.g;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.rn.ed;

/* JADX INFO: loaded from: classes3.dex */
public class cw implements View.OnTouchListener {
    private boolean cw;
    private float j;
    private Context m;
    private j r;
    private int up;
    private float xt;

    public interface j {
        void j();

        void xt();
    }

    public cw(Context context, j jVar, int i) {
        this.m = context;
        this.up = i;
        this.r = jVar;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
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
                j jVar = this.r;
                if (jVar != null) {
                    jVar.xt();
                }
                return true;
            }
            int iR = ed.r(this.m, Math.abs(this.xt - this.j));
            if (this.xt - this.j >= 0.0f || iR <= this.up) {
                j jVar2 = this.r;
                if (jVar2 != null) {
                    jVar2.xt();
                }
            } else {
                j jVar3 = this.r;
                if (jVar3 != null) {
                    jVar3.j();
                }
            }
        }
        return true;
    }
}
