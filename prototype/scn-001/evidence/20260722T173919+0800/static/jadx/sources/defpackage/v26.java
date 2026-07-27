package defpackage;

import defpackage.ev0;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class v26 implements fl2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final v26 f26978a = new v26();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ev0 f26979b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ev0 f26980c;
    private static final ev0 d;
    private static final ev0 e;
    private static final ev0 f;

    static {
        ev0.b bVarA = ev0.a("detectorOptions");
        uq5 uq5Var = new uq5();
        uq5Var.a(1);
        f26979b = bVarA.b(uq5Var.b()).a();
        ev0.b bVarA2 = ev0.a("errorCodes");
        uq5 uq5Var2 = new uq5();
        uq5Var2.a(2);
        f26980c = bVarA2.b(uq5Var2.b()).a();
        ev0.b bVarA3 = ev0.a("totalInitializationMs");
        uq5 uq5Var3 = new uq5();
        uq5Var3.a(3);
        d = bVarA3.b(uq5Var3.b()).a();
        ev0.b bVarA4 = ev0.a("loggingInitializationMs");
        uq5 uq5Var4 = new uq5();
        uq5Var4.a(4);
        e = bVarA4.b(uq5Var4.b()).a();
        ev0.b bVarA5 = ev0.a("otherErrors");
        uq5 uq5Var5 = new uq5();
        uq5Var5.a(5);
        f = bVarA5.b(uq5Var5.b()).a();
    }

    private v26() {
    }

    @Override // defpackage.fl2
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        throw null;
    }
}
