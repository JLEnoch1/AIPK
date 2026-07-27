package defpackage;

import defpackage.ev0;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class bd6 implements fl2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final bd6 f2075a = new bd6();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ev0 f2076b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ev0 f2077c;
    private static final ev0 d;
    private static final ev0 e;
    private static final ev0 f;
    private static final ev0 g;

    static {
        ev0.b bVarA = ev0.a("maxMs");
        r16 r16Var = new r16();
        r16Var.a(1);
        f2076b = bVarA.b(r16Var.b()).a();
        ev0.b bVarA2 = ev0.a("minMs");
        r16 r16Var2 = new r16();
        r16Var2.a(2);
        f2077c = bVarA2.b(r16Var2.b()).a();
        ev0.b bVarA3 = ev0.a("avgMs");
        r16 r16Var3 = new r16();
        r16Var3.a(3);
        d = bVarA3.b(r16Var3.b()).a();
        ev0.b bVarA4 = ev0.a("firstQuartileMs");
        r16 r16Var4 = new r16();
        r16Var4.a(4);
        e = bVarA4.b(r16Var4.b()).a();
        ev0.b bVarA5 = ev0.a("medianMs");
        r16 r16Var5 = new r16();
        r16Var5.a(5);
        f = bVarA5.b(r16Var5.b()).a();
        ev0.b bVarA6 = ev0.a("thirdQuartileMs");
        r16 r16Var6 = new r16();
        r16Var6.a(6);
        g = bVarA6.b(r16Var6.b()).a();
    }

    private bd6() {
    }

    @Override // defpackage.fl2
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        sn6 sn6Var = (sn6) obj;
        gl2 gl2Var = (gl2) obj2;
        gl2Var.a(f2076b, sn6Var.c());
        gl2Var.a(f2077c, sn6Var.e());
        gl2Var.a(d, sn6Var.a());
        gl2Var.a(e, sn6Var.b());
        gl2Var.a(f, sn6Var.d());
        gl2Var.a(g, sn6Var.f());
    }
}
