package com.google.android.gms.common.moduleinstall.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import defpackage.dn5;
import defpackage.do5;
import defpackage.jg1;
import defpackage.jm5;
import defpackage.oo5;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends jm5 {
    c(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.moduleinstall.internal.IModuleInstallService");
    }

    public final void l(do5 do5Var, ApiFeatureRequest apiFeatureRequest) throws RemoteException {
        Parcel parcelF = f();
        dn5.d(parcelF, do5Var);
        dn5.c(parcelF, apiFeatureRequest);
        j(1, parcelF);
    }

    public final void n(do5 do5Var, ApiFeatureRequest apiFeatureRequest, oo5 oo5Var) throws RemoteException {
        Parcel parcelF = f();
        dn5.d(parcelF, do5Var);
        dn5.c(parcelF, apiFeatureRequest);
        dn5.d(parcelF, oo5Var);
        j(2, parcelF);
    }

    public final void o(jg1 jg1Var, oo5 oo5Var) throws RemoteException {
        Parcel parcelF = f();
        dn5.d(parcelF, jg1Var);
        dn5.d(parcelF, oo5Var);
        j(6, parcelF);
    }
}
