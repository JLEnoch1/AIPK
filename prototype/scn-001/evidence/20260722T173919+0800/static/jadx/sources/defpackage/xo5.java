package defpackage;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.b;
import com.google.android.gms.common.api.internal.h;
import com.google.android.gms.common.internal.TelemetryData;

/* JADX INFO: loaded from: classes3.dex */
public final class xo5 extends b implements dt3 {
    private static final a.g k;
    private static final a.AbstractC0442a l;
    private static final a m;
    public static final /* synthetic */ int n = 0;

    static {
        a.g gVar = new a.g();
        k = gVar;
        vo5 vo5Var = new vo5();
        l = vo5Var;
        m = new a("ClientTelemetry.API", vo5Var, gVar);
    }

    public xo5(Context context, et3 et3Var) {
        super(context, (a<et3>) m, et3Var, b.a.f10350c);
    }

    @Override // defpackage.dt3
    public final Task1<Void> a(final TelemetryData telemetryData) {
        h.a aVarA = h.a();
        aVarA.d(io5.f22825a);
        aVarA.c(false);
        aVarA.b(new i53() { // from class: uo5
            /* JADX WARN: Multi-variable type inference failed */
            @Override // defpackage.i53
            public final void accept(Object obj, Object obj2) throws RemoteException {
                int i = xo5.n;
                ((po5) ((ap5) obj).y()).l(telemetryData);
                ((ns3) obj2).setResult(null);
            }
        });
        return g(aVarA.a());
    }
}
