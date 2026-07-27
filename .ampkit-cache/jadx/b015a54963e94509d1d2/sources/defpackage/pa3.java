package defpackage;

import android.database.Cursor;
import defpackage.db3;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class pa3 implements db3.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final db3 f25196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f25197b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k04 f25198c;

    private pa3(db3 db3Var, List list, k04 k04Var) {
        this.f25196a = db3Var;
        this.f25197b = list;
        this.f25198c = k04Var;
    }

    public static db3.b a(db3 db3Var, List list, k04 k04Var) {
        return new pa3(db3Var, list, k04Var);
    }

    @Override // db3.b
    public Object apply(Object obj) {
        return db3.k0(this.f25196a, this.f25197b, this.f25198c, (Cursor) obj);
    }
}
