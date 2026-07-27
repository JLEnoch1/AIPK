package com.bytedance.sdk.openadsdk.core.ugeno.component.interact;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.a;
import com.bytedance.sdk.openadsdk.core.tj.n;

/* JADX INFO: loaded from: classes3.dex */
public class r {
    m cw;
    n j;
    cw r;
    up xt;

    public r(n nVar, boolean z, j jVar) {
        this.j = nVar;
        cw cwVar = new cw(nVar);
        this.r = cwVar;
        this.xt = new up(this.j, z, jVar, cwVar);
        this.cw = new m(this.j, z, jVar, this.r);
    }

    private boolean j(boolean z) {
        int iTl = uf.tl(this.j);
        if (iTl == 5 || iTl == 9) {
            return true;
        }
        return (iTl == 3 || iTl == 4) ? z : iTl == 7 || iTl == 8;
    }

    private void xt(ViewGroup viewGroup, View view) {
        if (viewGroup != null) {
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                if ("easy_pfwv".equals(childAt.getTag())) {
                    viewGroup.removeView(childAt);
                    this.xt.r();
                    this.cw.r();
                }
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup2 = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup2.getChildCount(); i2++) {
                View childAt2 = viewGroup2.getChildAt(i2);
                if ("easy_pfwv".equals(childAt2.getTag())) {
                    viewGroup2.removeView(childAt2);
                    this.xt.r();
                    this.cw.r();
                }
            }
        }
    }

    public void j(ViewGroup viewGroup, View view) {
        xt(viewGroup, view);
        if ((viewGroup instanceof FrameLayout) || (viewGroup instanceof RelativeLayout)) {
            if (this.xt.cw()) {
                int iCw = a.m(this.j).cw();
                boolean z = iCw == 0 || iCw == 2;
                if (j(true)) {
                    this.r.j(this.xt.j(), z);
                    up upVar = this.xt;
                    if (z) {
                        view = viewGroup;
                    }
                    upVar.j(viewGroup, view, true);
                    return;
                }
                return;
            }
            if (this.cw.cw()) {
                int iXt = a.up(this.j).xt();
                boolean z2 = iXt == 0 || iXt == 2;
                if (j(false)) {
                    this.r.j(this.cw.j(), z2);
                    m mVar = this.cw;
                    if (z2) {
                        view = viewGroup;
                    }
                    mVar.j(viewGroup, view, iXt != 2);
                }
            }
        }
    }

    public ae j() {
        if (this.xt.cw()) {
            return this.xt.xt();
        }
        if (this.cw.cw()) {
            return this.cw.xt();
        }
        return new ae() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.component.interact.r.1
            @Override // com.bytedance.sdk.openadsdk.core.ugeno.component.interact.ae
            public void cw() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.ugeno.component.interact.ae
            public void j() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.ugeno.component.interact.ae
            public void j(boolean z) {
            }

            @Override // com.bytedance.sdk.openadsdk.core.ugeno.component.interact.ae
            public void r() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.ugeno.component.interact.ae
            public void xt() {
            }
        };
    }

    public void xt() {
        this.xt.r();
        this.cw.r();
    }

    public void j(com.bytedance.sdk.openadsdk.ch.j.xt.j.xt xtVar) {
        m mVar = this.cw;
        if (mVar != null) {
            mVar.j(xtVar);
        }
        up upVar = this.xt;
        if (upVar != null) {
            upVar.j(xtVar);
        }
    }
}
