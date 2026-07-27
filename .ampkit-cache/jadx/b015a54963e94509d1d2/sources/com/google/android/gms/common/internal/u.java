package com.google.android.gms.common.internal;

import android.os.Bundle;
import androidx.annotation.BinderThread;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: loaded from: classes3.dex */
public final class u extends m {
    final /* synthetic */ b g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @BinderThread
    public u(b bVar, @Nullable int i, Bundle bundle) {
        super(bVar, i, null);
        this.g = bVar;
    }

    @Override // com.google.android.gms.common.internal.m
    protected final void f(ConnectionResult connectionResult) {
        if (this.g.p() && b.b0(this.g)) {
            b.X(this.g, 16);
        } else {
            this.g.p.a(connectionResult);
            this.g.G(connectionResult);
        }
    }

    @Override // com.google.android.gms.common.internal.m
    protected final boolean g() {
        this.g.p.a(ConnectionResult.e);
        return true;
    }
}
