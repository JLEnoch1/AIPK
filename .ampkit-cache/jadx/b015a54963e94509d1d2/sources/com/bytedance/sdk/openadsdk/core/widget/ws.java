package com.bytedance.sdk.openadsdk.core.widget;

import android.annotation.SuppressLint;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.v;

/* JADX INFO: loaded from: classes3.dex */
public class ws {
    private int ae;
    private final j j;
    private int m;
    private boolean qv;
    private float r;
    private float up;
    private boolean xt = false;
    private boolean cw = false;
    private boolean tl = true;
    private boolean g = false;
    private final View.OnTouchListener oq = new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.ws.1
        @Override // android.view.View.OnTouchListener
        @SuppressLint({"ClickableViewAccessibility"})
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (ws.this.j.az()) {
                return ws.this.xt || !ws.this.cw;
            }
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int action = motionEvent.getAction();
            if (action == 0) {
                ws wsVar = ws.this;
                wsVar.qv = wsVar.j(motionEvent);
                ws.this.r = x;
                ws.this.up = y;
                ws.this.m = (int) x;
                ws.this.ae = (int) y;
                ws.this.tl = true;
                if (ws.this.j != null && ws.this.cw && !ws.this.xt) {
                    ws.this.j.j(view, true);
                }
            } else if (action == 1) {
                if (Math.abs(x - ws.this.m) > 20.0f || Math.abs(y - ws.this.ae) > 20.0f) {
                    ws.this.tl = false;
                }
                if (!ws.this.xt) {
                    ws.this.tl = true;
                }
                ws.this.g = false;
                ws.this.r = 0.0f;
                ws.this.up = 0.0f;
                ws.this.m = 0;
                if (ws.this.j != null) {
                    ws.this.j.j(view, ws.this.tl);
                }
                ws.this.qv = false;
            } else if (action != 2) {
                if (action == 3) {
                    ws.this.qv = false;
                }
            } else if (ws.this.xt && !ws.this.qv) {
                float f = x - ws.this.r;
                float f2 = y - ws.this.up;
                float fAbs = Math.abs(f);
                float fAbs2 = Math.abs(f2);
                if (!ws.this.g) {
                    if (fAbs <= 20.0f && fAbs2 <= 20.0f) {
                        return true;
                    }
                    ws.this.g = true;
                }
                if (ws.this.j != null) {
                    ws.this.j.ws();
                }
                ws.this.r = x;
                ws.this.up = y;
            }
            return ws.this.xt || !ws.this.cw;
        }
    };

    public interface j {
        boolean az();

        void j(View view, boolean z);

        void ws();
    }

    public ws(j jVar) {
        this.j = jVar;
    }

    public void j(View view) {
        if (view != null) {
            view.setOnTouchListener(this.oq);
        }
    }

    public void j(boolean z) {
        this.cw = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean j(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 0) {
            return false;
        }
        int iR = ed.r(v.getContext().getApplicationContext());
        int iUp = ed.up(v.getContext().getApplicationContext());
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        float f = iR;
        if (rawX <= f * 0.01f || rawX >= f * 0.99f) {
            return true;
        }
        float f2 = iUp;
        return rawY <= 0.01f * f2 || rawY >= f2 * 0.99f;
    }
}
