package defpackage;

import defpackage.ev0;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class bl6 implements fl2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final bl6 f2176a = new bl6();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ev0 f2177b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ev0 f2178c;
    private static final ev0 d;
    private static final ev0 e;
    private static final ev0 f;
    private static final ev0 g;

    static {
        ev0.b bVarA = ev0.a("appName");
        r16 r16Var = new r16();
        r16Var.a(1);
        f2177b = bVarA.b(r16Var.b()).a();
        ev0.b bVarA2 = ev0.a("sessionId");
        r16 r16Var2 = new r16();
        r16Var2.a(2);
        f2178c = bVarA2.b(r16Var2.b()).a();
        ev0.b bVarA3 = ev0.a("startZoomLevel");
        r16 r16Var3 = new r16();
        r16Var3.a(3);
        d = bVarA3.b(r16Var3.b()).a();
        ev0.b bVarA4 = ev0.a("endZoomLevel");
        r16 r16Var4 = new r16();
        r16Var4.a(4);
        e = bVarA4.b(r16Var4.b()).a();
        ev0.b bVarA5 = ev0.a("durationMs");
        r16 r16Var5 = new r16();
        r16Var5.a(5);
        f = bVarA5.b(r16Var5.b()).a();
        ev0.b bVarA6 = ev0.a("predictedArea");
        r16 r16Var6 = new r16();
        r16Var6.a(6);
        g = bVarA6.b(r16Var6.b()).a();
    }

    private bl6() {
    }

    @Override // defpackage.fl2
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        vt6 vt6Var = (vt6) obj;
        gl2 gl2Var = (gl2) obj2;
        gl2Var.a(f2177b, vt6Var.e());
        gl2Var.a(f2178c, vt6Var.f());
        gl2Var.a(d, vt6Var.c());
        gl2Var.a(e, vt6Var.b());
        gl2Var.a(f, vt6Var.d());
        gl2Var.a(g, vt6Var.a());
    }
}
