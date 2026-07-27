package defpackage;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import defpackage.wf1;

/* JADX INFO: loaded from: classes3.dex */
public final class ex6 extends qp5 implements cq5 {
    ex6(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.ICertData");
    }

    @Override // defpackage.cq5
    public final wf1 D() throws RemoteException {
        Parcel parcelA = a(1, f());
        wf1 wf1VarB = wf1.a.b(parcelA.readStrongBinder());
        parcelA.recycle();
        return wf1VarB;
    }

    @Override // defpackage.cq5
    public final int S() throws RemoteException {
        Parcel parcelA = a(2, f());
        int i = parcelA.readInt();
        parcelA.recycle();
        return i;
    }
}
