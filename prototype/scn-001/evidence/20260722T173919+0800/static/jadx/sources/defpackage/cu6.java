package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;

/* JADX INFO: loaded from: classes3.dex */
public abstract class cu6 extends qt5 implements at6 {
    public cu6() {
        super("com.google.android.gms.location.ILocationCallback");
    }

    public static at6 b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
        return iInterfaceQueryLocalInterface instanceof at6 ? (at6) iInterfaceQueryLocalInterface : new gv6(iBinder);
    }

    @Override // defpackage.qt5
    protected final boolean a(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 1) {
            t0((LocationResult) bw5.a(parcel, LocationResult.CREATOR));
        } else {
            if (i != 2) {
                return false;
            }
            w((LocationAvailability) bw5.a(parcel, LocationAvailability.CREATOR));
        }
        return true;
    }
}
