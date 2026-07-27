package com.google.android.gms.signin.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import defpackage.dn5;
import defpackage.go5;
import defpackage.jm5;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends jm5 {
    c(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.signin.internal.ISignInService");
    }

    public final void l(zai zaiVar, go5 go5Var) throws RemoteException {
        Parcel parcelF = f();
        dn5.c(parcelF, zaiVar);
        dn5.d(parcelF, go5Var);
        j(12, parcelF);
    }
}
