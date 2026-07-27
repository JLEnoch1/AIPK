package defpackage;

import defpackage.ev0;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class l06 implements fl2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final l06 f23776a = new l06();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ev0 f23777b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ev0 f23778c;
    private static final ev0 d;

    static {
        ev0.b bVarA = ev0.a("identifyLanguageConfidenceThreshold");
        uq5 uq5Var = new uq5();
        uq5Var.a(1);
        f23777b = bVarA.b(uq5Var.b()).a();
        ev0.b bVarA2 = ev0.a("identifyAllLanguagesConfidenceThreshold");
        uq5 uq5Var2 = new uq5();
        uq5Var2.a(2);
        f23778c = bVarA2.b(uq5Var2.b()).a();
        ev0.b bVarA3 = ev0.a("confidenceThreshold");
        uq5 uq5Var3 = new uq5();
        uq5Var3.a(3);
        d = bVarA3.b(uq5Var3.b()).a();
    }

    private l06() {
    }

    @Override // defpackage.fl2
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        throw null;
    }
}
