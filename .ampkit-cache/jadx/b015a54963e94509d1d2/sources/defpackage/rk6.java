package defpackage;

import android.os.RemoteException;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.internal.d;
import com.google.android.gms.common.api.internal.i;

/* JADX INFO: loaded from: classes3.dex */
final class rk6 extends i<ht5, cx1> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final /* synthetic */ k41 f25944b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    rk6(k41 k41Var, d.a aVar) {
        super(aVar);
        this.f25944b = k41Var;
    }

    @Override // com.google.android.gms.common.api.internal.i
    protected final /* synthetic */ void b(a.b bVar, ns3 ns3Var) throws RemoteException {
        try {
            ((ht5) bVar).j0(a(), this.f25944b.B(ns3Var));
        } catch (RuntimeException e) {
            ns3Var.c(e);
        }
    }
}
