package defpackage;

import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;

/* JADX INFO: loaded from: classes3.dex */
public interface at6 extends IInterface {
    void t0(LocationResult locationResult) throws RemoteException;

    void w(LocationAvailability locationAvailability) throws RemoteException;
}
