package com.bytedance.sdk.component.widget.recycler;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import com.bytedance.sdk.component.widget.recycler.RecyclerView;

/* JADX INFO: loaded from: classes2.dex */
public class m extends RecyclerView.mi {
    protected PointF cw;
    private final float m;
    protected final LinearInterpolator j = new LinearInterpolator();
    protected final DecelerateInterpolator xt = new DecelerateInterpolator();
    protected int r = 0;
    protected int up = 0;

    public m(Context context) {
        this.m = j(context.getResources().getDisplayMetrics());
    }

    private int xt(int i, int i2) {
        int i3 = i - i2;
        if (i * i3 <= 0) {
            return 0;
        }
        return i3;
    }

    protected int cw() {
        PointF pointF = this.cw;
        if (pointF == null) {
            return 0;
        }
        float f = pointF.y;
        if (f != 0.0f) {
            return f > 0.0f ? 1 : -1;
        }
        return 0;
    }

    @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.mi
    protected void j(View view, RecyclerView.kt ktVar, RecyclerView.mi.j jVar) {
        int iXt = xt(view, xt());
        int iJ = j(view, cw());
        int iJ2 = j((int) Math.sqrt((iXt * iXt) + (iJ * iJ)));
        if (iJ2 > 0) {
            jVar.update(-iXt, -iJ, iJ2, this.xt);
        }
    }

    protected int xt(int i) {
        return (int) Math.ceil(Math.abs(i) * this.m);
    }

    protected int xt() {
        PointF pointF = this.cw;
        if (pointF == null) {
            return 0;
        }
        float f = pointF.x;
        if (f != 0.0f) {
            return f > 0.0f ? 1 : -1;
        }
        return 0;
    }

    public int xt(View view, int i) {
        RecyclerView.g gVarR = r();
        if (gVarR == null || !gVarR.cw()) {
            return 0;
        }
        RecyclerView.oq oqVar = (RecyclerView.oq) view.getLayoutParams();
        return j(gVarR.ae(view) - ((ViewGroup.MarginLayoutParams) oqVar).leftMargin, gVarR.g(view) + ((ViewGroup.MarginLayoutParams) oqVar).rightMargin, gVarR.x(), gVarR.f() - gVarR.s(), i);
    }

    @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.mi
    protected void j(int i, int i2, RecyclerView.kt ktVar, RecyclerView.mi.j jVar) {
        if (g() == 0) {
            up();
            return;
        }
        this.r = xt(this.r, i);
        int iXt = xt(this.up, i2);
        this.up = iXt;
        if (this.r == 0 && iXt == 0) {
            j(jVar);
        }
    }

    @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.mi
    protected void j() {
        this.up = 0;
        this.r = 0;
        this.cw = null;
    }

    protected float j(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    protected int j(int i) {
        return (int) Math.ceil(((double) xt(i)) / 0.3356d);
    }

    protected void j(RecyclerView.mi.j jVar) {
        PointF pointFR = r(tl());
        if (pointFR != null && (pointFR.x != 0.0f || pointFR.y != 0.0f)) {
            j(pointFR);
            this.cw = pointFR;
            this.r = (int) (pointFR.x * 10000.0f);
            this.up = (int) (pointFR.y * 10000.0f);
            jVar.update((int) (this.r * 1.2f), (int) (this.up * 1.2f), (int) (xt(10000) * 1.2f), this.j);
            return;
        }
        jVar.j(tl());
        up();
    }

    public int j(int i, int i2, int i3, int i4, int i5) {
        if (i5 == -1) {
            return i3 - i;
        }
        if (i5 != 0) {
            if (i5 == 1) {
                return i4 - i2;
            }
            throw new IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
        }
        int i6 = i3 - i;
        if (i6 > 0) {
            return i6;
        }
        int i7 = i4 - i2;
        if (i7 < 0) {
            return i7;
        }
        return 0;
    }

    public int j(View view, int i) {
        RecyclerView.g gVarR = r();
        if (gVarR == null || !gVarR.r()) {
            return 0;
        }
        RecyclerView.oq oqVar = (RecyclerView.oq) view.getLayoutParams();
        return j(gVarR.tl(view) - ((ViewGroup.MarginLayoutParams) oqVar).topMargin, gVarR.oq(view) + ((ViewGroup.MarginLayoutParams) oqVar).bottomMargin, gVarR.ch(), gVarR.v() - gVarR.a(), i);
    }
}
