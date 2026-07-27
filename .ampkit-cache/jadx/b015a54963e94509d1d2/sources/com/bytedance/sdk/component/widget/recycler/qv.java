package com.bytedance.sdk.component.widget.recycler;

import android.view.View;
import com.bytedance.sdk.component.widget.recycler.RecyclerView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class qv extends RecyclerView.m {
    boolean tl = true;

    @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.m
    public boolean ae(RecyclerView.v vVar) {
        return !this.tl || vVar.ws();
    }

    @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.m
    public boolean cw(RecyclerView.v vVar, RecyclerView.m.xt xtVar, RecyclerView.m.xt xtVar2) {
        int i = xtVar.j;
        int i2 = xtVar2.j;
        if (i != i2 || xtVar.xt != xtVar2.xt) {
            return j(vVar, i, xtVar.xt, i2, xtVar2.xt);
        }
        g(vVar);
        return false;
    }

    public final void g(RecyclerView.v vVar) {
        m(vVar);
    }

    public abstract boolean j(RecyclerView.v vVar);

    public abstract boolean j(RecyclerView.v vVar, int i, int i2, int i3, int i4);

    @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.m
    public boolean j(RecyclerView.v vVar, RecyclerView.m.xt xtVar, RecyclerView.m.xt xtVar2) {
        int i = xtVar.j;
        int i2 = xtVar.xt;
        View view = vVar.j;
        int left = xtVar2 == null ? view.getLeft() : xtVar2.j;
        int top = xtVar2 == null ? view.getTop() : xtVar2.xt;
        if (vVar.i() || (i == left && i2 == top)) {
            return j(vVar);
        }
        view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
        return j(vVar, i, i2, left, top);
    }

    public abstract boolean j(RecyclerView.v vVar, RecyclerView.v vVar2, int i, int i2, int i3, int i4);

    public final void oq(RecyclerView.v vVar) {
        m(vVar);
    }

    public final void tl(RecyclerView.v vVar) {
        m(vVar);
    }

    public abstract boolean xt(RecyclerView.v vVar);

    @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.m
    public boolean xt(RecyclerView.v vVar, RecyclerView.m.xt xtVar, RecyclerView.m.xt xtVar2) {
        int i;
        int i2;
        return (xtVar == null || ((i = xtVar.j) == (i2 = xtVar2.j) && xtVar.xt == xtVar2.xt)) ? xt(vVar) : j(vVar, i, xtVar.xt, i2, xtVar2.xt);
    }

    @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.m
    public boolean j(RecyclerView.v vVar, RecyclerView.v vVar2, RecyclerView.m.xt xtVar, RecyclerView.m.xt xtVar2) {
        int i;
        int i2;
        int i3 = xtVar.j;
        int i4 = xtVar.xt;
        if (vVar2.L_()) {
            int i5 = xtVar.j;
            i2 = xtVar.xt;
            i = i5;
        } else {
            i = xtVar2.j;
            i2 = xtVar2.xt;
        }
        return j(vVar, vVar2, i3, i4, i, i2);
    }

    public final void j(RecyclerView.v vVar, boolean z) {
        m(vVar);
    }
}
