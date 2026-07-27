package defpackage;

import defpackage.ev0;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class k76 implements fl2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final k76 f23269a = new k76();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ev0 f23270b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ev0 f23271c;
    private static final ev0 d;
    private static final ev0 e;
    private static final ev0 f;
    private static final ev0 g;
    private static final ev0 h;

    static {
        ev0.b bVarA = ev0.a("errorCode");
        r16 r16Var = new r16();
        r16Var.a(1);
        f23270b = bVarA.b(r16Var.b()).a();
        ev0.b bVarA2 = ev0.a("hasResult");
        r16 r16Var2 = new r16();
        r16Var2.a(2);
        f23271c = bVarA2.b(r16Var2.b()).a();
        ev0.b bVarA3 = ev0.a("isColdCall");
        r16 r16Var3 = new r16();
        r16Var3.a(3);
        d = bVarA3.b(r16Var3.b()).a();
        ev0.b bVarA4 = ev0.a("imageInfo");
        r16 r16Var4 = new r16();
        r16Var4.a(4);
        e = bVarA4.b(r16Var4.b()).a();
        ev0.b bVarA5 = ev0.a("options");
        r16 r16Var5 = new r16();
        r16Var5.a(5);
        f = bVarA5.b(r16Var5.b()).a();
        ev0.b bVarA6 = ev0.a("detectedBarcodeFormats");
        r16 r16Var6 = new r16();
        r16Var6.a(6);
        g = bVarA6.b(r16Var6.b()).a();
        ev0.b bVarA7 = ev0.a("detectedBarcodeValueTypes");
        r16 r16Var7 = new r16();
        r16Var7.a(7);
        h = bVarA7.b(r16Var7.b()).a();
    }

    private k76() {
    }

    @Override // defpackage.fl2
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        h36 h36Var = (h36) obj;
        gl2 gl2Var = (gl2) obj2;
        gl2Var.a(f23270b, h36Var.c());
        gl2Var.a(f23271c, null);
        gl2Var.a(d, h36Var.e());
        gl2Var.a(e, null);
        gl2Var.a(f, h36Var.d());
        gl2Var.a(g, h36Var.a());
        gl2Var.a(h, h36Var.b());
    }
}
