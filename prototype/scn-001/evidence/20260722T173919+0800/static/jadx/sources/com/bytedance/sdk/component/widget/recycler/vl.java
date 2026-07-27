package com.bytedance.sdk.component.widget.recycler;

import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import com.bytedance.sdk.component.widget.recycler.RecyclerView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class vl extends RecyclerView.vl {
    private final RecyclerView.ws cw = new RecyclerView.ws() { // from class: com.bytedance.sdk.component.widget.recycler.vl.1
        boolean j = false;

        @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.ws
        public void j(RecyclerView recyclerView, int i) {
            super.j(recyclerView, i);
            if (i == 0 && this.j) {
                this.j = false;
                vl.this.j();
            }
        }

        @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.ws
        public void j(RecyclerView recyclerView, int i, int i2) {
            if (i == 0 && i2 == 0) {
                return;
            }
            this.j = true;
        }
    };
    RecyclerView j;
    private Scroller xt;

    private void cw() {
        this.j.xt(this.cw);
        this.j.setOnFlingListener(null);
    }

    private void xt() throws IllegalStateException {
        if (this.j.getOnFlingListener() != null) {
            throw new IllegalStateException("An instance of OnFlingListener already set.");
        }
        this.j.j(this.cw);
        this.j.setOnFlingListener(this);
    }

    public abstract int j(RecyclerView.g gVar, int i, int i2);

    public abstract View j(RecyclerView.g gVar);

    @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.vl
    public boolean j(int i, int i2) {
        RecyclerView.g layoutManager = this.j.getLayoutManager();
        if (layoutManager == null || this.j.getAdapter() == null) {
            return false;
        }
        int minFlingVelocity = this.j.getMinFlingVelocity();
        return (Math.abs(i2) > minFlingVelocity || Math.abs(i) > minFlingVelocity) && xt(layoutManager, i, i2);
    }

    public abstract int[] j(RecyclerView.g gVar, View view);

    protected RecyclerView.mi cw(RecyclerView.g gVar) {
        return xt(gVar);
    }

    private boolean xt(RecyclerView.g gVar, int i, int i2) {
        RecyclerView.mi miVarCw;
        int iJ;
        if (!(gVar instanceof RecyclerView.mi.xt) || (miVarCw = cw(gVar)) == null || (iJ = j(gVar, i, i2)) == -1) {
            return false;
        }
        miVarCw.cw(iJ);
        gVar.j(miVarCw);
        return true;
    }

    public void j(RecyclerView recyclerView) throws IllegalStateException {
        RecyclerView recyclerView2 = this.j;
        if (recyclerView2 != recyclerView) {
            if (recyclerView2 != null) {
                cw();
            }
            this.j = recyclerView;
            if (recyclerView != null) {
                xt();
                this.xt = new Scroller(this.j.getContext(), new DecelerateInterpolator());
                j();
            }
        }
    }

    @Deprecated
    protected m xt(RecyclerView.g gVar) {
        if (gVar instanceof RecyclerView.mi.xt) {
            return new m(this.j.getContext()) { // from class: com.bytedance.sdk.component.widget.recycler.vl.2
                @Override // com.bytedance.sdk.component.widget.recycler.m, com.bytedance.sdk.component.widget.recycler.RecyclerView.mi
                protected void j(View view, RecyclerView.kt ktVar, RecyclerView.mi.j jVar) {
                    vl vlVar = vl.this;
                    RecyclerView recyclerView = vlVar.j;
                    if (recyclerView != null) {
                        int[] iArrJ = vlVar.j(recyclerView.getLayoutManager(), view);
                        int i = iArrJ[0];
                        int i2 = iArrJ[1];
                        int iJ = j(Math.max(Math.abs(i), Math.abs(i2)));
                        if (iJ > 0) {
                            jVar.update(i, i2, iJ, ((m) this).xt);
                        }
                    }
                }

                @Override // com.bytedance.sdk.component.widget.recycler.m
                protected float j(DisplayMetrics displayMetrics) {
                    return 100.0f / displayMetrics.densityDpi;
                }
            };
        }
        return null;
    }

    void j() {
        RecyclerView.g layoutManager;
        View viewJ;
        RecyclerView recyclerView = this.j;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null || (viewJ = j(layoutManager)) == null) {
            return;
        }
        int[] iArrJ = j(layoutManager, viewJ);
        int i = iArrJ[0];
        if (i == 0 && iArrJ[1] == 0) {
            return;
        }
        this.j.j(i, iArrJ[1]);
    }
}
