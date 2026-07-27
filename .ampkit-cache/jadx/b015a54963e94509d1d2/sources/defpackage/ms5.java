package defpackage;

import android.location.Location;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.location.zzbf;
import com.google.android.gms.internal.location.zzo;
import com.google.android.gms.location.LocationSettingsRequest;

/* JADX INFO: loaded from: classes3.dex */
public final class ms5 extends rp5 implements ks5 {
    ms5(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.location.internal.IGoogleLocationManagerService");
    }

    @Override // defpackage.ks5
    public final Location H(String str) throws RemoteException {
        Parcel parcelF = f();
        parcelF.writeString(str);
        Parcel parcelI = i(21, parcelF);
        Location location = (Location) bw5.a(parcelI, Location.CREATOR);
        parcelI.recycle();
        return location;
    }

    @Override // defpackage.ks5
    public final void d(LocationSettingsRequest locationSettingsRequest, os5 os5Var, String str) throws RemoteException {
        Parcel parcelF = f();
        bw5.c(parcelF, locationSettingsRequest);
        bw5.b(parcelF, os5Var);
        parcelF.writeString(str);
        j(63, parcelF);
    }

    @Override // defpackage.ks5
    public final void q(zzo zzoVar) throws RemoteException {
        Parcel parcelF = f();
        bw5.c(parcelF, zzoVar);
        j(75, parcelF);
    }

    @Override // defpackage.ks5
    public final void v0(boolean z) throws RemoteException {
        Parcel parcelF = f();
        bw5.d(parcelF, z);
        j(12, parcelF);
    }

    @Override // defpackage.ks5
    public final void y0(zzbf zzbfVar) throws RemoteException {
        Parcel parcelF = f();
        bw5.c(parcelF, zzbfVar);
        j(59, parcelF);
    }
}
