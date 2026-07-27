package defpackage;

import defpackage.ev0;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class i76 implements fl2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final i76 f22123a = new i76();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ev0 f22124b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ev0 f22125c;
    private static final ev0 d;

    static {
        ev0.b bVarA = ev0.a("logEventKey");
        r16 r16Var = new r16();
        r16Var.a(1);
        f22124b = bVarA.b(r16Var.b()).a();
        ev0.b bVarA2 = ev0.a("eventCount");
        r16 r16Var2 = new r16();
        r16Var2.a(2);
        f22125c = bVarA2.b(r16Var2.b()).a();
        ev0.b bVarA3 = ev0.a("inferenceDurationStats");
        r16 r16Var3 = new r16();
        r16Var3.a(3);
        d = bVarA3.b(r16Var3.b()).a();
    }

    private i76() {
    }

    @Override // defpackage.fl2
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        l36 l36Var = (l36) obj;
        gl2 gl2Var = (gl2) obj2;
        gl2Var.a(f22124b, l36Var.a());
        gl2Var.a(f22125c, l36Var.c());
        gl2Var.a(d, l36Var.b());
    }
}
