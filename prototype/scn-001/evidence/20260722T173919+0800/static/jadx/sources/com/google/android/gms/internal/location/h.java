package com.google.android.gms.internal.location;

import android.location.Location;
import com.google.android.gms.common.api.internal.d;
import defpackage.ox1;

/* JADX INFO: loaded from: classes3.dex */
final class h implements d.b<ox1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ Location f10629a;

    h(g gVar, Location location) {
        this.f10629a = location;
    }

    @Override // com.google.android.gms.common.api.internal.d.b
    public final /* synthetic */ void a(ox1 ox1Var) {
        ox1Var.onLocationChanged(this.f10629a);
    }

    @Override // com.google.android.gms.common.api.internal.d.b
    public final void b() {
    }
}
