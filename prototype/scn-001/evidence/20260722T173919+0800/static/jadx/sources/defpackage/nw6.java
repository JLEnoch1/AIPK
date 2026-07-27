package defpackage;

import android.location.Location;
import android.os.IInterface;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public interface nw6 extends IInterface {
    void onLocationChanged(Location location) throws RemoteException;
}
