package defpackage;

import defpackage.ev0;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class w06 implements fl2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final w06 f27265a = new w06();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ev0 f27266b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ev0 f27267c;
    private static final ev0 d;
    private static final ev0 e;

    static {
        ev0.b bVarA = ev0.a("isChargingRequired");
        uq5 uq5Var = new uq5();
        uq5Var.a(1);
        f27266b = bVarA.b(uq5Var.b()).a();
        ev0.b bVarA2 = ev0.a("isWifiRequired");
        uq5 uq5Var2 = new uq5();
        uq5Var2.a(2);
        f27267c = bVarA2.b(uq5Var2.b()).a();
        ev0.b bVarA3 = ev0.a("isDeviceIdleRequired");
        uq5 uq5Var3 = new uq5();
        uq5Var3.a(3);
        d = bVarA3.b(uq5Var3.b()).a();
        ev0.b bVarA4 = ev0.a("canDownloadInBackground");
        uq5 uq5Var4 = new uq5();
        uq5Var4.a(4);
        e = bVarA4.b(uq5Var4.b()).a();
    }

    private w06() {
    }

    @Override // defpackage.fl2
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        throw null;
    }
}
