package com.bytedance.sdk.openadsdk.core.ugeno.component.xt;

import android.graphics.Rect;
import android.view.View;
import com.bytedance.adsdk.ugeno.m.tl;
import com.bytedance.sdk.component.widget.recycler.RecyclerView;
import com.bytedance.sdk.openadsdk.core.ugeno.component.xt.up;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class j {
    public static int j = 0;
    public static int xt = 1;
    private up.j cw;
    private int r = 60;
    private int up = xt;

    private int xt(View view) {
        int iJ = (int) (((double) tl.j(view.getContext())) / 2.3d);
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return Math.abs((iArr[1] + (view.getHeight() / 2)) - iJ);
    }

    public int j(RecyclerView recyclerView) {
        up.j jVar;
        View viewCw;
        up.j jVar2 = null;
        com.bytedance.sdk.component.widget.recycler.up upVar = recyclerView.getLayoutManager() instanceof com.bytedance.sdk.component.widget.recycler.up ? (com.bytedance.sdk.component.widget.recycler.up) recyclerView.getLayoutManager() : null;
        if (upVar != null) {
            int iQv = upVar.qv();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (int iOq = upVar.oq(); iOq <= iQv; iOq++) {
                Object objCw = recyclerView.cw(iOq);
                if ((objCw instanceof up.j) && (viewCw = (jVar = (up.j) objCw).cw()) != null && j(viewCw, this.r)) {
                    if (this.up == j) {
                        jVar.K_();
                        this.cw = jVar;
                        return iOq;
                    }
                    linkedHashMap.put(Integer.valueOf(iOq), jVar);
                }
            }
            int i = Integer.MAX_VALUE;
            int iIntValue = -1;
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                int iXt = xt(((up.j) entry.getValue()).cw());
                if (iXt < i) {
                    up.j jVar3 = (up.j) entry.getValue();
                    iIntValue = ((Integer) entry.getKey()).intValue();
                    jVar2 = jVar3;
                    i = iXt;
                }
            }
            up.j jVar4 = this.cw;
            if (jVar4 != jVar2) {
                if (jVar4 != null) {
                    jVar4.J_();
                }
                this.cw = jVar2;
            }
            up.j jVar5 = this.cw;
            if (jVar5 != null) {
                jVar5.K_();
                return iIntValue;
            }
        }
        return -1;
    }

    public void j() {
        up.j jVar = this.cw;
        if (jVar == null || jVar.cw() == null || j(this.cw.cw(), this.r)) {
            return;
        }
        this.cw.J_();
    }

    private int j(View view) {
        Rect rect = new Rect();
        if (!view.getLocalVisibleRect(rect) || view.getMeasuredHeight() <= 0) {
            return -1;
        }
        return (rect.height() * 100) / view.getMeasuredHeight();
    }

    private boolean j(View view, int i) {
        return view.getLocalVisibleRect(new Rect()) && view.getVisibility() == 0 && j(view) >= i;
    }
}
