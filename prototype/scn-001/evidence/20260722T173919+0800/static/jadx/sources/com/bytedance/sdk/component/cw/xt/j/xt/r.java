package com.bytedance.sdk.component.cw.xt.j.xt;

import com.bytedance.sdk.component.cw.xt.la;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class r {
    private final Set<la> j = new LinkedHashSet();

    public synchronized boolean cw(la laVar) {
        return this.j.contains(laVar);
    }

    public synchronized void j(la laVar) {
        this.j.add(laVar);
    }

    public synchronized void xt(la laVar) {
        this.j.remove(laVar);
    }
}
