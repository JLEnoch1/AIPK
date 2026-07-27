package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.BinderThread;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import defpackage.mz2;

/* JADX INFO: loaded from: classes3.dex */
public final class t extends m {

    @Nullable
    public final IBinder g;
    final /* synthetic */ b h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @BinderThread
    public t(b bVar, @Nullable int i, @Nullable IBinder iBinder, Bundle bundle) {
        super(bVar, i, bundle);
        this.h = bVar;
        this.g = iBinder;
    }

    @Override // com.google.android.gms.common.internal.m
    protected final void f(ConnectionResult connectionResult) {
        if (this.h.v != null) {
            this.h.v.b(connectionResult);
        }
        this.h.G(connectionResult);
    }

    @Override // com.google.android.gms.common.internal.m
    protected final boolean g() {
        try {
            IBinder iBinder = this.g;
            mz2.k(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            if (!this.h.z().equals(interfaceDescriptor)) {
                Log.w("GmsClient", "service descriptor mismatch: " + this.h.z() + " vs. " + interfaceDescriptor);
                return false;
            }
            IInterface iInterfaceO = this.h.o(this.g);
            if (iInterfaceO == null || !(b.a0(this.h, 2, 4, iInterfaceO) || b.a0(this.h, 3, 4, iInterfaceO))) {
                return false;
            }
            this.h.z = null;
            b bVar = this.h;
            Bundle bundleT = bVar.t();
            if (bVar.u == null) {
                return true;
            }
            this.h.u.a(bundleT);
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }
}
