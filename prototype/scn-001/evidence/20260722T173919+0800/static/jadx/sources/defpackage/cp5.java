package defpackage;

import com.google.android.gms.common.api.Status;
import defpackage.qr2;
import defpackage.rr2;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
final class cp5 implements qr2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ qr2 f19901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ns3 f19902b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ rr2.a f19903c;
    final /* synthetic */ gp5 d;

    cp5(qr2 qr2Var, ns3 ns3Var, rr2.a aVar, gp5 gp5Var) {
        this.f19901a = qr2Var;
        this.f19902b = ns3Var;
        this.f19903c = aVar;
        this.d = gp5Var;
    }

    @Override // qr2.a
    public final void a(Status status) {
        if (!status.F()) {
            this.f19902b.b(k9.a(status));
        } else {
            this.f19902b.setResult(this.f19903c.a(this.f19901a.b(0L, TimeUnit.MILLISECONDS)));
        }
    }
}
