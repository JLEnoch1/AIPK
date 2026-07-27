package defpackage;

import defpackage.ev0;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class cl6 implements fl2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final cl6 f2522a = new cl6();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ev0 f2523b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ev0 f2524c;
    private static final ev0 d;
    private static final ev0 e;
    private static final ev0 f;

    static {
        ev0.b bVarA = ev0.a("xMin");
        r16 r16Var = new r16();
        r16Var.a(1);
        f2523b = bVarA.b(r16Var.b()).a();
        ev0.b bVarA2 = ev0.a("yMin");
        r16 r16Var2 = new r16();
        r16Var2.a(2);
        f2524c = bVarA2.b(r16Var2.b()).a();
        ev0.b bVarA3 = ev0.a("xMax");
        r16 r16Var3 = new r16();
        r16Var3.a(3);
        d = bVarA3.b(r16Var3.b()).a();
        ev0.b bVarA4 = ev0.a("yMax");
        r16 r16Var4 = new r16();
        r16Var4.a(4);
        e = bVarA4.b(r16Var4.b()).a();
        ev0.b bVarA5 = ev0.a("confidenceScore");
        r16 r16Var5 = new r16();
        r16Var5.a(5);
        f = bVarA5.b(r16Var5.b()).a();
    }

    private cl6() {
    }

    @Override // defpackage.fl2
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        ut6 ut6Var = (ut6) obj;
        gl2 gl2Var = (gl2) obj2;
        gl2Var.a(f2523b, ut6Var.c());
        gl2Var.a(f2524c, ut6Var.e());
        gl2Var.a(d, ut6Var.b());
        gl2Var.a(e, ut6Var.d());
        gl2Var.a(f, ut6Var.a());
    }
}
