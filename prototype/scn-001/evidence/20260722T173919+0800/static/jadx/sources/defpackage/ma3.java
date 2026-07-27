package defpackage;

import android.database.sqlite.SQLiteDatabase;
import defpackage.db3;

/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class ma3 implements db3.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final db3 f24144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k04 f24145b;

    private ma3(db3 db3Var, k04 k04Var) {
        this.f24144a = db3Var;
        this.f24145b = k04Var;
    }

    public static db3.b a(db3 db3Var, k04 k04Var) {
        return new ma3(db3Var, k04Var);
    }

    @Override // db3.b
    public Object apply(Object obj) {
        return db3.b0(this.f24144a, this.f24145b, (SQLiteDatabase) obj);
    }
}
