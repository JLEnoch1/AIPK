package com.bytedance.adsdk.ugeno.widget.text;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;
import com.bytedance.adsdk.ugeno.cw;
import com.bytedance.adsdk.ugeno.cw.up;
import com.bytedance.adsdk.ugeno.j.ae;
import com.bytedance.adsdk.ugeno.j.tl;

/* JADX INFO: loaded from: classes2.dex */
public class UGTextView extends TextView implements up, ae {
    private tl cw;
    private cw j;
    private float xt;

    public UGTextView(Context context) {
        super(context);
        this.cw = new tl(this);
    }

    public float getBorderRadius() {
        return this.cw.j();
    }

    @Override // com.bytedance.adsdk.ugeno.cw.up, com.bytedance.adsdk.ugeno.j.ae
    public float getRipple() {
        return this.xt;
    }

    @Override // com.bytedance.adsdk.ugeno.j.ae
    public float getRubIn() {
        return this.cw.getRubIn();
    }

    @Override // com.bytedance.adsdk.ugeno.j.ae
    public float getShine() {
        return this.cw.getShine();
    }

    @Override // com.bytedance.adsdk.ugeno.j.ae
    public float getStretch() {
        return this.cw.getStretch();
    }

    public void j(cw cwVar) {
        this.j = cwVar;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        cw cwVar = this.j;
        if (cwVar != null) {
            cwVar.up();
        }
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cw cwVar = this.j;
        if (cwVar != null) {
            cwVar.m();
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        cw cwVar = this.j;
        if (cwVar != null) {
            cwVar.j(canvas, this);
            this.j.j(canvas);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        cw cwVar = this.j;
        if (cwVar != null) {
            cwVar.j(i, i2, i3, i4);
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i, int i2) {
        cw cwVar = this.j;
        if (cwVar == null) {
            super.onMeasure(i, i2);
        } else {
            int[] iArrJ = cwVar.j(i, i2);
            super.onMeasure(iArrJ[0], iArrJ[1]);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        cw cwVar = this.j;
        if (cwVar != null) {
            cwVar.xt(i, i2, i3, i3);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        cw cwVar = this.j;
        if (cwVar != null) {
            cwVar.j(z);
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.cw.j(i);
    }

    public void setBorderRadius(float f) {
        tl tlVar = this.cw;
        if (tlVar != null) {
            tlVar.j(f);
        }
    }

    public void setRipple(float f) {
        this.xt = f;
        tl tlVar = this.cw;
        if (tlVar != null) {
            tlVar.xt(f);
        }
        postInvalidate();
    }

    public void setRubIn(float f) {
        tl tlVar = this.cw;
        if (tlVar != null) {
            tlVar.up(f);
        }
    }

    public void setShine(float f) {
        tl tlVar = this.cw;
        if (tlVar != null) {
            tlVar.cw(f);
        }
    }

    public void setStretch(float f) {
        tl tlVar = this.cw;
        if (tlVar != null) {
            tlVar.r(f);
        }
    }
}
