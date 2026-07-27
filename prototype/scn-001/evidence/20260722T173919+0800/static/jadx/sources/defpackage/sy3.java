package defpackage;

import io.sentry.SentryOptions;
import io.sentry.b;
import io.sentry.e0;
import io.sentry.o;

/* JADX INFO: loaded from: classes5.dex */
public final class sy3 {
    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d(SentryOptions sentryOptions, o oVar, w13 w13Var) {
        b bVarB = w13Var.b();
        if (bVarB == null) {
            bVarB = new b(sentryOptions.getLogger());
            w13Var.g(bVarB);
        }
        if (bVarB.r()) {
            bVarB.F(oVar, sentryOptions);
            bVarB.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void e(o oVar, w13 w13Var) {
        oVar.w(new w13());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void f(final o oVar) {
        oVar.G(new e0.a() { // from class: ry3
            @Override // io.sentry.e0.a
            public final void a(w13 w13Var) {
                sy3.e(oVar, w13Var);
            }
        });
    }

    public static w13 g(final o oVar, final SentryOptions sentryOptions) {
        return oVar.G(new e0.a() { // from class: py3
            @Override // io.sentry.e0.a
            public final void a(w13 w13Var) {
                sy3.d(sentryOptions, oVar, w13Var);
            }
        });
    }

    public static void h(lf1 lf1Var) {
        lf1Var.x(new xc3() { // from class: qy3
            @Override // defpackage.xc3
            public final void a(o oVar) {
                sy3.f(oVar);
            }
        });
    }
}
