package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import defpackage.gn5;
import defpackage.ns3;

/* JADX INFO: loaded from: classes3.dex */
abstract class d0 extends gn5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final ns3 f10372b;

    public d0(int i, ns3 ns3Var) {
        super(i);
        this.f10372b = ns3Var;
    }

    @Override // com.google.android.gms.common.api.internal.j0
    public final void a(@NonNull Status status) {
        this.f10372b.c(new ApiException(status));
    }

    @Override // com.google.android.gms.common.api.internal.j0
    public final void b(@NonNull Exception exc) {
        this.f10372b.c(exc);
    }

    @Override // com.google.android.gms.common.api.internal.j0
    public final void c(t tVar) throws DeadObjectException {
        try {
            h(tVar);
        } catch (DeadObjectException e) {
            a(j0.e(e));
            throw e;
        } catch (RemoteException e2) {
            a(j0.e(e2));
        } catch (RuntimeException e3) {
            this.f10372b.c(e3);
        }
    }

    protected abstract void h(t tVar) throws RemoteException;
}
