package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class cy6 extends pt5 implements cq5 {
    public cy6() {
        super("com.google.android.gms.common.internal.ICertData");
    }

    public static cq5 b(IBinder iBinder) {
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.ICertData");
        return iInterfaceQueryLocalInterface instanceof cq5 ? (cq5) iInterfaceQueryLocalInterface : new ex6(iBinder);
    }

    @Override // defpackage.pt5
    protected final boolean a(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 1) {
            wf1 wf1VarD = D();
            parcel2.writeNoException();
            aw5.c(parcel2, wf1VarD);
        } else {
            if (i != 2) {
                return false;
            }
            int iS = S();
            parcel2.writeNoException();
            parcel2.writeInt(iS);
        }
        return true;
    }
}
