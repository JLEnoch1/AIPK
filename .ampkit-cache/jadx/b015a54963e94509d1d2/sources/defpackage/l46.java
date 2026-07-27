package defpackage;

import defpackage.ev0;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class l46 implements fl2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final l46 f23814a = new l46();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ev0 f23815b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ev0 f23816c;
    private static final ev0 d;
    private static final ev0 e;
    private static final ev0 f;

    static {
        ev0.b bVarA = ev0.a("detectorMode");
        uq5 uq5Var = new uq5();
        uq5Var.a(1);
        f23815b = bVarA.b(uq5Var.b()).a();
        ev0.b bVarA2 = ev0.a("personDetectionMode");
        uq5 uq5Var2 = new uq5();
        uq5Var2.a(2);
        f23816c = bVarA2.b(uq5Var2.b()).a();
        ev0.b bVarA3 = ev0.a("landmarkDetectionMode");
        uq5 uq5Var3 = new uq5();
        uq5Var3.a(3);
        d = bVarA3.b(uq5Var3.b()).a();
        ev0.b bVarA4 = ev0.a("preferredHardwareConfigs");
        uq5 uq5Var4 = new uq5();
        uq5Var4.a(4);
        e = bVarA4.b(uq5Var4.b()).a();
        ev0.b bVarA5 = ev0.a("runConfig");
        uq5 uq5Var5 = new uq5();
        uq5Var5.a(5);
        f = bVarA5.b(uq5Var5.b()).a();
    }

    private l46() {
    }

    @Override // defpackage.fl2
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        throw null;
    }
}
