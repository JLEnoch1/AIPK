package defpackage;

import java.util.concurrent.Executor;
import java.util.logging.Logger;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes3.dex */
public class jg0 implements kc3 {
    private static final Logger f = Logger.getLogger(r04.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final qg4 f23073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f23074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final pj f23075c;
    private final zp0 d;
    private final tr3 e;

    @Inject
    public jg0(Executor executor, pj pjVar, qg4 qg4Var, zp0 zp0Var, tr3 tr3Var) {
        this.f23074b = executor;
        this.f23075c = pjVar;
        this.f23073a = qg4Var;
        this.d = zp0Var;
        this.e = tr3Var;
    }

    static /* synthetic */ Object b(jg0 jg0Var, k04 k04Var, pp0 pp0Var) {
        jg0Var.d.u0(k04Var, pp0Var);
        jg0Var.f23073a.a(k04Var, 1);
        return null;
    }

    static /* synthetic */ void c(jg0 jg0Var, k04 k04Var, u04 u04Var, pp0 pp0Var) {
        try {
            j04 j04Var = jg0Var.f23075c.get(k04Var.b());
            if (j04Var != null) {
                jg0Var.e.b(hg0.a(jg0Var, k04Var, j04Var.a(pp0Var)));
                u04Var.a(null);
            } else {
                String str = String.format("Transport backend '%s' is not registered", k04Var.b());
                f.warning(str);
                u04Var.a(new IllegalArgumentException(str));
            }
        } catch (Exception e) {
            f.warning("Error scheduling event " + e.getMessage());
            u04Var.a(e);
        }
    }

    @Override // defpackage.kc3
    public void a(k04 k04Var, pp0 pp0Var, u04 u04Var) {
        this.f23074b.execute(gg0.a(this, k04Var, u04Var, pp0Var));
    }
}
