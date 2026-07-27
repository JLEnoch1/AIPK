package com.bytedance.sdk.openadsdk.core.component.reward.draw;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.sdk.component.widget.recycler.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class j extends RecyclerView.j<up> {
    private final float cw;
    private final Context j;
    private final float r;
    private final List<xt> xt = new ArrayList();
    private final List<up> up = new ArrayList();

    public j(Context context, float f, float f2) {
        this.j = context;
        this.cw = f;
        this.r = f2;
    }

    @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.j
    /* JADX INFO: renamed from: cw, reason: merged with bridge method [inline-methods] */
    public up j(ViewGroup viewGroup, int i) {
        up upVar = new up(com.bytedance.sdk.openadsdk.res.up.qv(this.j));
        this.up.add(upVar);
        return upVar;
    }

    @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.j
    public int j() {
        return Integer.MAX_VALUE;
    }

    public void r() {
        Iterator<up> it = this.up.iterator();
        while (it.hasNext()) {
            it.next().wq();
        }
        this.up.clear();
    }

    @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.j
    public long xt(int i) {
        return i;
    }

    public void j(List<xt> list) {
        this.xt.clear();
        this.xt.addAll(list);
        cw();
    }

    @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.j
    public void j(up upVar) {
        super.j(upVar);
        upVar.wq();
    }

    @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.j
    public void j(up upVar, int i) {
        List<xt> list = this.xt;
        upVar.j(list.get(i % list.size()), this.cw, this.r);
    }
}
