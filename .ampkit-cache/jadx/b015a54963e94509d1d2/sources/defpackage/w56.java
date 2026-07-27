package defpackage;

import com.aliyun.ams.emas.push.notification.b;
import defpackage.ev0;
import java.io.IOException;
import xyz.adscope.common.analyse.model.impl.HistoryDbModel;

/* JADX INFO: loaded from: classes3.dex */
final class w56 implements fl2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final w56 f27293a = new w56();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ev0 f27294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ev0 f27295c;
    private static final ev0 d;
    private static final ev0 e;
    private static final ev0 f;
    private static final ev0 g;
    private static final ev0 h;
    private static final ev0 i;
    private static final ev0 j;
    private static final ev0 k;
    private static final ev0 l;
    private static final ev0 m;
    private static final ev0 n;
    private static final ev0 o;

    static {
        ev0.b bVarA = ev0.a(b.APP_ID);
        uq5 uq5Var = new uq5();
        uq5Var.a(1);
        f27294b = bVarA.b(uq5Var.b()).a();
        ev0.b bVarA2 = ev0.a("appVersion");
        uq5 uq5Var2 = new uq5();
        uq5Var2.a(2);
        f27295c = bVarA2.b(uq5Var2.b()).a();
        ev0.b bVarA3 = ev0.a("firebaseProjectId");
        uq5 uq5Var3 = new uq5();
        uq5Var3.a(3);
        d = bVarA3.b(uq5Var3.b()).a();
        ev0.b bVarA4 = ev0.a("mlSdkVersion");
        uq5 uq5Var4 = new uq5();
        uq5Var4.a(4);
        e = bVarA4.b(uq5Var4.b()).a();
        ev0.b bVarA5 = ev0.a("tfliteSchemaVersion");
        uq5 uq5Var5 = new uq5();
        uq5Var5.a(5);
        f = bVarA5.b(uq5Var5.b()).a();
        ev0.b bVarA6 = ev0.a("gcmSenderId");
        uq5 uq5Var6 = new uq5();
        uq5Var6.a(6);
        g = bVarA6.b(uq5Var6.b()).a();
        ev0.b bVarA7 = ev0.a(HistoryDbModel.COLUMN_API_KEY);
        uq5 uq5Var7 = new uq5();
        uq5Var7.a(7);
        h = bVarA7.b(uq5Var7.b()).a();
        ev0.b bVarA8 = ev0.a("languages");
        uq5 uq5Var8 = new uq5();
        uq5Var8.a(8);
        i = bVarA8.b(uq5Var8.b()).a();
        ev0.b bVarA9 = ev0.a("mlSdkInstanceId");
        uq5 uq5Var9 = new uq5();
        uq5Var9.a(9);
        j = bVarA9.b(uq5Var9.b()).a();
        ev0.b bVarA10 = ev0.a("isClearcutClient");
        uq5 uq5Var10 = new uq5();
        uq5Var10.a(10);
        k = bVarA10.b(uq5Var10.b()).a();
        ev0.b bVarA11 = ev0.a("isStandaloneMlkit");
        uq5 uq5Var11 = new uq5();
        uq5Var11.a(11);
        l = bVarA11.b(uq5Var11.b()).a();
        ev0.b bVarA12 = ev0.a("isJsonLogging");
        uq5 uq5Var12 = new uq5();
        uq5Var12.a(12);
        m = bVarA12.b(uq5Var12.b()).a();
        ev0.b bVarA13 = ev0.a("buildLevel");
        uq5 uq5Var13 = new uq5();
        uq5Var13.a(13);
        n = bVarA13.b(uq5Var13.b()).a();
        ev0.b bVarA14 = ev0.a("optionalModuleVersion");
        uq5 uq5Var14 = new uq5();
        uq5Var14.a(14);
        o = bVarA14.b(uq5Var14.b()).a();
    }

    private w56() {
    }

    @Override // defpackage.fl2
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        hf6 hf6Var = (hf6) obj;
        gl2 gl2Var = (gl2) obj2;
        gl2Var.a(f27294b, hf6Var.g());
        gl2Var.a(f27295c, hf6Var.h());
        gl2Var.a(d, null);
        gl2Var.a(e, hf6Var.j());
        gl2Var.a(f, hf6Var.k());
        gl2Var.a(g, null);
        gl2Var.a(h, null);
        gl2Var.a(i, hf6Var.a());
        gl2Var.a(j, hf6Var.i());
        gl2Var.a(k, hf6Var.b());
        gl2Var.a(l, hf6Var.d());
        gl2Var.a(m, hf6Var.c());
        gl2Var.a(n, hf6Var.e());
        gl2Var.a(o, hf6Var.f());
    }
}
