package defpackage;

import android.os.RemoteException;
import com.google.android.gms.location.LocationSettingsResult;

/* JADX INFO: loaded from: classes3.dex */
final class cu5 extends qs5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private uk<LocationSettingsResult> f19945a;

    public cu5(uk<LocationSettingsResult> ukVar) {
        mz2.b(ukVar != null, "listener can't be null.");
        this.f19945a = ukVar;
    }

    @Override // defpackage.os5
    public final void m(LocationSettingsResult locationSettingsResult) throws RemoteException {
        this.f19945a.setResult(locationSettingsResult);
        this.f19945a = null;
    }
}
