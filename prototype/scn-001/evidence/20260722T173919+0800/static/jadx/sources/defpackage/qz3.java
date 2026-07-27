package defpackage;

import io.sentry.Instrumenter;
import io.sentry.b;
import io.sentry.p1;
import io.sentry.protocol.TransactionNameSource;
import io.sentry.r1;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
public final class qz3 extends p1 {
    private static final TransactionNameSource q = TransactionNameSource.CUSTOM;
    private String k;
    private TransactionNameSource l;
    private oy3 m;
    private b n;
    private Instrumenter o;
    private boolean p;

    public qz3(String str, String str2) {
        this(str, str2, (oy3) null);
    }

    @ApiStatus.Internal
    public static qz3 q(w13 w13Var) {
        oy3 oy3Var;
        Boolean boolF = w13Var.f();
        oy3 oy3Var2 = boolF == null ? null : new oy3(boolF);
        b bVarB = w13Var.b();
        if (bVarB != null) {
            bVarB.a();
            Double dI = bVarB.i();
            Boolean boolValueOf = Boolean.valueOf(boolF != null ? boolF.booleanValue() : false);
            if (dI != null) {
                oy3Var = new oy3(boolValueOf, dI);
            } else {
                oy3Var2 = new oy3(boolValueOf);
                oy3Var = oy3Var2;
            }
        } else {
            oy3Var = oy3Var2;
        }
        return new qz3(w13Var.e(), w13Var.d(), w13Var.c(), oy3Var, bVarB);
    }

    public b r() {
        return this.n;
    }

    public Instrumenter s() {
        return this.o;
    }

    public String t() {
        return this.k;
    }

    public oy3 u() {
        return this.m;
    }

    public TransactionNameSource v() {
        return this.l;
    }

    @ApiStatus.Internal
    public void w(boolean z) {
        this.p = z;
    }

    @ApiStatus.Internal
    public qz3(String str, TransactionNameSource transactionNameSource, String str2) {
        this(str, transactionNameSource, str2, null);
    }

    public qz3(String str, String str2, oy3 oy3Var) {
        this(str, TransactionNameSource.CUSTOM, str2, oy3Var);
    }

    @ApiStatus.Internal
    public qz3(String str, TransactionNameSource transactionNameSource, String str2, oy3 oy3Var) {
        super(str2);
        this.o = Instrumenter.SENTRY;
        this.p = false;
        this.k = (String) tl2.c(str, "name is required");
        this.l = transactionNameSource;
        n(oy3Var);
    }

    @ApiStatus.Internal
    public qz3(mg3 mg3Var, r1 r1Var, r1 r1Var2, oy3 oy3Var, b bVar) {
        super(mg3Var, r1Var, "default", r1Var2, null);
        this.o = Instrumenter.SENTRY;
        this.p = false;
        this.k = "<unlabeled transaction>";
        this.m = oy3Var;
        this.l = q;
        this.n = bVar;
    }
}
