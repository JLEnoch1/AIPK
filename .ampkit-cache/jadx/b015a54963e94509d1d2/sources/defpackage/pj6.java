package defpackage;

import android.os.RemoteException;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.internal.d;
import com.google.android.gms.common.api.internal.f;
import com.google.android.gms.internal.location.zzbd;
import defpackage.k41;

/* JADX INFO: loaded from: classes3.dex */
final class pj6 extends f<ht5, cx1> {
    private final /* synthetic */ zzbd e;
    private final /* synthetic */ d f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    pj6(k41 k41Var, d dVar, zzbd zzbdVar, d dVar2) {
        super(dVar);
        this.e = zzbdVar;
        this.f = dVar2;
    }

    @Override // com.google.android.gms.common.api.internal.f
    protected final /* synthetic */ void d(a.b bVar, ns3 ns3Var) throws RemoteException {
        ((ht5) bVar).h0(this.e, this.f, new k41.a(ns3Var));
    }
}
