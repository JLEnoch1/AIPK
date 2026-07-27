package com.google.android.gms.common.moduleinstall.internal;

import com.google.android.gms.common.moduleinstall.ModuleInstallStatusUpdate;
import defpackage.lo5;

/* JADX INFO: loaded from: classes3.dex */
final class b extends lo5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.common.api.internal.d f10551a;

    public b(com.google.android.gms.common.api.internal.d dVar) {
        this.f10551a = dVar;
    }

    @Override // defpackage.oo5
    public final void A0(ModuleInstallStatusUpdate moduleInstallStatusUpdate) {
        this.f10551a.c(new a(this, moduleInstallStatusUpdate));
    }
}
