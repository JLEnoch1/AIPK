package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import android.os.DeadObjectException;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.a.b;
import defpackage.f83;
import defpackage.mz2;
import defpackage.uk;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b<R extends f83, A extends a.b> extends BasePendingResult<R> implements uk<R> {
    private final a.c<A> o;

    @Nullable
    private final com.google.android.gms.common.api.a<?> p;

    protected b(@NonNull com.google.android.gms.common.api.a<?> aVar, @NonNull com.google.android.gms.common.api.c cVar) {
        super((com.google.android.gms.common.api.c) mz2.l(cVar, "GoogleApiClient must not be null"));
        mz2.l(aVar, "Api must not be null");
        this.o = aVar.b();
        this.p = aVar;
    }

    private void n(@NonNull RemoteException remoteException) {
        o(new Status(8, remoteException.getLocalizedMessage(), (PendingIntent) null));
    }

    protected abstract void k(@NonNull A a2) throws RemoteException;

    protected void l(@NonNull R r) {
    }

    public final void m(@NonNull A a2) throws DeadObjectException {
        try {
            k(a2);
        } catch (DeadObjectException e) {
            n(e);
            throw e;
        } catch (RemoteException e2) {
            n(e2);
        }
    }

    public final void o(@NonNull Status status) {
        mz2.b(!status.F(), "Failed result must not be success");
        R rC = c(status);
        setResult((f83) rC);
        l(rC);
    }

    @Override // defpackage.uk
    public /* bridge */ /* synthetic */ void setResult(@NonNull Object obj) {
        super.setResult((f83) obj);
    }
}
