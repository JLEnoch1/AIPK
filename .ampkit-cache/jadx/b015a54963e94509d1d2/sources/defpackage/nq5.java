package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.internal.zzk;

/* JADX INFO: loaded from: classes3.dex */
public abstract class nq5 extends pt5 implements if1 {
    public nq5() {
        super("com.google.android.gms.common.internal.IGmsCallbacks");
    }

    @Override // defpackage.pt5
    protected final boolean a(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 1) {
            int i3 = parcel.readInt();
            IBinder strongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) aw5.a(parcel, Bundle.CREATOR);
            aw5.b(parcel);
            r(i3, strongBinder, bundle);
        } else if (i == 2) {
            int i4 = parcel.readInt();
            Bundle bundle2 = (Bundle) aw5.a(parcel, Bundle.CREATOR);
            aw5.b(parcel);
            b0(i4, bundle2);
        } else {
            if (i != 3) {
                return false;
            }
            int i5 = parcel.readInt();
            IBinder strongBinder2 = parcel.readStrongBinder();
            zzk zzkVar = (zzk) aw5.a(parcel, zzk.CREATOR);
            aw5.b(parcel);
            F0(i5, strongBinder2, zzkVar);
        }
        parcel2.writeNoException();
        return true;
    }
}
