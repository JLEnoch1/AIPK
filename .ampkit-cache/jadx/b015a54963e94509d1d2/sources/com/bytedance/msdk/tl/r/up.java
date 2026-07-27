package com.bytedance.msdk.tl.r;

import android.util.SparseArray;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public class up {
    public static void j(com.bytedance.sdk.gromore.j.xt.j jVar) {
        if (jVar == null) {
            return;
        }
        Function<SparseArray<Object>, Object> functionCh = jVar.ch();
        if (functionCh != null) {
            Object objApply = functionCh.apply(com.bytedance.sdk.openadsdk.i.r.j().j(10001).j(Boolean.class).xt());
            if (objApply instanceof Boolean) {
                j.j(((Boolean) objApply).booleanValue());
            }
        }
        if (jVar.a() != null) {
            Object objApply2 = functionCh.apply(com.bytedance.sdk.openadsdk.i.r.j().j(10003).j(Map.class).xt());
            if (objApply2 instanceof Map) {
                System.out.println("onetap " + objApply2.toString());
                cw.j((Map) objApply2);
            }
        }
        xt.j(jVar.s());
        r.j(jVar.l());
    }
}
