package com.google.android.gms.dynamite;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import defpackage.aw5;
import defpackage.qp5;
import defpackage.wf1;

/* JADX INFO: loaded from: classes3.dex */
public final class n extends qp5 {
    n(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2");
    }

    public final wf1 i(wf1 wf1Var, String str, int i, wf1 wf1Var2) throws RemoteException {
        Parcel parcelF = f();
        aw5.c(parcelF, wf1Var);
        parcelF.writeString(str);
        parcelF.writeInt(i);
        aw5.c(parcelF, wf1Var2);
        Parcel parcelA = a(2, parcelF);
        wf1 wf1VarB = wf1.a.b(parcelA.readStrongBinder());
        parcelA.recycle();
        return wf1VarB;
    }

    public final wf1 j(wf1 wf1Var, String str, int i, wf1 wf1Var2) throws RemoteException {
        Parcel parcelF = f();
        aw5.c(parcelF, wf1Var);
        parcelF.writeString(str);
        parcelF.writeInt(i);
        aw5.c(parcelF, wf1Var2);
        Parcel parcelA = a(3, parcelF);
        wf1 wf1VarB = wf1.a.b(parcelA.readStrongBinder());
        parcelA.recycle();
        return wf1VarB;
    }
}
