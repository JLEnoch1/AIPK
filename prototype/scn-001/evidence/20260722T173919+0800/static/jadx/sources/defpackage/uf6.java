package defpackage;

import defpackage.ev0;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class uf6 implements fl2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final uf6 f26781a = new uf6();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ev0 f26782b;

    static {
        ev0.b bVarA = ev0.a("errorCode");
        r16 r16Var = new r16();
        r16Var.a(1);
        f26782b = bVarA.b(r16Var.b()).a();
    }

    private uf6() {
    }

    @Override // defpackage.fl2
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        ((gl2) obj2).a(f26782b, ((op6) obj).a());
    }
}
