package defpackage;

import defpackage.ev0;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class oz5 implements fl2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final oz5 f25090a = new oz5();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ev0 f25091b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ev0 f25092c;
    private static final ev0 d;
    private static final ev0 e;
    private static final ev0 f;
    private static final ev0 g;

    static {
        ev0.b bVarA = ev0.a("maxMs");
        uq5 uq5Var = new uq5();
        uq5Var.a(1);
        f25091b = bVarA.b(uq5Var.b()).a();
        ev0.b bVarA2 = ev0.a("minMs");
        uq5 uq5Var2 = new uq5();
        uq5Var2.a(2);
        f25092c = bVarA2.b(uq5Var2.b()).a();
        ev0.b bVarA3 = ev0.a("avgMs");
        uq5 uq5Var3 = new uq5();
        uq5Var3.a(3);
        d = bVarA3.b(uq5Var3.b()).a();
        ev0.b bVarA4 = ev0.a("firstQuartileMs");
        uq5 uq5Var4 = new uq5();
        uq5Var4.a(4);
        e = bVarA4.b(uq5Var4.b()).a();
        ev0.b bVarA5 = ev0.a("medianMs");
        uq5 uq5Var5 = new uq5();
        uq5Var5.a(5);
        f = bVarA5.b(uq5Var5.b()).a();
        ev0.b bVarA6 = ev0.a("thirdQuartileMs");
        uq5 uq5Var6 = new uq5();
        uq5Var6.a(6);
        g = bVarA6.b(uq5Var6.b()).a();
    }

    private oz5() {
    }

    @Override // defpackage.fl2
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        throw null;
    }
}
