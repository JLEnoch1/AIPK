package com.google.android.gms.common.api.internal;

import android.app.Activity;
import androidx.annotation.MainThread;
import androidx.annotation.VisibleForTesting;
import androidx.collection.ArraySet;
import com.google.android.gms.common.ConnectionResult;
import defpackage.lu1;
import defpackage.mz2;
import defpackage.pb;

/* JADX INFO: loaded from: classes3.dex */
public final class m extends n0 {
    private final ArraySet f;
    private final c g;

    @VisibleForTesting
    m(lu1 lu1Var, c cVar, com.google.android.gms.common.a aVar) {
        super(lu1Var, aVar);
        this.f = new ArraySet();
        this.g = cVar;
        this.f10359a.a("ConnectionlessLifecycleHelper", this);
    }

    @MainThread
    public static void t(Activity activity, c cVar, pb pbVar) {
        lu1 lu1VarC = LifecycleCallback.c(activity);
        m mVar = (m) lu1VarC.b("ConnectionlessLifecycleHelper", m.class);
        if (mVar == null) {
            mVar = new m(lu1VarC, cVar, com.google.android.gms.common.a.m());
        }
        mz2.l(pbVar, "ApiKey cannot be null");
        mVar.f.add(pbVar);
        cVar.a(mVar);
    }

    private final void u() {
        if (this.f.isEmpty()) {
            return;
        }
        this.g.a(this);
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void g() {
        super.g();
        u();
    }

    @Override // com.google.android.gms.common.api.internal.n0, com.google.android.gms.common.api.internal.LifecycleCallback
    public final void i() {
        super.i();
        u();
    }

    @Override // com.google.android.gms.common.api.internal.n0, com.google.android.gms.common.api.internal.LifecycleCallback
    public final void j() {
        super.j();
        this.g.b(this);
    }

    @Override // com.google.android.gms.common.api.internal.n0
    protected final void l(ConnectionResult connectionResult, int i) {
        this.g.E(connectionResult, i);
    }

    @Override // com.google.android.gms.common.api.internal.n0
    protected final void m() {
        this.g.F();
    }

    final ArraySet s() {
        return this.f;
    }
}
