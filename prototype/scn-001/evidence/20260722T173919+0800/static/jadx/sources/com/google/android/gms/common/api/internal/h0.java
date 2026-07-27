package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Status;
import defpackage.gn5;
import defpackage.np3;
import defpackage.ns3;

/* JADX INFO: loaded from: classes3.dex */
public final class h0 extends gn5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f10390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ns3 f10391c;
    private final np3 d;

    public h0(int i, h hVar, ns3 ns3Var, np3 np3Var) {
        super(i);
        this.f10391c = ns3Var;
        this.f10390b = hVar;
        this.d = np3Var;
        if (i == 2 && hVar.c()) {
            throw new IllegalArgumentException("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
        }
    }

    @Override // com.google.android.gms.common.api.internal.j0
    public final void a(@NonNull Status status) {
        this.f10391c.c(this.d.a(status));
    }

    @Override // com.google.android.gms.common.api.internal.j0
    public final void b(@NonNull Exception exc) {
        this.f10391c.c(exc);
    }

    @Override // com.google.android.gms.common.api.internal.j0
    public final void c(t tVar) throws DeadObjectException {
        try {
            this.f10390b.b(tVar.v(), this.f10391c);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            a(j0.e(e2));
        } catch (RuntimeException e3) {
            this.f10391c.c(e3);
        }
    }

    @Override // com.google.android.gms.common.api.internal.j0
    public final void d(@NonNull l lVar, boolean z) {
        lVar.d(this.f10391c, z);
    }

    @Override // defpackage.gn5
    public final boolean f(t tVar) {
        return this.f10390b.c();
    }

    @Override // defpackage.gn5
    @Nullable
    public final Feature[] g(t tVar) {
        return this.f10390b.e();
    }
}
