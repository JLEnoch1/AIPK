package com.bytedance.msdk.cw.j.j;

import android.app.Activity;
import android.util.SparseArray;
import com.bytedance.sdk.component.utils.vl;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public class g extends cw {
    public g(com.bytedance.msdk.cw.cw.xt.j.j.xt xtVar, Function<SparseArray<Object>, Object> function) {
        super(xtVar, function);
    }

    public void cw(Activity activity) {
        com.bytedance.msdk.cw.cw.xt.j.j.xt xtVar = ((cw) this).g;
        if (xtVar != null) {
            xtVar.m();
        }
        if (((cw) this).oq != null) {
            ((cw) this).oq.apply(com.bytedance.sdk.openadsdk.i.r.j().j(8113).j(20033, activity).j(Void.class).xt());
        }
    }

    @Override // com.bytedance.msdk.xt.cw
    public void j(Activity activity, Object obj, String str) {
        try {
            cw(activity);
        } catch (Exception e) {
            vl.j(e);
        }
    }
}
