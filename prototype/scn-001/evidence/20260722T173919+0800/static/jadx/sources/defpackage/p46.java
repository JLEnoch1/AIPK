package defpackage;

import defpackage.ev0;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class p46 implements fl2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final p46 f25120a = new p46();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ev0 f25121b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ev0 f25122c;
    private static final ev0 d;

    static {
        ev0.b bVarA = ev0.a("detectorMode");
        uq5 uq5Var = new uq5();
        uq5Var.a(1);
        f25121b = bVarA.b(uq5Var.b()).a();
        ev0.b bVarA2 = ev0.a("streamModeSmoothingRatio");
        uq5 uq5Var2 = new uq5();
        uq5Var2.a(2);
        f25122c = bVarA2.b(uq5Var2.b()).a();
        ev0.b bVarA3 = ev0.a("rawSizeMaskEnabled");
        uq5 uq5Var3 = new uq5();
        uq5Var3.a(3);
        d = bVarA3.b(uq5Var3.b()).a();
    }

    private p46() {
    }

    @Override // defpackage.fl2
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        throw null;
    }
}
