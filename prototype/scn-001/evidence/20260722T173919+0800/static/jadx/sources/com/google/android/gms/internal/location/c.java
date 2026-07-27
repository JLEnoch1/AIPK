package com.google.android.gms.internal.location;

import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;
import defpackage.cu6;
import defpackage.cx1;

/* JADX INFO: loaded from: classes3.dex */
final class c extends cu6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.common.api.internal.d<cx1> f10625a;

    c(com.google.android.gms.common.api.internal.d<cx1> dVar) {
        this.f10625a = dVar;
    }

    public final synchronized void f() {
        this.f10625a.a();
    }

    @Override // defpackage.at6
    public final void t0(LocationResult locationResult) {
        this.f10625a.c(new d(this, locationResult));
    }

    @Override // defpackage.at6
    public final void w(LocationAvailability locationAvailability) {
        this.f10625a.c(new e(this, locationAvailability));
    }
}
