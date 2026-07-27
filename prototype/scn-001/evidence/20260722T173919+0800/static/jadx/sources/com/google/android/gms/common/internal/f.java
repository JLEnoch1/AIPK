package com.google.android.gms.common.internal;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.b;
import defpackage.j20;

/* JADX INFO: loaded from: classes3.dex */
final class f implements b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ j20 f10507a;

    f(j20 j20Var) {
        this.f10507a = j20Var;
    }

    @Override // com.google.android.gms.common.internal.b.a
    public final void a(@Nullable Bundle bundle) {
        this.f10507a.a(bundle);
    }

    @Override // com.google.android.gms.common.internal.b.a
    public final void onConnectionSuspended(int i) {
        this.f10507a.onConnectionSuspended(i);
    }
}
