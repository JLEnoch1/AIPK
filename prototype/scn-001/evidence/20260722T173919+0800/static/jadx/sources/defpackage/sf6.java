package defpackage;

import defpackage.ev0;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class sf6 implements fl2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final sf6 f26182a = new sf6();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ev0 f26183b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ev0 f26184c;
    private static final ev0 d;
    private static final ev0 e;
    private static final ev0 f;

    static {
        ev0.b bVarA = ev0.a("inferenceCommonLogEvent");
        r16 r16Var = new r16();
        r16Var.a(1);
        f26183b = bVarA.b(r16Var.b()).a();
        ev0.b bVarA2 = ev0.a("options");
        r16 r16Var2 = new r16();
        r16Var2.a(2);
        f26184c = bVarA2.b(r16Var2.b()).a();
        ev0.b bVarA3 = ev0.a("detectedBarcodeFormats");
        r16 r16Var3 = new r16();
        r16Var3.a(3);
        d = bVarA3.b(r16Var3.b()).a();
        ev0.b bVarA4 = ev0.a("detectedBarcodeValueTypes");
        r16 r16Var4 = new r16();
        r16Var4.a(4);
        e = bVarA4.b(r16Var4.b()).a();
        ev0.b bVarA5 = ev0.a("imageInfo");
        r16 r16Var5 = new r16();
        r16Var5.a(5);
        f = bVarA5.b(r16Var5.b()).a();
    }

    private sf6() {
    }

    @Override // defpackage.fl2
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        ip6 ip6Var = (ip6) obj;
        gl2 gl2Var = (gl2) obj2;
        gl2Var.a(f26183b, ip6Var.d());
        gl2Var.a(f26184c, ip6Var.e());
        gl2Var.a(d, ip6Var.a());
        gl2Var.a(e, ip6Var.b());
        gl2Var.a(f, ip6Var.c());
    }
}
