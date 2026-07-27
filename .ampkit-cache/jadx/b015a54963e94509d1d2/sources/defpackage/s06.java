package defpackage;

import com.huawei.updatesdk.service.otaupdate.UpdateKey;
import defpackage.ev0;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class s06 implements fl2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final s06 f26058a = new s06();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ev0 f26059b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ev0 f26060c;
    private static final ev0 d;
    private static final ev0 e;
    private static final ev0 f;
    private static final ev0 g;
    private static final ev0 h;

    static {
        ev0.b bVarA = ev0.a("options");
        uq5 uq5Var = new uq5();
        uq5Var.a(1);
        f26059b = bVarA.b(uq5Var.b()).a();
        ev0.b bVarA2 = ev0.a("roughDownloadDurationMs");
        uq5 uq5Var2 = new uq5();
        uq5Var2.a(2);
        f26060c = bVarA2.b(uq5Var2.b()).a();
        ev0.b bVarA3 = ev0.a("errorCode");
        uq5 uq5Var3 = new uq5();
        uq5Var3.a(3);
        d = bVarA3.b(uq5Var3.b()).a();
        ev0.b bVarA4 = ev0.a("exactDownloadDurationMs");
        uq5 uq5Var4 = new uq5();
        uq5Var4.a(4);
        e = bVarA4.b(uq5Var4.b()).a();
        ev0.b bVarA5 = ev0.a(UpdateKey.MARKET_DLD_STATUS);
        uq5 uq5Var5 = new uq5();
        uq5Var5.a(5);
        f = bVarA5.b(uq5Var5.b()).a();
        ev0.b bVarA6 = ev0.a("downloadFailureStatus");
        uq5 uq5Var6 = new uq5();
        uq5Var6.a(6);
        g = bVarA6.b(uq5Var6.b()).a();
        ev0.b bVarA7 = ev0.a("mddDownloadErrorCodes");
        uq5 uq5Var7 = new uq5();
        uq5Var7.a(7);
        h = bVarA7.b(uq5Var7.b()).a();
    }

    private s06() {
    }

    @Override // defpackage.fl2
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        throw null;
    }
}
