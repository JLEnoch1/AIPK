package com.bytedance.sdk.component.widget.recycler;

import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import com.bytedance.sdk.component.widget.recycler.RecyclerView;

/* JADX INFO: loaded from: classes2.dex */
public class g extends vl {
    private tl cw;
    private tl xt;

    private tl r(RecyclerView.g gVar) {
        tl tlVar = this.xt;
        if (tlVar == null || tlVar.j != gVar) {
            this.xt = tl.xt(gVar);
        }
        return this.xt;
    }

    private tl up(RecyclerView.g gVar) {
        tl tlVar = this.cw;
        if (tlVar == null || tlVar.j != gVar) {
            this.cw = tl.j(gVar);
        }
        return this.cw;
    }

    @Override // com.bytedance.sdk.component.widget.recycler.vl
    public int[] j(RecyclerView.g gVar, View view) {
        int[] iArr = new int[2];
        if (gVar.cw()) {
            iArr[0] = j(gVar, view, up(gVar));
        } else {
            iArr[0] = 0;
        }
        if (gVar.r()) {
            iArr[1] = j(gVar, view, r(gVar));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    @Override // com.bytedance.sdk.component.widget.recycler.vl
    protected m xt(RecyclerView.g gVar) {
        if (gVar instanceof RecyclerView.mi.xt) {
            return new m(this.j.getContext()) { // from class: com.bytedance.sdk.component.widget.recycler.g.1
                @Override // com.bytedance.sdk.component.widget.recycler.m, com.bytedance.sdk.component.widget.recycler.RecyclerView.mi
                protected void j(View view, RecyclerView.kt ktVar, RecyclerView.mi.j jVar) {
                    g gVar2 = g.this;
                    int[] iArrJ = gVar2.j(gVar2.j.getLayoutManager(), view);
                    int i = iArrJ[0];
                    int i2 = iArrJ[1];
                    int iJ = j(Math.max(Math.abs(i), Math.abs(i2)));
                    if (iJ > 0) {
                        jVar.update(i, i2, iJ, ((m) this).xt);
                    }
                }

                @Override // com.bytedance.sdk.component.widget.recycler.m
                protected int xt(int i) {
                    return Math.min(100, super.xt(i));
                }

                @Override // com.bytedance.sdk.component.widget.recycler.m
                protected float j(DisplayMetrics displayMetrics) {
                    return 100.0f / displayMetrics.densityDpi;
                }
            };
        }
        return null;
    }

    private View xt(RecyclerView.g gVar, tl tlVar) {
        int iMi = gVar.mi();
        View view = null;
        if (iMi == 0) {
            return null;
        }
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < iMi; i2++) {
            View viewTl = gVar.tl(i2);
            int iJ = tlVar.j(viewTl);
            if (iJ < i) {
                view = viewTl;
                i = iJ;
            }
        }
        return view;
    }

    @Override // com.bytedance.sdk.component.widget.recycler.vl
    public View j(RecyclerView.g gVar) {
        if (gVar.r()) {
            return j(gVar, r(gVar));
        }
        if (gVar.cw()) {
            return j(gVar, up(gVar));
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.sdk.component.widget.recycler.vl
    public int j(RecyclerView.g gVar, int i, int i2) {
        View viewXt;
        int iR;
        PointF pointFCw;
        int iP = gVar.p();
        if (iP == 0) {
            return -1;
        }
        if (gVar.r()) {
            viewXt = xt(gVar, r(gVar));
        } else {
            viewXt = gVar.cw() ? xt(gVar, up(gVar)) : null;
        }
        if (viewXt == null || (iR = gVar.r(viewXt)) == -1) {
            return -1;
        }
        boolean z = false;
        boolean z2 = !gVar.cw() ? i2 <= 0 : i <= 0;
        if ((gVar instanceof RecyclerView.mi.xt) && (pointFCw = ((RecyclerView.mi.xt) gVar).cw(iP - 1)) != null && (pointFCw.x < 0.0f || pointFCw.y < 0.0f)) {
            z = true;
        }
        return z ? z2 ? iR - 1 : iR : z2 ? iR + 1 : iR;
    }

    private int j(RecyclerView.g gVar, View view, tl tlVar) {
        int iUp;
        int iJ = tlVar.j(view) + (tlVar.up(view) / 2);
        if (gVar.az()) {
            iUp = tlVar.cw() + (tlVar.m() / 2);
        } else {
            iUp = tlVar.up() / 2;
        }
        return iJ - iUp;
    }

    private View j(RecyclerView.g gVar, tl tlVar) {
        int iUp;
        int iMi = gVar.mi();
        View view = null;
        if (iMi == 0) {
            return null;
        }
        if (gVar.az()) {
            iUp = tlVar.cw() + (tlVar.m() / 2);
        } else {
            iUp = tlVar.up() / 2;
        }
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < iMi; i2++) {
            View viewTl = gVar.tl(i2);
            int iAbs = Math.abs((tlVar.j(viewTl) + (tlVar.up(viewTl) / 2)) - iUp);
            if (iAbs < i) {
                view = viewTl;
                i = iAbs;
            }
        }
        return view;
    }
}
