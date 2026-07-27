package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Status;
import defpackage.qr2;

/* JADX INFO: loaded from: classes3.dex */
final class j implements qr2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ BasePendingResult f10394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ l f10395b;

    j(l lVar, BasePendingResult basePendingResult) {
        this.f10395b = lVar;
        this.f10394a = basePendingResult;
    }

    @Override // qr2.a
    public final void a(Status status) {
        this.f10395b.f10401a.remove(this.f10394a);
    }
}
