package com.google.android.gms.internal.location;

import android.location.Location;
import defpackage.bx6;
import defpackage.ox1;

/* JADX INFO: loaded from: classes3.dex */
final class g extends bx6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.common.api.internal.d<ox1> f10628a;

    @Override // defpackage.nw6
    public final synchronized void onLocationChanged(Location location) {
        this.f10628a.c(new h(this, location));
    }
}
