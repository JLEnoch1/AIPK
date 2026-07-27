package com.bytedance.sdk.openadsdk.core.xt.j.xt;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.qv;
import com.bytedance.sdk.openadsdk.core.tj.x;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class j extends xt {
    private int m;
    private com.bytedance.sdk.openadsdk.core.nativeexpress.cw up;

    public j() {
    }

    public void j(com.bytedance.sdk.openadsdk.core.nativeexpress.cw cwVar) {
        this.up = cwVar;
    }

    public j(n nVar, Context context) {
        this.j = nVar;
        this.xt = context;
    }

    public void j(int i) {
        this.m = i;
    }

    @Override // com.bytedance.sdk.openadsdk.core.xt.j.j
    public void j(View view) {
        this.r = view;
    }

    @Override // com.bytedance.sdk.openadsdk.core.xt.j.j
    public int j(Map<String, Object> map, com.bytedance.sdk.openadsdk.core.xt.j.cw cwVar) {
        if (this.up == null) {
            return 0;
        }
        if (this.cw == null) {
            this.cw = new qv();
        }
        View viewM = this.cw.m();
        int[] iArrJ = new int[2];
        int[] iArrCw = new int[2];
        if (viewM != null) {
            iArrJ = ed.j(viewM);
            iArrCw = ed.cw(viewM);
        }
        this.up.j(this.r, this.m, new x.j().r(this.cw.ws()).cw(this.cw.az()).xt(this.cw.av()).j(this.cw.i()).xt(this.cw.vl()).j(this.cw.jy()).j(iArrJ[0]).xt(iArrJ[1]).cw(iArrCw[0]).r(iArrCw[1]).j(this.cw.up()).j(this.cw.oq()).j());
        return 1;
    }
}
