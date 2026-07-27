package com.google.android.gms.common.api.internal;

import defpackage.fp5;

/* JADX INFO: loaded from: classes3.dex */
final class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ BasePendingResult f10413a;

    /* synthetic */ p0(BasePendingResult basePendingResult, fp5 fp5Var) {
        this.f10413a = basePendingResult;
    }

    protected final void finalize() throws Throwable {
        BasePendingResult.j(this.f10413a.h);
        super.finalize();
    }
}
