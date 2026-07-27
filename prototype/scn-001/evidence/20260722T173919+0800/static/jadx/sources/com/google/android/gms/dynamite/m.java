package com.google.android.gms.dynamite;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import defpackage.aw5;
import defpackage.qp5;
import defpackage.wf1;

/* JADX INFO: loaded from: classes3.dex */
public final class m extends qp5 {
    m(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader");
    }

    public final int i() throws RemoteException {
        Parcel parcelA = a(6, f());
        int i = parcelA.readInt();
        parcelA.recycle();
        return i;
    }

    public final int j(wf1 wf1Var, String str, boolean z) throws RemoteException {
        Parcel parcelF = f();
        aw5.c(parcelF, wf1Var);
        parcelF.writeString(str);
        parcelF.writeInt(z ? 1 : 0);
        Parcel parcelA = a(3, parcelF);
        int i = parcelA.readInt();
        parcelA.recycle();
        return i;
    }

    public final int k(wf1 wf1Var, String str, boolean z) throws RemoteException {
        Parcel parcelF = f();
        aw5.c(parcelF, wf1Var);
        parcelF.writeString(str);
        parcelF.writeInt(z ? 1 : 0);
        Parcel parcelA = a(5, parcelF);
        int i = parcelA.readInt();
        parcelA.recycle();
        return i;
    }

    public final wf1 l(wf1 wf1Var, String str, int i) throws RemoteException {
        Parcel parcelF = f();
        aw5.c(parcelF, wf1Var);
        parcelF.writeString(str);
        parcelF.writeInt(i);
        Parcel parcelA = a(2, parcelF);
        wf1 wf1VarB = wf1.a.b(parcelA.readStrongBinder());
        parcelA.recycle();
        return wf1VarB;
    }

    public final wf1 n(wf1 wf1Var, String str, int i, wf1 wf1Var2) throws RemoteException {
        Parcel parcelF = f();
        aw5.c(parcelF, wf1Var);
        parcelF.writeString(str);
        parcelF.writeInt(i);
        aw5.c(parcelF, wf1Var2);
        Parcel parcelA = a(8, parcelF);
        wf1 wf1VarB = wf1.a.b(parcelA.readStrongBinder());
        parcelA.recycle();
        return wf1VarB;
    }

    public final wf1 o(wf1 wf1Var, String str, int i) throws RemoteException {
        Parcel parcelF = f();
        aw5.c(parcelF, wf1Var);
        parcelF.writeString(str);
        parcelF.writeInt(i);
        Parcel parcelA = a(4, parcelF);
        wf1 wf1VarB = wf1.a.b(parcelA.readStrongBinder());
        parcelA.recycle();
        return wf1VarB;
    }

    public final wf1 p(wf1 wf1Var, String str, boolean z, long j) throws RemoteException {
        Parcel parcelF = f();
        aw5.c(parcelF, wf1Var);
        parcelF.writeString(str);
        parcelF.writeInt(z ? 1 : 0);
        parcelF.writeLong(j);
        Parcel parcelA = a(7, parcelF);
        wf1 wf1VarB = wf1.a.b(parcelA.readStrongBinder());
        parcelA.recycle();
        return wf1VarB;
    }
}
