package defpackage;

import defpackage.ev0;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class vd6 implements fl2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final vd6 f27071a = new vd6();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ev0 f27072b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ev0 f27073c;
    private static final ev0 d;
    private static final ev0 e;
    private static final ev0 f;
    private static final ev0 g;
    private static final ev0 h;
    private static final ev0 i;
    private static final ev0 j;
    private static final ev0 k;

    static {
        ev0.b bVarA = ev0.a("durationMs");
        r16 r16Var = new r16();
        r16Var.a(1);
        f27072b = bVarA.b(r16Var.b()).a();
        ev0.b bVarA2 = ev0.a("errorCode");
        r16 r16Var2 = new r16();
        r16Var2.a(2);
        f27073c = bVarA2.b(r16Var2.b()).a();
        ev0.b bVarA3 = ev0.a("isColdCall");
        r16 r16Var3 = new r16();
        r16Var3.a(3);
        d = bVarA3.b(r16Var3.b()).a();
        ev0.b bVarA4 = ev0.a("autoManageModelOnBackground");
        r16 r16Var4 = new r16();
        r16Var4.a(4);
        e = bVarA4.b(r16Var4.b()).a();
        ev0.b bVarA5 = ev0.a("autoManageModelOnLowMemory");
        r16 r16Var5 = new r16();
        r16Var5.a(5);
        f = bVarA5.b(r16Var5.b()).a();
        ev0.b bVarA6 = ev0.a("isNnApiEnabled");
        r16 r16Var6 = new r16();
        r16Var6.a(6);
        g = bVarA6.b(r16Var6.b()).a();
        ev0.b bVarA7 = ev0.a("eventsCount");
        r16 r16Var7 = new r16();
        r16Var7.a(7);
        h = bVarA7.b(r16Var7.b()).a();
        ev0.b bVarA8 = ev0.a("otherErrors");
        r16 r16Var8 = new r16();
        r16Var8.a(8);
        i = bVarA8.b(r16Var8.b()).a();
        ev0.b bVarA9 = ev0.a("remoteConfigValueForAcceleration");
        r16 r16Var9 = new r16();
        r16Var9.a(9);
        j = bVarA9.b(r16Var9.b()).a();
        ev0.b bVarA10 = ev0.a("isAccelerated");
        r16 r16Var10 = new r16();
        r16Var10.a(10);
        k = bVarA10.b(r16Var10.b()).a();
    }

    private vd6() {
    }

    @Override // defpackage.fl2
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        eo6 eo6Var = (eo6) obj;
        gl2 gl2Var = (gl2) obj2;
        gl2Var.a(f27072b, eo6Var.e());
        gl2Var.a(f27073c, eo6Var.a());
        gl2Var.a(d, eo6Var.d());
        gl2Var.a(e, eo6Var.b());
        gl2Var.a(f, eo6Var.c());
        gl2Var.a(g, null);
        gl2Var.a(h, null);
        gl2Var.a(i, null);
        gl2Var.a(j, null);
        gl2Var.a(k, null);
    }
}
