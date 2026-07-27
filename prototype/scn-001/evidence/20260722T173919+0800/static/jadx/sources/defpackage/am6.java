package defpackage;

import android.os.RemoteException;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.location.zzad;

/* JADX INFO: loaded from: classes3.dex */
final class am6 extends tr5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ ns3 f1318a;

    am6(k41 k41Var, ns3 ns3Var) {
        this.f1318a = ns3Var;
    }

    @Override // defpackage.or5
    public final void T(zzad zzadVar) throws RemoteException {
        Status status = zzadVar.getStatus();
        if (status == null) {
            this.f1318a.c(new ApiException(new Status(8, "Got null status from location service")));
        } else if (status.A() == 0) {
            this.f1318a.setResult(Boolean.TRUE);
        } else {
            this.f1318a.c(k9.a(status));
        }
    }
}
