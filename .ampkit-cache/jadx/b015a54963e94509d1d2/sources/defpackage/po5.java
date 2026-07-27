package defpackage;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.internal.TelemetryData;

/* JADX INFO: loaded from: classes3.dex */
public final class po5 extends jm5 {
    po5(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService");
    }

    public final void l(TelemetryData telemetryData) throws RemoteException {
        Parcel parcelF = f();
        dn5.c(parcelF, telemetryData);
        k(1, parcelF);
    }
}
