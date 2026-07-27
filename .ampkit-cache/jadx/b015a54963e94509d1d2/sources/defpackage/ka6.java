package defpackage;

import defpackage.ev0;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class ka6 implements fl2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final ka6 f23307a = new ka6();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ev0 f23308b;

    static {
        ev0.b bVarA = ev0.a("format");
        r16 r16Var = new r16();
        r16Var.a(1);
        f23308b = bVarA.b(r16Var.b()).a();
    }

    private ka6() {
    }

    @Override // defpackage.fl2
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        ((gl2) obj2).a(f23308b, ((fv6) obj).a());
    }
}
