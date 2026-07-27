package com.bytedance.sdk.component.tl.xt.j;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class j {
    public List<com.bytedance.sdk.component.tl.j.xt> j(int i, com.bytedance.sdk.component.tl.j.xt xtVar, boolean z, List<String> list, String str) {
        if (com.bytedance.sdk.component.tl.xt.cw.j.j(i)) {
            return xt(i, xtVar, z, list, str);
        }
        if (j(xtVar)) {
            return xt(i, xtVar, z, list, str);
        }
        return null;
    }

    public abstract boolean j(com.bytedance.sdk.component.tl.j.xt xtVar);

    public abstract boolean j(String str);

    public abstract List<com.bytedance.sdk.component.tl.j.xt> xt(int i, com.bytedance.sdk.component.tl.j.xt xtVar, boolean z, List<String> list, String str);

    public abstract boolean xt(int i, String str, com.bytedance.sdk.component.tl.j.xt xtVar);

    public boolean j(int i, String str, com.bytedance.sdk.component.tl.j.xt xtVar) {
        if (com.bytedance.sdk.component.tl.xt.cw.j.j(i)) {
            return j(str);
        }
        if (j(xtVar)) {
            return xt(i, str, xtVar);
        }
        return false;
    }
}
