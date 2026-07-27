package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;
import defpackage.mz2;

/* JADX INFO: loaded from: classes3.dex */
final class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConnectionResult f10400b;

    k0(ConnectionResult connectionResult, int i) {
        mz2.k(connectionResult);
        this.f10400b = connectionResult;
        this.f10399a = i;
    }

    final int a() {
        return this.f10399a;
    }

    final ConnectionResult b() {
        return this.f10400b;
    }
}
