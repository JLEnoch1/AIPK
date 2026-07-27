package defpackage;

import defpackage.ev0;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class nd6 implements fl2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final nd6 f24550a = new nd6();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ev0 f24551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ev0 f24552c;
    private static final ev0 d;
    private static final ev0 e;

    static {
        ev0.b bVarA = ev0.a("imageFormat");
        r16 r16Var = new r16();
        r16Var.a(1);
        f24551b = bVarA.b(r16Var.b()).a();
        ev0.b bVarA2 = ev0.a("originalImageSize");
        r16 r16Var2 = new r16();
        r16Var2.a(2);
        f24552c = bVarA2.b(r16Var2.b()).a();
        ev0.b bVarA3 = ev0.a("compressedImageSize");
        r16 r16Var3 = new r16();
        r16Var3.a(3);
        d = bVarA3.b(r16Var3.b()).a();
        ev0.b bVarA4 = ev0.a("isOdmlImage");
        r16 r16Var4 = new r16();
        r16Var4.a(4);
        e = bVarA4.b(r16Var4.b()).a();
    }

    private nd6() {
    }

    @Override // defpackage.fl2
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        yn6 yn6Var = (yn6) obj;
        gl2 gl2Var = (gl2) obj2;
        gl2Var.a(f24551b, yn6Var.a());
        gl2Var.a(f24552c, yn6Var.b());
        gl2Var.a(d, null);
        gl2Var.a(e, null);
    }
}
