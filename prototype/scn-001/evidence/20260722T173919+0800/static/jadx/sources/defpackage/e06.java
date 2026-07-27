package defpackage;

import defpackage.ev0;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class e06 implements fl2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final e06 f20337a = new e06();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ev0 f20338b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ev0 f20339c;
    private static final ev0 d;
    private static final ev0 e;
    private static final ev0 f;
    private static final ev0 g;
    private static final ev0 h;

    static {
        ev0.b bVarA = ev0.a("durationMs");
        uq5 uq5Var = new uq5();
        uq5Var.a(1);
        f20338b = bVarA.b(uq5Var.b()).a();
        ev0.b bVarA2 = ev0.a("imageSource");
        uq5 uq5Var2 = new uq5();
        uq5Var2.a(2);
        f20339c = bVarA2.b(uq5Var2.b()).a();
        ev0.b bVarA3 = ev0.a("imageFormat");
        uq5 uq5Var3 = new uq5();
        uq5Var3.a(3);
        d = bVarA3.b(uq5Var3.b()).a();
        ev0.b bVarA4 = ev0.a("imageByteSize");
        uq5 uq5Var4 = new uq5();
        uq5Var4.a(4);
        e = bVarA4.b(uq5Var4.b()).a();
        ev0.b bVarA5 = ev0.a("imageWidth");
        uq5 uq5Var5 = new uq5();
        uq5Var5.a(5);
        f = bVarA5.b(uq5Var5.b()).a();
        ev0.b bVarA6 = ev0.a("imageHeight");
        uq5 uq5Var6 = new uq5();
        uq5Var6.a(6);
        g = bVarA6.b(uq5Var6.b()).a();
        ev0.b bVarA7 = ev0.a("rotationDegrees");
        uq5 uq5Var7 = new uq5();
        uq5Var7.a(7);
        h = bVarA7.b(uq5Var7.b()).a();
    }

    private e06() {
    }

    @Override // defpackage.fl2
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        y96 y96Var = (y96) obj;
        gl2 gl2Var = (gl2) obj2;
        gl2Var.a(f20338b, y96Var.g());
        gl2Var.a(f20339c, y96Var.b());
        gl2Var.a(d, y96Var.a());
        gl2Var.a(e, y96Var.c());
        gl2Var.a(f, y96Var.e());
        gl2Var.a(g, y96Var.d());
        gl2Var.a(h, y96Var.f());
    }
}
