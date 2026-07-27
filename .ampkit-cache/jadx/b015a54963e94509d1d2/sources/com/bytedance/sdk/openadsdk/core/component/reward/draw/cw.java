package com.bytedance.sdk.openadsdk.core.component.reward.draw;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.component.widget.recycler.RecyclerView;
import com.bytedance.sdk.component.widget.recycler.g;

/* JADX INFO: loaded from: classes3.dex */
public class cw extends com.bytedance.sdk.component.widget.recycler.up {
    private j ch;
    private boolean f;
    private int kt;
    private final g mi;
    private final RecyclerView.qv s;
    private int tj;
    private boolean v;
    public boolean w;
    private int x;

    public interface j {
        void j();

        void j(boolean z, int i);

        void j(boolean z, int i, boolean z2);
    }

    public cw(Context context, int i, boolean z) {
        super(context, i, z);
        this.f = false;
        this.w = true;
        this.v = true;
        this.s = new RecyclerView.qv() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.draw.cw.1
            @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.qv
            public void j(View view) {
                if (cw.this.ch == null || cw.this.mi() != 1) {
                    return;
                }
                cw.this.ch.j();
            }

            @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.qv
            public void xt(View view) {
                if (cw.this.ch != null) {
                    cw.this.ch.j(cw.this.kt >= 0, cw.this.r(view));
                }
            }
        };
        this.mi = new g();
    }

    @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.g
    public void cw(RecyclerView recyclerView) {
        super.cw(recyclerView);
        this.mi.j(recyclerView);
        recyclerView.j(this.s);
    }

    @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.g
    public void qv(int i) {
        boolean z;
        j jVar;
        this.tj = i;
        if (i == 0) {
            View viewJ = this.mi.j(this);
            if (viewJ != null) {
                int iR = r(viewJ);
                z = this.x == iR;
                this.x = iR;
            } else {
                z = true;
            }
            if (this.f) {
                this.f = false;
                this.v = this.w;
                if (!z && (jVar = this.ch) != null) {
                    boolean z2 = this.kt >= 0;
                    int i2 = this.x;
                    jVar.j(z2, i2, i2 == p() - 1);
                }
            }
        }
        if (i == 2) {
            this.f = true;
        }
    }

    @Override // com.bytedance.sdk.component.widget.recycler.up, com.bytedance.sdk.component.widget.recycler.RecyclerView.g
    public boolean r() {
        return this.v;
    }

    @Override // com.bytedance.sdk.component.widget.recycler.up, com.bytedance.sdk.component.widget.recycler.RecyclerView.g
    public void j(RecyclerView recyclerView, RecyclerView.av avVar) {
        super.j(recyclerView, avVar);
        try {
            up upVar = (up) recyclerView.cw(this.x);
            if (upVar != null) {
                upVar.p();
            }
        } catch (Exception e) {
            vl.cw("cubic detached exception:" + e.getMessage());
        }
    }

    public void xt(boolean z) {
        this.w = z;
        if (z || this.tj == 0) {
            this.v = z;
        }
    }

    @Override // com.bytedance.sdk.component.widget.recycler.up, com.bytedance.sdk.component.widget.recycler.RecyclerView.g
    public int xt(int i, RecyclerView.av avVar, RecyclerView.kt ktVar) {
        this.kt = i;
        return super.xt(i, avVar, ktVar);
    }

    @Override // com.bytedance.sdk.component.widget.recycler.up, com.bytedance.sdk.component.widget.recycler.RecyclerView.g
    public int j(int i, RecyclerView.av avVar, RecyclerView.kt ktVar) {
        this.kt = i;
        return super.j(i, avVar, ktVar);
    }

    public void j(j jVar) {
        this.ch = jVar;
    }
}
