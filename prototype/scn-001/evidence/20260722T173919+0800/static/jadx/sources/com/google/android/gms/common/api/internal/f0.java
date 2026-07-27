package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import defpackage.mz2;

/* JADX INFO: loaded from: classes3.dex */
public final class f0 extends j0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final b f10376b;

    public f0(int i, b bVar) {
        super(i);
        this.f10376b = (b) mz2.l(bVar, "Null methods are not runnable.");
    }

    @Override // com.google.android.gms.common.api.internal.j0
    public final void a(@NonNull Status status) {
        try {
            this.f10376b.o(status);
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // com.google.android.gms.common.api.internal.j0
    public final void b(@NonNull Exception exc) {
        try {
            this.f10376b.o(new Status(10, exc.getClass().getSimpleName() + ": " + exc.getLocalizedMessage()));
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // com.google.android.gms.common.api.internal.j0
    public final void c(t tVar) throws DeadObjectException {
        try {
            this.f10376b.m(tVar.v());
        } catch (RuntimeException e) {
            b(e);
        }
    }

    @Override // com.google.android.gms.common.api.internal.j0
    public final void d(@NonNull l lVar, boolean z) {
        lVar.c(this.f10376b, z);
    }
}
