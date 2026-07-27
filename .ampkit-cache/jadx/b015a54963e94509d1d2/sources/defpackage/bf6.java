package defpackage;

import android.location.Location;
import android.os.RemoteException;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.internal.h;

/* JADX INFO: loaded from: classes3.dex */
final class bf6 extends h<ht5, Location> {
    bf6(k41 k41Var) {
    }

    @Override // com.google.android.gms.common.api.internal.h
    protected final /* synthetic */ void b(a.b bVar, ns3<Location> ns3Var) throws RemoteException {
        ns3Var.setResult(((ht5) bVar).g0());
    }
}
