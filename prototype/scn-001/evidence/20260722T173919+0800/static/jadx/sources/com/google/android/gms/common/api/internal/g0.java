package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.internal.d;
import defpackage.kn5;
import defpackage.ns3;

/* JADX INFO: loaded from: classes3.dex */
public final class g0 extends d0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kn5 f10383c;

    public g0(kn5 kn5Var, ns3 ns3Var) {
        super(3, ns3Var);
        this.f10383c = kn5Var;
    }

    @Override // com.google.android.gms.common.api.internal.j0
    public final /* bridge */ /* synthetic */ void d(@NonNull l lVar, boolean z) {
    }

    @Override // defpackage.gn5
    public final boolean f(t tVar) {
        return this.f10383c.f23415a.f();
    }

    @Override // defpackage.gn5
    @Nullable
    public final Feature[] g(t tVar) {
        return this.f10383c.f23415a.c();
    }

    @Override // com.google.android.gms.common.api.internal.d0
    public final void h(t tVar) throws RemoteException {
        this.f10383c.f23415a.d(tVar.v(), this.f10372b);
        d.a aVarB = this.f10383c.f23415a.b();
        if (aVarB != null) {
            tVar.x().put(aVarB, this.f10383c);
        }
    }
}
