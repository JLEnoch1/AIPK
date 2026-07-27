package defpackage;

import com.aliyun.ams.emas.push.notification.b;
import defpackage.ev0;
import java.io.IOException;
import xyz.adscope.common.analyse.model.impl.HistoryDbModel;

/* JADX INFO: loaded from: classes3.dex */
final class kl6 implements fl2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final kl6 f23403a = new kl6();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ev0 f23404b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ev0 f23405c;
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
        r16 r16Var = new r16();
        r16Var.a(1);
        f23404b = bVarA.b(r16Var.b()).a();
        ev0.b bVarA2 = ev0.a("appVersion");
        r16 r16Var2 = new r16();
        r16Var2.a(2);
        f23405c = bVarA2.b(r16Var2.b()).a();
        ev0.b bVarA3 = ev0.a("firebaseProjectId");
        r16 r16Var3 = new r16();
        r16Var3.a(3);
        d = bVarA3.b(r16Var3.b()).a();
        ev0.b bVarA4 = ev0.a("mlSdkVersion");
        r16 r16Var4 = new r16();
        r16Var4.a(4);
        e = bVarA4.b(r16Var4.b()).a();
        ev0.b bVarA5 = ev0.a("tfliteSchemaVersion");
        r16 r16Var5 = new r16();
        r16Var5.a(5);
        f = bVarA5.b(r16Var5.b()).a();
        ev0.b bVarA6 = ev0.a("gcmSenderId");
        r16 r16Var6 = new r16();
        r16Var6.a(6);
        g = bVarA6.b(r16Var6.b()).a();
        ev0.b bVarA7 = ev0.a(HistoryDbModel.COLUMN_API_KEY);
        r16 r16Var7 = new r16();
        r16Var7.a(7);
        h = bVarA7.b(r16Var7.b()).a();
        ev0.b bVarA8 = ev0.a("languages");
        r16 r16Var8 = new r16();
        r16Var8.a(8);
        i = bVarA8.b(r16Var8.b()).a();
        ev0.b bVarA9 = ev0.a("mlSdkInstanceId");
        r16 r16Var9 = new r16();
        r16Var9.a(9);
        j = bVarA9.b(r16Var9.b()).a();
        ev0.b bVarA10 = ev0.a("isClearcutClient");
        r16 r16Var10 = new r16();
        r16Var10.a(10);
        k = bVarA10.b(r16Var10.b()).a();
        ev0.b bVarA11 = ev0.a("isStandaloneMlkit");
        r16 r16Var11 = new r16();
        r16Var11.a(11);
        l = bVarA11.b(r16Var11.b()).a();
        ev0.b bVarA12 = ev0.a("isJsonLogging");
        r16 r16Var12 = new r16();
        r16Var12.a(12);
        m = bVarA12.b(r16Var12.b()).a();
        ev0.b bVarA13 = ev0.a("buildLevel");
        r16 r16Var13 = new r16();
        r16Var13.a(13);
        n = bVarA13.b(r16Var13.b()).a();
        ev0.b bVarA14 = ev0.a("optionalModuleVersion");
        r16 r16Var14 = new r16();
        r16Var14.a(14);
        o = bVarA14.b(r16Var14.b()).a();
    }

    private kl6() {
    }

    @Override // defpackage.fl2
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        ku6 ku6Var = (ku6) obj;
        gl2 gl2Var = (gl2) obj2;
        gl2Var.a(f23404b, ku6Var.g());
        gl2Var.a(f23405c, ku6Var.h());
        gl2Var.a(d, null);
        gl2Var.a(e, ku6Var.j());
        gl2Var.a(f, ku6Var.k());
        gl2Var.a(g, null);
        gl2Var.a(h, null);
        gl2Var.a(i, ku6Var.a());
        gl2Var.a(j, ku6Var.i());
        gl2Var.a(k, ku6Var.b());
        gl2Var.a(l, ku6Var.d());
        gl2Var.a(m, ku6Var.c());
        gl2Var.a(n, ku6Var.e());
        gl2Var.a(o, ku6Var.f());
    }
}
