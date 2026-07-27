package com.bytedance.adsdk.ugeno.widget.progressbar;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.adsdk.ugeno.cw;

/* JADX INFO: loaded from: classes2.dex */
public class UGProgressBar extends FrameLayout {
    private View cw;
    private cw j;
    private TextView r;
    private int up;
    private View xt;

    public UGProgressBar(Context context) {
        super(context);
        j(context);
    }

    private void j(Context context) {
        this.xt = new View(context);
        this.cw = new View(context);
        addView(this.xt);
        addView(this.cw);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.xt.getLayoutParams();
        layoutParams.width = 0;
        layoutParams.height = -1;
        layoutParams.gravity = 3;
        this.xt.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.cw.getLayoutParams();
        layoutParams2.width = this.up;
        layoutParams2.gravity = 5;
        this.cw.setLayoutParams(layoutParams2);
        TextView textView = new TextView(context);
        this.r = textView;
        textView.setTextColor(-1);
        this.r.setTextSize(16.0f);
        this.r.setGravity(17);
        addView(this.r);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        cw cwVar = this.j;
        if (cwVar != null) {
            cwVar.up();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cw cwVar = this.j;
        if (cwVar != null) {
            cwVar.m();
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        cw cwVar = this.j;
        if (cwVar != null) {
            cwVar.j(i, i2, i3, i4);
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        cw cwVar = this.j;
        if (cwVar != null) {
            cwVar.j(i, i2);
        }
        super.onMeasure(i, i2);
        this.up = j(0, i);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.up = i;
        cw cwVar = this.j;
        if (cwVar != null) {
            cwVar.xt(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        cw cwVar = this.j;
        if (cwVar != null) {
            cwVar.j(z);
        }
    }

    public void setProgress(float f) {
        int width = getWidth();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.xt.getLayoutParams();
        float f2 = width;
        float f3 = (f / 100.0f) * f2;
        layoutParams.width = (int) f3;
        this.xt.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.cw.getLayoutParams();
        layoutParams2.width = (int) (f2 - f3);
        this.cw.setLayoutParams(layoutParams2);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.r.getLayoutParams();
        layoutParams3.width = width;
        layoutParams3.gravity = 17;
        requestLayout();
    }

    public void setProgressBgColor(int i) {
        this.cw.setBackgroundColor(i);
    }

    public void setProgressColor(int i) {
        this.xt.setBackgroundColor(i);
    }

    public void setText(String str) {
        this.r.setText(str);
    }

    public void setTextColor(int i) {
        this.r.setTextColor(i);
    }

    private int j(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        return mode == 1073741824 ? size : mode == Integer.MIN_VALUE ? Math.min(i, size) : i;
    }

    public void j(cw cwVar) {
        this.j = cwVar;
    }
}
