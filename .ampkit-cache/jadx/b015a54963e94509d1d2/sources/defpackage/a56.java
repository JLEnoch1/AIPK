package defpackage;

import com.taobao.accs.common.Constants;
import defpackage.ev0;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class a56 implements fl2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final a56 f1178a = new a56();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ev0 f1179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ev0 f1180c;
    private static final ev0 d;

    static {
        ev0.b bVarA = ev0.a("languageOption");
        uq5 uq5Var = new uq5();
        uq5Var.a(3);
        f1179b = bVarA.b(uq5Var.b()).a();
        ev0.b bVarA2 = ev0.a("isUsingLegacyApi");
        uq5 uq5Var2 = new uq5();
        uq5Var2.a(4);
        f1180c = bVarA2.b(uq5Var2.b()).a();
        ev0.b bVarA3 = ev0.a(Constants.KEY_SDK_VERSION);
        uq5 uq5Var3 = new uq5();
        uq5Var3.a(5);
        d = bVarA3.b(uq5Var3.b()).a();
    }

    private a56() {
    }

    @Override // defpackage.fl2
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        throw null;
    }
}
