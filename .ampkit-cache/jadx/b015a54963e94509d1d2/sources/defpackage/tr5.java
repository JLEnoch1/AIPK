package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.location.zzad;

/* JADX INFO: loaded from: classes3.dex */
public abstract class tr5 extends qt5 implements or5 {
    public tr5() {
        super("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
    }

    @Override // defpackage.qt5
    protected final boolean a(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i != 1) {
            return false;
        }
        T((zzad) bw5.a(parcel, zzad.CREATOR));
        return true;
    }
}
