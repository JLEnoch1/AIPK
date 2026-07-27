package com.bytedance.sdk.openadsdk.core.ugeno.component.xt;

import android.graphics.Rect;
import android.view.View;
import com.bytedance.sdk.component.widget.recycler.RecyclerView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class xt extends RecyclerView.ws {
    private int cw;
    private boolean j = false;
    private j xt;

    public xt(j jVar) {
        this.xt = jVar;
    }

    public abstract void j();

    public abstract void j(int i, int i2);

    public abstract void j(int i, View view);

    @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.ws
    public void j(RecyclerView recyclerView, int i) {
        super.j(recyclerView, i);
        com.bytedance.sdk.component.widget.recycler.up upVar = (com.bytedance.sdk.component.widget.recycler.up) recyclerView.getLayoutManager();
        if (i == 0) {
            int iQv = upVar.qv();
            if (!j(upVar.xt(iQv), 50)) {
                iQv--;
            }
            int iMax = Math.max(0, Math.max(iQv, this.cw));
            for (int iMin = Math.min(this.cw, iQv); iMin <= iMax; iMin++) {
                j(iMin, upVar.xt(iMin));
            }
            this.cw = iQv;
            int iP = upVar.p();
            this.xt.j(recyclerView);
            if ((iQv == iP - 1 && this.j) || iP == 1) {
                j();
            }
        }
        xt(recyclerView, i);
    }

    public abstract void xt(RecyclerView recyclerView, int i);

    private int j(View view) {
        Rect rect = new Rect();
        if (!view.getLocalVisibleRect(rect) || view.getMeasuredHeight() <= 0) {
            return -1;
        }
        return (rect.height() * 100) / view.getMeasuredHeight();
    }

    private boolean j(View view, int i) {
        return view != null && view.getLocalVisibleRect(new Rect()) && view.getVisibility() == 0 && j(view) >= i;
    }

    @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.ws
    public void j(RecyclerView recyclerView, int i, int i2) {
        super.j(recyclerView, i, i2);
        if (i2 == 0) {
            com.bytedance.sdk.component.widget.recycler.up upVar = (com.bytedance.sdk.component.widget.recycler.up) recyclerView.getLayoutManager();
            this.cw = upVar.oq();
            int iQv = upVar.qv();
            if (!j(upVar.xt(iQv), 50)) {
                iQv--;
            }
            int iMax = Math.max(0, Math.max(iQv, this.cw));
            for (int i3 = this.cw; i3 <= iMax; i3++) {
                j(i3, upVar.xt(i3));
            }
        }
        this.j = i2 > 0;
        this.xt.j();
        j(i, i2);
    }
}
