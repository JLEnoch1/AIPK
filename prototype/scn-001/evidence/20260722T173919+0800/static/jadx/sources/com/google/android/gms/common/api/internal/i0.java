package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.internal.d;
import defpackage.kn5;
import defpackage.ns3;

/* JADX INFO: loaded from: classes3.dex */
public final class i0 extends d0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d.a f10393c;

    public i0(d.a aVar, ns3 ns3Var) {
        super(4, ns3Var);
        this.f10393c = aVar;
    }

    @Override // com.google.android.gms.common.api.internal.j0
    public final /* bridge */ /* synthetic */ void d(@NonNull l lVar, boolean z) {
    }

    @Override // defpackage.gn5
    public final boolean f(t tVar) {
        kn5 kn5Var = (kn5) tVar.x().get(this.f10393c);
        return kn5Var != null && kn5Var.f23415a.f();
    }

    @Override // defpackage.gn5
    @Nullable
    public final Feature[] g(t tVar) {
        kn5 kn5Var = (kn5) tVar.x().get(this.f10393c);
        if (kn5Var == null) {
            return null;
        }
        return kn5Var.f23415a.c();
    }

    @Override // com.google.android.gms.common.api.internal.d0
    public final void h(t tVar) throws RemoteException {
        kn5 kn5Var = (kn5) tVar.x().remove(this.f10393c);
        if (kn5Var == null) {
            this.f10372b.d(Boolean.FALSE);
            return;
        }
        kn5Var.f23416b.b(tVar.v(), this.f10372b);
        kn5Var.f23415a.a();
    }
}
