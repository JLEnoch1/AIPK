package defpackage;

import com.taobao.accs.common.Constants;
import defpackage.ev0;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class lk6 implements fl2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final lk6 f23939a = new lk6();

    static {
        ev0.b bVarA = ev0.a("languageOption");
        r16 r16Var = new r16();
        r16Var.a(3);
        bVarA.b(r16Var.b()).a();
        ev0.b bVarA2 = ev0.a("isUsingLegacyApi");
        r16 r16Var2 = new r16();
        r16Var2.a(4);
        bVarA2.b(r16Var2.b()).a();
        ev0.b bVarA3 = ev0.a(Constants.KEY_SDK_VERSION);
        r16 r16Var3 = new r16();
        r16Var3.a(5);
        bVarA3.b(r16Var3.b()).a();
    }

    private lk6() {
    }

    @Override // defpackage.fl2
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        throw null;
    }
}
