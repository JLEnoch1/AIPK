package com.bytedance.msdk.core.j.j.xt;

import android.content.Context;
import android.util.SparseArray;
import com.bytedance.msdk.api.j.xt;
import com.bytedance.msdk.core.oq.oq;
import com.bytedance.msdk.xt.cw;
import java.util.List;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public abstract class j implements com.bytedance.msdk.core.j.j.j.j {
    public Function<SparseArray<Object>, Object> cw;
    public xt j;
    private com.bytedance.msdk.core.j.j.j.xt r;
    public oq xt;

    public boolean cw() {
        return ((com.bytedance.msdk.ae.j.j.j().r() == 1) && this.xt.la()) || ((com.bytedance.msdk.ae.j.j.j().up() == 1) && (this.xt.mi() == 0));
    }

    protected abstract void j(Context context);

    @Override // com.bytedance.msdk.core.j.j.j.j
    public final void j(Context context, Function<SparseArray<Object>, Object> function, xt xtVar, oq oqVar, com.bytedance.msdk.core.j.j.j.xt xtVar2) {
        if (function == null || xtVar == null || oqVar == null || xtVar2 == null) {
            return;
        }
        this.r = xtVar2;
        this.xt = oqVar;
        this.j = xtVar;
        this.cw = function;
        j(context);
    }

    public String xt() {
        oq oqVar = this.xt;
        return (oqVar == null || !oqVar.h() || this.xt.l() == null) ? "" : this.xt.l().oq();
    }

    public final void j(int i, String str) {
        com.bytedance.msdk.core.j.j.j.xt xtVar = this.r;
        if (xtVar != null) {
            xtVar.j(i, str);
        }
    }

    public void j(List<cw> list) {
        com.bytedance.msdk.core.j.j.j.xt xtVar = this.r;
        if (xtVar != null) {
            xtVar.j(list);
        }
    }

    public void j(cw cwVar, com.bytedance.msdk.api.j jVar) {
        com.bytedance.msdk.core.j.j.j.xt xtVar = this.r;
        if (xtVar != null) {
            xtVar.j(cwVar, jVar);
        }
    }

    public boolean j() {
        oq oqVar = this.xt;
        if (oqVar == null) {
            return false;
        }
        int iOq = oqVar.oq();
        return iOq == 1 || iOq == 3;
    }
}
