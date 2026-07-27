package defpackage;

import java.util.Iterator;
import java.util.concurrent.Executor;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes3.dex */
public class ng4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f24567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zp0 f24568b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final qg4 f24569c;
    private final tr3 d;

    @Inject
    ng4(Executor executor, zp0 zp0Var, qg4 qg4Var, tr3 tr3Var) {
        this.f24567a = executor;
        this.f24568b = zp0Var;
        this.f24569c = qg4Var;
        this.d = tr3Var;
    }

    static /* synthetic */ Object b(ng4 ng4Var) {
        Iterator<k04> it = ng4Var.f24568b.t().iterator();
        while (it.hasNext()) {
            ng4Var.f24569c.a(it.next(), 1);
        }
        return null;
    }

    public void a() {
        this.f24567a.execute(lg4.a(this));
    }
}
