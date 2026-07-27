package com.bytedance.msdk.cw.j.j;

import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.component.utils.vl;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public class xt extends cw {
    public xt(com.bytedance.msdk.cw.cw.xt.j.j.xt xtVar, Function<SparseArray<Object>, Object> function) {
        super(xtVar, function);
    }

    @Override // com.bytedance.msdk.xt.cw
    public View g() {
        return m122if();
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    public View m122if() {
        try {
            if (((cw) this).oq != null) {
                Object objApply = ((cw) this).oq.apply(com.bytedance.sdk.openadsdk.i.r.j().j(8113).j(View.class).xt());
                if (objApply instanceof View) {
                    return (View) objApply;
                }
                return null;
            }
        } catch (Exception e) {
            vl.j(e);
        }
        return null;
    }
}
