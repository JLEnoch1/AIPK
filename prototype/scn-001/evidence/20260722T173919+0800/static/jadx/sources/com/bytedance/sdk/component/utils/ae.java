package com.bytedance.sdk.component.utils;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes2.dex */
public class ae extends TouchDelegate {
    private Rect cw;
    private View j;
    private boolean r;
    private int up;
    private Rect xt;

    public ae(Rect rect, View view) {
        super(rect, view);
        this.xt = rect;
        this.up = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        Rect rect2 = new Rect(rect);
        this.cw = rect2;
        int i = this.up;
        rect2.inset(-i, -i);
        this.j = view;
    }

    @Override // android.view.TouchDelegate
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zContains;
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        int action = motionEvent.getAction();
        boolean z = true;
        if (action != 0) {
            if (action == 1 || action == 2) {
                boolean z2 = this.r;
                if (z2) {
                    zContains = this.cw.contains(x, y);
                    z = z2;
                } else {
                    z = z2;
                }
            } else {
                if (action == 3) {
                    boolean z3 = this.r;
                    this.r = false;
                    z = z3;
                }
                zContains = true;
                z = false;
            }
            zContains = true;
        } else if (this.xt.contains(x, y)) {
            this.r = true;
            zContains = true;
        } else {
            this.r = false;
            zContains = true;
            z = false;
        }
        if (!z) {
            return false;
        }
        View view = this.j;
        if (zContains) {
            motionEvent.setLocation(view.getWidth() / 2, view.getHeight() / 2);
        } else {
            float f = -(this.up * 2);
            motionEvent.setLocation(f, f);
        }
        if (view.getVisibility() == 0) {
            return view.dispatchTouchEvent(motionEvent);
        }
        return false;
    }
}
