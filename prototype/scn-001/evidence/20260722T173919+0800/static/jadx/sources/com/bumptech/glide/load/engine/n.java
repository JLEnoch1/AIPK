package com.bumptech.glide.load.engine;

import defpackage.ct1;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<ct1, i<?>> f7836a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<ct1, i<?>> f7837b = new HashMap();

    n() {
    }

    private Map<ct1, i<?>> b(boolean z) {
        return z ? this.f7837b : this.f7836a;
    }

    i<?> a(ct1 ct1Var, boolean z) {
        return b(z).get(ct1Var);
    }

    void c(ct1 ct1Var, i<?> iVar) {
        b(iVar.p()).put(ct1Var, iVar);
    }

    void d(ct1 ct1Var, i<?> iVar) {
        Map<ct1, i<?>> mapB = b(iVar.p());
        if (iVar.equals(mapB.get(ct1Var))) {
            mapB.remove(ct1Var);
        }
    }
}
