package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.internal.b;

/* JADX INFO: loaded from: classes3.dex */
final class s implements b.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ t f10423a;

    s(t tVar) {
        this.f10423a = tVar;
    }

    @Override // com.google.android.gms.common.internal.b.e
    public final void a() {
        this.f10423a.m.n.post(new r(this));
    }
}
