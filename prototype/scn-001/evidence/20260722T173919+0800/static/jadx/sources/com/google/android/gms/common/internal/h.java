package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import defpackage.dn5;
import defpackage.jm5;
import defpackage.wf1;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends jm5 {
    h(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.ISignInButtonCreator");
    }

    public final wf1 l(wf1 wf1Var, zax zaxVar) throws RemoteException {
        Parcel parcelF = f();
        dn5.d(parcelF, wf1Var);
        dn5.c(parcelF, zaxVar);
        Parcel parcelI = i(2, parcelF);
        wf1 wf1VarB = wf1.a.b(parcelI.readStrongBinder());
        parcelI.recycle();
        return wf1VarB;
    }
}
