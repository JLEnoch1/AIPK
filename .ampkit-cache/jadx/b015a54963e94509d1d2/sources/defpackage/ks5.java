package defpackage;

import android.location.Location;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.internal.location.zzbf;
import com.google.android.gms.internal.location.zzo;
import com.google.android.gms.location.LocationSettingsRequest;

/* JADX INFO: loaded from: classes3.dex */
public interface ks5 extends IInterface {
    Location H(String str) throws RemoteException;

    void d(LocationSettingsRequest locationSettingsRequest, os5 os5Var, String str) throws RemoteException;

    void q(zzo zzoVar) throws RemoteException;

    void v0(boolean z) throws RemoteException;

    void y0(zzbf zzbfVar) throws RemoteException;
}
