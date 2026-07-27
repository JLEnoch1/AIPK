package com.bytedance.sdk.component.widget.recycler;

import android.view.View;
import com.bytedance.sdk.component.widget.recycler.RecyclerView;

/* JADX INFO: loaded from: classes2.dex */
class oq {
    static int j(RecyclerView.kt ktVar, tl tlVar, View view, View view2, RecyclerView.g gVar, boolean z, boolean z2) {
        if (gVar.mi() == 0 || ktVar.r() == 0 || view == null || view2 == null) {
            return 0;
        }
        int iMax = z2 ? Math.max(0, (ktVar.r() - Math.max(gVar.r(view), gVar.r(view2))) - 1) : Math.max(0, Math.min(gVar.r(view), gVar.r(view2)));
        if (z) {
            return Math.round((iMax * (Math.abs(tlVar.xt(view2) - tlVar.j(view)) / (Math.abs(gVar.r(view) - gVar.r(view2)) + 1))) + (tlVar.cw() - tlVar.j(view)));
        }
        return iMax;
    }

    static int xt(RecyclerView.kt ktVar, tl tlVar, View view, View view2, RecyclerView.g gVar, boolean z) {
        if (gVar.mi() == 0 || ktVar.r() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return ktVar.r();
        }
        return (int) (((tlVar.xt(view2) - tlVar.j(view)) / (Math.abs(gVar.r(view) - gVar.r(view2)) + 1)) * ktVar.r());
    }

    static int j(RecyclerView.kt ktVar, tl tlVar, View view, View view2, RecyclerView.g gVar, boolean z) {
        if (gVar.mi() == 0 || ktVar.r() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(gVar.r(view) - gVar.r(view2)) + 1;
        }
        return Math.min(tlVar.m(), tlVar.xt(view2) - tlVar.j(view));
    }
}
