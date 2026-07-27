package defpackage;

import android.content.Context;
import android.location.Location;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.c;
import com.google.android.gms.common.api.internal.d;
import com.google.android.gms.internal.location.b;
import com.google.android.gms.internal.location.zzbd;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.LocationSettingsResult;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class ht5 extends zc6 {
    private final b K;

    public ht5(Context context, Looper looper, c.a aVar, c.b bVar, String str, @Nullable mx mxVar) {
        super(context, looper, aVar, bVar, str, mxVar);
        this.K = new b(context, this.J);
    }

    @Override // com.google.android.gms.common.internal.b, com.google.android.gms.common.api.a.f
    public final void disconnect() {
        synchronized (this.K) {
            if (isConnected()) {
                try {
                    this.K.b();
                    this.K.f();
                } catch (Exception e) {
                    Log.e("LocationClientImpl", "Client disconnected before listeners could be cleaned up", e);
                }
                super.disconnect();
            } else {
                super.disconnect();
            }
        }
    }

    public final Location g0() throws RemoteException {
        return this.K.a();
    }

    public final void h0(zzbd zzbdVar, d<cx1> dVar, or5 or5Var) throws RemoteException {
        synchronized (this.K) {
            this.K.c(zzbdVar, dVar, or5Var);
        }
    }

    public final void i0(LocationSettingsRequest locationSettingsRequest, uk<LocationSettingsResult> ukVar, @Nullable String str) throws RemoteException {
        n();
        mz2.b(locationSettingsRequest != null, "locationSettingsRequest can't be null nor empty.");
        mz2.b(ukVar != null, "listener can't be null.");
        ((ks5) y()).d(locationSettingsRequest, new cu5(ukVar), str);
    }

    public final void j0(d.a<cx1> aVar, or5 or5Var) throws RemoteException {
        this.K.g(aVar, or5Var);
    }
}
